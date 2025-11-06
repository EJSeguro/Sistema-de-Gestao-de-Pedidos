package service;

import model.Order;

public class OrderProcessor implements Runnable {
    private final Order order;

    public OrderProcessor(Order order) {
        this.order = order;
    }

    @Override
    public void run() {
        try {
            System.out.println("Processando pedido #" + order.getId() + "...");
            Thread.sleep(3000);
            order.setStatus("Finalizado");
            System.out.println("Pedido #" + order.getId() + " finalizado! Total: R$ " + order.getTotalPrice());
        } catch (InterruptedException e) {
            System.out.println("Erro ao processar pedido: " + e.getMessage());
            Thread.currentThread().interrupt();
        }
    }
}