package p000X;

import android.content.Context;
import com.mapbox.mapboxsdk.constants.MapboxConstants;

/* renamed from: X.13b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C259113b {
    public Integer A00;

    public C0Q1 A00(Context context, C07870Cq c07870Cq) {
        C11T c11tA00 = AbstractC07930Cw.A00(context, c07870Cq, C0RG.A05);
        if (c11tA00.contains("DELIVERY_RETRY_INTERVAL")) {
            this.A00 = Integer.valueOf(c11tA00.getInt("DELIVERY_RETRY_INTERVAL", MapboxConstants.ANIMATION_DURATION));
        }
        Integer num = this.A00;
        C0Q1 c0q1 = new C0Q1();
        c0q1.A03 = null;
        c0q1.A00 = 0L;
        c0q1.A01 = null;
        c0q1.A02 = num;
        return c0q1;
    }
}
