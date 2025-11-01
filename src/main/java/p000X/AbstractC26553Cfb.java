package p000X;

import android.os.Bundle;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.note.p096ui.consumption.NoteViewerActionSheetFragment;
import com.facebook.user.model.User;

/* renamed from: X.Cfb, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26553Cfb {
    public static final NoteViewerActionSheetFragment A00(EnumC131656Hr enumC131656Hr, EnumC56827SXp enumC56827SXp, ThreadKey threadKey, EnumC53342Zk enumC53342Zk, Note note, EB2 eb2, User user, int i, boolean z, boolean z2) {
        C24750yX.A0J(user, enumC131656Hr);
        C24750yX.A0G(eb2, 9);
        NoteViewerActionSheetFragment noteViewerActionSheetFragment = new NoteViewerActionSheetFragment();
        Bundle bundleA0G = C18N.A0G();
        AbstractC22364AkP.A0o(bundleA0G, threadKey);
        AbstractC22363AkO.A0x(bundleA0G, note, "note");
        AbstractC22363AkO.A0x(bundleA0G, user, "user");
        bundleA0G.putSerializable("entry_point", enumC131656Hr);
        bundleA0G.putSerializable("notification_type", enumC56827SXp);
        bundleA0G.putSerializable("profile_badge_type", enumC53342Zk);
        bundleA0G.putInt("relative_position", i);
        bundleA0G.putBoolean("is_combined_viewer", z);
        bundleA0G.putBoolean("has_active_story", z2);
        noteViewerActionSheetFragment.setArguments(bundleA0G);
        noteViewerActionSheetFragment.A00 = eb2;
        return noteViewerActionSheetFragment;
    }
}
