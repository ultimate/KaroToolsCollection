package ultimate.karopapier.eval.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import ultimate.karoapi4j.enums.EnumGameTC;
import ultimate.karoapi4j.model.extended.Rules;
import ultimate.karoapi4j.model.official.Game;
import ultimate.karoapi4j.model.official.PlannedGame;
import ultimate.karoapi4j.model.official.Player;

public class CCC7EvalTest
{
	@Test
	public void testGameToLink() {
		List<Player> players = new ArrayList<>();
		CCC7Eval e = new CCC7Eval() {
			protected PlannedGame getGame(int challenge, int game) {
				Game g = new Game();
				g.setId(challenge * 1000 + game);
				g.setName("Game c=" + challenge + ", g=" + game);
				g.setPlayers(players);
				return new PlannedGame(g, null);
			}
			
			protected Rules getRules(int challenge) {
				int numberOfPlayers;
				switch(challenge) {
					case 0:
					case 1:
					case 2:
					case 3:
					case 4:
					case 5:
					case 6:
					case 7:
					default:
						numberOfPlayers = 5;
						break;
					case 8:
					case 10:
					case 12:
					case 16:
					case 19:
					case 20:
					case 21:
					case 23:
					case 24:
						numberOfPlayers = 4;
						break;
					case 9:
					case 11:
					case 13:
					case 14:
					case 15:
					case 17:
					case 18:
					case 22:
						numberOfPlayers = 6;
						break;
				}
				Rules r = new Rules();
				r.setNumberOfPlayers(numberOfPlayers);
				return r;
			}
		};
		
		// Standard
		
		// 5 Rennen a 5 Spieler 
		
		assertEquals("1.1.1", trimToNumber(e.gameToLink(0, 0)));
		assertEquals("1.1.2", trimToNumber(e.gameToLink(0, 1)));
		assertEquals("1.1.3", trimToNumber(e.gameToLink(0, 2)));
		assertEquals("1.1.4", trimToNumber(e.gameToLink(0, 3)));
		assertEquals("1.1.5", trimToNumber(e.gameToLink(0, 4)));
		assertEquals("1.2.1", trimToNumber(e.gameToLink(0, 5)));
		assertEquals("1.2.2", trimToNumber(e.gameToLink(0, 6)));
		assertEquals("1.2.3", trimToNumber(e.gameToLink(0, 7)));
		assertEquals("1.2.4", trimToNumber(e.gameToLink(0, 8)));
		assertEquals("1.2.5", trimToNumber(e.gameToLink(0, 9)));
		assertEquals("1.3.1", trimToNumber(e.gameToLink(0, 10)));

		assertEquals("2.1.1", trimToNumber(e.gameToLink(1, 0)));
		assertEquals("2.1.2", trimToNumber(e.gameToLink(1, 1)));
		assertEquals("2.1.3", trimToNumber(e.gameToLink(1, 2)));
		assertEquals("2.1.4", trimToNumber(e.gameToLink(1, 3)));
		assertEquals("2.1.5", trimToNumber(e.gameToLink(1, 4)));
		assertEquals("2.2.1", trimToNumber(e.gameToLink(1, 5)));
		assertEquals("2.2.2", trimToNumber(e.gameToLink(1, 6)));
		assertEquals("2.2.3", trimToNumber(e.gameToLink(1, 7)));
		assertEquals("2.2.4", trimToNumber(e.gameToLink(1, 8)));
		assertEquals("2.2.5", trimToNumber(e.gameToLink(1, 9)));
		assertEquals("2.3.1", trimToNumber(e.gameToLink(1, 10)));
		
		// ab challenge 9 wurde hasi entfernt und es gibt zwei neue Verteilungen
		
		// 6 Rennen a 4 Spieler 
		assertEquals("9.1.1", trimToNumber(e.gameToLink(8, 0)));
		assertEquals("9.1.2", trimToNumber(e.gameToLink(8, 1)));
		assertEquals("9.1.3", trimToNumber(e.gameToLink(8, 2)));
		assertEquals("9.1.4", trimToNumber(e.gameToLink(8, 3)));
		assertEquals("9.1.5", trimToNumber(e.gameToLink(8, 4)));
		assertEquals("9.1.6", trimToNumber(e.gameToLink(8, 5)));
		assertEquals("9.2.1", trimToNumber(e.gameToLink(8, 6)));
		assertEquals("9.2.2", trimToNumber(e.gameToLink(8, 7)));
		assertEquals("9.2.3", trimToNumber(e.gameToLink(8, 8)));
		assertEquals("9.2.4", trimToNumber(e.gameToLink(8, 9)));
		assertEquals("9.2.5", trimToNumber(e.gameToLink(8, 10)));
		assertEquals("9.2.6", trimToNumber(e.gameToLink(8, 11)));
		assertEquals("9.3.1", trimToNumber(e.gameToLink(8, 12)));
		
		// 4 Rennen a 6 Spieler
		assertEquals("10.1.1", trimToNumber(e.gameToLink(9, 0)));
		assertEquals("10.1.2", trimToNumber(e.gameToLink(9, 1)));
		assertEquals("10.1.3", trimToNumber(e.gameToLink(9, 2)));
		assertEquals("10.1.4", trimToNumber(e.gameToLink(9, 3)));
		assertEquals("10.2.1", trimToNumber(e.gameToLink(9, 4)));
		assertEquals("10.2.2", trimToNumber(e.gameToLink(9, 5)));
		assertEquals("10.2.3", trimToNumber(e.gameToLink(9, 6)));
		assertEquals("10.2.4", trimToNumber(e.gameToLink(9, 7)));
		assertEquals("10.3.1", trimToNumber(e.gameToLink(9, 8)));
	}

	String start = "|";
	String end = "}}";
	
	private String trimToNumber(String name) {
		return name.substring(name.lastIndexOf(start) + start.length(), name.indexOf(end));
	}
	
//	@Test
//	public void testGetMap() throws IOException {
//		File loginProperties = new File("../KaroExperiments/src/main/resources/login.properties");
//		File gameSeriesFile = new File("../CraZZZy Crash Challenge/CCC7/czzzcc7.json");
//		File evalPropertiesFile = new File("../CraZZZy Crash Challenge/CCC7/czzzcc7-eval.properties");
//		
//		// initialize karoapi
//		Properties login = PropertiesUtil.loadProperties(loginProperties);
//		KaroAPI api = new KaroAPI(login.getProperty("karoAPI.user"), login.getProperty("karoAPI.password"));
//		KaroAPICache cache = new KaroAPICache(api, login);
//		cache.refresh().join();		
//		
//		GameSeries gs = GameSeriesManager.load(gameSeriesFile, cache);
//		
//		// load eval game series
//
//		Properties evalProperties = PropertiesUtil.loadProperties(evalPropertiesFile);
//		CCC7Eval e = new CCC7Eval();
//		e.prepare(cache, gs, evalProperties, new File("../CraZZZy Crash Challenge/CCC7"), 0);
//				
//		assertEquals("Kindergarten", e.getMap(0).getName());
//		assertEquals("u⁷", e.getMap(1).getName());
//		assertEquals("Bodo BAGGER", e.getMap(2).getName());
//		assertEquals("Geradeaus", e.getMap(3).getName());
//		assertEquals("u⁷", e.getMap(4).getName());
//	}
}
