package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.Npr, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49518Npr implements InterfaceC75683dS {
    public long A00;
    public long A01;
    public boolean A02;
    public final FbUserSession A03;
    public final /* synthetic */ NNH A04;

    public C49518Npr(FbUserSession fbUserSession, NNH nnh) {
        this.A04 = nnh;
        this.A03 = fbUserSession;
    }

    @Override // p000X.InterfaceC75683dS
    public void CMt(long j, long j2) {
        NNH nnh = this.A04;
        long jNow = nnh.A03.now();
        if (this.A00 == 0) {
            this.A00 = jNow;
            this.A01 = j;
            return;
        }
        if (this.A02 || (100 * j) / j2 <= 90.0d) {
            return;
        }
        this.A02 = true;
        double d = (((j - this.A01) * 1.0d) / (jNow - r2)) * 8.0d;
        String strA01 = NNH.A01(nnh);
        synchronized (nnh) {
            C1P1 c1p1A00 = NNH.A00(nnh, strA01);
            c1p1A00.A04(d < 150.0d ? MGY.A06 : d < 550.0d ? MGY.A05 : d < 2000.0d ? MGY.A04 : MGY.A02);
            FbSharedPreferences fbSharedPreferences = nnh.A05;
            C28051Cd c28051Cd = nnh.A07;
            if (!fbSharedPreferences.BRj(C18O.A0K(c28051Cd, strA01))) {
                C28051Cd c28051Cd2 = nnh.A06;
                String strA0a = AbstractC10760Rg.A0a(AbstractC93754aD.A0q(fbSharedPreferences, c28051Cd2), strA01, ',');
                C48c c48cEdit = fbSharedPreferences.edit();
                c48cEdit.CkF(c28051Cd2, strA0a);
                c48cEdit.commit();
            }
            StringBuilder sbA0o = AnonymousClass001.A0o(String.valueOf(((MGY) c1p1A00.A02(0)).ordinal()));
            int size = c1p1A00.A03().size();
            for (int i = 1; i < size; i++) {
                sbA0o.append(AbstractC10760Rg.A08(',', ((MGY) c1p1A00.A02(i)).ordinal()));
            }
            String strA03 = C24750yX.A03(sbA0o);
            C48c c48cEdit2 = fbSharedPreferences.edit();
            c48cEdit2.CkF(C18O.A0K(c28051Cd, strA01), strA03);
            c48cEdit2.commit();
        }
    }
}
