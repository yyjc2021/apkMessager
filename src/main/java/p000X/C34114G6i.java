package p000X;

import android.os.Bundle;
import com.facebook.messaging.mutators.DeleteThreadDialogFragment;

/* renamed from: X.G6i */
/* loaded from: classes7.dex */
public final class C34114G6i {
    public final DeleteThreadDialogFragment A00(C34103G5k c34103G5k) {
        String str;
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putSerializable("thread_keys", c34103G5k.A00);
        bundleA0G.putString("dialog_title", c34103G5k.A0A);
        bundleA0G.putString("dialog_message", c34103G5k.A08);
        bundleA0G.putString("neutral_text", c34103G5k.A09);
        bundleA0G.putString("confirm_text", c34103G5k.A05);
        bundleA0G.putParcelable("extra_other_user", null);
        Boolean bool = c34103G5k.A01;
        if (bool != null) {
            bundleA0G.putBoolean("allow_partial_success", bool.booleanValue());
        }
        Boolean bool2 = c34103G5k.A03;
        if (bool2 != null) {
            bundleA0G.putBoolean("should_show_delete_more", bool2.booleanValue());
        }
        Boolean bool3 = c34103G5k.A02;
        if (bool3 != null && (str = c34103G5k.A04) != null) {
            bundleA0G.putBoolean("delete_for_channel", bool3.booleanValue());
            bundleA0G.putString("community_id", str);
            bundleA0G.putString("group_id", c34103G5k.A07);
        }
        bundleA0G.putString("entry_point", c34103G5k.A06);
        DeleteThreadDialogFragment deleteThreadDialogFragment = new DeleteThreadDialogFragment();
        deleteThreadDialogFragment.setArguments(bundleA0G);
        return deleteThreadDialogFragment;
    }
}
