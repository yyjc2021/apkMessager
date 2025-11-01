package p000X;

import android.text.Layout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.business.customerfeedback.model.CustomerFeedbackIndicatorData;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.BxY */
/* loaded from: classes6.dex */
public final class C25496BxY extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CustomerFeedbackIndicatorData A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC25964CLk A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public E7K A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C27104Cov A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A05;

    public C25496BxY() {
        super("CustomerFeedbackRatingContainer");
    }

    public static final C25320Bui A05(FbUserSession fbUserSession, C41681s6 c41681s6, EnumC25964CLk enumC25964CLk, C27104Cov c27104Cov, MigColorScheme migColorScheme, int i, int i2) {
        C25320Bui c25320Bui = new C25320Bui();
        BX0 bx0 = new BX0(c25320Bui, c41681s6, 0, 0);
        String[] strArr = {"colorScheme", "fbUserSession", "index", "isSelected", "ratingSelectedListener"};
        bx0.A03 = strArr;
        BitSet bitSetA1D = AbstractC93734aB.A1D(5);
        bx0.A02 = bitSetA1D;
        bx0.A01 = c25320Bui;
        bx0.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c25320Bui.A01 = fbUserSession;
        bitSetA1D.set(1);
        c25320Bui.A03 = migColorScheme;
        bitSetA1D.set(0);
        c25320Bui.A00 = i2;
        bitSetA1D.set(2);
        float f = i2 == 0 ? 180 : 0;
        AnonymousClass205 anonymousClass205A0J = ((AbstractC88894Cm) bx0).A00.A0J();
        anonymousClass205A0J.A0A = true;
        C42051so c42051soA02 = AnonymousClass205.A02(anonymousClass205A0J);
        c42051soA02.A02 = f;
        c42051soA02.A0H |= 33554432;
        c25320Bui.A04 = i2 == i;
        bitSetA1D.set(3);
        c25320Bui.A02 = new C27271Crj(c41681s6, enumC25964CLk, c27104Cov, i);
        bitSetA1D.set(4);
        AbstractC88894Cm.A04(bitSetA1D, strArr);
        bx0.A0D();
        C25320Bui c25320Bui2 = bx0.A01;
        C24750yX.A0C(c25320Bui2);
        return c25320Bui2;
    }

    public static final C25325Bun A06(FbUserSession fbUserSession, C41681s6 c41681s6, EnumC25964CLk enumC25964CLk, C27104Cov c27104Cov, MigColorScheme migColorScheme, String str, int i, int i2) {
        C25325Bun c25325Bun = new C25325Bun();
        BX1 bx1 = new BX1(c25325Bun, c41681s6, 0, 0);
        String[] strArr = {"colorScheme", "fbUserSession", "index", "isSelected", "ratingSelectedListener", "title"};
        bx1.A03 = strArr;
        BitSet bitSetA1D = AbstractC93734aB.A1D(6);
        bx1.A02 = bitSetA1D;
        bx1.A01 = c25325Bun;
        bx1.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c25325Bun.A01 = fbUserSession;
        bitSetA1D.set(1);
        c25325Bun.A03 = migColorScheme;
        bitSetA1D.set(0);
        c25325Bun.A04 = str;
        bitSetA1D.set(5);
        c25325Bun.A05 = AnonymousClass001.A1P(i2, i);
        bitSetA1D.set(3);
        c25325Bun.A02 = new C27272Crk(c41681s6, enumC25964CLk, c27104Cov, i);
        bitSetA1D.set(4);
        c25325Bun.A00 = i2;
        AbstractC93744aC.A1G(bx1, bitSetA1D, strArr, 2, 6);
        C25325Bun c25325Bun2 = bx1.A01;
        C24750yX.A0C(c25325Bun2);
        return c25325Bun2;
    }

    public static final void A07(C41681s6 c41681s6, EnumC25964CLk enumC25964CLk, C27104Cov c27104Cov, int i, boolean z) {
        int i2 = i;
        if (z) {
            i2 = -1;
        }
        if (c41681s6.A02 != null) {
            c41681s6.A0T(AbstractC22360AkL.A0S(Integer.valueOf(i2)), "updateState:CustomerFeedbackRatingContainer.updateSelectedTabState");
        }
        String str = (String) AbstractC93744aC.A0g(enumC25964CLk.immutablePayload, i);
        C24750yX.A0G(str, 0);
        boolean zEquals = str.equals(c27104Cov.A01);
        C41681s6 c41681s62 = c27104Cov.A00;
        if (zEquals) {
            C25475BxD.A06(c41681s62, "", false);
        } else {
            C25475BxD.A06(c41681s62, str, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02c9  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        ImmutableList.Builder builderA0x;
        Object objA06;
        AnonymousClass277 anonymousClass277;
        int i;
        String str;
        String str2;
        String str3;
        C25517Bxt c25517Bxt = (C25517Bxt) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A05;
        EnumC25964CLk enumC25964CLk = this.A02;
        CustomerFeedbackIndicatorData customerFeedbackIndicatorData = this.A01;
        C27104Cov c27104Cov = this.A04;
        E7K e7k = this.A03;
        int i2 = c25517Bxt.A00;
        int iA04 = AbstractC93754aD.A04(fbUserSession, migColorScheme, 1);
        C24750yX.A0G(c27104Cov, 5);
        C24750yX.A0G(e7k, 6);
        if (enumC25964CLk == null) {
            return null;
        }
        if (enumC25964CLk == EnumC25964CLk.A04) {
            C24332Be5 c24332Be5 = new C24332Be5();
            c24332Be5.A00 = fbUserSession;
            c24332Be5.A02 = migColorScheme;
            c24332Be5.A01 = e7k;
            c24332Be5.A03 = "";
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c24332Be5;
        }
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A0L();
        c26uA01.A0G();
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        AbstractC165617oR.A1H(c26uA01, enumC45451zD);
        AbstractC165617oR.A1F(c26uA01, enumC45451zD);
        AnonymousClass271 anonymousClass271 = null;
        if (customerFeedbackIndicatorData != null && (str = customerFeedbackIndicatorData.A02) != null && !str.equals("NONE") && (str2 = customerFeedbackIndicatorData.A00) != null && (str3 = customerFeedbackIndicatorData.A01) != null) {
            AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
            AbstractC165617oR.A1F(anonymousClass273A01, EnumC45451zD.A07);
            C2HE c2heA0h = AbstractC22359AkK.A0h(c41681s6, migColorScheme, str2, 0);
            c2heA0h.A2V();
            c2heA0h.A2Z();
            c2heA0h.A0J();
            AbstractC22355AkG.A1O(anonymousClass273A01, c2heA0h);
            C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s6, migColorScheme, 0);
            c2heA0n.A2O(Layout.Alignment.ALIGN_OPPOSITE);
            c2heA0n.A2q(str3);
            c2heA0n.A2V();
            c2heA0n.A2Z();
            c2heA0n.A0J();
            AbstractC22355AkG.A1O(anonymousClass273A01, c2heA0n);
            anonymousClass271 = anonymousClass273A01.A00;
        }
        c26uA01.A2P(anonymousClass271);
        AbstractC26295Cb4 abstractC26295Cb4 = AbstractC26295Cb4.$redex_init_class;
        switch (enumC25964CLk.ordinal()) {
            case 0:
            case 5:
            case 6:
                builderA0x = AbstractC93734aB.A0x();
                int size = enumC25964CLk.immutablePayload.size();
                int i3 = 0;
                while (i3 < size) {
                    C25324Bum c25324Bum = new C25324Bum();
                    C23997BWw c23997BWw = new C23997BWw(c25324Bum, c41681s6, 0, 0);
                    c23997BWw.A03 = new String[]{"colorScheme", "fbUserSession", "index", "isSelected", "ratingSelectedListener", "title"};
                    BitSet bitSetA1D = AbstractC93734aB.A1D(6);
                    c23997BWw.A02 = bitSetA1D;
                    c23997BWw.A01 = c25324Bum;
                    c23997BWw.A00 = c41681s6;
                    bitSetA1D.clear();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c25324Bum.A01 = fbUserSession;
                    bitSetA1D.set(1);
                    c25324Bum.A03 = migColorScheme;
                    bitSetA1D.set(0);
                    String strA0w = C18N.A0w(enumC25964CLk.immutablePayload, i3);
                    C25324Bum c25324Bum2 = c23997BWw.A01;
                    c25324Bum2.A04 = strA0w;
                    BitSet bitSet = c23997BWw.A02;
                    bitSet.set(5);
                    c25324Bum2.A05 = AnonymousClass001.A1P(i3, i2);
                    bitSet.set(3);
                    c25324Bum2.A02 = new C27269Crh(c41681s6, enumC25964CLk, c27104Cov, i2);
                    bitSet.set(4);
                    c25324Bum2.A00 = i3;
                    bitSet.set(iA04);
                    AbstractC88894Cm.A05(bitSet, c23997BWw.A03, 6);
                    c23997BWw.A0D();
                    C1GB c1gb = c23997BWw.A01;
                    C24750yX.A0C(c1gb);
                    if (enumC25964CLk == EnumC25964CLk.A09) {
                        int i4 = i3 % 2;
                        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
                        if (i4 == 0) {
                            anonymousClass273A012.A2P(c1gb);
                            anonymousClass273A012.A1s(AnonymousClass277.RIGHT, i3 == enumC25964CLk.immutablePayload.size() + (-1) ? 0 : -AbstractC22353AkE.A00());
                            anonymousClass277 = AnonymousClass277.TOP;
                            i = C01882._name_removed__res_0x7f1900a3;
                        } else {
                            anonymousClass273A012.A2P(c1gb);
                            anonymousClass273A012.A0u(-AbstractC165607oQ.A00());
                            anonymousClass277 = AnonymousClass277.TOP;
                            i = C01882._name_removed__res_0x7f19003e;
                        }
                        anonymousClass273A012.A1z(anonymousClass277, i);
                        c1gb = anonymousClass273A012.A00;
                    }
                    builderA0x.add((Object) c1gb);
                    i3++;
                }
                ImmutableList immutableListA01 = C1C4.A01(builderA0x);
                C2GK c2gkA05 = C2GI.A05(c41681s6);
                c2gkA05.A2Q(immutableListA01);
                c2gkA05.A2O(enumC25964CLk == EnumC25964CLk.A09 ? 0.0f : AbstractC165607oQ.A02(enumC45451zD));
                c2gkA05.A0D();
                C2GI c2gi = c2gkA05.A01;
                C24750yX.A0C(c2gi);
                return AbstractC165607oQ.A0X(c26uA01, c2gi);
            case 1:
                builderA0x = AbstractC93734aB.A0x();
                int size2 = enumC25964CLk.immutablePayload.size();
                for (int i5 = 0; i5 < size2; i5++) {
                    C25319Buh c25319Buh = new C25319Buh();
                    C24000BWz c24000BWz = new C24000BWz(c25319Buh, c41681s6, 0, 0);
                    String[] strArr = {"colorScheme", "fbUserSession", "index", "isSelected", "ratingSelectedListener"};
                    c24000BWz.A03 = strArr;
                    BitSet bitSetA1D2 = AbstractC93734aB.A1D(5);
                    c24000BWz.A02 = bitSetA1D2;
                    c24000BWz.A01 = c25319Buh;
                    c24000BWz.A00 = c41681s6;
                    bitSetA1D2.clear();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c25319Buh.A01 = fbUserSession;
                    bitSetA1D2.set(1);
                    c25319Buh.A03 = migColorScheme;
                    bitSetA1D2.set(0);
                    c25319Buh.A00 = i5;
                    bitSetA1D2.set(iA04);
                    boolean z = false;
                    if (i5 <= i2) {
                        z = true;
                    }
                    c25319Buh.A04 = z;
                    bitSetA1D2.set(3);
                    c25319Buh.A02 = new C27270Cri(c41681s6, enumC25964CLk, c27104Cov, i2);
                    AbstractC93744aC.A1G(c24000BWz, bitSetA1D2, strArr, 4, 5);
                    builderA0x.add((Object) c24000BWz.A01);
                }
                ImmutableList immutableListA012 = C1C4.A01(builderA0x);
                C2GK c2gkA052 = C2GI.A05(c41681s6);
                c2gkA052.A2Q(immutableListA012);
                c2gkA052.A2O(enumC25964CLk == EnumC25964CLk.A09 ? 0.0f : AbstractC165607oQ.A02(enumC45451zD));
                c2gkA052.A0D();
                C2GI c2gi2 = c2gkA052.A01;
                C24750yX.A0C(c2gi2);
                return AbstractC165607oQ.A0X(c26uA01, c2gi2);
            case 2:
                List listA1H = AbstractC16250gj.A1H(128542, 128577, 128528, 128578, 128512);
                builderA0x = AbstractC93734aB.A0x();
                int size3 = enumC25964CLk.immutablePayload.size();
                for (int i6 = 0; i6 < size3; i6++) {
                    int iA06 = AbstractC93754aD.A06(listA1H, i6);
                    C27268Crg c27268Crg = new C27268Crg(c41681s6, enumC25964CLk, c27104Cov, i2);
                    C24477BgQ c24477BgQ = new C24477BgQ();
                    c24477BgQ.A03 = fbUserSession;
                    c24477BgQ.A00 = iA06;
                    c24477BgQ.A02 = i2;
                    c24477BgQ.A01 = i6;
                    c24477BgQ.A04 = c27268Crg;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builderA0x.add((Object) c24477BgQ);
                }
                ImmutableList immutableListA0122 = C1C4.A01(builderA0x);
                C2GK c2gkA0522 = C2GI.A05(c41681s6);
                c2gkA0522.A2Q(immutableListA0122);
                c2gkA0522.A2O(enumC25964CLk == EnumC25964CLk.A09 ? 0.0f : AbstractC165607oQ.A02(enumC45451zD));
                c2gkA0522.A0D();
                C2GI c2gi22 = c2gkA0522.A01;
                C24750yX.A0C(c2gi22);
                return AbstractC165607oQ.A0X(c26uA01, c2gi22);
            case 3:
                builderA0x = AbstractC93734aB.A0x();
                builderA0x.add((Object) A05(fbUserSession, c41681s6, enumC25964CLk, c27104Cov, migColorScheme, i2, 0));
                objA06 = A05(fbUserSession, c41681s6, enumC25964CLk, c27104Cov, migColorScheme, i2, 1);
                builderA0x.add(objA06);
                ImmutableList immutableListA01222 = C1C4.A01(builderA0x);
                C2GK c2gkA05222 = C2GI.A05(c41681s6);
                c2gkA05222.A2Q(immutableListA01222);
                c2gkA05222.A2O(enumC25964CLk == EnumC25964CLk.A09 ? 0.0f : AbstractC165607oQ.A02(enumC45451zD));
                c2gkA05222.A0D();
                C2GI c2gi222 = c2gkA05222.A01;
                C24750yX.A0C(c2gi222);
                return AbstractC165607oQ.A0X(c26uA01, c2gi222);
            case 4:
                builderA0x = AbstractC93734aB.A0x();
                builderA0x.add((Object) A06(fbUserSession, c41681s6, enumC25964CLk, c27104Cov, migColorScheme, (String) AbstractC93744aC.A0g(enumC25964CLk.immutablePayload, 0), i2, 0));
                objA06 = A06(fbUserSession, c41681s6, enumC25964CLk, c27104Cov, migColorScheme, (String) AbstractC93744aC.A0g(enumC25964CLk.immutablePayload, 1), i2, 1);
                builderA0x.add(objA06);
                ImmutableList immutableListA012222 = C1C4.A01(builderA0x);
                C2GK c2gkA052222 = C2GI.A05(c41681s6);
                c2gkA052222.A2Q(immutableListA012222);
                c2gkA052222.A2O(enumC25964CLk == EnumC25964CLk.A09 ? 0.0f : AbstractC165607oQ.A02(enumC45451zD));
                c2gkA052222.A0D();
                C2GI c2gi2222 = c2gkA052222.A01;
                C24750yX.A0C(c2gi2222);
                return AbstractC165607oQ.A0X(c26uA01, c2gi2222);
            default:
                throw AnonymousClass001.A0P("Unsupported rating scoreOption");
        }
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25517Bxt();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        ((C25517Bxt) abstractC64162vT).A00 = -1;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A05, this.A00, this.A01, this.A04, this.A02, this.A03};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
