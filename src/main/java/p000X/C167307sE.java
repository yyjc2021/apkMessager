package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.7sE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C167307sE implements InterfaceC165467o1 {
    public final InterfaceC21901AcL A00 = EnumC149266xR.A12;
    public final InterfaceC22290AjA A01;
    public final InterfaceC22074AfA A02;

    @NeverInline
    public C167307sE(C207199sS c207199sS) {
        InterfaceC22074AfA interfaceC22074AfA = c207199sS.A01;
        if (interfaceC22074AfA == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.A02 = interfaceC22074AfA;
        InterfaceC22290AjA interfaceC22290AjA = c207199sS.A00;
        if (interfaceC22290AjA == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A01 = interfaceC22290AjA;
    }

    @Override // p000X.InterfaceC165467o1
    public C1GB ANG(final C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C24750yX.A0G(c44101wk, 0);
        C24750yX.A0G(c6ba, 1);
        C24750yX.A0G(c1gb, 2);
        C24750yX.A0G(interfaceC21908AcS, 3);
        C24750yX.A0G(list, 5);
        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
        Context context = c44101wk.A0C;
        C24750yX.A0C(context);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        final FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        final long j = ((AbstractC187088rA) interfaceC164647mX).A02;
        final int iBHM = this.A01.BHM(context);
        final boolean zD8o = this.A02.D8o(interfaceC21908AcS, list, i);
        return new C1H4(fbUserSessionA06, c1gb, iBHM, j, zD8o) { // from class: X.7xa
            public final int A00;
            public final int A01;
            public final long A02;
            public final FbUserSession A03;
            public final C1GB A04;
            public final boolean A05;

            {
                C24750yX.A0G(fbUserSessionA06, 1);
                this.A03 = fbUserSessionA06;
                this.A04 = c1gb;
                this.A02 = j;
                this.A00 = iBHM;
                this.A05 = zD8o;
                this.A01 = -1;
            }

            @Override // p000X.C1H4
            public C1GB render(C479229a c479229a) {
                C1GB c1gbA0H;
                C24750yX.A0G(c479229a, 0);
                C03R[] c03rArr = {new C03R(C53582a8.class, new C53582a8(195771409088126L))};
                boolean z = this.A05;
                C29Y c29y = C29X.A02;
                C61672qw c61672qw = new C61672qw(C0RG.A01, 1.0f, 1);
                if (z) {
                    C29X c29x = new C29X(null, c61672qw);
                    C41681s6 c41681s6 = c479229a.A06;
                    C2H4 c2h4 = new C2H4(c41681s6, new ArrayList());
                    final FbUserSession fbUserSession2 = this.A03;
                    final long j2 = this.A02;
                    final int i2 = this.A00;
                    final int i3 = this.A01;
                    c2h4.A00(new C1H4(fbUserSession2, i2, i3, j2) { // from class: X.7y9
                        public final int A00;
                        public final int A01;
                        public final long A02;
                        public final FbUserSession A03;

                        {
                            C24750yX.A0G(fbUserSession2, 1);
                            this.A03 = fbUserSession2;
                            this.A02 = j2;
                            this.A00 = i2;
                            this.A01 = i3;
                        }

                        @Override // p000X.C1H4
                        public C1GB render(C479229a c479229a2) {
                            C24750yX.A0G(c479229a2, 0);
                            C271918d c271918d = new C271918d(67704);
                            C41681s6 c41681s62 = c479229a2.A06;
                            Context context2 = c41681s62.A0C;
                            C24750yX.A0C(context2);
                            C27801Bb c27801Bb = new C27801Bb(context2, 68519);
                            C03R[] c03rArr2 = {new C03R(C53582a8.class, new C53582a8(195771409088126L))};
                            C2IM c2imA05 = C2IK.A05(c41681s62, 0);
                            c2imA05.A36(false);
                            c2imA05.A34(((C5EU) c271918d.get()).getTransformation(C2VJ.A01((C2VJ) c27801Bb.get(), this.A02, true), null));
                            int color = this.A00;
                            if (color == 0) {
                                color = context2.getColor(C01872._name_removed__res_0x7f1802a6);
                            }
                            c2imA05.A2o(color);
                            c2imA05.A2v(C43911wQ.A01(context2, C0RG.A01));
                            int i4 = this.A01;
                            if (i4 == -1) {
                                i4 = C01882._name_removed__res_0x7f190030;
                            }
                            c2imA05.A2t(i4);
                            c2imA05.A1z(AnonymousClass277.BOTTOM, C01882._name_removed__res_0x7f19000d);
                            c2imA05.A1o(C28u.CENTER);
                            return new C2YA(c2imA05.A2N(), c03rArr2, null);
                        }
                    });
                    c2h4.A00(this.A04);
                    c1gbA0H = C2H5.A0H(c41681s6, c2h4, c29x, null, null, null, null, null, false);
                } else {
                    C29X c29x2 = new C29X(null, c61672qw);
                    C2GO c2goA00 = C2GL.A00(c479229a.A06);
                    c2goA00.A2P(this.A04);
                    AbstractC49322Fi.A00(c2goA00, c29x2);
                    c1gbA0H = c2goA00.A2N();
                }
                AbstractC138016dJ.A01(c1gbA0H, "timestamp");
                return new C2YA(c1gbA0H, c03rArr, null);
            }
        };
    }

    @Override // p000X.InterfaceC163077jr
    public /* bridge */ /* synthetic */ Object AoT() {
        return this.A00;
    }

    public C167307sE(InterfaceC22290AjA interfaceC22290AjA, InterfaceC22074AfA interfaceC22074AfA) {
        this.A02 = interfaceC22074AfA;
        if (interfaceC22290AjA != null) {
            this.A01 = interfaceC22290AjA;
            return;
        }
        throw AnonymousClass001.A0P("Required value was null.");
    }
}
