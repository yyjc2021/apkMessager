package p000X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import redex.C$StoreFenceHelper;

/* renamed from: X.7wE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C169597wE extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ThreadKey A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C6BA A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C167107rj A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC22130AgG A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C4H5 A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C47E A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC22284Aj4 A08;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C169547w8 A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C167057re A0A;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC22143AgT A0B;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC22061Aex A0C;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C143536nK A0D;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C169457vz A0E;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C169467w0 A0F;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C145006pl A0G;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC21908AcS A0H;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC90084Ig A0I;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C144636p9 A0J;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Boolean A0K;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Boolean A0L;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0M;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0N;

    public C169597wE() {
        super("MessageReactionsDecoratorComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        c45111yWA00.A03(C53582a8.class, new C53582a8(195771409088126L));
        return c45111yWA00;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 790219434) {
            C9sR c9sR = (C9sR) obj;
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C41681s6 c41681s6 = c1gf.A00;
            View view = c9sR.A01;
            MotionEvent motionEvent = c9sR.A00;
            C169597wE c169597wE = (C169597wE) c4aq;
            C167107rj c167107rj = c169597wE.A04;
            InterfaceC22143AgT interfaceC22143AgT = c169597wE.A0B;
            InterfaceC22061Aex interfaceC22061Aex = c169597wE.A0C;
            InterfaceC90084Ig interfaceC90084Ig = c169597wE.A0I;
            InterfaceC21908AcS interfaceC21908AcS = c169597wE.A0H;
            C167057re c167057re = c169597wE.A0A;
            InterfaceC22130AgG interfaceC22130AgG = c169597wE.A05;
            C143536nK c143536nK = c169597wE.A0D;
            C6BA c6ba = c169597wE.A03;
            boolean z = c169597wE.A0N;
            C47E c47e = c169597wE.A07;
            C169467w0 c169467w0 = c169597wE.A0F;
            C169457vz c169457vz = c169597wE.A0E;
            int i2 = c169597wE.A00;
            InterfaceC22284Aj4 interfaceC22284Aj4 = c169597wE.A08;
            ThreadKey threadKey = c169597wE.A02;
            C169547w8 c169547w8 = c169597wE.A09;
            C144636p9 c144636p9 = c169597wE.A0J;
            C4H5 c4h5 = c169597wE.A06;
            C145006pl c145006pl = c169597wE.A0G;
            Boolean bool = c169597wE.A0L;
            Boolean bool2 = c169597wE.A0K;
            C18Q.A0J(0, c41681s6, interfaceC22143AgT, interfaceC22061Aex, interfaceC90084Ig);
            AbstractC93764aE.A14(interfaceC21908AcS, c167057re, interfaceC22130AgG);
            AbstractC165637oT.A1O(c143536nK, c6ba);
            AbstractC165617oR.A1X(c47e, 11, interfaceC22284Aj4);
            C24750yX.A0G(threadKey, 16);
            C24750yX.A0G(view, 24);
            C24750yX.A0G(motionEvent, 25);
            Context context = c41681s6.A0C;
            FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(context);
            boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
            boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : false;
            C24750yX.A0G(fbUserSessionA0G, 1);
            C21384AKk c21384AKk = new C21384AKk();
            c21384AKk.A01 = fbUserSessionA0G;
            c21384AKk.A09 = c4h5;
            c21384AKk.A0E = interfaceC22143AgT;
            c21384AKk.A00 = i2;
            c21384AKk.A0K = interfaceC90084Ig;
            c21384AKk.A0B = interfaceC22284Aj4;
            c21384AKk.A0F = interfaceC22061Aex;
            c21384AKk.A0D = c167057re;
            c21384AKk.A0G = c143536nK;
            c21384AKk.A0O = z;
            c21384AKk.A0A = c47e;
            c21384AKk.A0J = c145006pl;
            c21384AKk.A08 = interfaceC22130AgG;
            c21384AKk.A06 = c6ba;
            c21384AKk.A05 = threadKey;
            c21384AKk.A07 = c167107rj;
            c21384AKk.A0C = c169547w8;
            c21384AKk.A0L = c144636p9;
            c21384AKk.A0I = c169467w0;
            c21384AKk.A0H = c169457vz;
            c21384AKk.A0N = zBooleanValue;
            c21384AKk.A0M = zBooleanValue2;
            c21384AKk.A03 = C273518x.A00(68489);
            c21384AKk.A04 = C273518x.A00(68537);
            c21384AKk.A02 = C273318u.A00(68577);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c21384AKk.CDX(context, motionEvent, view, fbUserSessionA0G, interfaceC21908AcS);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C1GB c1gb = this.A01;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(c1gb, 1);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        C170557xn c170557xn = new C170557xn(c41681s6, new C170547xm());
        c170557xn.A2P(c1gb);
        C89744Gn c89744GnA06 = c41681s6.A06(C1GE.A03, C169597wE.class, "MessageReactionsDecoratorComponent", null, 790219434);
        C170547xm c170547xm = c170557xn.A01;
        c170547xm.A02 = c89744GnA06;
        c170547xm.A00 = ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36603536657619854L);
        return c170557xn.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A04, this.A06, this.A0B, Integer.valueOf(this.A00), this.A09, this.A01, this.A0F, this.A0E, this.A0I, this.A0K, this.A0L, Boolean.valueOf(this.A0M), this.A08, this.A0C, this.A0A, this.A05, this.A0D, this.A0H, Boolean.valueOf(this.A0N), this.A07, this.A0J, this.A02, this.A0G, this.A03};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C169597wE c169597wE = (C169597wE) super.makeShallowCopy();
        c169597wE.A01 = AbstractC93754aD.A0R(c169597wE.A01);
        return c169597wE;
    }
}
