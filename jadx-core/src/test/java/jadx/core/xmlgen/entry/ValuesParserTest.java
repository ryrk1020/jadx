package jadx.core.xmlgen.entry;

import java.util.Map;

import org.junit.jupiter.api.Test;

import jadx.core.utils.android.AndroidResourcesMap;
import jadx.core.xmlgen.ParserConstants;

import static jadx.tests.api.utils.assertj.JadxAssertions.assertThat;

class ValuesParserTest extends ParserConstants {

	@Test
	void testResMapLoad() {
		Map<Integer, String> androidResMap = AndroidResourcesMap.getMap();
		assertThat(androidResMap).isNotNull().isNotEmpty();
	}

	@Test
	void testDecodeShortColors() {
		checkValue(TYPE_INT_COLOR_RGB4, 0xffff0000, "#f00");
		checkValue(TYPE_INT_COLOR_RGB4, 0xff33aaff, "#3af");
		checkValue(TYPE_INT_COLOR_RGB4, 0xffffffff, "#fff");
		checkValue(TYPE_INT_COLOR_ARGB4, 0x88ff0000, "#8f00");
		checkValue(TYPE_INT_COLOR_ARGB4, 0x00ff88cc, "#0f8c");
		checkValue(TYPE_INT_COLOR_ARGB4, 0x00000000, "#0000");
	}

	@Test
	void testDecodeFullColors() {
		checkValue(TYPE_INT_COLOR_RGB8, 0xff12ab34, "#12ab34");
		checkValue(TYPE_INT_COLOR_RGB8, 0xff0000ff, "#0000ff");
		checkValue(TYPE_INT_COLOR_ARGB8, 0x80ff0000, "#80ff0000");
		checkValue(TYPE_INT_COLOR_ARGB8, 0x0012ab34, "#0012ab34");
	}

	private static void checkValue(int dataType, int data, String expected) {
		ValuesParser parser = new ValuesParser(null, Map.of());
		assertThat(parser.decodeValue(dataType, data)).isEqualTo(expected);
	}
}
