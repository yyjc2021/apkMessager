package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import java.util.Iterator;

/* renamed from: X.FkW, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33133FkW {
    public static final boolean A00(Context context, Intent intent, PackageManager packageManager) {
        boolean zA1Y = AbstractC22357AkI.A1Y(packageManager);
        C08060Dl c08060DlA00 = GI2.A00(intent, context.getApplicationInfo(), packageManager);
        C273418w c273418wA0b = AbstractC93734aB.A0b();
        Iterator<E> it = c08060DlA00.iterator();
        while (it.hasNext()) {
            String str = ((PackageItemInfo) it.next()).packageName;
            if ("com.facebook.katana".equals(str) || "com.facebook.wakizashi".equals(str)) {
                if (AbstractC33509Fqo.A00.A00(C18O.A0k(AbstractC93744aC.A0L(c273418wA0b), 36881691625653518L))) {
                    return GPM.A01(context, intent);
                }
            }
        }
        return zA1Y;
    }
}
