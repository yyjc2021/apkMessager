package p000X;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.montage.viewer.reaction.MontageViewerReactionsOverlayView;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.presence.api.model.NotePromptResponse;
import com.facebook.presence.note.p096ui.consumption.reactions.NotesReactionsManager;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final class DUR implements EB0 {
    public final /* synthetic */ C27617Cyh A00;

    public DUR(C27617Cyh c27617Cyh) {
        this.A00 = c27617Cyh;
    }

    @Override // p000X.EB0
    public void AGU() {
        this.A00.A02();
    }

    @Override // p000X.EB0
    public /* synthetic */ void ByS(String str) {
    }

    @Override // p000X.EB0
    public void C85(int i) {
        C27617Cyh c27617Cyh = this.A00;
        if (c27617Cyh.A0I) {
            c27617Cyh.A02();
            return;
        }
        c27617Cyh.A0I = true;
        c27617Cyh.A01();
        c27617Cyh.A0D.A02(32);
        int dimensionPixelSize = i + c27617Cyh.A00.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19005a);
        LinearLayout linearLayout = c27617Cyh.A04;
        if (linearLayout != null) {
            linearLayout.setPadding(0, 0, 0, dimensionPixelSize);
        }
        FrameLayout frameLayout = c27617Cyh.A03;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
    }

    @Override // p000X.EB0
    public void CNw(View view, BRQ brq, String str) throws JSONException {
        C24750yX.A0G(brq, 2);
        C27617Cyh c27617Cyh = this.A00;
        C27617Cyh.A00(C2KS.A06, c27617Cyh, 14);
        C81433qH c81433qH = (C81433qH) AbstractC165617oR.A0o(c27617Cyh.A0H.getValue());
        NotePromptResponse notePromptResponse = c27617Cyh.A0B;
        long j = notePromptResponse.A01;
        long jA0A = AbstractC93754aD.A0A(AbstractC22357AkI.A0i(notePromptResponse.A03));
        c81433qH.A0F(EnumC81693qi.A1R, c27617Cyh.A0C.A01(), j, jA0A);
        MontageViewerReactionsOverlayView montageViewerReactionsOverlayView = c27617Cyh.A0A;
        Context context = c27617Cyh.A00;
        FbUserSession fbUserSession = c27617Cyh.A06;
        AbstractC22357AkI.A1T(context, fbUserSession, 2);
        String strValueOf = String.valueOf(c27617Cyh.A0B.A01);
        NotesReactionsManager notesReactionsManagerA1F = AbstractC22355AkG.A0H(602).A1F(context, fbUserSession);
        if (strValueOf != null) {
            notesReactionsManagerA1F.A01(str, strValueOf);
        }
        C27607CyU.A00(view, montageViewerReactionsOverlayView, c27617Cyh.A0C, str);
        AbstractC272018e.A05(83299);
        D16.A00(context, C18N.A0t(context, 2132031395));
    }

    @Override // p000X.EB0
    public void CPO(int i) throws JSONException {
        View view;
        C27617Cyh c27617Cyh = this.A00;
        C27617Cyh.A00(C2KS.A0S, c27617Cyh, i);
        C81433qH c81433qH = (C81433qH) AbstractC165617oR.A0o(c27617Cyh.A0H.getValue());
        NotePromptResponse notePromptResponse = c27617Cyh.A0B;
        long j = notePromptResponse.A01;
        long jA0A = AbstractC93754aD.A0A(AbstractC22357AkI.A0i(notePromptResponse.A03));
        c81433qH.A0F(i != 13 ? i != 14 ? i != 17 ? i != 18 ? null : EnumC81693qi.A1n : EnumC81693qi.A0w : EnumC81693qi.A1R : EnumC81693qi.A1f, c27617Cyh.A0C.A01(), j, jA0A);
        if ((i == 17 || i == 18) && (view = c27617Cyh.A01) != null) {
            AbstractC22359AkK.A1A(view, c27617Cyh.A02);
        }
    }

    @Override // p000X.EB0
    public /* synthetic */ void CZN() {
    }

    @Override // p000X.EB0
    public void CZO() {
        LithoView lithoView = this.A00.A09;
        if (lithoView != null) {
            lithoView.A0c(true);
            lithoView.A05 = true;
            lithoView.requestLayout();
        }
    }

    @Override // p000X.EB0
    public /* synthetic */ void CZP() {
    }
}
