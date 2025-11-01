package p000X;

import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Cps */
/* loaded from: classes6.dex */
public final class C27161Cps {
    public C273418w A00;
    public S3Y A01;

    public static /* synthetic */ void A00(C27161Cps c27161Cps, List list, float f, float f2) {
        Drawable drawableAlc;
        float f3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        int size = 15 / list.size();
        ArrayList arrayListA0u = AnonymousClass001.A0u(list.size() * size);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            if (strA0h.length() != 0 && (drawableAlc = ((C2IP) AbstractC165627oS.A0y(c27161Cps.A00)).Alc(strA0h, AbstractC143086mX.A00)) != null) {
                C25813CDz c25813CDz = new C25813CDz(drawableAlc);
                float fA00 = AbstractC22624Aom.A00(-700.0f);
                float fA002 = AbstractC22624Aom.A00(-750.0f);
                float width = c27161Cps.A01.getWidth() / 2.0f;
                boolean zA1S = AbstractC93754aD.A1S((f > width ? 1 : (f == width ? 0 : -1)));
                float fA01 = ((800.0f - (-800.0f)) / 2.0f) * (((width > 0.0f ? AbstractC165607oQ.A01(f, width) / width : 0.0f) * 0.5f) + 0.5f);
                if (zA1S) {
                    f3 = 0.3f * fA01;
                } else {
                    float f4 = -fA01;
                    fA01 = f4 * 0.3f;
                    f3 = f4;
                }
                c25813CDz.A00 = new C59125Tid(fA00, fA002);
                AbstractC22364AkP.A15(c25813CDz, f, f2);
                c25813CDz.A05 = new C59125Tid(f3, fA01);
                c25813CDz.A06 = new C59125Tid((-500.0f) * 1.5f, 300.0f * 1.5f);
                ((C59124Tic) c25813CDz).A00 = 10L;
                for (int i = 0; i < size; i++) {
                    arrayListA0u.add(c25813CDz);
                }
            }
        }
        if (arrayListA0u.isEmpty()) {
            return;
        }
        Collections.shuffle(arrayListA0u);
        Iterator itA0z = C18N.A0z(arrayListA0u);
        while (itA0z.hasNext()) {
            c27161Cps.A01.A02((C59124Tic) C18N.A0o(itA0z));
        }
    }
}
