package p000X;

import java.util.regex.Pattern;

/* renamed from: X.4Tf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC92294Tf {
    public static final Pattern A00;

    static {
        Pattern patternCompile = Pattern.compile("(&|\\?)oe=([0-9a-fA-F]+)(&|#|$)");
        C24750yX.A0C(patternCompile);
        A00 = patternCompile;
    }
}
