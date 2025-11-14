package org.atyrpa.cassandrademo.domain;


public class ImportCsvDto {
    String pathToFile;

    public ImportCsvDto(String pathToFile) {
        this.pathToFile = pathToFile;
    }

    public String getPathToFile() {
        return pathToFile;
    }
}
