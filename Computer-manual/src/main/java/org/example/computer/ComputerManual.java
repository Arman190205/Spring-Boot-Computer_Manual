package org.example.computer;

public class ComputerManual {
    private final CPU cpu;
    private final RAM ram;
    private final Storage storage;

    public ComputerManual(CPU cpu, RAM ram, Storage storage) {
        this.cpu = cpu;
        this.ram = ram;
        this.storage = storage;
    }

    public void boot() {
        cpu.start();
        ram.load();
        storage.mount();
        System.out.println("Computer is ready to use!");
    }

    public static void main(String[] args) {
        // manual creation
        CPU cpu = new CPU();
        RAM ram = new RAM();
        Storage storage = new Storage();

        ComputerManual computer = new ComputerManual(cpu, ram, storage);
        computer.boot();
    }
}
