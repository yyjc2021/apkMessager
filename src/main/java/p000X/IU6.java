package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class IU6 extends AbstractC63432tz {
    public static final CallerContext A04 = CallerContext.A0B("TetraPaymentsImageBlockComponentSpec");

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A03;

    public IU6() {
        super("TetraPaymentsImageBlockComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC36441HSw.A07(c45111yW);
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        C53C c53c;
        FbUserSession fbUserSession = this.A00;
        String str = this.A01;
        String str2 = this.A02;
        String str3 = this.A03;
        Context context = c41681s6.A0C;
        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(C01882._name_removed__res_0x7f19001b);
        C38388IJl c38388IJlA05 = IVM.A05(c41681s6);
        if (str == null) {
            c53c = null;
        } else {
            C53E c53eA06 = C53C.A06(c41681s6);
            C53G c53gA0F = AbstractC22364AkP.A0F();
            c53gA0F.A07(c41681s6.A0E.A09(R.attr._name_removed__res_0x7f040555));
            c53gA0F.A01(InterfaceC84623wX.A05);
            AbstractC165617oR.A18(c53eA06, c53gA0F);
            AbstractC22354AkF.A1G(c53eA06, str);
            c53eA06.A2T(A04);
            c53eA06.A1K(C01882._name_removed__res_0x7f190027);
            c53eA06.A1A(C01882._name_removed__res_0x7f190027);
            C1287564u c1287564u = new C1287564u(c41681s6);
            AnonymousClass277 anonymousClass277 = AnonymousClass277.ALL;
            c1287564u.A07(anonymousClass277, 1.0f);
            c1287564u.A05(2132344901);
            c1287564u.A08(anonymousClass277, AbstractC22353AkE.A03(context, EnumC41571rt.A0u));
            c53eA06.A1U(c1287564u.A01());
            c53eA06.A0D();
            c53c = c53eA06.A00;
        }
        c38388IJlA05.A2S(c53c);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (str2 != null) {
            AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
            C38394IJr c38394IJrA05 = IVH.A05(c41681s6);
            c38394IJrA05.A2P(fbUserSession);
            c38394IJrA05.A2O(130);
            c38394IJrA05.A2Q(str2);
            anonymousClass273A01.A2O(c38394IJrA05);
            anonymousClass273A01.A1t(AnonymousClass277.LEFT, 4.0f);
            AnonymousClass271 anonymousClass271 = anonymousClass273A01.A00;
            if (anonymousClass271 != null) {
                arrayListA0t.add(anonymousClass271);
            }
        }
        if (str3 != null) {
            AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
            C38394IJr c38394IJrA052 = IVH.A05(c41681s6);
            c38394IJrA052.A2P(fbUserSession);
            c38394IJrA052.A2O(MapboxConstants.ANIMATION_DURATION_SHORT);
            c38394IJrA052.A2Q(str3);
            anonymousClass273A012.A2O(c38394IJrA052);
            anonymousClass273A012.A1t(AnonymousClass277.LEFT, 4.0f);
            AnonymousClass271 anonymousClass2712 = anonymousClass273A012.A00;
            if (anonymousClass2712 != null) {
                arrayListA0t.add(anonymousClass2712);
            }
        }
        IVM ivm = c38388IJlA05.A00;
        if (ivm.A08.isEmpty()) {
            ivm.A08 = arrayListA0t;
        } else {
            ivm.A08.addAll(arrayListA0t);
        }
        c38388IJlA05.A2T(0);
        Integer numValueOf = Integer.valueOf(dimensionPixelOffset);
        c38388IJlA05.A2T(numValueOf);
        c38388IJlA05.A2T(numValueOf);
        c38388IJlA05.A2P(20.0f);
        c38388IJlA05.A2O(12.0f);
        c38388IJlA05.A00.A06 = C28u.FLEX_START;
        c38388IJlA05.A1o(C28u.STRETCH);
        c38388IJlA05.A0D();
        return c38388IJlA05.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{null, this.A00, this.A01, this.A02, this.A03};
    }
}
