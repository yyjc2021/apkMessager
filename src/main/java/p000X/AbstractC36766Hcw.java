package p000X;

import android.app.Application;
import android.content.Context;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collections;
import java.util.Map;

/* renamed from: X.Hcw */
/* loaded from: classes8.dex */
public abstract class AbstractC36766Hcw {
    public static C36624HaZ A00(JT1 jt1, C118825ig c118825ig, Map map) {
        HYC hyc = jt1.A01;
        HYL.A04(c118825ig).A0B(new HYD(null, hyc, new HTZ(-1), null), HYD.A02(hyc.A02, map));
        return AbstractC36765Hcv.A00(c118825ig, jt1.A02, null);
    }

    public static Object A01(L02 l02, C118825ig c118825ig, C44871L9k c44871L9k, InterfaceC44543KyP interfaceC44543KyP) {
        return AbstractC36680HbT.A00(AbstractC36765Hcv.A00(c118825ig, interfaceC44543KyP, l02.Av5()), c44871L9k, interfaceC44543KyP);
    }

    public static void A02(Context context, JT1 jt1, InterfaceC44480KxM interfaceC44480KxM, C44871L9k c44871L9k, Map map) {
        Integer num = C0RG.A01;
        HYP hyp = new HYP(new HYD(null, jt1.A01, new HTZ(-1), null), C36704Hbr.A00);
        if (context instanceof Application) {
            AbstractC36971HgL.A02("BloksInterpreterHelper", "Creating BloksContext with Application Context. This may break the ability to execute navigation actions correctly");
        }
        C118825ig c118825igA02 = HYL.A02(context, AbstractC36435HSq.A0f(), hyp, interfaceC44480KxM, jt1.A03);
        hyp.A05(c118825igA02, new C42735KJi(), Collections.emptyMap());
        AbstractC36680HbT.A01(A00(jt1, c118825igA02, map), c44871L9k, jt1.A02, num);
    }

    @NeverInline
    public static void A03(L02 l02, C118825ig c118825ig, C36443HSz c36443HSz, InterfaceC44543KyP interfaceC44543KyP) {
        A01(l02, c118825ig, new C44871L9k(c36443HSz.A00), interfaceC44543KyP);
    }
}
