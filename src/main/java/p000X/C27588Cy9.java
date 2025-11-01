package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.p116ui.emoji.model.Emoji;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Cy9 */
/* loaded from: classes6.dex */
public final class C27588Cy9 {
    public final C273418w A00 = C273318u.A00(83023);
    public final C273418w A01 = AbstractC22354AkF.A0D();

    public final void A00(S3Y s3y, String str, Function2 function2) throws Resources.NotFoundException {
        Set setA1B;
        C24750yX.A0G(function2, 1);
        if (str == null || AbstractC18130li.A0Q(str)) {
            setA1B = C18170lm.A00;
        } else {
            List listAlg = AbstractC165627oS.A0y(this.A01).Alg(str);
            setA1B = AbstractC165607oQ.A1B();
            Iterator it = listAlg.iterator();
            while (it.hasNext()) {
                setA1B.add(((Emoji) it.next()).A00());
            }
        }
        A01(s3y, setA1B, function2, 20);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v4, types: [X.Tic, java.lang.Object] */
    public final void A01(S3Y s3y, Set set, Function2 function2, int i) throws Resources.NotFoundException {
        int i2;
        C18P.A1I(function2, set);
        if (set.isEmpty()) {
            return;
        }
        ArrayList arrayListA0u = AnonymousClass001.A0u(set.size() * i);
        Iterator it = set.iterator();
        while (true) {
            i2 = 0;
            if (!it.hasNext()) {
                break;
            }
            String strA0h = AnonymousClass001.A0h(it);
            if (strA0h.length() != 0) {
                D8Y d8y = (D8Y) C273418w.A0D(this.A00);
                C06A c06a = d8y.A01;
                ?? A0b = c06a.get(strA0h);
                if (A0b == 0) {
                    Drawable drawableAlc = ((C2IP) d8y.A04).Alc(strA0h, AbstractC143086mX.A00);
                    if (drawableAlc != null) {
                        Context context = d8y.A00;
                        float dimension = context.getResources().getDimension(C01882._name_removed__res_0x7f190138);
                        float dimension2 = context.getResources().getDimension(C01882._name_removed__res_0x7f190137);
                        A0b = AbstractC22357AkI.A0b(drawableAlc);
                        A0b.A05 = (U8G) D8Y.A00(d8y).A01.getValue();
                        A0b.A01 = new DU4(dimension, dimension2);
                        A0b.A04 = new C59125Tid(-15.0f, 15.0f);
                        A0b.A01(new DU4(0.5f, 1.5f));
                        c06a.put(strA0h, A0b);
                    }
                }
                while (i2 < i) {
                    arrayListA0u.add(A0b);
                    i2++;
                }
            }
        }
        if (arrayListA0u.isEmpty()) {
            return;
        }
        Collections.shuffle(arrayListA0u);
        Iterator it2 = arrayListA0u.iterator();
        while (it2.hasNext()) {
            int i3 = i2 + 1;
            s3y.A02((C59124Tic) it2.next());
            if (i2 == 8) {
                function2.invoke(Integer.valueOf(R.raw.msgr_particles_float_hearts), Float.valueOf(0.18f));
            }
            i2 = i3;
        }
    }
}
