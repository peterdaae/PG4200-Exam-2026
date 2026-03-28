void main() {
    DataLoader dt = new DataLoader();
    dt.loaDWineData();

    DataPrint dtp = new DataPrint();
    dtp.printWineTables();
}
