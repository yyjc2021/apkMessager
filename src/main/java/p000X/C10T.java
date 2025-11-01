package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.loader.ResourcesLoader;
import android.content.res.loader.ResourcesProvider;
import android.os.ParcelFileDescriptor;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;

/* renamed from: X.10T, reason: invalid class name */
/* loaded from: classes.dex */
public final class C10T {
    public static final String A00 = C24750yX.A03(C10T.class);
    public static final ConcurrentLinkedQueue A01 = new ConcurrentLinkedQueue();
    public static volatile boolean A02 = "true".equals(AbstractC12590aM.A02("fb.enable_resource_coverage"));

    public static final void A00(Context context) throws IOException {
        if (A02) {
            Resources resources = context.getResources();
            C24750yX.A0C(resources);
            List listA07 = C24750yX.A07(context.getPackageResourcePath());
            if (A02) {
                ResourcesLoader resourcesLoader = new ResourcesLoader();
                C10S c10s = new C10S();
                Iterator it = listA07.iterator();
                while (it.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(it);
                    String str = A00;
                    try {
                        ResourcesProvider resourcesProviderLoadFromApk = ResourcesProvider.loadFromApk(ParcelFileDescriptor.open(AnonymousClass001.A0G(strA0h), 268435456), c10s);
                        C24750yX.A0C(resourcesProviderLoadFromApk);
                        resourcesLoader.addProvider(resourcesProviderLoadFromApk);
                    } catch (IOException e) {
                        C18960nH.A0H(str, "Failed to load apks due to error: %s", e);
                    }
                }
                resources.addLoaders(resourcesLoader);
                context.createConfigurationContext(resources.getConfiguration());
                C21630ry c21630ry = AbstractC19450o5.A00;
                if (c21630ry != null) {
                    c21630ry.A01(C19620oN.A00("resource_logging_running"), "true");
                }
            }
        }
    }

    public static final boolean A01(Context context) {
        if (C16320gt.A01(context).A9L) {
            A02 = true;
        }
        return A02;
    }
}
