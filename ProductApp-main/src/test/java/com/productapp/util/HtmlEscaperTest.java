package com.productapp.util;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HtmlEscaperTest {
    @Test
    void escapesHtmlTextAndAttributeCharacters() {
        assertEquals("&lt;img src=&quot;x&quot; onerror=&#39;run()&#39;&gt; &amp;",
                HtmlEscaper.escape("<img src=\"x\" onerror='run()'> &"));
    }

    @Test
    void convertsNullValuesToAnEmptyString() {
        assertEquals("", HtmlEscaper.escape(null));
    }
}
