package p000X;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.Fragment;

/* loaded from: classes7.dex */
public final class FDY extends C10E {
    public C0NH A00;
    public C10E A01;

    @Override // p000X.C10E
    public boolean A0A(Activity activity, Intent intent, int i) {
        try {
            return this.A01.A0A(activity, intent, i);
        } catch (SecurityException unused) {
            this.A00.DBI("ExternalIntentSecurityException", AnonymousClass001.A0Z(intent, "SecurityException when launching external intent: ", AnonymousClass001.A0k()));
            AbstractC165607oQ.A1G(activity.getApplicationContext(), activity.getText(2132022352), 0);
            return false;
        }
    }

    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v4 */
    @Override // p000X.C10E
    public boolean A0B(Context context, Intent intent) {
        ?? A0B = 0;
        A0B = 0;
        try {
            A0B = this.A01.A0B(context, intent);
            return A0B;
        } catch (ActivityNotFoundException e) {
            if (!intent.hasExtra("expect_activity_not_found")) {
                this.A00.softReport("ExternalIntentActivityNotFoundException", AnonymousClass001.A0Z(intent, "ActivityNotFoundException when launching external intent:", AnonymousClass001.A0k()), e);
                AbstractC165607oQ.A1G(context.getApplicationContext(), context.getText(2132022352), A0B);
            }
            return A0B;
        } catch (SecurityException unused) {
            this.A00.DBI("ExternalIntentSecurityException", AnonymousClass001.A0Z(intent, "SecurityException when launching external intent: ", AnonymousClass001.A0k()));
            AbstractC165607oQ.A1G(context.getApplicationContext(), context.getText(2132022352), A0B);
            return A0B;
        }
    }

    @Override // p000X.C10E
    public boolean A0D(Intent intent, Fragment fragment, int i) {
        try {
            return this.A01.A0D(intent, fragment, i);
        } catch (SecurityException unused) {
            this.A00.DBI("ExternalIntentSecurityException", AnonymousClass001.A0Z(intent, "SecurityException when launching external intent: ", AnonymousClass001.A0k()));
            AbstractC165607oQ.A1G(fragment.getContext().getApplicationContext(), fragment.getText(2132022352), 0);
            return false;
        }
    }
}
