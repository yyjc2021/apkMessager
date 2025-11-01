package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.categorydeletion.DeleteCategoryDialogFragment;
import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.messaging.communitymessaging.plugins.channellist.channelcreationmenu.ChannelCreationFoldersMenuItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.channelorganization.managecategorymenuitems.deletecategoryitem.DeleteCategoryItemImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;

/* renamed from: X.Gtu, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35531Gtu implements E8E {

    /* renamed from: $t */
    public final int f1915$t;
    public final Object A00;
    public final String A01;

    public C35531Gtu(String str, Object obj, int i) {
        this.f1915$t = i;
        this.A00 = obj;
        this.A01 = str;
    }

    @Override // p000X.E8E
    public final boolean CAQ(View view) {
        String str;
        if (this.f1915$t == 0) {
            C24750yX.A0G(view, 0);
            ChannelCreationFoldersMenuItemImplementation channelCreationFoldersMenuItemImplementation = (ChannelCreationFoldersMenuItemImplementation) this.A00;
            ParcelableSecondaryData parcelableSecondaryData = channelCreationFoldersMenuItemImplementation.A03;
            CommunityExtraData communityExtraData = (CommunityExtraData) ParcelableSecondaryData.A01(parcelableSecondaryData, CommunityExtraData.class, null);
            String str2 = communityExtraData != null ? communityExtraData.A07 : null;
            String strA00 = C18M.A00(27);
            if (str2 == null) {
                throw AnonymousClass001.A0P(strA00);
            }
            CommunityExtraData communityExtraData2 = (CommunityExtraData) ParcelableSecondaryData.A01(parcelableSecondaryData, CommunityExtraData.class, null);
            if (communityExtraData2 != null) {
                long j = communityExtraData2.A00;
                if (Long.valueOf(j) != null) {
                    Context context = channelCreationFoldersMenuItemImplementation.A00;
                    String strValueOf = String.valueOf(j);
                    String str3 = this.A01;
                    AbstractC165627oS.A0a().A03(new CommunityMessagingLoggerModel(null, null, strValueOf, str2, null, null, AbstractC22351AkC.A00(508), C24750yX.areEqual(str3, "community_settings") ? "community_settings" : "channel_list", AbstractC22351AkC.A00(182), "messenger", null, null));
                    AbstractC272018e.A05(82555);
                    C27553CxM.A00(channelCreationFoldersMenuItemImplementation.A01, D03.A00(context, channelCreationFoldersMenuItemImplementation.A02, null, channelCreationFoldersMenuItemImplementation.A04, str3, null, null, str2, null, j), false);
                    return true;
                }
            }
            throw AnonymousClass001.A0P(strA00);
        }
        try {
            DeleteCategoryItemImplementation deleteCategoryItemImplementation = (DeleteCategoryItemImplementation) this.A00;
            Long l = deleteCategoryItemImplementation.A04;
            if (l == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            long jLongValue = l.longValue();
            ENH enh = (ENH) deleteCategoryItemImplementation.A03.A01(ENH.class);
            if (enh == null || (str = enh.A03) == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            ThreadKey threadKey = deleteCategoryItemImplementation.A01;
            if (threadKey == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            String str4 = this.A01;
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putLong("arg_category_id", jLongValue);
            bundleA0G.putString("arg_category_name", str);
            bundleA0G.putParcelable("folder_thread_key", threadKey);
            bundleA0G.putString("group_id", str4);
            DeleteCategoryDialogFragment deleteCategoryDialogFragment = new DeleteCategoryDialogFragment();
            deleteCategoryDialogFragment.setArguments(bundleA0G);
            deleteCategoryDialogFragment.A0x(deleteCategoryItemImplementation.A00, "delete_category_fragment");
            return true;
        } catch (IllegalStateException unused) {
            return true;
        }
    }
}
