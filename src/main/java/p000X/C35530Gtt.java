package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.messaging.communitymessaging.categorycreation.CreateOrRenameCategoryDialogFragment;
import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.messaging.communitymessaging.plugins.channelorganization.managecategorymenuitems.renamecategoryitem.RenameCategoryItemImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadlist.multiselect.broadcast.MultiSelectBroadcastReceiver$BulkActionsConfig;
import com.facebook.messaging.threadlist.multiselect.plugins.folder.bulkdeletemenuitem.BulkDeleteMenuItemImplementation;
import com.facebook.messaging.threadlist.multiselect.plugins.folder.bulkreadmenuitem.BulkReadMenuItemImplementation;

/* renamed from: X.Gtt, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35530Gtt implements E8E {

    /* renamed from: $t */
    public final int f1914$t;
    public final Object A00;
    public final Object A01;

    public C35530Gtt(Object obj, Object obj2, int i) {
        this.f1914$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // p000X.E8E
    public final boolean CAQ(View view) {
        switch (this.f1914$t) {
            case 0:
                RenameCategoryItemImplementation renameCategoryItemImplementation = (RenameCategoryItemImplementation) this.A01;
                CommunityExtraData communityExtraData = (CommunityExtraData) this.A00;
                if (communityExtraData == null) {
                    C18P.A0O().DBI("RenameCategoryItemImplementation", "community was not initialized");
                    return false;
                }
                Cu7 cu7 = CreateOrRenameCategoryDialogFragment.A07;
                C0X0 c0x0 = renameCategoryItemImplementation.A00;
                ThreadKey threadKey = renameCategoryItemImplementation.A02;
                if (threadKey == null) {
                    throw AnonymousClass001.A0O();
                }
                String str = communityExtraData.A07;
                Long l = renameCategoryItemImplementation.A04;
                ENH enh = (ENH) renameCategoryItemImplementation.A03.A01(ENH.class);
                cu7.A00(c0x0, threadKey, l, str, enh != null ? enh.A03 : null);
                return true;
            case 1:
                if (((MultiSelectBroadcastReceiver$BulkActionsConfig) this.A00).A00 == 0) {
                    return false;
                }
                AbstractC35411fv.A01(((BulkDeleteMenuItemImplementation) this.A01).A00, EnumC680638i.DELETE);
                return true;
            default:
                if (((MultiSelectBroadcastReceiver$BulkActionsConfig) this.A00).A00 == 0) {
                    return false;
                }
                Context context = ((BulkReadMenuItemImplementation) this.A01).A00;
                AbstractC35411fv.A01(context, EnumC680638i.READ);
                AbstractC35411fv.A02(context, false);
                return true;
        }
    }
}
