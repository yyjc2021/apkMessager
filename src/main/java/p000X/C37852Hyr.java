package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import com.facebook.common.callercontext.CallerContext;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

@Deprecated
/* renamed from: X.Hyr, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public class C37852Hyr extends AbstractC37853Hys {
    public Drawable A00;
    public Context A01;
    public final C186188pa A02;

    public C37852Hyr(Context context, C111595Lc c111595Lc, C46K c46k, C2EL c2el, C186188pa c186188pa, Executor executor) {
        Resources resources = context != null ? context.getResources() : null;
        InterfaceC163537kc interfaceC163537kcAZ6 = c46k != null ? c46k.AZ6() : null;
        C08060Dl c08060Dl = new C08060Dl(AnonymousClass001.A0v(C272118f.A02(44)));
        ((K5N) this).A02 = new HWO();
        ((K5N) this).A06 = new C113455Tv();
        ((K5N) this).A0A = true;
        ((K5N) this).A01 = c111595Lc;
        ((K5N) this).A09 = executor;
        K5N.A0A(this, null, null);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ((AbstractC37853Hys) this).A00 = resources;
        ((AbstractC37853Hys) this).A06 = new C54Q(resources, interfaceC163537kcAZ6);
        ((AbstractC37853Hys) this).A03 = c08060Dl;
        ((AbstractC37853Hys) this).A05 = c2el;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = context;
        this.A02 = c186188pa;
    }

    @Override // p000X.K5N
    public Animatable A0D() {
        return super.A0D();
    }

    @Override // p000X.AbstractC37853Hys, p000X.K5N
    public C4AG A0E() {
        C4AG c4agA0E;
        C54I c54iA00;
        C02M.A05("FbPipelineDraweeController.getDataSource", 1814949527);
        try {
            InterfaceC90384Js interfaceC90384Js = ((AbstractC37853Hys) this).A04;
            if (interfaceC90384Js instanceof C42351K4f) {
                c4agA0E = (C4AG) interfaceC90384Js.get();
                synchronized (this) {
                    c54iA00 = C54I.A00();
                }
                c4agA0E.DDv(new K5A(this), c54iA00);
            } else {
                c4agA0E = super.A0E();
            }
            C02M.A00(-1452857827);
            return c4agA0E;
        } catch (Throwable th) {
            C02M.A00(168068380);
            throw th;
        }
    }

    @Override // p000X.K5N
    public boolean A0I() {
        InterfaceC90384Js interfaceC90384Js = ((AbstractC37853Hys) this).A04;
        if (interfaceC90384Js instanceof C42351K4f) {
            C42351K4f c42351K4f = (C42351K4f) interfaceC90384Js;
            if (!c42351K4f.A06) {
                if (this.A00 != null) {
                    this.A02.A01(this.A01, new K5M(this), c42351K4f.A00.A02).A00("photo_placeholder_click");
                    return true;
                }
                A0G(null);
                InterfaceC90384Js interfaceC90384Js2 = ((AbstractC37853Hys) this).A04;
                if (interfaceC90384Js2 instanceof C42351K4f) {
                    ((C42351K4f) interfaceC90384Js2).A00();
                }
                release();
                A0F();
                ((C42351K4f) ((AbstractC37853Hys) this).A04).A06 = true;
                return true;
            }
        }
        A0G(null);
        return false;
    }

    @Override // p000X.K5N
    public boolean A0J() {
        InterfaceC90384Js interfaceC90384Js = ((AbstractC37853Hys) this).A04;
        if (!(interfaceC90384Js instanceof C42351K4f)) {
            return false;
        }
        C42351K4f c42351K4f = (C42351K4f) interfaceC90384Js;
        return !c42351K4f.A06 && c42351K4f.A00.A03;
    }

    @Override // p000X.AbstractC37853Hys
    public Drawable A0K(C2D2 c2d2) {
        C02M.A05("FbPipelineDraweeController.createDrawable", 1031105575);
        try {
            C0CO.A04(C2D2.A06(c2d2));
            Drawable drawableA0K = super.A0K(c2d2);
            C02M.A00(504690743);
            return drawableA0K;
        } catch (Throwable th) {
            C02M.A00(-1643020590);
            throw th;
        }
    }

    @Override // p000X.AbstractC37853Hys
    public String A0L() {
        CallerContext callerContext = (CallerContext) ((K5N) this).A07;
        return callerContext != null ? callerContext.A0G() : super.A0L();
    }

    @Override // p000X.AbstractC37853Hys
    public synchronized void A0N(AbstractC41776JnM abstractC41776JnM, InterfaceC44428KwW interfaceC44428KwW) {
        super.A0N(abstractC41776JnM, interfaceC44428KwW);
    }
}
