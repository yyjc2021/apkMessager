package p000X;

import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: X.JjQ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41548JjQ {
    public static final Pattern A00 = AbstractC36436HSr.A0r("([\\d]{2}:[\\d]{2}:[\\d]{2},[\\d]{3}).*([\\d]{2}:[\\d]{2}:[\\d]{2},[\\d]{3})");
    public static final Pattern A01 = AbstractC36436HSr.A0r("([\\d]{2}):([\\d]{2}):([\\d]{2}),([\\d]{3})");

    public static final int A00(String str) {
        Matcher matcher = A01.matcher(str);
        if (str.length() == 0 || !matcher.find()) {
            throw AnonymousClass001.A0L("Malformed srt file.");
        }
        String strGroup = matcher.group(1);
        String strGroup2 = matcher.group(2);
        String strGroup3 = matcher.group(3);
        String strGroup4 = matcher.group(4);
        if (strGroup == null || strGroup2 == null || strGroup3 == null || strGroup4 == null) {
            throw AnonymousClass001.A0L("Malformed srt file.");
        }
        return (int) (TimeUnit.HOURS.toMillis(Integer.parseInt(strGroup)) + TimeUnit.MINUTES.toMillis(Integer.parseInt(strGroup2)) + TimeUnit.SECONDS.toMillis(Integer.parseInt(strGroup3)) + Integer.parseInt(strGroup4));
    }
}
