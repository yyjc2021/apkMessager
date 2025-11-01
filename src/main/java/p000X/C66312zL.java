package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.2zL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C66312zL extends C44U {
    public static volatile C66312zL A00;

    @NeverInline
    public static C66312zL A00(C35291fi c35291fi) {
        if (A00 == null) {
            synchronized (C66312zL.class) {
                if (A00 == null) {
                    A00 = new C66312zL(c35291fi);
                }
            }
        }
        return A00;
    }
}
