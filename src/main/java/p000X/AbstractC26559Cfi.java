package p000X;

import android.os.Bundle;
import com.facebook.base.activity.parcel.OpaqueParcelable;
import com.facebook.presence.api.model.NotePrompt;
import com.facebook.presence.note.models.NoteViewerDataModel;

/* renamed from: X.Cfi, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26559Cfi {
    public static final C23345B4q A00(NotePrompt notePrompt, NoteViewerDataModel noteViewerDataModel, boolean z) {
        C23345B4q c23345B4q = new C23345B4q();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("note_prompt", new OpaqueParcelable(notePrompt));
        bundleA0G.putParcelable("note_viewer_data_model", new OpaqueParcelable(noteViewerDataModel));
        bundleA0G.putBoolean("is_prompt_owner", z);
        c23345B4q.setArguments(bundleA0G);
        return c23345B4q;
    }
}
