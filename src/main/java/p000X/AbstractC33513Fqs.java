package p000X;

import java.util.regex.Pattern;

/* renamed from: X.Fqs, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33513Fqs {
    public static final Pattern A00;

    static {
        Pattern patternCompile = Pattern.compile("^([A-F0-9]{2})([A-F0-9]{2})([A-F0-9]{2})([A-F0-9]{2})$");
        C24750yX.A0C(patternCompile);
        A00 = patternCompile;
    }
}
