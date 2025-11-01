package p000X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.messaging.aibot.aidialog.dialogs.AiBotBottomSheetDialogFragment;
import com.facebook.xapp.messaging.aibot.initparams.OnThreadOpenLoadPreviewParamsMetadata;
import com.facebook.xapp.messaging.aibot.initparams.OnThreadOpenSendMessageParamsMetadata;
import com.facebook.xapp.messaging.threadview.initparams.model.ComposerInitialTextMetadata;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Czj */
/* loaded from: classes6.dex */
public abstract class AbstractC27674Czj {
    public static final AiBotBottomSheetDialogFragment A00(E65 e65, OnThreadOpenLoadPreviewParamsMetadata onThreadOpenLoadPreviewParamsMetadata, OnThreadOpenSendMessageParamsMetadata onThreadOpenSendMessageParamsMetadata, EnumC25905CJd enumC25905CJd, ComposerInitialTextMetadata composerInitialTextMetadata, Long l, String str, String str2, String str3, List list, boolean z) {
        AiBotBottomSheetDialogFragment aiBotBottomSheetDialogFragment = new AiBotBottomSheetDialogFragment();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("message_to_send_on_thread_open_metadata", onThreadOpenSendMessageParamsMetadata);
        bundleA0G.putParcelable("on_thread_open_load_preview_metadata", onThreadOpenLoadPreviewParamsMetadata);
        bundleA0G.putString("extra_contextual_thread_id_params", str3);
        bundleA0G.putParcelable("composer_initial_text_metadata", composerInitialTextMetadata);
        if (l != null) {
            bundleA0G.putLong("min_primary_sort_key", l.longValue());
        }
        bundleA0G.putSerializable("thread_view_source", AbstractC136606an.A01(EnumC28021Bz.A1r, str));
        bundleA0G.putBoolean("should_nav_to_tv_directly", z);
        bundleA0G.putSerializable("ai_bot_bottom_sheet_launch_mode", enumC25905CJd);
        bundleA0G.putString("anchored_message_id", str2);
        bundleA0G.putParcelableArrayList("anchored_message_matched_ranges", AnonymousClass001.A0v(list));
        aiBotBottomSheetDialogFragment.setArguments(bundleA0G);
        aiBotBottomSheetDialogFragment.A01 = e65;
        return aiBotBottomSheetDialogFragment;
    }

    public static final void A01(C0X0 c0x0) {
        C24750yX.A0G(c0x0, 0);
        Iterator itA00 = C07L.A00(c0x0);
        while (itA00.hasNext()) {
            Fragment fragment = (Fragment) itA00.next();
            if (fragment instanceof AiBotBottomSheetDialogFragment) {
                AiBotBottomSheetDialogFragment aiBotBottomSheetDialogFragment = (AiBotBottomSheetDialogFragment) fragment;
                if (EnumC28021Bz.A1b == AiBotBottomSheetDialogFragment.A06(aiBotBottomSheetDialogFragment) || EnumC28021Bz.A1d == AiBotBottomSheetDialogFragment.A06(aiBotBottomSheetDialogFragment)) {
                    aiBotBottomSheetDialogFragment.A0z();
                }
            }
        }
    }
}
