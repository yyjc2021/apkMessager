package p000X;

import com.facebook.orca.R;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Cvi */
/* loaded from: classes6.dex */
public final class C27474Cvi {
    public final C273418w A00 = C273318u.A00(83023);

    public final void A00(S3Y s3y, Function2 function2) {
        C24750yX.A0G(function2, 1);
        C59124Tic c59124Tic = (C59124Tic) C18N.A0q(((D8Y) C273418w.A0D(this.A00)).A06);
        int i = 0;
        do {
            s3y.A02(c59124Tic);
            if (i == 8) {
                function2.invoke(Integer.valueOf(R.raw.msgr_particles_float_hearts), Float.valueOf(0.18f));
            }
            i++;
        } while (i < 30);
    }
}
