package business;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import csvtxtimport.ReaderTXTCSVcreatorEsmaeil;
import csvtxtimport.ReadeCreatorEsmaeil;
import csvtxtimport.ReaderProductEsmaeil;


public class FahrradModel {

	private Fahrrad fahrrad;

	public Fahrrad getFahrrad() {
		return fahrrad;
	}

	public void setFahrrad(Fahrrad fahrrad) {
		this.fahrrad = fahrrad;
	}

//	public void leseAusDatei(String typ) throws IOException {
//
//		if ("csv".equals(typ)) {
//			BufferedReader ein = new BufferedReader(new FileReader("Fahrrad.csv"));
//			String[] zeile = ein.readLine().split(";");
//			this.fahrrad = new Fahrrad(zeile[0], zeile[1], zeile[2], zeile[3].charAt(0), zeile[4].split("_"));
//			ein.close();
//
//		}
//
//	}

//	public void schreibeFahrraederInCsvDatei() throws IOException {
//
//			BufferedWriter aus = new BufferedWriter(new FileWriter("FahrraederAusgabe.csv", true));
//			aus.write(fahrrad.gibFahrradZurueck(';'));
//			aus.close();
//
//		
//	}

	public void leseFahrraederInDatei(String typ) throws IOException {
		
		ReadeCreatorEsmaeil rcsv = new ReaderTXTCSVcreatorEsmaeil();
        ReaderProductEsmaeil rpscv = rcsv.factorymethod(typ);
        String zeile [] =  rpscv.leseAusDatei();
        this.fahrrad = new Fahrrad(zeile[0], zeile[1], zeile[2], zeile[3].charAt(0), zeile[4].split("_"));
        rpscv.schliesseDatei();
		
	}
	public void schreibeFahrraederInCsvDatei() throws IOException {

			BufferedWriter aus = new BufferedWriter(new FileWriter("FahrraederAusgabe.csv", true));
			aus.write(fahrrad.gibFahrradZurueck(';'));
			aus.close();

		
	}
	/*
	public void leseFahrraederIntxtDatei() throws IOException {
		ReadeCreatorEsmaeil rcsv = new ReaderTXTCSVcreatorEsmaeil();
        ReaderProductEsmaeil rpscv = rcsv.factorymethod("txt");
        String zeile [] =  rpscv.leseAusDatei();
   this.fahrrad = new Fahrrad(zeile[0], zeile[1], zeile[2], zeile[3].charAt(0), zeile[4].split("_"));
        rpscv.schliesseDatei();
		
		
		
	}
	*/
	
	
	
}
