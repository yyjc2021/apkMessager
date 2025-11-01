package p000X;

import android.content.Context;

/* renamed from: X.O1k, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49858O1k implements OXB {

    /* renamed from: $t */
    public final int f2978$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final String A03;
    public final String A04;

    public C49858O1k(Context context, OXB oxb, C46905MVr c46905MVr, String str, String str2, int i) {
        this.f2978$t = i;
        this.A00 = context;
        this.A03 = str;
        this.A02 = c46905MVr;
        if (i != 0) {
            this.A04 = str2;
            this.A01 = oxb;
        } else {
            this.A01 = oxb;
            this.A04 = str2;
        }
    }

    @Override // p000X.OXB
    public void CN7(Boolean bool, Integer num, Throwable th) {
        ((OXB) this.A01).CN7(bool, num, th);
    }

    @Override // p000X.OXB
    public void CN9(String str) {
        C45036LLe c45036LLeA02;
        int i;
        if (this.f2978$t != 0) {
            String str2 = this.A03;
            C46905MVr c46905MVr = (C46905MVr) this.A02;
            N2K n2k = C95914eP.A09().A07;
            C24750yX.A0C(n2k);
            c45036LLeA02 = n2k.A02(c46905MVr, str2);
            i = 1;
        } else {
            Context context = (Context) this.A00;
            N2K n2k2 = C95914eP.A09().A07;
            C24750yX.A0C(n2k2);
            String str3 = this.A03;
            C46905MVr c46905MVr2 = (C46905MVr) this.A02;
            NCU ncu = n2k2.A03;
            C48860NcH c48860NcH = new C48860NcH(context, n2k2, c46905MVr2, str3);
            N0O n0o = n2k2.A02;
            NOo nOo = n2k2.A01;
            C18Q.A0J(0, ncu, n0o, c46905MVr2, nOo);
            M7T m7t = new M7T(c48860NcH, nOo, n0o, ncu, c46905MVr2);
            NKp.A03(m7t);
            c45036LLeA02 = ((NKp) m7t).A03;
            N2K.A00(c45036LLeA02, n0o);
            i = 0;
        }
        NPO.A04(c45036LLeA02, new C48883Ncf(this, str, i));
    }
}
