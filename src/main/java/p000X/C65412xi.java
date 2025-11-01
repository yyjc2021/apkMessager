package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadlist.multiselect.broadcast.MultiSelectBroadcastReceiver$BulkActionsConfig;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;

/* renamed from: X.2xi */
/* loaded from: classes2.dex */
public final class C65412xi {
    public AbstractC10740Re A00;

    public final C65422xj A00(Context context, C0X0 c0x0, FbUserSession fbUserSession, InterfaceC875145m interfaceC875145m, C3HG c3hg, EnumC28011By enumC28011By, ThreadKey threadKey, ParcelableSecondaryData parcelableSecondaryData, C33901cz c33901cz, Long l) {
        C24750yX.A0G(context, 0);
        C18Q.A0J(1, fbUserSession, enumC28011By, c0x0, interfaceC875145m);
        C18O.A1Q(c33901cz, 7, c3hg);
        if (enumC28011By != EnumC28011By.A0D || threadKey == null) {
            return null;
        }
        MultiSelectBroadcastReceiver$BulkActionsConfig multiSelectBroadcastReceiver$BulkActionsConfig = new MultiSelectBroadcastReceiver$BulkActionsConfig(0, false, false, false, false, false, false);
        if (parcelableSecondaryData != null) {
            return new C65422xj((C65432xk) C1Y5.A00("com_facebook_messaging_inboxfolders_plugins_interfaces_menu_FoldersMenuItemInterfaceSpec", "ManageActionItems", new Object[]{context, parcelableSecondaryData, c33901cz, enumC28011By, interfaceC875145m, c0x0, fbUserSession, threadKey, l, this.A00, c3hg, multiSelectBroadcastReceiver$BulkActionsConfig}));
        }
        return null;
    }
}
