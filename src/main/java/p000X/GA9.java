package p000X;

import android.content.Context;

/* loaded from: classes7.dex */
public final class GA9 {
    public final C273418w A00 = C273518x.A00(16691);
    public final C273418w A02 = C273318u.A00(115075);
    public final C273418w A01 = C273318u.A00(65780);

    public final void A00(Context context, C0X0 c0x0, L0J l0j) {
        C0M4 c0m4 = this.A00.A00;
        boolean zA05 = ((C40691qE) c0m4.get()).A05(C18M.A00(49));
        String strA00 = C18M.A00(46);
        if (!zA05) {
            C0M4 c0m42 = this.A01.A00;
            ((C79Y) c0m42.get()).A07(l0j, strA00, context.getString(2132022864), context.getString(2132022863));
            ((C79Y) c0m42.get()).A0A(c0x0, null, strA00);
        } else if (((C40691qE) c0m4.get()).A06(strA00)) {
            ((C41719JmP) C273418w.A0D(this.A02)).A00(context, l0j, null, strA00);
        } else {
            l0j.BxF(null);
        }
    }
}
