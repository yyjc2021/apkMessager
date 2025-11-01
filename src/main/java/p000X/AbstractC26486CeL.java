package p000X;

import android.os.Bundle;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.reactions.customreactions.views.CustomReactionEditorDialogFragment;
import com.facebook.messaging.reactions.model.ReactionsSet;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.CeL, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26486CeL {
    public static final CustomReactionEditorDialogFragment A00(Message message, ThreadSummary threadSummary, CJ3 cj3, ReactionsSet reactionsSet, MigColorScheme migColorScheme, Capabilities capabilities, Integer num) {
        CustomReactionEditorDialogFragment customReactionEditorDialogFragment = new CustomReactionEditorDialogFragment();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("color_scheme", migColorScheme);
        bundleA0G.putParcelable("message", message);
        bundleA0G.putInt("reaction_index", 0);
        bundleA0G.putSerializable("controller_mode", cj3);
        bundleA0G.putParcelable("selected_emoji", reactionsSet);
        if (num != null) {
            bundleA0G.putInt("group_size", num.intValue());
        }
        if (threadSummary != null) {
            bundleA0G.putSerializable(AbstractC76793hO.A00(76), Boolean.valueOf(threadSummary.A2W));
            EnumC52332Tp enumC52332Tp = threadSummary.A0U;
            bundleA0G.putString(ECE.A00(165), enumC52332Tp != null ? String.valueOf(enumC52332Tp) : C24750yX.A03(EnumC52332Tp.A0E));
        }
        bundleA0G.putParcelable("capabilities", capabilities);
        customReactionEditorDialogFragment.setArguments(bundleA0G);
        return customReactionEditorDialogFragment;
    }
}
