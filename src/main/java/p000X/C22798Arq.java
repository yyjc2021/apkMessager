package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;

/* renamed from: X.Arq */
/* loaded from: classes6.dex */
public final class C22798Arq extends AbstractC93944aY {
    public ImmutableList A01;
    public final int A02;
    public final C0M4 A04;
    public final E8C A06;
    public final E8D A07;
    public final Context A08;
    public final FbUserSession A09;
    public final ImmutableList A0A;
    public final boolean A0B;
    public final C0M4 A05 = C271818c.A00(16710);
    public JY9 A00 = null;
    public final HMJ A03 = new C34531Gb3(this, 4);

    public C22798Arq(Context context, FbUserSession fbUserSession, E8C e8c, E8D e8d, ImmutableList immutableList, int i, boolean z) {
        this.A09 = fbUserSession;
        this.A08 = context;
        this.A04 = AbstractC22352AkD.A0J(context, 66203);
        this.A0A = immutableList;
        this.A02 = i;
        this.A06 = e8c;
        this.A01 = e8c.Az2();
        this.A07 = e8d;
        this.A0B = z;
    }

    private C94024ag A00(C41681s6 c41681s6, C22805Ary c22805Ary, int i, int i2) {
        C94034ah c94034ahA05 = C94024ag.A05(c41681s6);
        c94034ahA05.A2T((MigColorScheme) this.A04.get());
        c94034ahA05.A2P(i2);
        c94034ahA05.A2Q(c22805Ary.A01);
        c94034ahA05.A2R(i);
        int i3 = c22805Ary.A00;
        c94034ahA05.A2L(i3 == 0 ? null : c41681s6.A0P(i3));
        c94034ahA05.A2S(new DS3(this, c22805Ary, 39));
        c94034ahA05.A0U(this.A0B ? 0.4f : 1.0f);
        c94034ahA05.A01.A0A = true;
        return c94034ahA05.A2N();
    }

    private C22986Aux A01(C41681s6 c41681s6, C22805Ary c22805Ary) throws Resources.NotFoundException {
        C22987Auy c22987Auy = new C22987Auy(c41681s6, new C22986Aux());
        String string = AbstractC165607oQ.A09(c41681s6).getString(c22805Ary.A03);
        C22986Aux c22986Aux = c22987Auy.A01;
        c22986Aux.A03 = string;
        BitSet bitSet = c22987Auy.A02;
        bitSet.set(1);
        c22986Aux.A01 = (MigColorScheme) this.A04.get();
        bitSet.set(0);
        c22986Aux.A00 = new DS3(this, c22805Ary, 40);
        return c22987Auy.A2N();
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0098  */
    @Override // p000X.AbstractC93944aY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A03(C41681s6 c41681s6, int i, int i2) throws Resources.NotFoundException {
        C1GB c1gbA2N;
        C1GB c1gbA2N2;
        AnonymousClass273 anonymousClass273A0S = AbstractC22353AkE.A0S(c41681s6);
        ImmutableList immutableList = this.A0A;
        if (immutableList != null) {
            C4GG it = immutableList.iterator();
            while (it.hasNext()) {
                C22805Ary c22805Ary = (C22805Ary) it.next();
                if (!c22805Ary.A06 || c22805Ary.A03 == 0) {
                    C42271tO c42271tO = c22805Ary.A04;
                    FbUserSession fbUserSession = this.A09;
                    if (c42271tO == null) {
                        c1gbA2N2 = A00(c41681s6, c22805Ary, i, i2);
                    } else {
                        C22736Aqj c22736AqjA06 = C22735Aqi.A06(c41681s6);
                        c22736AqjA06.A2R(fbUserSession);
                        c22736AqjA06.A2S(A00(c41681s6, c22805Ary, i, i2));
                        c22736AqjA06.A2T(c42271tO);
                        c22736AqjA06.A2U((MigColorScheme) this.A04.get());
                        c22736AqjA06.A2Q(i2);
                        c22736AqjA06.A0Z(0.0f);
                        c22736AqjA06.A2P(9.0f);
                        c1gbA2N2 = c22736AqjA06.A2N();
                    }
                } else {
                    c1gbA2N2 = A01(c41681s6, c22805Ary);
                }
                anonymousClass273A0S.A2P(c1gbA2N2);
            }
        }
        FbUserSession fbUserSession2 = this.A09;
        if (this.A01.isEmpty()) {
            c1gbA2N = null;
        } else if (this.A01.size() == 1) {
            C22805Ary c22805Ary2 = (C22805Ary) C18N.A0p(this.A01);
            if (c22805Ary2.A06 && c22805Ary2.A03 != 0) {
                c1gbA2N = A01(c41681s6, c22805Ary2);
            } else if (c22805Ary2.A01 != 0) {
                c1gbA2N = A00(c41681s6, c22805Ary2, i, i2);
            } else {
                C94034ah c94034ahA05 = C94024ag.A05(c41681s6);
                c94034ahA05.A2T((MigColorScheme) this.A04.get());
                c94034ahA05.A2P(i2);
                AbstractC22353AkE.A1F(EnumC34131dQ.A2o, (C45761zk) this.A05.get(), c94034ahA05);
                c94034ahA05.A2R(i);
                c94034ahA05.A2S(new DS7(19, c41681s6, this, fbUserSession2));
                c94034ahA05.A29(AbstractC10760Rg.A1D("MigTitleBarButtonComponent_", false));
                c94034ahA05.A17(2132029934);
                c1gbA2N = c94034ahA05.A2N();
            }
        }
        return AbstractC22352AkD.A0S(c1gbA2N, anonymousClass273A0S);
    }

    @Override // p000X.AbstractC93944aY
    public String A04() {
        return "MigTitleBarThreadSettingsMenuButton";
    }
}
