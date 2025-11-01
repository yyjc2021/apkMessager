package p000X;

import android.content.ComponentCallbacks2;
import android.graphics.Canvas;
import android.os.Build;
import android.view.ViewGroup;
import androidx.compose.p002ui.graphics.layer.GraphicsLayer;
import com.facebook.orca.R;
import redex.C$StoreFenceHelper;

/* renamed from: X.TaQ, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58653TaQ implements U7e {
    public static boolean A05 = true;
    public ComponentCallbacks2 A00;
    public ViewGroup A01;
    public C56361S3f A02;
    public Object A03;
    public boolean A04;

    @Override // p000X.U7e
    public GraphicsLayer AKT() {
        InterfaceC60154UBb c58671Tai;
        GraphicsLayer graphicsLayer;
        synchronized (this.A03) {
            ViewGroup viewGroup = this.A01;
            if (Build.VERSION.SDK_INT >= 29) {
                AbstractC57392SmW.A00(viewGroup);
                c58671Tai = new C58670Tah();
            } else if (A05) {
                try {
                    c58671Tai = new C58672Taj(viewGroup);
                } catch (Throwable unused) {
                    A05 = false;
                    Canvas canvas = C58671Tai.A0J;
                    C56361S3f c56361S3f = this.A02;
                    if (c56361S3f == null) {
                        c56361S3f = new C56361S3f(viewGroup.getContext());
                        c56361S3f.setClipChildren(false);
                        c56361S3f.setClipToPadding(false);
                        c56361S3f.setTag(R.id._name_removed__res_0x7f0b09da, AnonymousClass001.A0K());
                        viewGroup.addView(c56361S3f);
                        this.A02 = c56361S3f;
                    }
                    c58671Tai = new C58671Tai(c56361S3f);
                }
            } else {
                Canvas canvas2 = C58671Tai.A0J;
                C56361S3f c56361S3f2 = this.A02;
                if (c56361S3f2 == null) {
                    c56361S3f2 = new C56361S3f(viewGroup.getContext());
                    c56361S3f2.setClipChildren(false);
                    c56361S3f2.setClipToPadding(false);
                    c56361S3f2.setTag(R.id._name_removed__res_0x7f0b09da, AnonymousClass001.A0K());
                    viewGroup.addView(c56361S3f2);
                    this.A02 = c56361S3f2;
                }
                c58671Tai = new C58671Tai(c56361S3f2);
            }
            graphicsLayer = new GraphicsLayer();
            graphicsLayer.A0E = c58671Tai;
            graphicsLayer.A0F = AbstractC57762Suk.A00;
            graphicsLayer.A0G = EnumC56738STv.A02;
            graphicsLayer.A0I = U2H.A00;
            graphicsLayer.A0H = U3P.A00(graphicsLayer, 12);
            graphicsLayer.A0L = true;
            graphicsLayer.A04 = 0L;
            graphicsLayer.A03 = 9205357640488583168L;
            graphicsLayer.A0D = new TDA();
            c58671Tai.CxM(false);
            graphicsLayer.A06 = 0L;
            graphicsLayer.A05 = 0L;
            graphicsLayer.A02 = 9205357640488583168L;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        return graphicsLayer;
    }
}
