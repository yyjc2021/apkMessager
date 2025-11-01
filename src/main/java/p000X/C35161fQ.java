package p000X;

import androidx.lifecycle.ViewModel;

/* renamed from: X.1fQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C35161fQ extends ViewModel {
    public final C0WC A00;
    public final C0WF A01;

    public C35161fQ() {
        C0VW c0vw = new C0VW(new C35171fR(null, null, null, null, null));
        this.A00 = c0vw;
        this.A01 = c0vw;
    }

    public final void A00(String str) {
        C0WC c0wc = this.A00;
        C35171fR c35171fR = (C35171fR) c0wc.getValue();
        String str2 = c35171fR.A03;
        c0wc.D60(new C35171fR(c35171fR.A00, c35171fR.A01, str, str2, c35171fR.A02));
    }
}
