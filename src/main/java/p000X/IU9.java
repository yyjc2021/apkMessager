package p000X;

import android.content.res.Resources;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.business.inboxads.common.InboxAdsData;
import com.facebook.messaging.business.inboxads.common.InboxAdsMediaInfo;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IU9 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C51982Sb A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InboxAdsData A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C40985JaF A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public JVD A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A04;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A05;

    public IU9() {
        super("InboxAdsMultiPhotoComponent");
    }

    public static IH3 A05(C41681s6 c41681s6) {
        IU9 iu9 = new IU9();
        IH3 ih3 = new IH3(iu9, c41681s6, 0, 0);
        ih3.A03 = new String[]{"clickListener", "colorScheme", "data", "recyclerConfiguration"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(4);
        ih3.A02 = bitSetA1D;
        ih3.A01 = iu9;
        ih3.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ih3;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0081  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        boolean z;
        switch (c89744Gn.A01) {
            case -1351902487:
                ((IU9) c89744Gn.A00.A01).A02.A03((C65K) c89744Gn.A03[0], 0);
                return null;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case 239257522:
                C2QO c2qo = (C2QO) obj;
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C41681s6 c41681s6 = c1gf.A00;
                int i = c2qo.A00;
                InboxAdsMediaInfo inboxAdsMediaInfo = (InboxAdsMediaInfo) c2qo.A01;
                IU9 iu9 = (IU9) c4aq;
                InboxAdsData inboxAdsData = iu9.A01;
                MigColorScheme migColorScheme = iu9.A04;
                C40985JaF c40985JaF = iu9.A02;
                boolean z2 = iu9.A05;
                JVD jvd = iu9.A03;
                C2Q5 c2q5 = new C2Q5();
                EnumC26001CMv enumC26001CMvA00 = EnumC26001CMv.A00(i, inboxAdsData.A07().size());
                IH4 ih4A05 = IVI.A05(c41681s6);
                IVI ivi = ih4A05.A01;
                ivi.A01 = inboxAdsMediaInfo;
                BitSet bitSet = ih4A05.A02;
                bitSet.set(2);
                ivi.A00 = i;
                ivi.A02 = enumC26001CMvA00;
                ivi.A05 = migColorScheme;
                bitSet.set(1);
                ivi.A03 = c40985JaF;
                bitSet.set(0);
                ivi.A06 = z2;
                ivi.A04 = jvd;
                ih4A05.A0p(252.0f);
                c2q5.A03(ih4A05);
                return new C2Q6(c2q5);
            case 947264300:
                C2QD c2qd = (C2QD) obj;
                InboxAdsMediaInfo inboxAdsMediaInfo2 = (InboxAdsMediaInfo) c2qd.A01;
                InboxAdsMediaInfo inboxAdsMediaInfo3 = (InboxAdsMediaInfo) c2qd.A00;
                if (inboxAdsMediaInfo2.A0C.equals(inboxAdsMediaInfo3.A0C)) {
                    z = inboxAdsMediaInfo2.A0A.equals(inboxAdsMediaInfo3.A0A);
                }
                return Boolean.valueOf(z);
            default:
                return null;
        }
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        InboxAdsData inboxAdsData = this.A01;
        C51982Sb c51982Sb = this.A00;
        C44101wk c44101wk = new C44101wk(c41681s6);
        C2Sd c2SdA05 = C2SV.A05(c44101wk);
        C2Q1 c2q1A00 = C2Q0.A00(c44101wk);
        c2q1A00.A06(inboxAdsData.A07());
        c2q1A00.A05(c41681s6.A0D(IU9.class, "InboxAdsMultiPhotoComponent", 239257522));
        c2q1A00.A04(c41681s6.A0D(IU9.class, "InboxAdsMultiPhotoComponent", 947264300));
        c2SdA05.A01.A0L = c2q1A00.A01();
        c2SdA05.A02.set(0);
        c2SdA05.A2Y(c51982Sb);
        c2SdA05.A0a(252.0f);
        Resources resourcesA09 = AbstractC165607oQ.A09(c41681s6);
        c2SdA05.A2Q(new C37542Hsb(C0CS.A03(resourcesA09, 16.0f), C0CS.A03(resourcesA09, 2.0f)));
        c2SdA05.A2a(true);
        return c2SdA05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A04, this.A01, AbstractC93734aB.A10(), this.A00, this.A03, Boolean.valueOf(this.A05)};
    }
}
