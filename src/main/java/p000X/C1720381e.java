package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import com.facebook.common.dextricks.Constants;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.81e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1720381e implements InterfaceC30531Og {
    public final Context A00;

    @NeverInline
    public C1720381e(Context context) {
        C24750yX.A0G(context, 1);
        this.A00 = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0066  */
    @Override // p000X.InterfaceC30531Og
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BUn(InterfaceC872644c interfaceC872644c, String str) throws Resources.NotFoundException {
        Context context;
        Resources resources;
        int i;
        Object systemService;
        C24750yX.A0G(str, 1);
        int iHashCode = str.hashCode();
        if (iHashCode == -1604835060) {
            if (str.equals("com.facebook.xapp.messaging.threadview.messagelist.event.OnSendingMessageSent")) {
                context = this.A00;
                resources = context.getResources();
                i = 2132032759;
                String strA0k = AbstractC93744aC.A0k(resources, i);
                systemService = context.getSystemService("accessibility");
                String strA00 = C18M.A00(50);
                if (systemService == null) {
                }
            }
            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
        }
        if (iHashCode == -1502017860) {
            if (str.equals("com.facebook.xapp.messaging.threadview.messagelist.event.OnSentMessageDelivered")) {
                context = this.A00;
                resources = context.getResources();
                i = 2132025759;
                String strA0k2 = AbstractC93744aC.A0k(resources, i);
                systemService = context.getSystemService("accessibility");
                String strA002 = C18M.A00(50);
                if (systemService == null) {
                }
            }
            throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
        }
        if (iHashCode == 1304444240 && str.equals("com.facebook.xapp.messaging.threadview.messagelist.event.OnMessageFailedToSent")) {
            context = this.A00;
            resources = context.getResources();
            i = 2132029171;
            String strA0k22 = AbstractC93744aC.A0k(resources, i);
            systemService = context.getSystemService("accessibility");
            String strA0022 = C18M.A00(50);
            if (systemService == null) {
                C24750yX.A0K(systemService, strA0022);
                throw C0RU.createAndThrow();
            }
            AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
            if (AbstractC879047q.A02(accessibilityManager, true)) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET);
                accessibilityEventObtain.getText().add(strA0k22);
                accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
                return;
            }
            return;
        }
        throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
    }
}
