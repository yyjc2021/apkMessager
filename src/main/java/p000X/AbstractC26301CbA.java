package p000X;

import com.facebook.messaging.communitymessaging.adminactions.logging.AdminActionsLoggingExtras;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import java.util.Map;

/* renamed from: X.CbA, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26301CbA {
    public static final Map A00(ParcelableSecondaryData parcelableSecondaryData) {
        AdminActionsLoggingExtras adminActionsLoggingExtras;
        Map map;
        return (parcelableSecondaryData == null || (adminActionsLoggingExtras = (AdminActionsLoggingExtras) ParcelableSecondaryData.A01(parcelableSecondaryData, AdminActionsLoggingExtras.class, null)) == null || (map = adminActionsLoggingExtras.A03) == null) ? C05A.A0E() : map;
    }
}
