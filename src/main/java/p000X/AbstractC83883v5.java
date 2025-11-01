package p000X;

import java.util.Locale;

/* renamed from: X.3v5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC83883v5 {
    public static final String A00(Integer num) {
        String str;
        switch (num.intValue()) {
            case 0:
                str = "MAIN";
                break;
            case 1:
                str = "CHAT_HEADS";
                break;
            default:
                str = "BUBBLES";
                break;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        C24750yX.A0C(lowerCase);
        return lowerCase;
    }
}
