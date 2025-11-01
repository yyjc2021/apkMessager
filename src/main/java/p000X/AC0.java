package p000X;

import com.facebook.messaging.rtc.incall.plugins.notification.feature.moderatorcontrols.ModeratorControlsImplementation;
import com.facebook.user.model.User;

/* loaded from: classes5.dex */
public final class AC0 implements InterfaceC75793dd {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C9Z8 A01;
    public final /* synthetic */ ModeratorControlsImplementation A02;

    public AC0(C9Z8 c9z8, ModeratorControlsImplementation moderatorControlsImplementation, int i) {
        this.A02 = moderatorControlsImplementation;
        this.A01 = c9z8;
        this.A00 = i;
    }

    @Override // p000X.InterfaceC75793dd
    public final void CQL(User user) {
        String string = user == null ? this.A02.A00.getString(2132026951) : user.A0a.firstName;
        ModeratorControlsImplementation moderatorControlsImplementation = this.A02;
        C8KB c8kb = ((AbstractC199529br) moderatorControlsImplementation).A00;
        if (c8kb != null) {
            C8KB.A00(c8kb, this.A01, AbstractC165627oS.A14(moderatorControlsImplementation.A00, string, this.A00));
        }
    }
}
