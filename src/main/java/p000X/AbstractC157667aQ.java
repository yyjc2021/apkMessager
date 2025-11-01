package p000X;

import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.google.common.collect.ImmutableMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: X.7aQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC157667aQ {
    public static final Pattern A00 = Pattern.compile("\\{([^{}]*)\\}");

    public static final String A00(InterstitialTriggerContext interstitialTriggerContext, String str) {
        if (interstitialTriggerContext != null) {
            ImmutableMap immutableMap = interstitialTriggerContext.A00;
            if (str != null && immutableMap != null) {
                Matcher matcher = A00.matcher(str);
                StringBuffer stringBuffer = new StringBuffer();
                while (matcher.find()) {
                    String strGroup = matcher.group(1);
                    if (immutableMap.containsKey(strGroup)) {
                        matcher.appendReplacement(stringBuffer, "");
                        stringBuffer.append((String) immutableMap.get(strGroup));
                    }
                }
                matcher.appendTail(stringBuffer);
                return stringBuffer.toString();
            }
        }
        return str;
    }
}
