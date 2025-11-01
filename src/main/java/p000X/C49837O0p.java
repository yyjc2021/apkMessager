package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inspiration.messenger.editor.appjob.MessengerInspirationAppJob;

/* renamed from: X.O0p, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49837O0p implements InterfaceC09220Jm {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ MessengerInspirationAppJob A01;

    public C49837O0p(FbUserSession fbUserSession, MessengerInspirationAppJob messengerInspirationAppJob) {
        this.A01 = messengerInspirationAppJob;
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC09220Jm
    public void C1j(String str, Integer num) {
        if (str.equals("fb4a_stories_editor")) {
            if (num == C0RG.A01 || num == C0RG.A0N || (num == C0RG.A0C && ((MZQ) C273418w.A0D(this.A01.A01)).A02(this.A00, 1000L))) {
                C02A.A03.A00().A02(this);
            }
        }
    }

    @Override // p000X.InterfaceC09220Jm
    public void CCy(String str) {
        if (str.equals("fb4a_stories_editor")) {
            ((MZQ) C273418w.A0D(this.A01.A01)).A02(this.A00, 1000L);
            C02A.A03.A00().A02(this);
        }
    }
}
