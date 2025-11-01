package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadlist.multiselect.broadcast.MultiSelectBroadcastReceiver$BulkActionsConfig;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;

/* renamed from: X.2xk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C65432xk {
    public final InterfaceC76303ev A00;

    public C65432xk(Context context, AbstractC10740Re abstractC10740Re, C0X0 c0x0, FbUserSession fbUserSession, InterfaceC875145m interfaceC875145m, C3HG c3hg, EnumC28011By enumC28011By, ThreadKey threadKey, MultiSelectBroadcastReceiver$BulkActionsConfig multiSelectBroadcastReceiver$BulkActionsConfig, ParcelableSecondaryData parcelableSecondaryData, C33901cz c33901cz, Long l, String str) {
        InterfaceC76303ev c34720GeD;
        if (str.equals("ManageActionItems")) {
            c34720GeD = new C34720GeD(context, abstractC10740Re, c0x0, fbUserSession, interfaceC875145m, c3hg, enumC28011By, threadKey, multiSelectBroadcastReceiver$BulkActionsConfig, parcelableSecondaryData, c33901cz, l);
        } else {
            if (!str.equals("ProminentItems")) {
                throw C18P.A0h(str);
            }
            c34720GeD = new ENC(context, abstractC10740Re, c0x0, fbUserSession, interfaceC875145m, c3hg, enumC28011By, threadKey, multiSelectBroadcastReceiver$BulkActionsConfig, parcelableSecondaryData, c33901cz);
        }
        this.A00 = c34720GeD;
    }
}
