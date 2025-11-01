package p000X;

import java.util.List;

/* renamed from: X.0gI */
/* loaded from: classes.dex */
public final class C15980gI {
    public static C15970gH A00;
    public static volatile boolean A01;

    public static final void A00() {
        C15970gH c15970gH = C15970gH.A00;
        A00 = c15970gH;
        List list = C0v3.A0E;
        synchronized (list) {
            C0v3 c0v3 = C0v3.A0B;
            if (c0v3 == null) {
                list.add(c15970gH);
            } else {
                c15970gH.A00(c0v3);
            }
        }
    }
}
