package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.AEr, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21262AEr implements InterfaceC22008Ae5 {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ InterfaceC22305AjS A01;
    public final /* synthetic */ InterfaceC22303AjQ A02;
    public final /* synthetic */ C181488gO A03;
    public final /* synthetic */ InterfaceC187018r0 A04;
    public final /* synthetic */ C209089wn A05;
    public final /* synthetic */ MigColorScheme A06;

    public C21262AEr(FbUserSession fbUserSession, InterfaceC22305AjS interfaceC22305AjS, InterfaceC22303AjQ interfaceC22303AjQ, C181488gO c181488gO, InterfaceC187018r0 interfaceC187018r0, C209089wn c209089wn, MigColorScheme migColorScheme) {
        this.A05 = c209089wn;
        this.A00 = fbUserSession;
        this.A06 = migColorScheme;
        this.A03 = c181488gO;
        this.A01 = interfaceC22305AjS;
        this.A04 = interfaceC187018r0;
        this.A02 = interfaceC22303AjQ;
    }

    @Override // p000X.InterfaceC22008Ae5
    public final void Bus(View view, C41681s6 c41681s6, InterfaceC22121Ag3 interfaceC22121Ag3, AnonymousClass834 anonymousClass834) {
        C24750yX.A0G(c41681s6, 0);
        C18Q.A0W(view, anonymousClass834, interfaceC22121Ag3);
        C209089wn c209089wn = this.A05;
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A06;
        C181488gO c181488gO = this.A03;
        C183258jo c183258jo = new C183258jo(this.A01);
        InterfaceC187018r0 interfaceC187018r0 = this.A04;
        HT4 ht4 = (HT4) this.A02;
        int intValue = ht4.getIntValue(-1350568534);
        String strA16 = AbstractC165607oQ.A16(ht4);
        String strA0q = ht4.A0q();
        if (strA16 == null) {
            C273418w.A06(c209089wn.A03).DBI("SharedStackCtaHandler", "Can't invoke CTA because no type was provided by the model");
            return;
        }
        C273418w.A0G(c209089wn.A04);
        C209849yf.A00(fbUserSession, new ACW(view, fbUserSession, c181488gO, interfaceC187018r0, c183258jo, c209089wn, migColorScheme, interfaceC22121Ag3, anonymousClass834, strA16, strA0q, intValue), C273418w.A0E(c209089wn.A01), intValue);
    }
}
