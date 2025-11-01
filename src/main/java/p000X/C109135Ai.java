package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.5Ai, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C109135Ai implements InterfaceC163557ke {
    public FbUserSession A00;
    public C27006CnI A01;
    public MigColorScheme A02;
    public CharSequence A03;

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        if (!C24750yX.areEqual(AbstractC93754aD.A0i(interfaceC163557ke), C109135Ai.class)) {
            return false;
        }
        C24750yX.A0K(interfaceC163557ke, "null cannot be cast to non-null type com.facebook.messaging.threadsettings.components.advancedcryptosharedcontent.ViewPreviousMediaListItem");
        return ((long) C109135Ai.class.hashCode()) == ((long) C109135Ai.class.hashCode()) && C24750yX.areEqual(this.A02, ((C109135Ai) interfaceC163557ke).A02);
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return C109135Ai.class.hashCode();
    }
}
