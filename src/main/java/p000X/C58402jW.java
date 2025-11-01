package p000X;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.inject.FbInjector;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.2jW */
/* loaded from: classes2.dex */
public final class C58402jW {
    public final Map A00 = new HashMap();

    public void A00(C58412jX c58412jX) {
        this.A00.put(c58412jX.getClass(), c58412jX);
        C49Y c49y = (C49Y) C28231Dh.A01(FbInjector.A00(), 65619);
        Intent intent = new Intent();
        intent.setAction("com.facebook.ixttriggers.events.EXPERIENCE_IN_PROGRESS");
        C18N.A0G().putBoolean("IN_PROGRESS", c58412jX.A00);
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putBoolean("IN_PROGRESS", c58412jX.A00);
        intent.putExtras(bundleA0G);
        c49y.Cur(intent);
    }
}
