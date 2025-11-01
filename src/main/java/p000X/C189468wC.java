package p000X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fresco.vito.view.ImageViewWithAspectRatio;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.Map;

/* renamed from: X.8wC */
/* loaded from: classes5.dex */
public final class C189468wC extends AbstractC36459HTy {

    /* renamed from: $t */
    public final int f575$t;
    public final Object A00;
    public final Object A01;

    public C189468wC(Object obj, Object obj2, int i) {
        this.f575$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // p000X.AbstractC36459HTy, p000X.InterfaceC60151UAv
    public void C4k(Drawable drawable, Throwable th, long j) {
        String message;
        Long l;
        InterfaceC22180Ah9 interfaceC22180Ah9;
        switch (this.f575$t) {
            case 1:
                if (th != null) {
                    C35029GjM c35029GjM = (C35029GjM) this.A00;
                    CallerContext callerContext = C35029GjM.A06;
                    c35029GjM.A05.Bxx(th);
                    break;
                }
                break;
            case 4:
                if (th != null && (message = th.getMessage()) != null) {
                    ((C2JG) this.A00).A03(message);
                    break;
                }
                break;
            case 6:
                C188728ux c188728ux = (C188728ux) AbstractC165617oR.A0o(this.A00);
                C8uC c8uC = (C8uC) this.A01;
                C6J9 c6j9 = c8uC.A03;
                FbUserSession fbUserSession = c6j9.A01;
                C24750yX.A0B(fbUserSession);
                c188728ux.A01(fbUserSession, c6j9.A03().hashCode());
                C188658uq c188658uq = c8uC.A05;
                if (c188658uq != null && (l = c8uC.A07) != null && (interfaceC22180Ah9 = c188658uq.A00) != null) {
                    interfaceC22180Ah9.DIV(EnumC1728985n.A03, l.longValue(), false);
                    break;
                }
                break;
        }
    }

    @Override // p000X.AbstractC36459HTy, p000X.InterfaceC60151UAv
    public void C5g(Drawable drawable, C4LF c4lf, int i, long j) {
        C2JG c2jg;
        Object objValueOf;
        InterfaceC22192AhL interfaceC22192AhL;
        C2M9 c2m9;
        C6F9 c6f9;
        InterfaceC22180Ah9 interfaceC22180Ah9;
        switch (this.f575$t) {
            case 0:
                if (drawable != null) {
                    C25225Bsc c25225Bsc = (C25225Bsc) this.A01;
                    c2jg = (C2JG) this.A00;
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                    C24750yX.A0C(bitmapCreateBitmap);
                    Canvas canvas = new Canvas(bitmapCreateBitmap);
                    drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                    drawable.draw(canvas);
                    HZS hzsA00 = new HZR(bitmapCreateBitmap).A00();
                    int iAbE = c25225Bsc.A0A.AbE();
                    C41791Jne c41791Jne = hzsA00.A01;
                    if (c41791Jne != null) {
                        iAbE = c41791Jne.A05;
                    }
                    objValueOf = Integer.valueOf(iAbE);
                    break;
                } else {
                    return;
                }
            case 1:
                C35029GjM c35029GjM = (C35029GjM) this.A00;
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                CallerContext callerContext = C35029GjM.A06;
                if (c4lf != null) {
                    GQL gql = (GQL) C28231Dh.A01(c35029GjM.A01, 101258);
                    ImageViewWithAspectRatio imageViewWithAspectRatio = c35029GjM.A03;
                    int i2 = gql.A03((View) imageViewWithAspectRatio.getParent(), fbUserSession, c35029GjM.A04, c35029GjM.A00).A05;
                    imageViewWithAspectRatio.A00(c4lf.getWidth() / c4lf.getHeight());
                    imageViewWithAspectRatio.setY(i2);
                }
                c35029GjM.A05.By3();
                return;
            case 2:
                if (AbstractC23750vr.A07(AbstractC165637oT.A1b(5)).contains(Integer.valueOf(i))) {
                    C25139Br6 c25139Br6 = (C25139Br6) this.A01;
                    if (c25139Br6.A0C != C0RG.A00 || (interfaceC22192AhL = c25139Br6.A0B) == null) {
                        return;
                    }
                    Object obj = this.A00;
                    CallerContext callerContext2 = C25139Br6.A0G;
                    C24750yX.A0C(callerContext2);
                    Long l = c25139Br6.A0D;
                    C149496xo c149496xo = (C149496xo) interfaceC22192AhL;
                    ThreadKey threadKey = c149496xo.A01;
                    if (!threadKey.A15() && (c2m9 = threadKey.A06) != null && C5OR.A06(ThreadKey.A00(c2m9)) && C149496xo.A02(c149496xo, l, false) && AbstractC47238Mel.A00(c149496xo.A00).A01(C24750yX.A03(obj))) {
                        C149496xo.A00(callerContext2, C24750yX.A03(obj));
                        return;
                    }
                    return;
                }
                return;
            case 3:
                if (C24750yX.areEqual(((C24971BoO) this.A01).A01, InterfaceC84623wX.A05) && c4lf != null && c4lf.getHeight() != 0) {
                    c2jg = (C2JG) this.A00;
                    objValueOf = Float.valueOf(c4lf.getWidth() / c4lf.getHeight());
                    break;
                } else {
                    return;
                }
                break;
            case 4:
                c2jg = (C2JG) this.A01;
                objValueOf = Integer.valueOf(i);
                break;
            case 5:
                if (drawable instanceof C6F9) {
                    c6f9 = (C6F9) drawable;
                    if (c6f9 != null) {
                        c6f9.stop();
                    }
                } else {
                    c6f9 = null;
                }
                C200099dC c200099dC = (C200099dC) ((C21076A1m) this.A01).A03.get(((Map.Entry) this.A00).getKey());
                if (c200099dC != null) {
                    c200099dC.A01 = c6f9;
                    return;
                }
                return;
            case 6:
                C188728ux c188728ux = (C188728ux) AbstractC165617oR.A0o(this.A00);
                C8uC c8uC = (C8uC) this.A01;
                C6J9 c6j9 = c8uC.A03;
                FbUserSession fbUserSession2 = c6j9.A01;
                C24750yX.A0B(fbUserSession2);
                c188728ux.A02(fbUserSession2, c6j9.A03().hashCode());
                C188658uq c188658uq = c8uC.A05;
                if (c188658uq != null) {
                    String str = c8uC.A09;
                    Long l2 = c8uC.A07;
                    C4H5 c4h5Adn = c188658uq.A01.Adn();
                    if (c4h5Adn != null && str != null) {
                        AbstractC169187vW.A01(c4h5Adn, str, "video", null, false);
                    }
                    if (l2 == null || (interfaceC22180Ah9 = c188658uq.A00) == null) {
                        return;
                    }
                    interfaceC22180Ah9.DIV(EnumC1728985n.A05, l2.longValue(), false);
                    return;
                }
                return;
            default:
                return;
        }
        c2jg.A03(objValueOf);
    }
}
