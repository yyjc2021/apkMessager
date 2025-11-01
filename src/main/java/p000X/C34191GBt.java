package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.GBt */
/* loaded from: classes7.dex */
public final class C34191GBt {
    public final Context A00 = C18N.A0D();

    /* JADX WARN: Removed duplicated region for block: B:42:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String A00(ThreadSummary threadSummary) {
        int i;
        Context context = this.A00;
        ThreadKey threadKey = threadSummary.A0i;
        if (threadKey.A11()) {
            i = 2132034166;
        } else if (C2TH.A04(threadSummary)) {
            Integer num = threadSummary.A1T;
            if (num != null) {
                boolean z = num.intValue() == 1;
                if (!C2TH.A05(threadSummary)) {
                    boolean z2 = C2TH.A07(threadSummary);
                    if (!z) {
                        i = 2132034168;
                        if (z2) {
                            i = 2132034167;
                        }
                    }
                }
            }
        } else if (threadKey.A1N()) {
            i = 2132034169;
        } else {
            i = 2132034165;
            if (C18N.A1X(C1CO.A03(), 72341147779144279L)) {
            }
        }
        return C18N.A0t(context, i);
    }

    public String A01(ThreadSummary threadSummary) {
        int i;
        C5XY c5xyA00 = threadSummary.Aqk().A00();
        Resources resourcesA0F = C18N.A0F(this.A00);
        if (C2TH.A05(threadSummary) || C2TH.A07(threadSummary)) {
            i = 2132034167;
        } else {
            i = 2132034175;
            if (C2TH.A04(threadSummary)) {
                i = 2132034168;
            }
        }
        return Fk7.A00(resourcesA0F, c5xyA00, new Object[0], 2132034164, i);
    }
}
