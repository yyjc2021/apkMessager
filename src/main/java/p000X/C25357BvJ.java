package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import redex.C$StoreFenceHelper;

/* renamed from: X.BvJ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25357BvJ extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A02;

    public C25357BvJ() {
        super("StickerGlimmerComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        c45111yWA00.A03(C53582a8.class, new C53582a8(361656628182006L));
        return c45111yWA00;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C26u c26uA00;
        C25560Bya c25560Bya = (C25560Bya) AbstractC165617oR.A0K(c41681s6);
        String str = this.A02;
        int i = this.A00;
        String str2 = c25560Bya.A01;
        boolean z = c25560Bya.A02;
        InterfaceC44586Kz6 interfaceC44586Kz6 = c25560Bya.A00;
        ContextChain contextChain = (ContextChain) c41681s6.A0L(ContextChain.class);
        C24750yX.A0G(interfaceC44586Kz6, 6);
        CallerContext callerContextA04 = CallerContext.A04(new ContextChain(contextChain, MDo.__redex_internal_original_name, "glimmer_component"));
        if (str != null && str2 != null && !str.equals(str2)) {
            if (c41681s6.A02 != null) {
                c41681s6.A0S(AbstractC22361AkM.A0H(0, true), "updateState:StickerGlimmerComponent.updateGlimmer");
            }
            if (c41681s6.A02 != null) {
                AbstractC22364AkP.A10(c41681s6, str);
            }
        }
        C53E c53eA06 = C53C.A06(c41681s6);
        c53eA06.A2P(str != null ? C0C4.A05(str) : null);
        c53eA06.A2Q(new AnonymousClass547(interfaceC44586Kz6));
        c53eA06.A2T(callerContextA04);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.ALL;
        c53eA06.A1t(anonymousClass277, 6.0f);
        c53eA06.A0K();
        if (z) {
            BZJ bzjA05 = C25379Bvf.A05(c41681s6);
            bzjA05.A2R(EnumC25909CJh.A03);
            bzjA05.A0R();
            bzjA05.A1v(anonymousClass277, 6.0f);
            C27773D3j.A00(bzjA05, i);
            c26uA00 = C26D.A00(c41681s6);
            c26uA00.A2O(bzjA05);
        } else {
            c26uA00 = C26D.A00(c41681s6);
        }
        c26uA00.A2O(c53eA06);
        return c26uA00.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25560Bya();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C25560Bya c25560Bya = (C25560Bya) abstractC64162vT;
        FbUserSession fbUserSession = this.A01;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, fbUserSession);
        C37860Hyz c37860Hyz = new C37860Hyz(c41681s6, 0);
        DIB dib = new DIB();
        dib.A00 = fbUserSession;
        dib.A01 = c37860Hyz;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c25560Bya.A02 = zA0Q;
        c25560Bya.A00 = dib;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, Integer.valueOf(this.A00), this.A02};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
