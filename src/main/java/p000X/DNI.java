package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes6.dex */
public final class DNI implements E9U {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ View A02;
    public final /* synthetic */ FbUserSession A03;
    public final /* synthetic */ InterfaceC881248q A04;
    public final /* synthetic */ C120855mo A05;
    public final /* synthetic */ C24821Bly A06;

    public DNI(View view, FbUserSession fbUserSession, InterfaceC881248q interfaceC881248q, C120855mo c120855mo, C24821Bly c24821Bly, int i, int i2) {
        this.A06 = c24821Bly;
        this.A03 = fbUserSession;
        this.A02 = view;
        this.A04 = interfaceC881248q;
        this.A00 = i;
        this.A01 = i2;
        this.A05 = c120855mo;
    }

    @Override // p000X.E9U
    public void AE7(C22614AoY c22614AoY) throws NumberFormatException {
        C24821Bly c24821Bly = this.A06;
        C27809D5j.A00(this.A03, c24821Bly.A03, c22614AoY.A06, "PYMK_MESSENGER_INBOX_ALL_COUNT", c24821Bly.A00);
        AbstractC26409Cd0.A00(this.A02, null, c22614AoY, c24821Bly.A07);
    }

    @Override // p000X.E9U
    public void Cv2(C22614AoY c22614AoY, C22614AoY c22614AoY2) throws NumberFormatException {
        C24821Bly c24821Bly = this.A06;
        C27809D5j.A01(this.A03, c24821Bly.A03, c22614AoY.A06, "PYMK_MESSENGER_INBOX_ALL_COUNT", c24821Bly.A00);
        AbstractC26409Cd0.A00(this.A02, null, c22614AoY, c24821Bly.A07);
        InterfaceC881248q interfaceC881248q = this.A04;
        int i = this.A00;
        int i2 = this.A01;
        AnonymousClass001.A09().postDelayed(new RunnableC28854Dhr(interfaceC881248q, this.A05, i, i2), 500L);
    }
}
