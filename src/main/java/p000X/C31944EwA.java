package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.EwA, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31944EwA extends C1H4 {
    public View.OnClickListener A00;
    public FbUserSession A01;
    public C31774Et9 A02;
    public C34175GAv A03;
    public S2B A04;
    public S2B A05;
    public S2B A06;
    public S2B A07;
    public S2B A08;
    public MigColorScheme A09;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C272118f.A01(82051);
        C24021BXu c24021BXuA05 = null;
        C57162hE c57162hE = new C57162hE();
        C41681s6 c41681s6 = c479229a.A06;
        C31876Eut c31876EutA05 = C32038Exy.A05(c41681s6);
        c31876EutA05.A1m(c57162hE);
        C31774Et9 c31774Et9 = this.A02;
        C32038Exy c32038Exy = c31876EutA05.A01;
        c32038Exy.A04 = c31774Et9;
        BitSet bitSet = c31876EutA05.A02;
        bitSet.set(4);
        c32038Exy.A05 = c31774Et9;
        bitSet.set(11);
        c32038Exy.A06 = this.A03;
        bitSet.set(10);
        c32038Exy.A09 = this.A06;
        bitSet.set(6);
        c32038Exy.A07 = this.A04;
        bitSet.set(2);
        c32038Exy.A08 = this.A05;
        bitSet.set(5);
        c32038Exy.A0A = this.A07;
        bitSet.set(7);
        c32038Exy.A0B = this.A08;
        bitSet.set(8);
        if (!c31774Et9.A0C && c31774Et9.AXQ() != null) {
            FbUserSession fbUserSession = this.A01;
            MigColorScheme migColorScheme = this.A09;
            int iA0A = AbstractC165627oS.A0A(fbUserSession, migColorScheme, 1);
            c24021BXuA05 = C25420BwK.A05(c41681s6);
            C25420BwK c25420BwK = c24021BXuA05.A01;
            c25420BwK.A01 = fbUserSession;
            BitSet bitSet2 = c24021BXuA05.A02;
            bitSet2.set(iA0A);
            ImmutableList immutableListAXQ = c31774Et9.AXQ();
            if (immutableListAXQ == null) {
                immutableListAXQ = ImmutableList.m410of();
            }
            c25420BwK.A04 = immutableListAXQ;
            bitSet2.set(1);
            c25420BwK.A00 = c31774Et9.AXP();
            bitSet2.set(0);
            c25420BwK.A03 = migColorScheme;
            bitSet2.set(2);
            c25420BwK.A07 = true;
            c25420BwK.A02 = new C35275GpI(c41681s6, c57162hE);
            bitSet2.set(4);
        }
        c31876EutA05.A01.A02 = c24021BXuA05 == null ? null : c24021BXuA05.A2N();
        c31876EutA05.A02.set(1);
        MigColorScheme migColorScheme2 = this.A09;
        View.OnClickListener onClickListener = this.A00;
        FbUserSession fbUserSession2 = this.A01;
        boolean z = c31774Et9.A0C;
        int i = !z ? 1 : 0;
        String strAi7 = c31774Et9.Ai7();
        boolean zAdr = z ? c31774Et9.Adr() : c31774Et9.Ado();
        C24750yX.A0H(fbUserSession2, 1, migColorScheme2);
        C24750yX.A0G(onClickListener, 5);
        C31931Evx c31931Evx = new C31931Evx();
        c31931Evx.A02 = fbUserSession2;
        c31931Evx.A03 = migColorScheme2;
        c31931Evx.A00 = i;
        c31931Evx.A05 = zAdr;
        c31931Evx.A01 = onClickListener;
        c31931Evx.A04 = strAi7;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c31876EutA05.A01.A01 = c31931Evx.makeShallowCopy();
        BitSet bitSet3 = c31876EutA05.A02;
        bitSet3.set(0);
        C32038Exy c32038Exy2 = c31876EutA05.A01;
        c32038Exy2.A0C = migColorScheme2;
        bitSet3.set(3);
        c32038Exy2.A00 = this.A01;
        bitSet3.set(9);
        C32038Exy c32038ExyA2N = c31876EutA05.A2N();
        C24750yX.A0C(c32038ExyA2N);
        return c32038ExyA2N;
    }
}
