package p000X;

import android.content.Intent;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.2ow */
/* loaded from: classes2.dex */
public final class C60602ow {
    public C60632oz A00;
    public static final C60612ox A02 = new C60612ox("SplitInstallService");
    public static final Intent A01 = new Intent("com.google.android.play.core.splitinstall.BIND_SPLIT_INSTALL_SERVICE").setPackage("com.android.vending");

    public static AnonymousClass416 A00() {
        A02.A02("onError(%d)", AnonymousClass001.A1Z(-14));
        M81 m81 = new M81(-14);
        AnonymousClass416 anonymousClass416 = new AnonymousClass416();
        anonymousClass416.A0C(m81);
        return anonymousClass416;
    }

    public static /* bridge */ /* synthetic */ ArrayList A01(Collection collection) {
        ArrayList arrayListA0u = AnonymousClass001.A0u(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putString("module_name", strA0h);
            arrayListA0u.add(bundleA0G);
        }
        return arrayListA0u;
    }
}
