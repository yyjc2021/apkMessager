package p000X;

import java.util.Map;

/* renamed from: X.0oE */
/* loaded from: classes.dex */
public final class C19540oE {
    public static C19540oE A03;
    public C21000qu A00;
    public AnonymousClass021 A01;
    public Map A02;

    public synchronized void A01(AnonymousClass021 anonymousClass021) {
        this.A01 = anonymousClass021;
    }

    public static synchronized C19540oE A00() {
        C19540oE c19540oE;
        c19540oE = A03;
        if (c19540oE == null) {
            c19540oE = new C19540oE();
            A03 = c19540oE;
        }
        return c19540oE;
    }
}
