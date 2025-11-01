package p000X;

import com.facebook.orca.R;
import com.google.common.collect.ImmutableList;
import java.util.Random;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Cvj */
/* loaded from: classes6.dex */
public final class C27475Cvj {
    public final C273418w A00 = C273318u.A00(83023);

    /* JADX WARN: Multi-variable type inference failed */
    public final void A00(S3Y s3y, Function2 function2) {
        C24750yX.A0G(function2, 1);
        function2.invoke(Integer.valueOf(R.raw.msgr_particles_snow_fall), Float.valueOf(0.3f));
        Random random = new Random();
        ImmutableList immutableList = (ImmutableList) C18N.A0q(((D8Y) C273418w.A0D(this.A00)).A09);
        int size = immutableList.size();
        int i = 0;
        do {
            s3y.A02((C59124Tic) immutableList.get(random.nextInt(size)));
            i++;
        } while (i < 50);
    }
}
