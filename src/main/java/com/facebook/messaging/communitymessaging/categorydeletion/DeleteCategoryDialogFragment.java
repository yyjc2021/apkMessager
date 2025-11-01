package com.facebook.messaging.communitymessaging.categorydeletion;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.dialog.ConfirmActionDialogFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.LinkedHashMap;
import p000X.AbstractC165627oS;
import p000X.AbstractC22351AkC;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22359AkK;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C22724AqU;
import p000X.C24750yX;
import p000X.ECF;
import p000X.G5D;

/* loaded from: classes7.dex */
public final class DeleteCategoryDialogFragment extends ConfirmActionDialogFragment {
    public long A00 = -1;
    public FbUserSession A01;
    public ThreadKey A02;
    public String A03;
    public String A04;

    public static final void A06(DeleteCategoryDialogFragment deleteCategoryDialogFragment, boolean z) {
        String str;
        C22724AqU c22724AqUA0a = AbstractC165627oS.A0a();
        ThreadKey threadKey = deleteCategoryDialogFragment.A02;
        if (threadKey == null) {
            str = "folderThreadKey";
        } else {
            String strA0g = C18O.A0g(threadKey);
            String str2 = deleteCategoryDialogFragment.A04;
            FbUserSession fbUserSession = deleteCategoryDialogFragment.A01;
            if (fbUserSession != null) {
                String str3 = ((FbUserSessionImpl) fbUserSession).A00;
                LinkedHashMap linkedHashMapA10 = C18N.A10();
                linkedHashMapA10.put("delete_category_confirm", AbstractC22359AkK.A1Y(Boolean.valueOf(z)) ? ConstantsKt.CAMERA_ID_BACK : ConstantsKt.CAMERA_ID_FRONT);
                linkedHashMapA10.put("admin_user_id", str3);
                linkedHashMapA10.put(AbstractC22351AkC.A00(131), String.valueOf(deleteCategoryDialogFragment.A00));
                c22724AqUA0a.A03(new CommunityMessagingLoggerModel(null, null, strA0g, str2, null, null, AbstractC22351AkC.A00(593), "messenger", "community_admin_delete_category", null, null, linkedHashMapA10));
                return;
            }
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.messaging.dialog.ConfirmActionDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        IllegalStateException illegalStateExceptionA0P;
        int i;
        int iA02 = C0DX.A02(-127695772);
        super.onCreate(bundle);
        Bundle bundleRequireArguments = requireArguments();
        ThreadKey threadKeyA0a = AbstractC22352AkD.A0a(bundleRequireArguments, "folder_thread_key");
        if (threadKeyA0a != null) {
            this.A02 = threadKeyA0a;
            if (threadKeyA0a.A1K()) {
                this.A00 = bundleRequireArguments.getLong("arg_category_id");
                String string = bundleRequireArguments.getString("arg_category_name");
                if (string != null) {
                    this.A03 = string;
                    this.A04 = bundleRequireArguments.getString("group_id");
                    this.A01 = C18P.A0L(this);
                    String str = this.A03;
                    if (str == null) {
                        C24750yX.A0O("categoryName");
                        throw C0RU.createAndThrow();
                    }
                    G5D g5d = new G5D(AbstractC22356AkH.A0q(this, str, 2132021529), getString(2132021600));
                    g5d.A03 = getString(2132021528);
                    g5d.A02 = getString(2132021593);
                    ECF.A1S(this, g5d);
                    C0DX.A08(370901168, iA02);
                    return;
                }
                illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                i = -616433118;
            } else {
                illegalStateExceptionA0P = C18N.A0k();
                i = 1003708723;
            }
        } else {
            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
            i = -80218353;
        }
        C0DX.A08(i, iA02);
        throw illegalStateExceptionA0P;
    }
}
