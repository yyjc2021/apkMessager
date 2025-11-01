package p000X;

import android.content.Context;

/* renamed from: X.Nzl */
/* loaded from: classes9.dex */
public final class C49808Nzl implements AnonymousClass119 {
    public final C0M4 A01 = AbstractC36439HSu.A0Q();
    public final C0M4 A00 = AbstractC93744aC.A0G();

    public void A00(Context context, String str) {
        AbstractC36435HSq.A10(this.A01).A05().A0B(context, AbstractC93734aB.A0C().setData(C0C4.A01(this, str.equalsIgnoreCase("p2p_send") ? "https://www.facebook.com/help/contact/1032538800469748" : "https://m.facebook.com/help/contact/1431129123688414?ref=payment_review")));
    }

    @Override // p000X.AnonymousClass119
    public void CqO(String str) {
        C18N.A0I(this.A00).DBI("DDFinalNoticeStepController_manual_resolution", str);
    }

    @Override // p000X.AnonymousClass119
    public void CqP(String str, String str2, Throwable th) {
        C0NH c0nhA0I = C18N.A0I(this.A00);
        if (th == null) {
            th = new Throwable();
        }
        c0nhA0I.softReport("DDFinalNoticeStepController_manual_resolution", str2, th);
    }
}
