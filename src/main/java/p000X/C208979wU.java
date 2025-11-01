package p000X;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.facebook.inject.FbInjector;

/* renamed from: X.9wU */
/* loaded from: classes5.dex */
public final class C208979wU {
    public final C273418w A00 = C273518x.A00(66244);
    public final C273418w A01 = C273518x.A00(49204);
    public final Context A02 = FbInjector.A00();

    public final void A00(String str, long j) {
        if (str.length() <= 0) {
            throw C18N.A0k();
        }
        String strA01 = ((C104894vt) C273418w.A0D(this.A01)).A01("ENFORCE_FEATURE_LIMIT_ACTION");
        C24750yX.A0C(strA01);
        Intent intentA08 = AnonymousClass001.A08(strA01);
        Context context = this.A02;
        intentA08.setPackage(context.getPackageName()).putExtra("feature_limit_name", str);
        int iHashCode = str.hashCode();
        C072409y c072409y = new C072409y();
        c072409y.A0A();
        c072409y.A08();
        c072409y.A0C(intentA08);
        PendingIntent pendingIntentA02 = c072409y.A02(context, iHashCode, 134217728);
        if (pendingIntentA02 != null) {
            ((C104884vo) C273418w.A0D(this.A00)).A00(1, j * 1000, pendingIntentA02);
        } else {
            C18960nH.A0E("FeatureLimitExpiryAlarmManager", "Failed to create alarm manager intent");
        }
    }
}
