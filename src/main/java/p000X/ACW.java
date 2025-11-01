package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes5.dex */
public final class ACW implements InterfaceC30081E7s {
    public final /* synthetic */ int A00;
    public final /* synthetic */ View A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ C181488gO A03;
    public final /* synthetic */ InterfaceC187018r0 A04;
    public final /* synthetic */ C183258jo A05;
    public final /* synthetic */ C209089wn A06;
    public final /* synthetic */ MigColorScheme A07;
    public final /* synthetic */ InterfaceC22121Ag3 A08;
    public final /* synthetic */ AnonymousClass834 A09;
    public final /* synthetic */ String A0A;
    public final /* synthetic */ String A0B;

    public ACW(View view, FbUserSession fbUserSession, C181488gO c181488gO, InterfaceC187018r0 interfaceC187018r0, C183258jo c183258jo, C209089wn c209089wn, MigColorScheme migColorScheme, InterfaceC22121Ag3 interfaceC22121Ag3, AnonymousClass834 anonymousClass834, String str, String str2, int i) {
        this.A06 = c209089wn;
        this.A0B = str;
        this.A0A = str2;
        this.A00 = i;
        this.A07 = migColorScheme;
        this.A01 = view;
        this.A02 = fbUserSession;
        this.A03 = c181488gO;
        this.A04 = interfaceC187018r0;
        this.A05 = c183258jo;
        this.A08 = interfaceC22121Ag3;
        this.A09 = anonymousClass834;
    }

    @Override // p000X.InterfaceC30081E7s
    public final void CQI(InterfaceC22303AjQ interfaceC22303AjQ) {
        try {
            if (interfaceC22303AjQ == null) {
                C209089wn c209089wn = this.A06;
                C0NH c0nhA06 = C273418w.A06(c209089wn.A03);
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Unable to load cta. type: ");
                sbA0k.append(this.A0B);
                sbA0k.append(", title: ");
                sbA0k.append(this.A0A);
                sbA0k.append(", ctaId: ");
                c0nhA06.DBI("SharedStackCtaHandler", AbstractC93734aB.A1A(sbA0k, this.A00));
                C209089wn.A00(this.A01, c209089wn, this.A07);
                return;
            }
            FbUserSession fbUserSession = this.A02;
            C183208jj c183208jjA01 = C183208jj.A01(this.A06.A00, fbUserSession);
            View view = this.A01;
            C181488gO c181488gO = this.A03;
            Message message = c181488gO.A03;
            ThreadKey threadKey = message.A0V;
            C8YU c8yu = c181488gO.A04;
            InterfaceC187018r0 interfaceC187018r0 = this.A04;
            if (c183208jjA01.A08(view, C2TA.A02, c8yu, threadKey, interfaceC187018r0)) {
                return;
            }
            String str = this.A0B;
            c183208jjA01.A07(view, fbUserSession, interfaceC22303AjQ, message, c8yu, threadKey, interfaceC187018r0, this.A05, this.A08, this.A09, str, str);
        } catch (AWM unused) {
            C209089wn.A00(this.A01, this.A06, this.A07);
        }
    }
}
