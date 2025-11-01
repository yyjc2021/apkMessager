package p000X;

import android.content.Context;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NotePromptResponse;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import redex.C$StoreFenceHelper;

/* renamed from: X.Csq, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27332Csq {
    public FrameLayout A00;
    public FbUserSession A01;
    public C41681s6 A02;
    public LithoView A03;
    public EB0 A04;
    public C137236bs A05;

    public static final void A00(Fragment fragment, Note note, NotePromptResponse notePromptResponse, BRQ brq, C27186CqH c27186CqH, C27332Csq c27332Csq) {
        C24750yX.A0G(fragment, 0);
        if (brq.A03 != null) {
            try {
                LithoView lithoView = c27332Csq.A03;
                AbstractC44921yC.A00(lithoView);
                C146826tD c146826tD = InterfaceC146816tC.A00;
                C146826tD c146826tD2 = C146826tD.A01;
                C146836tE c146836tE = new C146836tE();
                c146836tE.A01 = c27332Csq.A05;
                C41681s6 c41681s6 = c27332Csq.A02;
                FrameLayout frameLayout = c27332Csq.A00;
                EB0 eb0 = c27332Csq.A04;
                FbUserSession fbUserSession = c27332Csq.A01;
                C24750yX.A0G(c41681s6, 1);
                C18O.A1L(lithoView, 2, frameLayout);
                C24750yX.A0G(fbUserSession, 7);
                DXD dxd = new DXD();
                dxd.A06 = c41681s6;
                dxd.A07 = lithoView;
                dxd.A01 = frameLayout;
                dxd.A02 = fragment;
                dxd.A0A = brq;
                dxd.A0C = eb0;
                dxd.A03 = fbUserSession;
                dxd.A0B = c27186CqH;
                dxd.A08 = note;
                dxd.A09 = notePromptResponse;
                Context contextA00 = C41681s6.A00(c41681s6);
                dxd.A00 = contextA00;
                dxd.A0F = new C146356sR(c41681s6);
                dxd.A0G = AbstractC147176tm.A00(((C146756t5) C273418w.A0D(C273318u.A01(contextA00, 81960))).A00());
                dxd.A04 = C273318u.A00(83234);
                dxd.A05 = AbstractC165607oQ.A0M();
                dxd.A0E = new C146366sS();
                dxd.A0D = Capabilities.A01.A02(4, 3);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c146836tE.A02 = dxd;
                c146836tE.A00(contextA00);
            } catch (Exception unused) {
                C18960nH.A0G("StickiesReplyComposerController.kt", "composerView has no content view manager");
            }
        }
    }
}
