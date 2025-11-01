package p000X;

import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Pm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C196939Pm extends AbstractC63432tz {

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.FLOAT)
    public float A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Drawable A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CallerContext A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC60151UAv A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C53F A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC162197iL A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC22076AfC A07;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A08;

    public C196939Pm() {
        super("PhotoRetryComponent");
    }

    public static C195269Iz A05(C41681s6 c41681s6) {
        C196939Pm c196939Pm = new C196939Pm();
        C195269Iz c195269Iz = new C195269Iz(c196939Pm, c41681s6, 0, 0);
        c195269Iz.A03 = new String[]{"callerContext", "fbUserSession"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c195269Iz.A02 = bitSetA1D;
        c195269Iz.A01 = c196939Pm;
        c195269Iz.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c195269Iz;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == -221901093) {
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C41681s6 c41681s6 = c1gf.A00;
            C196939Pm c196939Pm = (C196939Pm) c4aq;
            FbUserSession fbUserSession = c196939Pm.A02;
            InterfaceC22076AfC interfaceC22076AfC = c196939Pm.A07;
            C24750yX.A0I(c41681s6, fbUserSession);
            if (interfaceC22076AfC == null) {
                C21804Aaf.A00.invoke(c41681s6);
                return null;
            }
            interfaceC22076AfC.CQo(c41681s6, C21803Aae.A00);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C1GB c1gbA2N;
        C9QF c9qf = (C9QF) AbstractC165617oR.A0K(c41681s6);
        CallerContext callerContext = this.A03;
        Drawable drawable = this.A01;
        float f = this.A00;
        InterfaceC162197iL interfaceC162197iL = this.A06;
        InterfaceC60151UAv interfaceC60151UAv = this.A04;
        C53F c53f = this.A05;
        boolean z = c9qf.A00;
        C24750yX.A0G(callerContext, 2);
        if (z) {
            Matrix matrix = C111655Li.A03;
            InterfaceC84623wX interfaceC84623wX = InterfaceC84623wX.A09;
            C24750yX.A0F(interfaceC84623wX);
            C49312Fh c49312FhA0g = AbstractC165607oQ.A0g(new C111675Lk(drawable, interfaceC84623wX), c41681s6, 0);
            c49312FhA0g.A2T(ImageView.ScaleType.FIT_XY);
            c49312FhA0g.A1a(c41681s6.A0E(C196939Pm.class, "PhotoRetryComponent", -221901093));
            c49312FhA0g.A0V(f);
            c1gbA2N = c49312FhA0g.A2N();
        } else {
            C53E c53eA06 = C53C.A06(c41681s6);
            c53eA06.A2O(f);
            c53eA06.A2S(interfaceC162197iL);
            c53eA06.A2R(c53f);
            c53eA06.A2Q(interfaceC60151UAv);
            c53eA06.A2T(callerContext);
            c53eA06.A0D();
            c1gbA2N = c53eA06.A00;
        }
        C24750yX.A0C(c1gbA2N);
        return c1gbA2N;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C9QF();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        ((C9QF) abstractC64162vT).A00 = this.A08;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, this.A02, Float.valueOf(this.A00), this.A04, this.A05, this.A06, Boolean.valueOf(this.A08), this.A07, null, this.A01};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
