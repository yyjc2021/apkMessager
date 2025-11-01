package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.nativepagereply.savedreplies.creation.p056ui.SwipeableSavedRepliesTrayCreationView;
import com.facebook.messaging.nativepagereply.savedreplies.keyboard.p057ui.SwipeableSavedRepliesTrayKeyboardView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.widget.CustomFrameLayout;
import com.google.common.base.Preconditions;

/* renamed from: X.IiE */
/* loaded from: classes8.dex */
public final class C39189IiE extends CustomFrameLayout {
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public EBB A06;
    public C40213J5b A07;
    public C40852JVe A08;
    public G5I A09;
    public C34406GPw A0A;
    public JNU A0B;
    public MigColorScheme A0C;
    public Integer A0D;
    public boolean A0E;

    public void A0U(InterfaceC44272Ktt interfaceC44272Ktt) {
        JNU jnu = this.A0B;
        if (jnu == null || !jnu.A00.A0g()) {
            interfaceC44272Ktt.C44();
            return;
        }
        SwipeableSavedRepliesTrayKeyboardView swipeableSavedRepliesTrayKeyboardView = this.A0B.A00;
        if (swipeableSavedRepliesTrayKeyboardView.A0g()) {
            swipeableSavedRepliesTrayKeyboardView.A0e(true);
            AbstractC36439HSu.A19(swipeableSavedRepliesTrayKeyboardView);
            AbstractC39182Ii6.A04(((AbstractC39182Ii6) swipeableSavedRepliesTrayKeyboardView).A04, swipeableSavedRepliesTrayKeyboardView);
            swipeableSavedRepliesTrayKeyboardView.A0b(interfaceC44272Ktt, false);
        }
    }

    public void A0V(Integer num) {
        SwipeableSavedRepliesTrayCreationView swipeableSavedRepliesTrayCreationView;
        this.A0D = num;
        LithoView lithoView = this.A0A.A09;
        Integer num2 = C0RG.A00;
        lithoView.setVisibility(num == num2 ? 0 : 8);
        C40213J5b c40213J5b = this.A07;
        FbUserSession fbUserSession = this.A00;
        Preconditions.checkNotNull(fbUserSession);
        if (num == num2 && (swipeableSavedRepliesTrayCreationView = c40213J5b.A03) != null) {
            swipeableSavedRepliesTrayCreationView.A0V(fbUserSession);
        }
        c40213J5b.A03.setVisibility(num == num2 ? 8 : 0);
        if (num == C0RG.A01) {
            c40213J5b.A02.get();
            C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1679));
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("event_location", ECE.A00(56));
                C34419GQl.A01(new C37714HvR(), c62112rgA0A, fbUserSession);
            }
        }
        G5I g5i = this.A09;
        FbUserSession fbUserSession2 = this.A00;
        Preconditions.checkNotNull(fbUserSession2);
        if (g5i.A07 != num) {
            g5i.A07 = num;
            G5I.A00(fbUserSession2, g5i);
        }
    }

    public boolean A0W() {
        Integer num = this.A0D;
        Integer num2 = C0RG.A00;
        if (num == num2) {
            JNU jnu = this.A0B;
            if (jnu == null || jnu.A00.A0g()) {
                return false;
            }
            this.A0B.A00.A0b(null, true);
            return true;
        }
        A0V(num2);
        if (this.A0E) {
            C39189IiE c39189IiE = this.A08.A00;
            c39189IiE.A0V(num2);
            c39189IiE.A0E = false;
            EBB ebb = c39189IiE.A06;
            if (ebb != null) {
                ((C136726b0) ebb).A00.A0A.A07("saved_reply_v2");
            }
        }
        return true;
    }
}
