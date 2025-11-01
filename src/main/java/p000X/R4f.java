package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class R4f implements C4Fo {
    public final double A00;
    public final double A01;
    public final int A02;
    public final int A03;
    public final boolean A04;

    @NeverInline
    public /* synthetic */ R4f(DefaultConstructorMarker defaultConstructorMarker, double d, double d2, int i, int i2, int i3, boolean z) {
        this.A04 = false;
        this.A00 = 1.0d;
        this.A01 = 0.0d;
        this.A03 = 0;
        this.A02 = 0;
    }

    @Override // p000X.C4Fo
    public InterfaceC88984Cy AJP(InterfaceC90384Js interfaceC90384Js, AnonymousClass456 anonymousClass456, InterfaceC88644Bd interfaceC88644Bd, C4C6 c4c6, boolean z, boolean z2) {
        AbstractC93764aE.A13(interfaceC90384Js, anonymousClass456, c4c6);
        if (this.A04) {
            int i = this.A03 * this.A02 * 4;
            double d = this.A00;
            double d2 = this.A01;
            C54387R3m c54387R3m = new C54387R3m();
            c54387R3m.A03 = interfaceC90384Js;
            c54387R3m.A00 = d;
            c54387R3m.A01 = d2;
            c54387R3m.A02 = i;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            interfaceC90384Js = c54387R3m;
            C54406R4i c54406R4i = new C54406R4i();
            c54406R4i.A04 = c4c6;
            c54406R4i.A00 = d;
            c54406R4i.A01 = d2;
            c54406R4i.A02 = i;
            c54406R4i.A03 = c54387R3m;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c4c6 = c54406R4i;
        }
        C54404R4g c54404R4g = new C54404R4g();
        c54404R4g.A00 = interfaceC90384Js;
        C2DR c2dr = (C2DR) interfaceC90384Js.get();
        c54404R4g.A03 = c2dr;
        int i2 = c2dr.A02;
        C52881Pv3 c52881Pv3 = new C52881Pv3();
        if (i2 < 0) {
            throw AbstractC10760Rg.A03("maxSize < 0: ", i2);
        }
        c52881Pv3.A02 = i2;
        c52881Pv3.A04 = new LinkedHashMap(0, 0.75f, true);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c54404R4g.A01 = c52881Pv3;
        c54404R4g.A02 = c4c6;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        anonymousClass456.CmS(c54404R4g);
        return c54404R4g;
    }

    @NeverInline
    public R4f(double d, double d2, int i, int i2) {
        this.A04 = true;
        this.A00 = d;
        this.A01 = d2;
        this.A03 = i;
        this.A02 = i2;
    }

    public R4f() {
        this.A04 = false;
        this.A00 = 1.0d;
        this.A01 = 0.0d;
        this.A03 = 0;
        this.A02 = 0;
    }
}
