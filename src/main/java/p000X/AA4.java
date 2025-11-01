package p000X;

import android.content.Context;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.inject.FbInjector;

/* loaded from: classes5.dex */
public final class AA4 implements CallerContextable {
    public static final String __redex_internal_original_name = "RedrawablePrefetcher";
    public final C2DT A01 = (C2DT) C272118f.A01(32785);
    public final Context A00 = FbInjector.A00();
    public final C0M4 A02 = C271818c.A00(65758);

    public void A00(CallerContext callerContext, int i) {
        String strA03 = ((C480929v) this.A02.get()).A03(this.A00.getResources(), i);
        if (strA03 != null) {
            C2DT c2dt = this.A01;
            C2CD c2cdA01 = C2CD.A01(strA03);
            C0OO.A00(callerContext);
            c2dt.A0B(c2cdA01, callerContext);
        }
    }
}
