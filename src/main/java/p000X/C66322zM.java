package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.2zM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C66322zM extends C44U {
    public static volatile C66322zM A00;

    @NeverInline
    public static C66322zM A00(C35291fi c35291fi) {
        if (A00 == null) {
            synchronized (C66322zM.class) {
                if (A00 == null) {
                    A00 = new C66322zM(c35291fi);
                }
            }
        }
        return A00;
    }
}
