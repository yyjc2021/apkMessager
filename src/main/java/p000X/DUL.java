package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.NotePrompt;
import com.facebook.presence.note.models.NoteViewerDataModel;
import com.facebook.presence.note.p096ui.consumption.self.SelfConsumptionActionSheetFragment;
import com.facebook.user.model.User;

/* loaded from: classes6.dex */
public final class DUL implements EB5 {
    public final /* synthetic */ C27561Cxa A00;

    public DUL(C27561Cxa c27561Cxa) {
        this.A00 = c27561Cxa;
    }

    @Override // p000X.EB5
    public void BnY() {
        C27561Cxa c27561Cxa = this.A00;
        SelfConsumptionActionSheetFragment selfConsumptionActionSheetFragment = new SelfConsumptionActionSheetFragment();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putInt("delete_action_label_res", 2132029235);
        selfConsumptionActionSheetFragment.setArguments(bundleA0G);
        C0X0 c0x0A0C = AbstractC22355AkG.A0C(c27561Cxa.A01);
        if (c0x0A0C.A0a("SelfConsumptionActionSheetFragment") == null) {
            selfConsumptionActionSheetFragment.A0x(c0x0A0C, "SelfConsumptionActionSheetFragment");
        }
    }

    @Override // p000X.EB5
    public void Bnx() {
        C27561Cxa c27561Cxa = this.A00;
        c27561Cxa.A0I = false;
        c27561Cxa.A0G.invoke();
    }

    @Override // p000X.EB5
    public void Bzl() {
        C27561Cxa c27561Cxa = this.A00;
        AbstractC272018e.A05(68401);
        Context context = c27561Cxa.A00;
        MigColorScheme migColorScheme = c27561Cxa.A08;
        C24750yX.A0I(context, migColorScheme);
        C23061AwO c23061AwO = new C23061AwO(context, migColorScheme);
        c23061AwO.A0M(2132029234);
        c23061AwO.A05(2132029236);
        c23061AwO.A0B(DDB.A00, 2132029293);
        DDF.A04(c23061AwO, c27561Cxa, 135, 2132029235);
        AbstractC22355AkG.A17(c23061AwO);
    }

    @Override // p000X.EB5
    public void C40() {
        this.A00.A01(null);
    }

    @Override // p000X.EB5
    public void C8G(User user) {
        C24750yX.A0G(user, 0);
        C27561Cxa.A00(this.A00, user);
    }

    @Override // p000X.EB5
    public void C9i() {
        C27561Cxa c27561Cxa = this.A00;
        c27561Cxa.A0I = true;
        c27561Cxa.A0G.invoke();
    }

    @Override // p000X.EB5
    public void CBe(User user) {
        C27561Cxa.A00(this.A00, user);
    }

    @Override // p000X.EB5
    public void CBf(User user) {
        C27561Cxa.A00(this.A00, user);
    }

    @Override // p000X.EB5
    public void CPL() {
        C27561Cxa c27561Cxa = this.A00;
        InterfaceC875145m interfaceC875145m = c27561Cxa.A05;
        if (interfaceC875145m.Baj()) {
            c27561Cxa.A01(null);
            NotePrompt notePrompt = c27561Cxa.A09.A02;
            NoteViewerDataModel noteViewerDataModel = c27561Cxa.A0A;
            boolean z = c27561Cxa.A0H;
            C24750yX.A0J(notePrompt, noteViewerDataModel);
            AbstractC22352AkD.A19(AbstractC26559Cfi.A00(notePrompt, noteViewerDataModel, z), interfaceC875145m, "PromptResponseCreationFragment");
        }
    }

    @Override // p000X.EB5
    public void CaY(MotionEvent motionEvent) {
        C30296EHb c30296EHb = this.A00.A07;
        if (c30296EHb == null) {
            C24750yX.A0O("swipeGestureController");
            throw C0RU.createAndThrow();
        }
        c30296EHb.A02(motionEvent);
    }
}
