package app;

import model.*;
import service.OrderProcessor;
import util.ValidationException;

import java.util.*;

public class OrderApp {
    private static final Scanner scanner = new Scanner(System.in);
    private static final List<Customer> customers = new ArrayList<>();
    private static final List<Product> products = new ArrayList<>();
    private static final List<ProductOrder> cart = new ArrayList<>();
    private static final List<Order> orders = new ArrayList<>();

    private static void initializeData() {
        customers.add(new Customer("Ana Souza", "ana.souza@email.com"));
        customers.add(new Customer("Carlos Lima", "carlos.lima@email.com"));
        customers.add(new Customer("Fernanda Rocha", "fernanda.rocha@email.com"));

        products.add(new Product("Notebook Dell Inspiron", 4200.00));
        products.add(new Product("Smartphone Samsung Galaxy", 2800.00));
        products.add(new Product("Monitor LG 24\"", 950.00));
        products.add(new Product("Teclado Mecânico RGB", 320.00));
        products.add(new Product("Mouse Logitech MX Master", 450.00));
    }

    public static void main(String[] args) {
        initializeData();

        while (true) {
            showMenu();
            int option = readInt("Escolha uma opção: ");

            switch (option) {
                case 1 -> manageCustomers();
                case 2 -> manageProducts();
                case 3 -> addToCart();
                case 4 -> placeOrder();
                case 5 -> viewOrders();
                case 6 -> {
                    System.out.println("Encerrando o sistema...");
                    return;
                }
                default -> System.out.println("Opção inválida.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("\n=== MENU DE GESTÃO DE PEDIDOS ===");
        System.out.println("1. Gerenciar clientes");
        System.out.println("2. Gerenciar produtos");
        System.out.println("3. Adicionar produto ao carrinho");
        System.out.println("4. Realizar pedido");
        System.out.println("5. Visualizar pedidos");
        System.out.println("6. Sair");
    }

    private static void manageCustomers() {
        System.out.println("\n=== GERENCIAR CLIENTES ===");
        System.out.println("1. Cadastrar novo cliente");
        System.out.println("2. Buscar, editar ou excluir cliente");
        int choice = readInt("Escolha uma opção: ");

        if (choice == 1) {
            try {
                String name = readLine("Nome do cliente: ");
                String email = readLine("Email do cliente: ");
                Customer customer = new Customer(name, email);
                customers.add(customer);
                System.out.println("Cliente cadastrado com ID: " + customer.getId());
            } catch (ValidationException e) {
                System.out.println("Erro de validação: " + e.getMessage());
            }
        } else if (choice == 2) {
            if (customers.isEmpty()) {
                System.out.println("Nenhum cliente cadastrado.");
                return;
            }

            String search = readLine("Digite parte do nome para buscar (ou deixe vazio para listar todos): ").toLowerCase();
            customers.stream()
                .filter(c -> c.getName().toLowerCase().contains(search))
                .forEach(c -> System.out.println(c.getId() + " - " + c.getName() + " (" + c.getEmail() + ")"));

            int customerId = readInt("Digite o ID do cliente para editar ou excluir (0 para voltar): ");
            if (customerId == 0) return;

            Customer customer = customers.stream()
                .filter(c -> c.getId() == customerId)
                .findFirst()
                .orElse(null);

            if (customer == null) {
                System.out.println("Cliente não encontrado.");
                return;
            }

            System.out.println("1. Editar cliente");
            System.out.println("2. Excluir cliente");
            int action = readInt("Escolha uma ação: ");

            if (action == 1) {
                String newName = readLine("Novo nome (deixe em branco para manter): ");
                String newEmail = readLine("Novo email (deixe em branco para manter): ");
                try {
                    if (!newName.isBlank()) customer.setName(newName);
                    if (!newEmail.isBlank()) customer.setEmail(newEmail);
                    System.out.println("Cliente atualizado com sucesso.");
                } catch (ValidationException e) {
                    System.out.println("Erro de validação: " + e.getMessage());
                }
            } else if (action == 2) {
                customers.remove(customer);
                System.out.println("Cliente removido com sucesso.");
            } else {
                System.out.println("Ação inválida.");
            }
        } else {
            System.out.println("Opção inválida.");
        }
    }

    private static void manageProducts() {
        System.out.println("\n=== GERENCIAR PRODUTOS ===");
        System.out.println("1. Cadastrar novo produto");
        System.out.println("2. Buscar, editar ou excluir produto");
        int choice = readInt("Escolha uma opção: ");

        if (choice == 1) {
            try {
                String name = readLine("Nome do produto: ");
                double price = readDouble("Preço do produto: ");
                Product product = new Product(name, price);
                products.add(product);
                System.out.println("Produto cadastrado com ID: " + product.getId());
            } catch (ValidationException e) {
                System.out.println("Erro de validação: " + e.getMessage());
            }
        } else if (choice == 2) {
            if (products.isEmpty()) {
                System.out.println("Nenhum produto cadastrado.");
                return;
            }

            String search = readLine("Digite parte do nome para buscar (ou deixe vazio para listar todos): ").toLowerCase();
            products.stream()
                .filter(p -> p.getName().toLowerCase().contains(search))
                .forEach(p -> System.out.printf("%d - %s (R$ %.2f)%n", p.getId(), p.getName(), p.getPrice()));

            int productId = readInt("Digite o ID do produto para editar ou excluir (0 para voltar): ");
            if (productId == 0) return;

            Product product = products.stream()
                .filter(p -> p.getId() == productId)
                .findFirst()
                .orElse(null);

            if (product == null) {
                System.out.println("Produto não encontrado.");
                return;
            }

            System.out.println("1. Editar produto");
            System.out.println("2. Excluir produto");
            int action = readInt("Escolha uma ação: ");

            if (action == 1) {
                String newName = readLine("Novo nome (deixe em branco para manter): ");
                String priceInput = readLine("Novo preço (deixe em branco para manter): ");
                try {
                    if (!newName.isBlank()) product.setName(newName);
                    if (!priceInput.isBlank()) {
                        double newPrice = Double.parseDouble(priceInput);
                        product.setPrice(newPrice);
                    }
                    System.out.println("Produto atualizado com sucesso.");
                } catch (NumberFormatException e) {
                    System.out.println("Preço inválido.");
                } catch (ValidationException e) {
                    System.out.println("Erro de validação: " + e.getMessage());
                }
            } else if (action == 2) {
                products.remove(product);
                System.out.println("Produto removido com sucesso.");
            } else {
                System.out.println("Ação inválida.");
            }
        } else {
            System.out.println("Opção inválida.");
        }
    }

    private static void addToCart() {
        if (products.isEmpty()) {
            System.out.println("Nenhum produto disponível.");
            return;
        }

        products.forEach(p -> System.out.printf("%d - %s (R$ %.2f)%n", p.getId(), p.getName(), p.getPrice()));
        int productId = readInt("Digite o ID do produto: ");
        int quantity = readInt("Digite a quantidade: ");

        Product selectedProduct = products.stream()
            .filter(p -> p.getId() == productId)
            .findFirst()
            .orElse(null);

        if (selectedProduct == null) {
            System.out.println("Produto não encontrado.");
            return;
        }

        try {
            ProductOrder item = new ProductOrder(selectedProduct, quantity);
            cart.add(item);
            System.out.println("Produto adicionado ao carrinho.");
        } catch (ValidationException e) {
            System.out.println("Erro de validação: " + e.getMessage());
        }
    }

    private static void placeOrder() {
        if (cart.isEmpty()) {
            System.out.println("O carrinho está vazio.");
            return;
        }

        if (customers.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
            return;
        }

        customers.forEach(c -> System.out.println(c.getId() + " - " + c.getName()));
        int customerId = readInt("Digite o ID do cliente: ");

        Customer customer = customers.stream()
            .filter(c -> c.getId() == customerId)
            .findFirst()
            .orElse(null);

        if (customer == null) {
            System.out.println("Cliente não encontrado.");
            return;
        }

        try {
            Order order = new Order(customer, new ArrayList<>(cart), "Pendente");
            orders.add(order);
            cart.clear();
            System.out.println("Pedido criado com ID: " + order.getId());
            new Thread(new OrderProcessor(order)).start();
        } catch (ValidationException e) {
            System.out.println("Erro de validação: " + e.getMessage());
        }
    }

    private static String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    private static int readInt(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("Digite um número válido: ");
            scanner.next();
        }
        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }

    private static double readDouble(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextDouble()) {
            System.out.print("Digite um valor válido: ");
            scanner.next();
        }
        double value = scanner.nextDouble();
        scanner.nextLine();
        return value;
    }

    private static void viewOrders() {
        if (orders.isEmpty()) {
            System.out.println("Nenhum pedido realizado.");
            return;
        }

        System.out.println("\n=== VISUALIZAR PEDIDOS ===");
        System.out.println("1. Filtrar por cliente");
        System.out.println("2. Filtrar por status");
        System.out.println("3. Listar todos");
        int choice = readInt("Escolha uma opção: ");

        List<Order> filtered;

        if (choice == 1) {
            String search = readLine("Digite parte do nome do cliente: ").toLowerCase();
            filtered = orders.stream()
                .filter(o -> o.getCustomer().getName().toLowerCase().contains(search))
                .toList();
        } else if (choice == 2) {
            String status = readLine("Digite o status (ex: Pendente, Finalizado): ");
            filtered = orders.stream()
                .filter(o -> o.getStatus().equalsIgnoreCase(status))
                .toList();
        } else if (choice == 3) {
            filtered = orders;
        } else {
            System.out.println("Opção inválida.");
            return;
        }

        if (filtered.isEmpty()) {
            System.out.println("Nenhum pedido encontrado.");
            return;
        }

        for (Order order : filtered) {
            System.out.println("\nPedido #" + order.getId());
            System.out.println("Cliente: " + order.getCustomer().getName());
            System.out.println("Status: " + order.getStatus());
            System.out.println("Itens:");
            for (ProductOrder item : order.getItems()) {
                System.out.printf("- %s x%d (R$ %.2f)%n",
                        item.getProduct().getName(),
                        item.getQuantity(),
                        item.getSubtotal());
            }
            System.out.printf("Total: R$ %.2f%n", order.getTotalPrice());
        }
    }
}
