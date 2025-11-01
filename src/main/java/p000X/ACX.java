package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes5.dex */
public final class ACX implements InterfaceC30081E7s {
    public final /* synthetic */ int A00;
    public final /* synthetic */ View A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ InterfaceC22303AjQ A03;
    public final /* synthetic */ Message A04;
    public final /* synthetic */ C8YU A05;
    public final /* synthetic */ ThreadKey A06;
    public final /* synthetic */ InterfaceC187018r0 A07;
    public final /* synthetic */ C183258jo A08;
    public final /* synthetic */ C183248jn A09;
    public final /* synthetic */ C183208jj A0A;
    public final /* synthetic */ MigColorScheme A0B;
    public final /* synthetic */ InterfaceC22121Ag3 A0C;
    public final /* synthetic */ AnonymousClass834 A0D;
    public final /* synthetic */ String A0E;
    public final /* synthetic */ String A0F;

    public ACX(View view, FbUserSession fbUserSession, InterfaceC22303AjQ interfaceC22303AjQ, Message message, C8YU c8yu, ThreadKey threadKey, InterfaceC187018r0 interfaceC187018r0, C183258jo c183258jo, C183248jn c183248jn, C183208jj c183208jj, MigColorScheme migColorScheme, InterfaceC22121Ag3 interfaceC22121Ag3, AnonymousClass834 anonymousClass834, String str, String str2, int i) {
        this.A09 = c183248jn;
        this.A0F = str;
        this.A0E = str2;
        this.A03 = interfaceC22303AjQ;
        this.A00 = i;
        this.A02 = fbUserSession;
        this.A0B = migColorScheme;
        this.A01 = view;
        this.A04 = message;
        this.A06 = threadKey;
        this.A05 = c8yu;
        this.A08 = c183258jo;
        this.A07 = interfaceC187018r0;
        this.A0C = interfaceC22121Ag3;
        this.A0D = anonymousClass834;
        this.A0A = c183208jj;
    }

    @Override // p000X.InterfaceC30081E7s
    public final void CQI(InterfaceC22303AjQ interfaceC22303AjQ) {
        try {
            if (interfaceC22303AjQ == null) {
                C183248jn c183248jn = this.A09;
                C0NH c0nhA06 = C273418w.A06(c183248jn.A05);
                String str = this.A0F;
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Unable to load cta; type: ");
                sbA0k.append(this.A0E);
                sbA0k.append(", title: ");
                sbA0k.append(((HT4) this.A03).A0q());
                sbA0k.append(", ctaId: ");
                c0nhA06.DBI(str, AbstractC93734aB.A1A(sbA0k, this.A00));
                C183248jn.A01(this.A01, c183248jn, this.A0B, str);
                return;
            }
            String str2 = this.A0E;
            View view = this.A01;
            Message message = this.A04;
            ThreadKey threadKey = this.A06;
            C8YU c8yu = this.A05;
            C183258jo c183258jo = this.A08;
            InterfaceC187018r0 interfaceC187018r0 = this.A07;
            InterfaceC22121Ag3 interfaceC22121Ag3 = this.A0C;
            AnonymousClass834 anonymousClass834 = this.A0D;
            FbUserSession fbUserSession = this.A02;
            C183208jj c183208jj = this.A0A;
            if (c183208jj.A08(view, C2TA.A02, c8yu, threadKey, interfaceC187018r0)) {
                return;
            }
            c183208jj.A07(view, fbUserSession, interfaceC22303AjQ, message, c8yu, threadKey, interfaceC187018r0, c183258jo, interfaceC22121Ag3, anonymousClass834, str2, str2);
        } catch (AWM unused) {
            C183248jn.A01(this.A01, this.A09, this.A0B, this.A0F);
        }
    }
}
