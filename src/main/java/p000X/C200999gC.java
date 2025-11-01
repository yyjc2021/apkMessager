package p000X;

import android.graphics.drawable.Drawable;

/* renamed from: X.9gC */
/* loaded from: classes5.dex */
public final class C200999gC {
    public C273418w A00;
    public C273418w A01;

    public final C209429xY A00(InterfaceC187048r6 interfaceC187048r6) {
        Drawable drawableA00;
        String strAaj;
        int iAru;
        boolean z = false;
        String str = null;
        if (interfaceC187048r6 != null) {
            String strArs = interfaceC187048r6.Ars();
            iAru = interfaceC187048r6.Aru();
            strAaj = interfaceC187048r6.Aaj();
            drawableA00 = ((C146096ru) C273418w.A0D(this.A00)).A00(null, strArs);
            if (strAaj == null || strAaj.length() == 0 || drawableA00 == null) {
                drawableA00 = ((C2IP) AbstractC165627oS.A0y(this.A01)).Alc(strArs, AbstractC143086mX.A00);
            }
            str = strArs;
        } else {
            drawableA00 = null;
            strAaj = null;
            iAru = 0;
        }
        if (interfaceC187048r6 != null && interfaceC187048r6.BRR()) {
            z = true;
        }
        return new C209429xY(drawableA00, strAaj, str, iAru, true, z);
    }
}
