package p000X;

import android.os.Bundle;
import com.facebook.base.activity.parcel.OpaqueParcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.note.models.NoteViewerDataModel;
import com.facebook.presence.note.models.ParcelableNoteWithUserListWrapper;
import com.facebook.user.model.User;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Cfc */
/* loaded from: classes6.dex */
public abstract class AbstractC26554Cfc {
    public static final B55 A00(ThreadKey threadKey, Note note, NoteViewerDataModel noteViewerDataModel, User user, List list) {
        ParcelableNoteWithUserListWrapper parcelableNoteWithUserListWrapper;
        C24750yX.A0G(note, 0);
        C18P.A1I(user, threadKey);
        B55 b55 = new B55();
        Bundle bundleA0G = C18N.A0G();
        AbstractC22363AkO.A0x(bundleA0G, note, "note");
        AbstractC22363AkO.A0x(bundleA0G, user, "user");
        AbstractC22364AkP.A0o(bundleA0G, threadKey);
        bundleA0G.putParcelable("note_viewer_data_model", new OpaqueParcelable(noteViewerDataModel));
        if (list != null) {
            parcelableNoteWithUserListWrapper = new ParcelableNoteWithUserListWrapper();
            parcelableNoteWithUserListWrapper.A00 = list;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            parcelableNoteWithUserListWrapper = null;
        }
        bundleA0G.putParcelable("notesWithUserInfoList", AbstractC08260Ek.A00(parcelableNoteWithUserListWrapper));
        b55.setArguments(bundleA0G);
        return b55;
    }
}
