package p000X;

import android.content.Context;

/* renamed from: X.Cvs */
/* loaded from: classes6.dex */
public final class C27483Cvs {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ B4T A01;

    public C27483Cvs(Context context, B4T b4t) {
        this.A01 = b4t;
        this.A00 = context;
    }

    public void A00() {
        B4T b4t = this.A01;
        Context context = this.A00;
        B4T.A02(b4t);
        DialogC37896Hzm dialogC37896Hzm = new DialogC37896Hzm(context);
        b4t.A02 = dialogC37896Hzm;
        dialogC37896Hzm.setCancelable(false);
        DialogC37896Hzm dialogC37896Hzm2 = b4t.A02;
        if (dialogC37896Hzm2 != null) {
            dialogC37896Hzm2.A05(true);
        }
        DialogC37896Hzm dialogC37896Hzm3 = b4t.A02;
        if (dialogC37896Hzm3 != null) {
            dialogC37896Hzm3.A04(AbstractC93744aC.A05(b4t).getString(2132023201));
        }
        DialogC37896Hzm dialogC37896Hzm4 = b4t.A02;
        if (dialogC37896Hzm4 != null) {
            dialogC37896Hzm4.show();
        }
    }
}
