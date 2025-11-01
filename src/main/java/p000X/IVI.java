package p000X;

import android.content.res.Resources;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.business.inboxads.common.InboxAdsImage;
import com.facebook.messaging.business.inboxads.common.InboxAdsMediaInfo;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IVI extends AbstractC63432tz {
    public static final CallerContext A07 = CallerContext.A0C("InboxAdsPhotoComponentSpec", "InboxAdsPhotoComponent");
    public static final EnumC26001CMv A08 = EnumC26001CMv.DEFAULT;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InboxAdsMediaInfo A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC26001CMv A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C40985JaF A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public JVD A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A05;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A06;

    public IVI() {
        super("InboxAdsPhotoComponent");
        this.A02 = A08;
        this.A00 = 0;
    }

    public static IH4 A05(C41681s6 c41681s6) {
        IVI ivi = new IVI();
        IH4 ih4 = new IH4(ivi, c41681s6, 0, 0);
        ih4.A03 = new String[]{"clickListener", "colorScheme", "mediaInfo"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        ih4.A02 = bitSetA1D;
        ih4.A01 = ivi;
        ih4.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ih4;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1823397085) {
            C4AQ c4aq = c89744Gn.A00.A01;
            float f = ((C2KK) obj).A00;
            Object obj2 = c89744Gn.A03[0];
            IVI ivi = (IVI) c4aq;
            boolean z = ivi.A06;
            JVD jvd = ivi.A04;
            int i2 = ivi.A00;
            if (f >= 100.0f && jvd != null) {
                String strConcat = obj2.toString().concat("_").concat(Integer.toString(i2));
                if (!z) {
                    jvd.A00.A05.add(strConcat);
                }
                jvd.A00(strConcat);
                return null;
            }
        } else {
            if (i == -1351902487) {
                C4AQ c4aq2 = c89744Gn.A00.A01;
                IVI ivi2 = (IVI) c4aq2;
                ivi2.A03.A03((C65K) c89744Gn.A03[0], ivi2.A00);
                return null;
            }
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        InboxAdsMediaInfo inboxAdsMediaInfo = this.A01;
        MigColorScheme migColorScheme = this.A05;
        EnumC26001CMv enumC26001CMv = this.A02;
        InboxAdsImage inboxAdsImage = inboxAdsMediaInfo.A05;
        if (inboxAdsImage == null) {
            return null;
        }
        Resources resourcesA09 = AbstractC165607oQ.A09(c41681s6);
        int iA03 = C0CS.A03(resourcesA09, enumC26001CMv.mLeftRadiusDip);
        int iA032 = C0CS.A03(resourcesA09, enumC26001CMv.mRightRadiusDip);
        C53E c53eA06 = C53C.A06(c41681s6);
        c53eA06.A2P(inboxAdsImage.A00());
        c53eA06.A17(2132026175);
        c53eA06.A2O((float) inboxAdsMediaInfo.A00);
        C53G c53gA0E = AbstractC165607oQ.A0E();
        C62O c62o = new C62O();
        c62o.setColor(migColorScheme.Aw9());
        float f = iA03;
        float f2 = iA032;
        float[] fArr = {f, f, f2, f2, 0.0f, 0.0f, 0.0f, 0.0f};
        AbstractC36439HSu.A1Y(fArr, f2, f);
        c62o.setCornerRadii(fArr);
        c53gA0E.A07(c62o);
        ((HTF) c53gA0E).A05 = C53U.A01(f, f2, f2, f);
        c53gA0E.A01(InterfaceC84623wX.A01);
        AbstractC165617oR.A18(c53eA06, c53gA0E);
        c53eA06.A2T(A07);
        c53eA06.A2A("inbox_ad_postclick_image");
        C65K c65k = C65K.A0H;
        AbstractC36436HSr.A1P(c53eA06, c41681s6, IVI.class, "InboxAdsPhotoComponent", new Object[]{c65k});
        c53eA06.A1k(c41681s6.A0G(IVI.class, "InboxAdsPhotoComponent", new Object[]{c65k}, -1823397085));
        c53eA06.A0D();
        return c53eA06.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, this.A05, this.A02, Integer.valueOf(this.A00), this.A01, this.A04, Boolean.valueOf(this.A06)};
    }
}
