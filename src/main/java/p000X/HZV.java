package p000X;

import android.graphics.Bitmap;
import android.os.AsyncTask;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.user.model.UserKey;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class HZV extends C4JS {

    /* renamed from: $t */
    public final int f2159$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public HZV(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f2159$t = i;
        this.A03 = obj4;
        this.A00 = obj;
        this.A02 = obj2;
        this.A01 = obj3;
    }

    @Override // p000X.C4JS
    public void A03(C4AG c4ag) {
        C110695Gz c110695GzA00;
        C2D2 c2d2A00;
        Bitmap bitmapA0D;
        String str;
        InterfaceC90584Kp interfaceC90584Kp;
        Map mapAnh;
        C110695Gz c110695GzA002;
        C2D2 c2d2A002;
        Bitmap bitmapA0D2;
        if (this.f2159$t == 0) {
            C24750yX.A0G(c4ag, 0);
            C2D2 c2d2A0p = AbstractC36435HSq.A0p(c4ag);
            if (c2d2A0p == null || !((c2d2A0p.A09() instanceof C2D5) || (c2d2A0p.A09() instanceof C5H0))) {
                C78343kV.A03.A05(C36552HYf.__redex_internal_original_name, "Error getting profile palette: Image not instance of ClosableBitmap or ClosesableAnimatedBitmap", new Object[0]);
                AbstractC22352AkD.A1R(this.A01);
                C2D2.A04(c2d2A0p);
                return;
            }
            C4LQ c4lq = (C4LQ) c2d2A0p.A09();
            C24750yX.A0G(c4lq, 0);
            if (!(c4lq instanceof C2D5)) {
                if ((c4lq instanceof C5H0) && (c110695GzA00 = ((C5H0) c4lq).A00()) != null && (c2d2A00 = c110695GzA00.A00()) != null) {
                    bitmapA0D = AbstractC22353AkE.A0D(c2d2A00);
                }
                C78343kV.A03.A05(C36552HYf.__redex_internal_original_name, "Error getting profile palette: bitmap is null", new Object[0]);
                AbstractC22352AkD.A1R(this.A01);
                return;
            }
            bitmapA0D = ((C2D5) c4lq).A04;
            if (bitmapA0D != null) {
                HZR hzr = new HZR(bitmapA0D);
                AsyncTask asyncTaskExecuteOnExecutor = new HZQ(hzr, new HZP((UserKey) this.A02, (C36552HYf) this.A03, (Function0) this.A01, (Function1) this.A00)).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, hzr.A04);
                if (asyncTaskExecuteOnExecutor == null) {
                    C24750yX.A0F(asyncTaskExecuteOnExecutor);
                    return;
                }
                return;
            }
            C78343kV.A03.A05(C36552HYf.__redex_internal_original_name, "Error getting profile palette: bitmap is null", new Object[0]);
            AbstractC22352AkD.A1R(this.A01);
            return;
        }
        C24750yX.A0G(c4ag, 0);
        C41739Jmk c41739Jmk = (C41739Jmk) this.A03;
        C2D2 c2d2A0p2 = AbstractC36435HSq.A0p(c4ag);
        Bitmap bitmapCopy = null;
        if (c2d2A0p2 != null) {
            C4LQ c4lq2 = (C4LQ) c2d2A0p2.A09();
            if (c4lq2 instanceof C2D5) {
                bitmapA0D2 = ((C2D5) c4lq2).A04;
            } else {
                if ((c4lq2 instanceof C5H0) && (c110695GzA002 = ((C5H0) c4lq2).A00()) != null && (c2d2A002 = c110695GzA002.A00()) != null) {
                    bitmapA0D2 = AbstractC22353AkE.A0D(c2d2A002);
                }
                c2d2A0p2.close();
            }
            if (bitmapA0D2 != null) {
                Bitmap.Config config = bitmapA0D2.getConfig();
                if (config == null) {
                    config = Bitmap.Config.ARGB_8888;
                }
                bitmapCopy = bitmapA0D2.copy(config, bitmapA0D2.isMutable());
            }
            c2d2A0p2.close();
        }
        if (bitmapCopy == null) {
            ((InterfaceC44471KxD) this.A01).BQH(null);
            return;
        }
        C2D2 c2d2A0p3 = AbstractC36435HSq.A0p((C4AG) this.A00);
        Object obj = (c2d2A0p3 == null || (interfaceC90584Kp = (InterfaceC90584Kp) c2d2A0p3.A09()) == null || (mapAnh = interfaceC90584Kp.Anh()) == null) ? null : mapAnh.get("image_format");
        if (!(obj instanceof String) || (str = (String) obj) == null) {
            str = "";
        }
        String strA00 = C41739Jmk.A00(C24750yX.A04(str));
        C2CD c2cd = (C2CD) this.A02;
        boolean z = c2cd.A07.A0A;
        InterfaceC44471KxD interfaceC44471KxD = (InterfaceC44471KxD) this.A01;
        if (z) {
            ((C2DT) C273418w.A0D(c41739Jmk.A00)).A08(null, c2cd, CallerContext.A0B("ImageFetcher")).DDv(new C37845Hyk(bitmapCopy, interfaceC44471KxD, strA00), C273418w.A0E(c41739Jmk.A01));
        } else {
            interfaceC44471KxD.BR2(bitmapCopy, null, strA00);
        }
    }

    @Override // p000X.C4JS
    public void A04(C4AG c4ag) {
        if (this.f2159$t != 0) {
            C24750yX.A0G(c4ag, 0);
            ((InterfaceC44471KxD) this.A01).BQH(c4ag.Anr());
        } else {
            C78343kV.A03.A05(C36552HYf.__redex_internal_original_name, "Error getting profile palette: failure fetching image", C18N.A1Z());
            AbstractC22352AkD.A1R(this.A01);
        }
    }
}
