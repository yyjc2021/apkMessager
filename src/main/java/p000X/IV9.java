package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.GestureDetector;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IV9 extends AbstractC63432tz {
    public static final CallerContext A07 = CallerContext.A0B("ZoomablePhotoSpec");
    public static final Map A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC84623wX A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC60151UAv A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C53G A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC162197iL A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Map A05;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A06;

    static {
        ImmutableMap immutableMap = RegularImmutableMap.A03;
        C24750yX.A0C(immutableMap);
        A08 = immutableMap;
    }

    public IV9() {
        super("ZoomablePhoto");
        this.A05 = A08;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ InterfaceC44101Kr7 A0O() {
        return new C42494K9s();
    }

    @Override // p000X.AbstractC63432tz
    public void A0V(C41681s6 c41681s6) {
        Map map = this.A05;
        ContextChain contextChain = new ContextChain((ContextChain) c41681s6.A0L(ContextChain.class), "pi", "ZoomablePhotoSpec");
        if (map != null) {
            AbstractC148016vC.A00(contextChain, map);
        }
        CallerContext callerContext = A07;
        CallerContext callerContextA01 = CallerContext.A01(callerContext, contextChain);
        if (callerContextA01 != null) {
            callerContext = callerContextA01;
        }
        ((C42494K9s) AbstractC63432tz.A0C(c41681s6)).A00 = callerContext;
    }

    @Override // p000X.AbstractC63432tz
    public void A0Z(InterfaceC44101Kr7 interfaceC44101Kr7, InterfaceC44101Kr7 interfaceC44101Kr72) {
        ((C42494K9s) interfaceC44101Kr7).A00 = ((C42494K9s) interfaceC44101Kr72).A00;
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C37318HnO c37318HnO = (C37318HnO) obj;
        FbUserSession fbUserSession = this.A00;
        InterfaceC162197iL interfaceC162197iL = this.A04;
        C53G c53g = this.A03;
        boolean z = this.A06;
        InterfaceC60151UAv interfaceC60151UAv = this.A02;
        InterfaceC84623wX interfaceC84623wX = this.A01;
        CallerContext callerContext = ((C42494K9s) AbstractC63432tz.A0C(c41681s6)).A00;
        C24750yX.A0G(c41681s6, 0);
        AbstractC22363AkO.A1U(c37318HnO, fbUserSession, interfaceC162197iL, c53g);
        C24750yX.A0G(callerContext, 8);
        C111895Mg c111895Mg = c37318HnO.A01;
        c111895Mg.A02 = interfaceC84623wX;
        C42027Ju7 c42027Ju7 = c111895Mg.A04;
        c42027Ju7.A02 = 3.0f;
        Context context = c41681s6.A0C;
        C37209HkR c37209HkR = new C37209HkR();
        c37209HkR.A00 = c42027Ju7;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c37318HnO.A00 = new GestureDetector(context, c37209HkR);
        C1076553s c1076553sA03 = C1075053c.A03();
        Resources resourcesA0F = C18N.A0F(context);
        ((HTF) c53g).A01 = c111895Mg;
        AbstractC33491c8.A01(c37318HnO, c1076553sA03.A03(resourcesA0F, null, null, null, AbstractC22352AkD.A0G(c53g), interfaceC162197iL, null, z), interfaceC60151UAv, callerContext);
    }

    @Override // p000X.AbstractC63432tz
    public void A0v(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        View view = (View) obj;
        C24750yX.A0G(view, 1);
        AnonymousClass540 anonymousClass540 = C5LL.A02;
        CallerContext callerContext = A07;
        C24750yX.A0D(callerContext);
        AbstractC1286864n.A06(view, anonymousClass540, callerContext);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        if (r1.equals(r0) == false) goto L12;
     */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                IV9 iv9 = (IV9) c1gb;
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = iv9.A00;
                if (fbUserSession == null) {
                    if (fbUserSession2 != null) {
                        return false;
                    }
                }
                InterfaceC60151UAv interfaceC60151UAv = this.A02;
                InterfaceC60151UAv interfaceC60151UAv2 = iv9.A02;
                if (interfaceC60151UAv != null) {
                    if (!interfaceC60151UAv.equals(interfaceC60151UAv2)) {
                        return false;
                    }
                } else if (interfaceC60151UAv2 != null) {
                    return false;
                }
                C53G c53g = this.A03;
                C53G c53g2 = iv9.A03;
                if (c53g != null) {
                    if (!c53g.equals(c53g2)) {
                        return false;
                    }
                } else if (c53g2 != null) {
                    return false;
                }
                InterfaceC162197iL interfaceC162197iL = this.A04;
                InterfaceC162197iL interfaceC162197iL2 = iv9.A04;
                if (interfaceC162197iL != null) {
                    if (!interfaceC162197iL.equals(interfaceC162197iL2)) {
                        return false;
                    }
                } else if (interfaceC162197iL2 != null) {
                    return false;
                }
                InterfaceC84623wX interfaceC84623wX = this.A01;
                InterfaceC84623wX interfaceC84623wX2 = iv9.A01;
                if (interfaceC84623wX != null) {
                    if (!interfaceC84623wX.equals(interfaceC84623wX2)) {
                        return false;
                    }
                } else if (interfaceC84623wX2 != null) {
                    return false;
                }
                Map map = this.A05;
                Map map2 = iv9.A05;
                if (map != null) {
                    if (!map.equals(map2)) {
                        return false;
                    }
                } else if (map2 != null) {
                    return false;
                }
                if (this.A06 != iv9.A06) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.VIEW;
    }

    @Override // p000X.C1GB
    public boolean implementsShouldUpdate() {
        return true;
    }

    @Override // p000X.C1GB
    public boolean isEqualivalentTreePropContainer(C41681s6 c41681s6, C41681s6 c41681s62) {
        return c41681s6.A0L(ContextChain.class) != null ? c41681s6.A0L(ContextChain.class).equals(c41681s62.A0L(ContextChain.class)) : c41681s62.A0L(ContextChain.class) == null;
    }

    @Override // p000X.C1GB
    public boolean isPureRender() {
        return true;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        C24750yX.A0G(context, 0);
        C37318HnO c37318HnO = new C37318HnO(context);
        c37318HnO.A01 = new C111895Mg(new C42434K7k(c37318HnO));
        return c37318HnO;
    }

    @Override // p000X.C1GB
    public boolean shouldUpdate(C1GB c1gb, AbstractC64162vT abstractC64162vT, C1GB c1gb2, AbstractC64162vT abstractC64162vT2) {
        IV9 iv9 = (IV9) c1gb;
        IV9 iv92 = (IV9) c1gb2;
        InterfaceC162197iL interfaceC162197iL = iv9 == null ? null : iv9.A04;
        InterfaceC162197iL interfaceC162197iL2 = iv92 != null ? iv92.A04 : null;
        return !(interfaceC162197iL == null ? AnonymousClass001.A1T(interfaceC162197iL2) : interfaceC162197iL.equals(interfaceC162197iL2));
    }
}
