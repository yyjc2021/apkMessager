package p000X;

import android.os.Parcelable;
import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.messaging.navigation.home.drawer.model.CommunityDrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.DrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.FolderNameDrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.PublicChannelsInvitesDrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.SpecialDrawerFolderKey;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;

/* renamed from: X.GEx */
/* loaded from: classes7.dex */
public abstract class AbstractC34254GEx {
    public static DrawerFolderKey A00(ParcelableSecondaryData parcelableSecondaryData) {
        Parcelable parcelableA01;
        if (parcelableSecondaryData != null) {
            if (ParcelableSecondaryData.A01(parcelableSecondaryData, DrawerFolderKey.class, null) != null) {
                parcelableA01 = ParcelableSecondaryData.A01(parcelableSecondaryData, DrawerFolderKey.class, null);
            } else if (ParcelableSecondaryData.A01(parcelableSecondaryData, CommunityDrawerFolderKey.class, null) != null) {
                parcelableA01 = ParcelableSecondaryData.A01(parcelableSecondaryData, CommunityDrawerFolderKey.class, null);
            } else if (ParcelableSecondaryData.A01(parcelableSecondaryData, FolderNameDrawerFolderKey.class, null) != null) {
                parcelableA01 = ParcelableSecondaryData.A01(parcelableSecondaryData, FolderNameDrawerFolderKey.class, null);
            } else if (ParcelableSecondaryData.A01(parcelableSecondaryData, SpecialDrawerFolderKey.class, null) != null) {
                parcelableA01 = ParcelableSecondaryData.A01(parcelableSecondaryData, SpecialDrawerFolderKey.class, null);
            } else if (ParcelableSecondaryData.A01(parcelableSecondaryData, PublicChannelsInvitesDrawerFolderKey.class, null) != null) {
                parcelableA01 = ParcelableSecondaryData.A01(parcelableSecondaryData, PublicChannelsInvitesDrawerFolderKey.class, null);
            }
            return (DrawerFolderKey) parcelableA01;
        }
        return null;
    }

    public static String A01(ParcelableSecondaryData parcelableSecondaryData) {
        if (parcelableSecondaryData == null || ParcelableSecondaryData.A01(parcelableSecondaryData, CommunityExtraData.class, null) == null) {
            return null;
        }
        return ((CommunityExtraData) ParcelableSecondaryData.A01(parcelableSecondaryData, CommunityExtraData.class, null)).A07;
    }
}
