package p000X;

import androidx.fragment.app.Fragment;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.xapp.messaging.composer.activate.event.DeactivateAllEvent;
import com.facebook.xapp.messaging.composer.draftlistener.event.SetDraftListenerEvent;
import com.facebook.xapp.messaging.composer.sendlistener.event.SetSendListenerEvent;
import com.facebook.xapp.messaging.composer.text.event.ActivateText;
import com.facebook.xapp.messaging.composer.text.event.FocusTextEvent;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gob */
/* loaded from: classes7.dex */
public final class C35242Gob implements HRH {
    public boolean A00;
    public InterfaceC163057jp A01;
    public final C34251de A02;
    public final C80R A03;

    public C35242Gob(C34251de c34251de) {
        C24750yX.A0G(c34251de, 1);
        this.A02 = c34251de;
        C80R c80r = new C80R(this);
        this.A03 = c80r;
        SetDraftListenerEvent setDraftListenerEvent = new SetDraftListenerEvent();
        setDraftListenerEvent.A00 = c80r;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c34251de.ARf(setDraftListenerEvent);
    }

    @Override // p000X.HRH
    public void AFw(EnumC28021Bz enumC28021Bz) {
    }

    @Override // p000X.HRH
    public ThreadKey BIw() {
        return this.A02.threadKey;
    }

    @Override // p000X.HRH
    public Fragment BJG() {
        return this.A02;
    }

    @Override // p000X.HRH
    public void BSQ() {
        this.A02.ARf(DeactivateAllEvent.A03);
    }

    @Override // p000X.HRH
    public boolean BW1() {
        return !this.A00;
    }

    @Override // p000X.HRH
    public boolean Bqr() {
        return this.A02.Bqr();
    }

    @Override // p000X.HRH
    public void CW8() {
    }

    @Override // p000X.HRH
    public void CZa() {
    }

    @Override // p000X.HRH
    public void CZn() {
    }

    @Override // p000X.HRH
    public void CxU(C141106is c141106is) {
        if (c141106is == null) {
            this.A01 = null;
            return;
        }
        H63 h63 = new H63(c141106is);
        this.A01 = h63;
        this.A02.ARf(new SetSendListenerEvent(h63));
    }

    @Override // p000X.HRH
    public void D0k(G8J g8j) {
        this.A02.threadViewFragmentListener = new GnL(g8j, 2);
    }

    @Override // p000X.HRH
    public void D2H(HNH hnh) {
        C24750yX.A0G(hnh, 0);
        this.A02.optimisticSyncResponder = hnh;
    }

    @Override // p000X.HRH
    public void D4d() {
        C34251de c34251de = this.A02;
        c34251de.ARf(ActivateText.A04);
        c34251de.ARf(FocusTextEvent.A03);
        C144316oc c144316oc = c34251de.threadViewCreator;
        if (c144316oc == null) {
            C24750yX.A0O("threadViewCreator");
            throw C0RU.createAndThrow();
        }
        c144316oc.A0K = true;
        LithoView lithoView = c144316oc.A09;
        if (lithoView != null) {
            lithoView.setImportantForAccessibility(0);
        }
    }

    @Override // p000X.HRH
    public void D5O(ThreadViewParams threadViewParams) {
    }

    @Override // p000X.HRH
    public void DLq(boolean z) {
    }
}
