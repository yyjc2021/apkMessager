package p000X;

import android.os.Bundle;
import com.facebook.messaging.communitymessaging.categorycreation.CreateOrRenameCategoryDialogFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes6.dex */
public final class Cu7 {
    public final void A00(C0X0 c0x0, ThreadKey threadKey, Long l, String str, String str2) {
        AbstractC93754aD.A1K(c0x0, str);
        Bundle bundleA0A = AbstractC22359AkK.A0A(threadKey);
        if (l != null) {
            bundleA0A.putLong("category_id", l.longValue());
        }
        bundleA0A.putString("group_id", str);
        bundleA0A.putString("category_name_original", str2);
        CreateOrRenameCategoryDialogFragment createOrRenameCategoryDialogFragment = new CreateOrRenameCategoryDialogFragment();
        createOrRenameCategoryDialogFragment.setArguments(bundleA0A);
        createOrRenameCategoryDialogFragment.A0x(c0x0, "CreateCategoryDialogFragment");
    }
}
