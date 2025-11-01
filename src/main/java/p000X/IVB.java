package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$style.C01942;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IVB extends AbstractC63432tz {
    public static final CallerContext A04 = CallerContext.A0B("MultiServicesRowComponentSpec");

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public List A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A03;

    public IVB() {
        super("MultiServicesRowComponent");
    }

    public static IIG A05(C41681s6 c41681s6) {
        IVB ivb = new IVB();
        IIG iig = new IIG(ivb, c41681s6, 0, 0);
        iig.A03 = new String[]{"fbUserSession", "selectedService"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        iig.A02 = bitSetA1D;
        iig.A01 = ivb;
        iig.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return iig;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        String strA01;
        FbUserSession fbUserSession = this.A00;
        List list = this.A01;
        boolean z = this.A03;
        boolean z2 = this.A02;
        boolean zA1a = AbstractC22361AkM.A1a(c41681s6, fbUserSession, list);
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            String str = ((KQE) it.next()).mServicePhotoUri;
            if (str != null && C0C4.A04(str) != null) {
                i++;
            }
        }
        Context contextA00 = C41681s6.A00(c41681s6);
        C38388IJl c38388IJlA05 = IVM.A05(c41681s6);
        int i2 = C01942._name_removed__res_0x7f1f045f;
        if (z) {
            i2 = C01942._name_removed__res_0x7f1f046c;
        }
        C2IM c2imA05 = C2IK.A05(c41681s6, i2);
        c2imA05.A34(AbstractC41944JsD.A02(contextA00, list));
        c38388IJlA05.A2R(c2imA05.A2N());
        if (z || z2) {
            strA01 = AbstractC41944JsD.A01(contextA00, list);
        } else if (list.size() == zA1a) {
            KQE kqe = (KQE) list.get(0);
            int i3 = kqe.mServiceDurationInSeconds;
            String str2 = kqe.mDisplayPrice;
            boolean z3 = kqe.mDurationEnable;
            boolean z4 = kqe.mIsDurationVaries;
            String strA14 = (str2 == null || str2.length() == 0) ? "" : AbstractC165627oS.A14(contextA00, str2, 2132032912);
            strA01 = AbstractC41944JsD.A00(contextA00, i3, z3, z4);
            if (strA01.length() != 0 && strA14.length() != 0) {
                strA01 = AbstractC165617oR.A0s(contextA00, strA01, strA14, 2132030041);
                C24750yX.A0C(strA01);
            }
        } else {
            String strA012 = AbstractC41944JsD.A01(contextA00, list);
            Iterator it2 = list.iterator();
            int i4 = 0;
            while (it2.hasNext()) {
                i4 += ((KQE) it2.next()).mServiceDurationInSeconds;
            }
            boolean z5 = list instanceof Collection;
            boolean z6 = true;
            if (!z5 || !list.isEmpty()) {
                Iterator it3 = list.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    if (!((KQE) it3.next()).mDurationEnable) {
                        z6 = false;
                        break;
                    }
                }
            }
            boolean z7 = false;
            if (!z5 || !list.isEmpty()) {
                Iterator it4 = list.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        break;
                    }
                    if (((KQE) it4.next()).mIsDurationVaries) {
                        z7 = true;
                        break;
                    }
                }
            }
            strA01 = AbstractC41944JsD.A00(contextA00, i4, z6, z7);
            if (strA012.length() != 0) {
                strA01 = AbstractC165617oR.A0s(contextA00, strA01, strA012, 2132030041);
                C24750yX.A0F(strA01);
            }
        }
        if (strA01 != null && strA01.length() != 0) {
            int i5 = C01942._name_removed__res_0x7f1f0468;
            if (z) {
                i5 = C01942._name_removed__res_0x7f1f047b;
            }
            C2IM c2imA0h = AbstractC165607oQ.A0h(c41681s6, strA01, i5);
            c2imA0h.A1N(2132344832);
            c2imA0h.A2l(zA1a ? 1 : 0);
            c2imA0h.A2R();
            c38388IJlA05.A2R(c2imA0h.A2N());
        }
        if (i > 0) {
            int i6 = z ? 2 : 3;
            I19 i19 = new I19(c41681s6);
            i19.A0A = C0RG.A00;
            i19.A05 = new C37934I1e();
            i19.A02 = EnumC39791Iuy.A04;
            i19.A04 = EnumC39866IwB.A02;
            i19.A03 = z ? EnumC39940IxN.A05 : EnumC39940IxN.A06;
            i19.A0B = zA1a;
            ImmutableList.Builder builder = ImmutableList.builder();
            Iterator it5 = list.iterator();
            int i7 = 0;
            while (true) {
                if (it5.hasNext()) {
                    KQE kqe2 = (KQE) it5.next();
                    if (i7 >= i6) {
                        break;
                    }
                    String str3 = kqe2.mServicePhotoUri;
                    if (str3 != null && C0C4.A04(str3) != null) {
                        I1Y i1y = new I1Y(c41681s6);
                        String str4 = kqe2.mServicePhotoUri;
                        ((I18) i1y).A04 = str4 == null ? null : C0C4.A04(str4);
                        C40125J1o c40125J1o = new C40125J1o();
                        c40125J1o.A00 = i1y;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        builder.add((Object) c40125J1o);
                        i7++;
                    }
                } else {
                    int size = list.size();
                    if (size <= i6 && i7 < size) {
                        I1Y i1y2 = new I1Y(c41681s6);
                        i1y2.A0s("");
                        C40125J1o c40125J1o2 = new C40125J1o();
                        c40125J1o2.A00 = i1y2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        builder.add((Object) c40125J1o2);
                    }
                }
            }
            i19.A07 = C1C4.A01(builder);
            i19.A09 = Integer.valueOf(z ? 9 : 7);
            int size2 = list.size();
            if (size2 <= i6 && i < size2) {
                size2++;
            }
            if (size2 < 0) {
                zA1a = false;
            }
            i19.A0P(zA1a, "totalFaces must be non-negative");
            i19.A00 = size2;
            i19.A0i(AnonymousClass277.LEFT, 2132344832);
            c38388IJlA05.A00.A03 = AbstractC165627oS.A0U(i19.A0T(A04));
            c38388IJlA05.A00.A05 = C28u.CENTER;
        }
        c38388IJlA05.A0D();
        IVM ivm = c38388IJlA05.A00;
        C24750yX.A0C(ivm);
        return ivm;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, Boolean.valueOf(this.A02), Boolean.valueOf(this.A03), this.A01};
    }
}
