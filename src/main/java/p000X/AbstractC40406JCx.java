package p000X;

import android.content.res.Resources;
import android.graphics.PointF;
import kotlin.jvm.functions.Function3;

/* renamed from: X.JCx, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40406JCx {
    public static final void A00(Resources resources, C41970Jsh c41970Jsh, C53F c53f, C4LQ c4lq, Function3 function3) {
        AbstractC93764aE.A0k(0, c41970Jsh, c4lq, function3);
        AbstractC40272J7r abstractC40272J7r = (AbstractC40272J7r) function3.invoke(resources, c4lq, c53f);
        InterfaceC84623wX interfaceC84623wX = ((HTG) c53f).A01;
        PointF pointF = ((HTG) c53f).A00;
        C24750yX.A0G(interfaceC84623wX, 0);
        C40714JPh c40714JPh = new C40714JPh(pointF, interfaceC84623wX);
        C53V c53v = ((HTG) c53f).A05;
        C41970Jsh.A01(c53f.A05, c41970Jsh.A02, c41970Jsh, c40714JPh, ((HTG) c53f).A04, c53v, abstractC40272J7r);
    }
}
