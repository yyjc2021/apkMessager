package p000X;

import com.facebook.xapp.messaging.threadview.model.note.NoteMetadata;
import org.json.JSONException;

/* renamed from: X.5WP, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5WP implements InterfaceC163897lF {
    public final C5WQ A00 = C5WQ.A00;

    @Override // p000X.InterfaceC163897lF
    public void A6l(EES ees, InterfaceC118405he interfaceC118405he) {
        NoteMetadata noteMetadata;
        C24750yX.A0I(ees, interfaceC118405he);
        if (!(interfaceC118405he instanceof NoteMetadata) || (noteMetadata = (NoteMetadata) interfaceC118405he) == null) {
            return;
        }
        try {
            AbstractC93734aB.A1O(ees, noteMetadata.A00.A00, "note_metadata");
        } catch (JSONException unused) {
        }
    }

    @Override // p000X.InterfaceC163897lF
    public /* bridge */ /* synthetic */ InterfaceC21907AcR Auz() {
        return this.A00;
    }
}
