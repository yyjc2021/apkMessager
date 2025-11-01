package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;

/* renamed from: X.Ewi, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC31978Ewi extends C1H4 {
    public static final CallerContext A00 = CallerContext.A0B("HomeWorldRecommendationComponent");

    /* JADX WARN: Removed duplicated region for block: B:6:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A05(Context context, C32992Fgq c32992Fgq, GCR gcr) {
        boolean z;
        String str = c32992Fgq.A08;
        C24750yX.A0C(str);
        gcr.A00(c32992Fgq.A00, EnumC56834SXw.A01, c32992Fgq.A01, str, c32992Fgq.A03, c32992Fgq.A04);
        FSI fsi = (FSI) C28231Dh.A01(context, 99753);
        String str2 = c32992Fgq.A07;
        C24750yX.A0C(str2);
        Uri uriA0F = AbstractC93734aB.A0F(str2);
        Intent intentA0C = AbstractC93734aB.A0C();
        intentA0C.setData(uriA0F);
        if (AbstractC17990lQ.A00(uriA0F)) {
            z = "horizon".equals(uriA0F.getHost());
        }
        Context context2 = fsi.A00;
        if (z) {
            AbstractC10200Or.A09(context2, intentA0C);
        } else {
            AbstractC10200Or.A01(context2, intentA0C);
        }
    }
}
