package androidx.core.app;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collections;
import p000X.AnonymousClass001;
import p000X.ENQ;

/* loaded from: classes7.dex */
public final class NotificationCompat$InboxStyle extends ENQ {
    public ArrayList A00 = AnonymousClass001.A0t();

    @Override // p000X.ENQ
    public void A06(Bundle bundle) {
        super.A06(bundle);
        bundle.remove("android.textLines");
    }

    @Override // p000X.ENQ
    public void A07(Bundle bundle) {
        super.A07(bundle);
        ArrayList arrayList = this.A00;
        arrayList.clear();
        if (bundle.containsKey("android.textLines")) {
            Collections.addAll(arrayList, bundle.getCharSequenceArray("android.textLines"));
        }
    }
}
