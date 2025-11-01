package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.parcel.OpaqueParcelable;
import com.facebook.presence.api.model.NotePrompt;
import com.facebook.presence.note.models.NoteViewerDataModel;
import org.json.JSONException;

/* renamed from: X.Dfp */
/* loaded from: classes6.dex */
public final class RunnableC28728Dfp implements Runnable {
    public static final String __redex_internal_original_name = "FriendsInboxUnitItemListener$onNotePromptItemClicked$1";
    public final /* synthetic */ C2QR A00;
    public final /* synthetic */ C78483kl A01;

    public RunnableC28728Dfp(C2QR c2qr, C78483kl c78483kl) {
        this.A00 = c2qr;
        this.A01 = c78483kl;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        C2QR c2qr = this.A00;
        EnumC131656Hr enumC131656HrA00 = C2QR.A00(EnumC81683qh.AN_TRAY);
        EnumC51172Oe enumC51172Oe = EnumC51172Oe.A0T;
        C78483kl c78483kl = this.A01;
        FbUserSession fbUserSession = c2qr.A03;
        C24750yX.A0G(fbUserSession, 0);
        String str = ((C48U) c78483kl).A00.A03;
        C24750yX.A0C(str);
        NoteViewerDataModel noteViewerDataModel = new NoteViewerDataModel(enumC131656HrA00, null, C84p.A00(c78483kl, C51R.A8B, AbstractC70513Li.A02(fbUserSession, null, null, false, null, Integer.valueOf(c78483kl.AxD().A02), Integer.valueOf(c78483kl.AxD().A00), null, null, null, null, null, null, str, null, null, null)), enumC51172Oe, c78483kl.AxD().A02, false);
        InterfaceC875145m interfaceC875145m = c2qr.A04;
        NotePrompt notePrompt = c78483kl.A01;
        C24750yX.A0G(notePrompt, 0);
        B4U b4u = new B4U();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("note_prompt_metadata", new OpaqueParcelable(notePrompt));
        bundleA0G.putParcelable("note_viewer_data_model", new OpaqueParcelable(noteViewerDataModel));
        b4u.setArguments(bundleA0G);
        Integer num = C0RG.A0j;
        interfaceC875145m.DA6(b4u, num, "PromptConsumptionFragment");
        if (notePrompt.A00 == 0) {
            interfaceC875145m.DA6(AbstractC26559Cfi.A00(notePrompt, noteViewerDataModel, AbstractC22356AkH.A1Y(fbUserSession, notePrompt.A06.A17)), num, "PromptResponseCreationFragment");
        }
    }
}
