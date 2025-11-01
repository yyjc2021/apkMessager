package p000X;

import android.os.Build;
import redex.C$StoreFenceHelper;

/* renamed from: X.J6x, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40259J6x {
    public JSM A00;

    public final InterfaceC44391Kvu A00() {
        InterfaceC44391Kvu klv;
        if (Build.VERSION.SDK_INT >= 34) {
            klv = new KLV(this.A00);
        } else {
            JSM jsm = this.A00;
            C24750yX.A0G(jsm, 1);
            KLT klt = new KLT();
            klt.A00 = jsm;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            KLU klu = new KLU();
            klu.A01 = jsm;
            klu.A02 = klt;
            klu.A00 = AnonymousClass001.A09();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            klv = klu;
        }
        return klv;
    }
}
