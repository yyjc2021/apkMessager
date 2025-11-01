package p000X;

import com.facebook.orca.R;
import com.google.common.collect.ImmutableList;
import kotlin.jvm.functions.Function2;

/* renamed from: X.CwP */
/* loaded from: classes6.dex */
public final class C27508CwP {
    public int A00;
    public final C273418w A01 = C273318u.A00(83023);

    /* JADX WARN: Multi-variable type inference failed */
    public final void A00(S3Y s3y, Function2 function2) {
        C24750yX.A0G(function2, 1);
        function2.invoke(Integer.valueOf(R.raw.msgr_particles_float_balloons), Float.valueOf(0.18f));
        C0M4 c0m4 = this.A01.A00;
        ImmutableList immutableList = (ImmutableList) C18N.A0q(((D8Y) c0m4.get()).A05);
        ImmutableList immutableList2 = (ImmutableList) C18N.A0q(((D8Y) c0m4.get()).A07);
        int i = 0;
        while (true) {
            ImmutableList immutableList3 = immutableList;
            do {
                s3y.A02((C59124Tic) immutableList3.get(this.A00));
                this.A00 = (this.A00 + 1) % immutableList.size();
                i++;
                if (i >= 30) {
                    return;
                }
                if (i >= 3) {
                    immutableList3 = immutableList2;
                }
            } while (i % 5 == 0);
        }
    }
}
