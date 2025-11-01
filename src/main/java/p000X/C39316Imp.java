package p000X;

import android.graphics.Typeface;

/* renamed from: X.Imp, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39316Imp extends J7y {
    public Typeface A00;
    public InterfaceC44150Kru A01;
    public boolean A02;

    public static void A00(Typeface typeface, C39316Imp c39316Imp) {
        if (c39316Imp.A02) {
            return;
        }
        C42020Jtw c42020Jtw = ((C42712KIk) c39316Imp.A01).A00;
        C39316Imp c39316Imp2 = c42020Jtw.A0W;
        if (c39316Imp2 != null) {
            c39316Imp2.A02 = true;
        }
        if (c42020Jtw.A0Q != typeface) {
            c42020Jtw.A0Q = typeface;
            C42020Jtw.A07(c42020Jtw);
        }
    }
}
