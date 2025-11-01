package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.ITx */
/* loaded from: classes8.dex */
public final class C38656ITx extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public PlayerOrigin A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC22232AiA A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C6J9 A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Boolean A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Boolean A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Boolean A05;

    public C38656ITx() {
        super("MontageViewerGrootComponent");
    }

    public static IHO A05(C41681s6 c41681s6) {
        C38656ITx c38656ITx = new C38656ITx();
        IHO iho = new IHO(c38656ITx, c41681s6, 0, 0);
        iho.A03 = new String[]{"playerOrigin", "richVideoPlayerCallbackListener", "richVideoPlayerParams"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        iho.A02 = bitSetA1D;
        iho.A01 = c38656ITx;
        iho.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return iho;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        PlayerOrigin playerOrigin = this.A00;
        InterfaceC22232AiA interfaceC22232AiA = this.A01;
        C6J9 c6j9 = this.A02;
        Boolean bool = this.A03;
        Boolean bool2 = this.A05;
        Boolean bool3 = this.A04;
        C24750yX.A0G(c41681s6, 0);
        AbstractC93764aE.A0j(1, playerOrigin, interfaceC22232AiA, c6j9);
        Object objA0m = AbstractC22356AkH.A0m(c41681s6, 98662);
        C88Z c88zA05 = C88Y.A05(c41681s6);
        c88zA05.A2Q(c6j9.A01);
        C39092IgP c39092IgP = new C39092IgP();
        c39092IgP.A00 = true;
        if (bool3 != null) {
            c39092IgP.A00 = bool3.booleanValue();
        }
        c88zA05.A2T(c39092IgP);
        c88zA05.A2S(playerOrigin);
        c88zA05.A2V(true);
        C88Y c88y = c88zA05.A01;
        c88y.A0E = interfaceC22232AiA;
        c88y.A0J = null;
        c88y.A0M = C24750yX.A07(objA0m);
        c88zA05.A2R(C6I3.A09);
        c88zA05.A2U(c6j9);
        c88zA05.A2P((float) c6j9.A00);
        if (bool != null) {
            c88zA05.A2W(bool.booleanValue());
        }
        if (bool2 != null) {
            c88y.A0V = bool2.booleanValue();
        }
        return c88zA05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{null, this.A00, this.A01, this.A02, null, this.A03, this.A04, this.A05};
    }
}
