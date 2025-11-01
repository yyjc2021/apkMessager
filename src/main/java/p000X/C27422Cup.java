package p000X;

import android.os.Bundle;
import com.facebook.base.activity.parcel.OpaqueParcelable;
import com.facebook.presence.api.model.NotePromptResponse;
import com.facebook.presence.note.models.NoteViewerDataModel;

/* renamed from: X.Cup */
/* loaded from: classes6.dex */
public final class C27422Cup {
    public final void A00(InterfaceC875145m interfaceC875145m, NotePromptResponse notePromptResponse, NoteViewerDataModel noteViewerDataModel, boolean z) {
        AbstractC93754aD.A1K(interfaceC875145m, noteViewerDataModel);
        B4R b4r = new B4R();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("note_prompt_response_metadata", new OpaqueParcelable(notePromptResponse));
        bundleA0G.putParcelable("note_viewer_data_model", new OpaqueParcelable(noteViewerDataModel));
        bundleA0G.putBoolean("is_note_prompt_owner", z);
        b4r.setArguments(bundleA0G);
        AbstractC22352AkD.A19(b4r, interfaceC875145m, "PromptResponseSelfConsumptionFragment");
    }
}
