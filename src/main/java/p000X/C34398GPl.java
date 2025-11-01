package p000X;

import android.app.NotificationManager;
import android.content.Context;
import android.net.Uri;
import com.facebook.inject.FbInjector;
import com.google.common.base.Preconditions;

/* renamed from: X.GPl */
/* loaded from: classes7.dex */
public final class C34398GPl {
    public static final long[] A06 = {0, 800, 1838};
    public static final String A05 = Uri.EMPTY.toString();
    public final C0M4 A01 = ECF.A0U(FbInjector.A00(), 131211);
    public final C0M4 A04 = ECF.A0U(FbInjector.A00(), 131261);
    public final C0M4 A03 = C271818c.A00(66371);
    public final C0M4 A02 = AbstractC93744aC.A0F();
    public boolean A00 = C18N.A1X(C1CO.A08(), 36313570530893153L);

    public static boolean A00(Context context) {
        NotificationManager.Policy notificationPolicy;
        int i;
        Object systemService = context.getSystemService("notification");
        Preconditions.checkNotNull(systemService);
        NotificationManager notificationManager = (NotificationManager) systemService;
        int currentInterruptionFilter = notificationManager.getCurrentInterruptionFilter();
        if (currentInterruptionFilter != 2) {
            return currentInterruptionFilter == 3 || currentInterruptionFilter == 4;
        }
        try {
            notificationPolicy = notificationManager.getNotificationPolicy();
        } catch (SecurityException unused) {
        }
        return (notificationPolicy != null && (notificationPolicy.priorityCategories & 8) == 8 && ((i = notificationPolicy.priorityCallSenders) == 0 || i == 1)) ? false : true;
    }
}
