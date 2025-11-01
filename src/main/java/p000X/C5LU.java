package p000X;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.io.Closeable;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* renamed from: X.5LU */
/* loaded from: classes4.dex */
public final class C5LU implements InterfaceC164837mq {
    public InterfaceC90284Je A00 = C113445Tu.A00;
    public InterfaceC163527kb A01;
    public InterfaceC164837mq A02;
    public InterfaceC164837mq A03;
    public InterfaceC60151UAv A04;
    public C1077354a A05;

    public static final void A00(C5LU c5lu) {
        C1077354a c1077354a = c5lu.A05;
        if (!(c1077354a instanceof InterfaceC161397h3)) {
            c1077354a = null;
        }
        InterfaceC163527kb interfaceC163527kb = c5lu.A01;
        if (interfaceC163527kb != null) {
            if (c1077354a == null) {
                throw AnonymousClass001.A0R("trying to set localImagePerfStateListener without a localPerfStatePublisher");
            }
        } else if (c1077354a == null) {
            return;
        }
        c1077354a.A00 = interfaceC163527kb;
    }

    public void A01(Rect rect, C2D2 c2d2) {
        C5M4 c5m4AsI;
        C2D2 c2d2A08;
        C4LQ c4lq;
        C1076953w c1076953w;
        Map map;
        Object obj;
        C111725Lp c111725Lp;
        C1076953w c1076953w2;
        C1077354a c1077354a = this.A05;
        if (c1077354a == null || (c5m4AsI = c1077354a.A05.AsI()) == null) {
            return;
        }
        C54Z c54z = c1077354a.A02;
        C24750yX.A0G(c54z, 2);
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342698262012963L);
        double dAkJ = ((MobileConfigUnsafeContext) C1CO.A03()).AkJ(73187123192201518L);
        if (!zAc4 || dAkJ <= AbstractC08010Dg.A01.A05(100)) {
            return;
        }
        boolean zAreEqual = false;
        try {
            c111725Lp = c54z.A06;
        } catch (ClassCastException unused) {
        }
        if (c111725Lp != null) {
            Object obj2 = c111725Lp.A07;
            if (!(obj2 instanceof C1076953w) || (c1076953w2 = (C1076953w) obj2) == null) {
                return;
            }
            Map map2 = c1076953w2.A02;
            zAreEqual = C24750yX.areEqual(map2 != null ? map2.get("media_load_source") : null, "ThreadMediaViewer");
            if (zAreEqual) {
                String string = null;
                try {
                    C111725Lp c111725Lp2 = c54z.A06;
                    if (c111725Lp2 != null) {
                        Object obj3 = c111725Lp2.A07;
                        if ((obj3 instanceof C1076953w) && (c1076953w = (C1076953w) obj3) != null && (map = c1076953w.A02) != null && (obj = map.get("view_group_size")) != null) {
                            string = obj.toString();
                        }
                    }
                } catch (ClassCastException unused2) {
                }
                if (!C24750yX.areEqual(string, ConstantsKt.CAMERA_ID_BACK) || (c2d2A08 = c2d2.A08()) == null || (c4lq = (C4LQ) c2d2A08.A09()) == null) {
                    return;
                }
                Future<?> futureSubmit = ((ExecutorService) C273418w.A0D(c5m4AsI.A00)).submit(new KYB(rect, c54z, c4lq, c5m4AsI));
                C24750yX.A0K(futureSubmit, "null cannot be cast to non-null type com.google.common.util.concurrent.ListenableFuture<java.lang.Void?>");
                C1E6.A0D(new EG8(c2d2A08, 12), (ListenableFuture) futureSubmit);
            }
        }
    }

    public void A02(boolean z, boolean z2, boolean z3, boolean z4) {
        try {
            this.A04 = null;
            C1077354a c1077354a = this.A05;
            if ((c1077354a instanceof Closeable) && c1077354a != null) {
                c1077354a.close();
            }
            if (z) {
                this.A03 = null;
            }
            if (z2) {
                this.A02 = null;
            }
            if (z3) {
                this.A01 = null;
            }
            if (z4) {
                this.A00 = null;
            }
        } catch (IOException unused) {
        }
    }

    @Override // p000X.InterfaceC164837mq
    public void C2m(Object obj) {
        InterfaceC164837mq interfaceC164837mq = this.A03;
        if (interfaceC164837mq != null) {
            interfaceC164837mq.C2m(obj);
        }
        InterfaceC164837mq interfaceC164837mq2 = this.A02;
        if (interfaceC164837mq2 != null) {
            interfaceC164837mq2.C2m(obj);
        }
        InterfaceC90284Je interfaceC90284Je = this.A00;
        if (interfaceC90284Je != null) {
            interfaceC90284Je.C2m(obj);
        }
        C1077354a c1077354a = this.A05;
        if (c1077354a != null) {
            c1077354a.C2m(obj);
        }
    }

    @Override // p000X.InterfaceC164837mq
    public void C4n(Drawable drawable, C111725Lp c111725Lp, C1075753k c1075753k, Throwable th, long j) {
        InterfaceC164837mq interfaceC164837mq = this.A03;
        if (interfaceC164837mq != null) {
            interfaceC164837mq.C4n(drawable, c111725Lp, c1075753k, th, j);
        }
        InterfaceC164837mq interfaceC164837mq2 = this.A02;
        if (interfaceC164837mq2 != null) {
            interfaceC164837mq2.C4n(drawable, c111725Lp, c1075753k, th, j);
        }
        InterfaceC60151UAv interfaceC60151UAv = this.A04;
        if (interfaceC60151UAv != null) {
            interfaceC60151UAv.C4k(drawable, th, j);
        }
        String strA00 = AbstractC111705Ln.A00(j);
        InterfaceC90284Je interfaceC90284Je = this.A00;
        if (interfaceC90284Je != null) {
            interfaceC90284Je.C4l(c111725Lp, strA00, th);
        }
        C1077354a c1077354a = this.A05;
        if (c1077354a != null) {
            c1077354a.C4l(c111725Lp, strA00, th);
        }
    }

    @Override // p000X.InterfaceC164837mq
    public void C5j(Drawable drawable, C111725Lp c111725Lp, C1075753k c1075753k, C4LF c4lf, int i, long j) {
        InterfaceC164837mq interfaceC164837mq = this.A03;
        if (interfaceC164837mq != null) {
            interfaceC164837mq.C5j(drawable, c111725Lp, c1075753k, c4lf, i, j);
        }
        InterfaceC164837mq interfaceC164837mq2 = this.A02;
        if (interfaceC164837mq2 != null) {
            interfaceC164837mq2.C5j(drawable, c111725Lp, c1075753k, c4lf, i, j);
        }
        InterfaceC60151UAv interfaceC60151UAv = this.A04;
        if (interfaceC60151UAv != null) {
            interfaceC60151UAv.C5g(drawable, c4lf, i, j);
        }
        String strA00 = AbstractC111705Ln.A00(j);
        InterfaceC90284Je interfaceC90284Je = this.A00;
        if (interfaceC90284Je != null) {
            interfaceC90284Je.C5h(c111725Lp, c4lf, strA00);
        }
        C1077354a c1077354a = this.A05;
        if (c1077354a != null) {
            c1077354a.C5h(c111725Lp, c4lf, strA00);
        }
    }

    @Override // p000X.InterfaceC164837mq
    public void C9u(C1075753k c1075753k, Throwable th, long j) {
        InterfaceC164837mq interfaceC164837mq = this.A03;
        if (interfaceC164837mq != null) {
            interfaceC164837mq.C9u(c1075753k, th, j);
        }
        InterfaceC164837mq interfaceC164837mq2 = this.A02;
        if (interfaceC164837mq2 != null) {
            interfaceC164837mq2.C9u(c1075753k, th, j);
        }
        InterfaceC60151UAv interfaceC60151UAv = this.A04;
        if (interfaceC60151UAv != null) {
            interfaceC60151UAv.C9r(j, th);
        }
        String strA00 = AbstractC111705Ln.A00(j);
        InterfaceC90284Je interfaceC90284Je = this.A00;
        if (interfaceC90284Je != null) {
            interfaceC90284Je.C9s(strA00);
        }
    }

    @Override // p000X.InterfaceC164837mq
    @NeverInline
    public void C9x(C1075753k c1075753k, C4LF c4lf, long j) {
        InterfaceC164837mq interfaceC164837mq = this.A03;
        if (interfaceC164837mq != null) {
            interfaceC164837mq.C9x(c1075753k, c4lf, j);
        }
        InterfaceC164837mq interfaceC164837mq2 = this.A02;
        if (interfaceC164837mq2 != null) {
            interfaceC164837mq2.C9x(c1075753k, c4lf, j);
        }
        InterfaceC60151UAv interfaceC60151UAv = this.A04;
        if (interfaceC60151UAv != null) {
            interfaceC60151UAv.C9w(c4lf, j);
        }
        String strA00 = AbstractC111705Ln.A00(j);
        InterfaceC90284Je interfaceC90284Je = this.A00;
        if (interfaceC90284Je != null) {
            interfaceC90284Je.C9v(strA00, c4lf);
        }
        C1077354a c1077354a = this.A05;
        if (c1077354a != null) {
            c1077354a.C9v(strA00, c4lf);
        }
    }

    @Override // p000X.InterfaceC164837mq
    public void CKF(Drawable drawable, C1075753k c1075753k, long j) {
        InterfaceC164837mq interfaceC164837mq = this.A03;
        if (interfaceC164837mq != null) {
            interfaceC164837mq.CKF(drawable, c1075753k, j);
        }
        InterfaceC164837mq interfaceC164837mq2 = this.A02;
        if (interfaceC164837mq2 != null) {
            interfaceC164837mq2.CKF(drawable, c1075753k, j);
        }
        InterfaceC60151UAv interfaceC60151UAv = this.A04;
        if (interfaceC60151UAv != null) {
            interfaceC60151UAv.CKE(drawable, j);
        }
    }

    @Override // p000X.InterfaceC164837mq
    public void COp(C111725Lp c111725Lp, C1075753k c1075753k, long j) {
        InterfaceC164837mq interfaceC164837mq = this.A03;
        if (interfaceC164837mq != null) {
            interfaceC164837mq.COp(c111725Lp, c1075753k, j);
        }
        InterfaceC164837mq interfaceC164837mq2 = this.A02;
        if (interfaceC164837mq2 != null) {
            interfaceC164837mq2.COp(c111725Lp, c1075753k, j);
        }
        InterfaceC60151UAv interfaceC60151UAv = this.A04;
        if (interfaceC60151UAv != null) {
            interfaceC60151UAv.COj(j);
        }
        String strA00 = AbstractC111705Ln.A00(j);
        InterfaceC90284Je interfaceC90284Je = this.A00;
        if (interfaceC90284Je != null) {
            interfaceC90284Je.COo(c111725Lp, strA00);
        }
        C1077354a c1077354a = this.A05;
        if (c1077354a != null) {
            c1077354a.COo(c111725Lp, strA00);
        }
    }

    @Override // p000X.InterfaceC164837mq
    public void CXV(C111725Lp c111725Lp, C1075753k c1075753k, Object obj, long j) {
        InterfaceC164837mq interfaceC164837mq = this.A03;
        if (interfaceC164837mq != null) {
            interfaceC164837mq.CXV(c111725Lp, c1075753k, obj, j);
        }
        InterfaceC164837mq interfaceC164837mq2 = this.A02;
        if (interfaceC164837mq2 != null) {
            interfaceC164837mq2.CXV(c111725Lp, c1075753k, obj, j);
        }
        InterfaceC60151UAv interfaceC60151UAv = this.A04;
        if (interfaceC60151UAv != null) {
            interfaceC60151UAv.CXS(j, obj);
        }
        String strA00 = AbstractC111705Ln.A00(j);
        InterfaceC90284Je interfaceC90284Je = this.A00;
        if (interfaceC90284Je != null) {
            interfaceC90284Je.CXU(c111725Lp, obj, strA00);
        }
        C1077354a c1077354a = this.A05;
        if (c1077354a != null) {
            c1077354a.CXU(c111725Lp, obj, strA00);
        }
    }
}
