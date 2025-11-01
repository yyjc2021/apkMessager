package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class IUB extends AbstractC63432tz {
    public static final PlayerOrigin A06 = new PlayerOrigin(EnumC131616Hn.A1F, "inbox_ads");

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public K4T A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public JVD A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C6J9 A03;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A04;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A05;

    public IUB() {
        super("InboxAdsGrootVideoPlayerComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        } else if (i == 474447108) {
            C4AQ c4aq = c89744Gn.A00.A01;
            Object objA0v = AbstractC22354AkF.A0v(c89744Gn);
            float f = ((C2KK) obj).A00;
            IUB iub = (IUB) c4aq;
            K4T k4t = iub.A00;
            boolean z = iub.A05;
            JVD jvd = iub.A01;
            synchronized (k4t) {
                double d = f;
                k4t.A00 = d;
                if (d > 50.0d) {
                    k4t.A01(EnumC105054wK.A09);
                } else {
                    k4t.A00(EnumC105054wK.A09);
                }
            }
            if (f >= 100.0f && jvd != null) {
                AbstractC36438HSt.A1R(jvd, objA0v, z ? 1 : 0);
                jvd.A00(objA0v.toString());
                return null;
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        MigColorScheme migColorScheme = this.A02;
        C6J9 c6j9 = this.A03;
        K4T k4t = this.A00;
        boolean z = this.A04;
        Object objA01 = C28231Dh.A01(c41681s6.A0C, 98691);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A15(migColorScheme.Az7());
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        ArrayList arrayListA15 = ECG.A15(objA01);
        C39093IgQ c39093IgQ = new C39093IgQ();
        synchronized (k4t) {
        }
        C6I3 c6i3 = C6I3.A0F;
        C88Z c88zA05 = C88Y.A05(c41681s6);
        c88zA05.A2Q(c6j9.A01);
        c88zA05.A2S(A06);
        c88zA05.A01.A0M = arrayListA15;
        c88zA05.A2T(c39093IgQ);
        c88zA05.A2R(c6i3);
        c88zA05.A2W(z);
        c88zA05.A2U(c6j9);
        c88zA05.A1k(c41681s6.A0G(IUB.class, "InboxAdsGrootVideoPlayerComponent", new Object[]{C65K.A0R}, 474447108));
        c88zA05.A2P((float) c6j9.A00);
        c26uA012.A2O(c88zA05);
        c26uA012.A0K();
        c26uA01.A2O(c26uA012);
        c26uA01.A0K();
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, null, Boolean.valueOf(this.A04), this.A03, this.A01, Boolean.valueOf(this.A05), this.A00};
    }
}
