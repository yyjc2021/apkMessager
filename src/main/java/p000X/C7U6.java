package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.7U6, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C7U6 {
    @NeverInline
    public static final Integer A00(String str) {
        if (str != null && str.length() != 0) {
            if (str.equalsIgnoreCase("GAME_SCORE")) {
                return C0RG.A01;
            }
            if (str.equalsIgnoreCase(ECE.A00(291))) {
                return C0RG.A0C;
            }
        }
        return C0RG.A00;
    }
}
