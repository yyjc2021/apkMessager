package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.AEu, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21265AEu implements InterfaceC22008Ae5 {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ Message A02;
    public final /* synthetic */ C8YU A03;
    public final /* synthetic */ ThreadKey A04;
    public final /* synthetic */ InterfaceC187018r0 A05;
    public final /* synthetic */ C183248jn A06;
    public final /* synthetic */ C183208jj A07;
    public final /* synthetic */ MigColorScheme A08;
    public final /* synthetic */ String A09;
    public final /* synthetic */ String A0A;

    public C21265AEu(Context context, FbUserSession fbUserSession, Message message, C8YU c8yu, ThreadKey threadKey, InterfaceC187018r0 interfaceC187018r0, C183248jn c183248jn, C183208jj c183208jj, MigColorScheme migColorScheme, String str, String str2) {
        this.A06 = c183248jn;
        this.A01 = fbUserSession;
        this.A02 = message;
        this.A00 = context;
        this.A09 = str;
        this.A04 = threadKey;
        this.A03 = c8yu;
        this.A05 = interfaceC187018r0;
        this.A07 = c183208jj;
        this.A08 = migColorScheme;
        this.A0A = str2;
    }

    @Override // p000X.InterfaceC22008Ae5
    public final void Bus(View view, C41681s6 c41681s6, InterfaceC22121Ag3 interfaceC22121Ag3, AnonymousClass834 anonymousClass834) {
        C24750yX.A0G(c41681s6, 0);
        C18Q.A0W(view, anonymousClass834, interfaceC22121Ag3);
        C183248jn c183248jn = this.A06;
        C5w7 c5w7 = (C5w7) C273418w.A0D(c183248jn.A07);
        FbUserSession fbUserSession = this.A01;
        Message message = this.A02;
        c5w7.A0K(this.A00, fbUserSession, message, null);
        ((C208399ux) C273418w.A0D(c183248jn.A03)).A00(message, "xma_web_url", this.A09);
        try {
            ThreadKey threadKey = this.A04;
            C8YU c8yu = this.A03;
            InterfaceC187018r0 interfaceC187018r0 = this.A05;
            C183208jj c183208jj = this.A07;
            if (c183208jj.A08(view, C2TA.A02, c8yu, threadKey, interfaceC187018r0)) {
                return;
            }
            c183208jj.A07(view, fbUserSession, null, message, c8yu, threadKey, interfaceC187018r0, null, interfaceC22121Ag3, anonymousClass834, "xma_web_url", "xma_web_url");
        } catch (AWM unused) {
            C183248jn.A01(view, c183248jn, this.A08, this.A0A);
        }
    }
}
