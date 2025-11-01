package p000X;

import androidx.lifecycle.Observer;

/* renamed from: X.Ncf */
/* loaded from: classes9.dex */
public final class C48883Ncf implements Observer {

    /* renamed from: $t */
    public final int f2857$t;
    public final Object A00;
    public final String A01;

    public C48883Ncf(C49858O1k c49858O1k, String str, int i) {
        this.f2857$t = i;
        this.A00 = c49858O1k;
        this.A01 = str;
    }

    @Override // androidx.lifecycle.Observer
    public /* bridge */ /* synthetic */ void onChanged(Object obj) {
        Throwable th;
        if (this.f2857$t == 0) {
            NPO npo = (NPO) obj;
            boolean zA07 = NPO.A07(npo);
            C49858O1k c49858O1k = (C49858O1k) this.A00;
            OXB oxb = (OXB) c49858O1k.A01;
            if (!zA07) {
                oxb.CN7(null, null, new C46678MLg("An unknown error was thrown during the authorization process"));
                return;
            }
            oxb.CN9(this.A01);
            C48294Mym c48294Mym = MNV.A00;
            if (c48294Mym == null) {
                c48294Mym = new C48294Mym();
                MNV.A00 = c48294Mym;
            }
            String str = c49858O1k.A04;
            Object obj2 = npo.A01;
            C06D.A02(obj2);
            c48294Mym.A00((C48643NDz) obj2, str);
            return;
        }
        NPO npo2 = (NPO) obj;
        if (!NPO.A07(npo2)) {
            if (NPO.A05(npo2) && (th = npo2.A02) != null) {
                if (th instanceof OKB) {
                    OKB okb = (OKB) th;
                    ((OXB) ((C49858O1k) this.A00).A01).CN7(Boolean.valueOf(okb.mAuthFactorExpired), Integer.valueOf(okb.mNumRemainingAttempts), okb);
                    return;
                }
                ((OXB) ((C49858O1k) this.A00).A01).CN7(null, null, th);
            }
            ((OXB) ((C49858O1k) this.A00).A01).CN7(null, null, new C46678MLg("An unknown error was thrown during the authorization process"));
            return;
        }
        C48294Mym c48294Mym2 = MNV.A00;
        if (c48294Mym2 == null) {
            c48294Mym2 = new C48294Mym();
            MNV.A00 = c48294Mym2;
        }
        C49858O1k c49858O1k2 = (C49858O1k) this.A00;
        String str2 = c49858O1k2.A04;
        Object obj3 = npo2.A01;
        C06D.A02(obj3);
        c48294Mym2.A00((C48643NDz) obj3, str2);
        ((OXB) c49858O1k2.A01).CN9(this.A01);
    }
}
