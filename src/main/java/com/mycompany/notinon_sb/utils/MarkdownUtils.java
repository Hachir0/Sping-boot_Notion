package com.mycompany.notinon_sb.utils;

public class MarkdownUtils {
    public static String toHtml(String markdown) {
        if (markdown == null) return "";
      
        return markdown
                .replaceAll("(?m)^### (.*)$", "<h3>$1</h3>")
                .replaceAll("(?m)^## (.*)$", "<h2>$1</h2>")
                .replaceAll("(?m)^# (.*)$", "<h1>$1</h1>")
                .replaceAll("\\*\\*(.*?)\\*\\*", "<b>$1</b>")
                .replaceAll("\\*(.*?)\\*", "<i>$1</i>")
                .replaceAll("(?m)^- (.*)$", "<li>$1</li>")
                .replaceAll("(?s)(<li>.*?</li>)", "<ul>$1</ul>")
                .replaceAll("`([^`]+)`", "<code>$1</code>")
                .replaceAll("~~(.*?)~~", "<del>$1</del>");
    }
}
