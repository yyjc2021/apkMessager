package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.messaging.bubbles.dialogs.BubblePermissionAlertDialog;
import com.facebook.messaging.bubbles.dialogs.NotificationPermissionAlertDialog;
import com.facebook.messaging.dialog.ConfirmActionParams;

/* loaded from: classes7.dex */
public final class GLY {
    public static final void A00(Context context, C0X0 c0x0) {
        G5D g5d = new G5D(context.getString(2132019434), context.getString(2132019432));
        g5d.A03 = context.getString(2132019431);
        ConfirmActionParams confirmActionParams = new ConfirmActionParams(g5d);
        BubblePermissionAlertDialog bubblePermissionAlertDialog = new BubblePermissionAlertDialog();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("confirmActionParams", confirmActionParams);
        bubblePermissionAlertDialog.setArguments(bundleA0G);
        bubblePermissionAlertDialog.A0x(c0x0, null);
    }

    public static final void A01(Context context, C0X0 c0x0) {
        G5D g5d = new G5D(context.getString(2132019433), context.getString(2132019435));
        g5d.A03 = C18O.A0f(context, context.getString(2132018603), 2132019430);
        ConfirmActionParams confirmActionParams = new ConfirmActionParams(g5d);
        NotificationPermissionAlertDialog notificationPermissionAlertDialog = new NotificationPermissionAlertDialog();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("confirmActionParams", confirmActionParams);
        notificationPermissionAlertDialog.setArguments(bundleA0G);
        notificationPermissionAlertDialog.A0x(c0x0, null);
    }
}
