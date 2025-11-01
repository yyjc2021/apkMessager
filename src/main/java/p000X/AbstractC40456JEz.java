package p000X;

import android.graphics.Matrix;
import android.net.Uri;
import android.widget.ImageView;
import com.facebook.common.callercontext.CallerContext;

/* renamed from: X.JEz, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40456JEz {
    public static void A00(Uri uri, ImageView imageView, CallerContext callerContext, float f, float f2, int i, int i2) {
        C7EA c7ea = new C7EA();
        C53G c53gA0E = AbstractC165607oQ.A0E();
        ((HTF) c53gA0E).A01 = c7ea;
        if (f != 0.0f) {
            Matrix matrix = C111655Li.A03;
            HVG hvg = new HVG(AbstractC22352AkD.A06(0));
            hvg.D3p(f);
            hvg.A00 = i;
            hvg.invalidateSelf();
            hvg.Cwh(i2, f2);
            c53gA0E.A06(hvg);
        }
        AbstractC1286864n.A01(uri, imageView, AbstractC22352AkD.A0G(c53gA0E), callerContext);
    }
}
