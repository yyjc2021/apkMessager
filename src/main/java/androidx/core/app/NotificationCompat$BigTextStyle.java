package androidx.core.app;

import android.os.Bundle;
import p000X.C1518078k;
import p000X.ENQ;

/* loaded from: classes7.dex */
public final class NotificationCompat$BigTextStyle extends ENQ {
    public CharSequence A00;

    @Override // p000X.ENQ
    public void A06(Bundle bundle) {
        super.A06(bundle);
        bundle.remove("android.bigText");
    }

    @Override // p000X.ENQ
    public void A07(Bundle bundle) {
        super.A07(bundle);
        this.A00 = bundle.getCharSequence("android.bigText");
    }

    public void A0A(CharSequence charSequence) {
        this.A00 = C1518078k.A02(charSequence);
    }
}
