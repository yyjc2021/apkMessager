package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bwk, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25446Bwk extends AbstractC63432tz {
    public static final CallerContext A03 = CallerContext.A0B("InstantGameFloatingArcadeIconComponentSpec");

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public K4Z A01;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A02;

    public C25446Bwk() {
        super("InstantGameFloatingArcadeIconComponent");
    }

    public static BYV A05(C41681s6 c41681s6) {
        C25446Bwk c25446Bwk = new C25446Bwk();
        BYV byv = new BYV(c25446Bwk, c41681s6, 0, 0);
        byv.A03 = new String[]{"fbIcon", "fbUserSession", "isLandscape"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        byv.A02 = bitSetA1D;
        byv.A01 = c25446Bwk;
        byv.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return byv;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A00;
        K4Z k4z = this.A01;
        boolean z = this.A02;
        AbstractC93764aE.A13(c41681s6, fbUserSession, k4z);
        C272118f.A01(131140);
        ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343166413448832L);
        Context contextA00 = C41681s6.A00(c41681s6);
        Drawable drawableA05 = k4z.A05(contextA00, SY2.A15, C18N.A1X(C1CO.A03(), 72343166413514369L) ? EnumC40079Izt.SIZE_32 : EnumC40079Izt.SIZE_24, EnumC40081Izv.OUTLINE);
        C4KA c4kaA00 = z ? C26D.A00(c41681s6) : AbstractC474926y.A00(c41681s6);
        int color = contextA00.getColor(C01872._name_removed__res_0x7f18002f);
        float fA00 = C0CS.A00(contextA00, 2.132345E9f);
        c4kaA00.A2R(C28u.CENTER);
        c4kaA00.A2S(EnumC49622Gn.CENTER);
        c4kaA00.A1A(C01882._name_removed__res_0x7f190015);
        c4kaA00.A1K(C01882._name_removed__res_0x7f190043);
        c4kaA00.A1Q(AbstractC26566Cfp.A00(fA00, color));
        c4kaA00.A1z(AnonymousClass277.VERTICAL, 2132344837);
        c4kaA00.A1z(AnonymousClass277.END, z ? 0 : 2132344837);
        c4kaA00.A17(2132024242);
        C2GG c2ggA05 = C2GF.A05(c41681s6);
        c2ggA05.A2T(drawableA05);
        c2ggA05.A2R(C01872._name_removed__res_0x7f18002c);
        c4kaA00.A2P(AbstractC22352AkD.A0E(c2ggA05));
        C1GB c1gbA2N = c4kaA00.A2N();
        C24750yX.A0C(c1gbA2N);
        return c1gbA2N;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00, Boolean.valueOf(this.A02)};
    }
}
