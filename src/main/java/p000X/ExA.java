package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class ExA extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public View.OnClickListener A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C31775EtA A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C34175GAv A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public S2B A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public S2B A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public S2B A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public S2B A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public S2B A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A09;

    public ExA() {
        super("JoinerLobbyLayout");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C31775EtA c31775EtA = this.A02;
        C34175GAv c34175GAv = this.A03;
        View.OnClickListener onClickListener = this.A00;
        S2B s2b = this.A04;
        S2B s2b2 = this.A05;
        S2B s2b3 = this.A06;
        S2B s2b4 = this.A07;
        S2B s2b5 = this.A08;
        MigColorScheme migColorScheme = this.A09;
        FbUserSession fbUserSession = this.A01;
        C24750yX.A0G(c41681s6, 0);
        AbstractC93764aE.A0k(1, c31775EtA, onClickListener, s2b);
        C24750yX.A0G(s2b2, 5);
        C24750yX.A0G(s2b5, 8);
        C24750yX.A0G(migColorScheme, 9);
        C24750yX.A0G(fbUserSession, 10);
        C272118f.A01(82051);
        C24021BXu c24021BXu = null;
        c24021BXu = null;
        c24021BXu = null;
        c24021BXu = null;
        C57162hE c57162hE = new C57162hE();
        C31876Eut c31876EutA05 = C32038Exy.A05(c41681s6);
        c31876EutA05.A1m(c57162hE);
        C32038Exy c32038Exy = c31876EutA05.A01;
        c32038Exy.A04 = c31775EtA;
        BitSet bitSet = c31876EutA05.A02;
        bitSet.set(4);
        c32038Exy.A05 = c31775EtA;
        bitSet.set(11);
        c32038Exy.A06 = c34175GAv;
        bitSet.set(10);
        c32038Exy.A07 = s2b;
        bitSet.set(2);
        c32038Exy.A08 = s2b2;
        bitSet.set(5);
        c32038Exy.A09 = s2b3;
        bitSet.set(6);
        c32038Exy.A0A = s2b4;
        bitSet.set(7);
        c32038Exy.A0B = s2b5;
        bitSet.set(8);
        HRK hrk = c31775EtA.A01;
        if (hrk.Ado()) {
            if (c31775EtA.A0E && hrk.AXQ() != null) {
                C24021BXu c24021BXuA05 = C25420BwK.A05(c41681s6);
                C25420BwK c25420BwK = c24021BXuA05.A01;
                c25420BwK.A01 = fbUserSession;
                BitSet bitSet2 = c24021BXuA05.A02;
                bitSet2.set(3);
                HRK hrk2 = c31775EtA.A01;
                ImmutableList immutableListAXQ = hrk2.AXQ();
                if (immutableListAXQ == null) {
                    immutableListAXQ = ImmutableList.m410of();
                }
                c25420BwK.A04 = immutableListAXQ;
                bitSet2.set(1);
                c25420BwK.A00 = hrk2.AXP();
                bitSet2.set(0);
                c25420BwK.A05 = hrk2.Ah0();
                c25420BwK.A06 = c31775EtA.A0B;
                c25420BwK.A07 = true;
                c25420BwK.A02 = new C35274GpH(c41681s6, c57162hE);
                bitSet2.set(4);
                c25420BwK.A03 = migColorScheme;
                bitSet2.set(2);
                c24021BXu = c24021BXuA05;
            }
        } else if (!c31775EtA.A08 && !c31775EtA.A0D) {
            C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s6, false);
            c2heA0o.A2h(2132032192);
            c2heA0o.A2p(migColorScheme);
            c2heA0o.A0G();
            c2heA0o.A2Z();
            c2heA0o.A2U();
            c24021BXu = c2heA0o;
        }
        c31876EutA05.A01.A02 = c24021BXu == null ? null : c24021BXu.A2N();
        c31876EutA05.A02.set(1);
        C31931Evx c31931Evx = null;
        if (!c31775EtA.A08 && !c31775EtA.A0D) {
            HRK hrk3 = c31775EtA.A01;
            String strAi7 = hrk3.Ai7();
            if (hrk3.BOt() != null && hrk3.BCw() != null) {
                throw AnonymousClass001.A0R("getName");
            }
            boolean zAdo = hrk3.Ado();
            c31931Evx = new C31931Evx();
            c31931Evx.A02 = fbUserSession;
            c31931Evx.A03 = migColorScheme;
            c31931Evx.A00 = 1;
            c31931Evx.A05 = zAdo;
            c31931Evx.A01 = onClickListener;
            c31931Evx.A04 = strAi7;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        c31876EutA05.A01.A01 = AbstractC165627oS.A0U(c31931Evx);
        BitSet bitSet3 = c31876EutA05.A02;
        bitSet3.set(0);
        C32038Exy c32038Exy2 = c31876EutA05.A01;
        c32038Exy2.A0C = migColorScheme;
        bitSet3.set(3);
        c32038Exy2.A00 = fbUserSession;
        bitSet3.set(9);
        C32038Exy c32038ExyA2N = c31876EutA05.A2N();
        C24750yX.A0C(c32038ExyA2N);
        return c32038ExyA2N;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A04, this.A09, this.A02, this.A05, this.A06, this.A07, this.A08, this.A01, this.A03};
    }
}
