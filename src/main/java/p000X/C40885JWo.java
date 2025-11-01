package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.JWo */
/* loaded from: classes8.dex */
public final class C40885JWo {
    public C28051Cd A00;
    public C28051Cd A01;
    public C28051Cd A02;
    public final C273418w A03;

    public C40885JWo() {
        C28051Cd c28051CdA0K = C18O.A0K(AbstractC28041Cc.A04, "quality_selector/");
        this.A00 = c28051CdA0K;
        this.A02 = C18O.A0K(c28051CdA0K, "user_selected_quality_label_key_new");
        this.A01 = C18O.A0K(this.A00, "user_selected_quality_bar_shown_key");
        this.A03 = C18N.A0L();
    }

    public final void A00(String str) {
        C0M4 c0m4 = this.A03.A00;
        c0m4.get();
        C48c c48cEdit = ((FbSharedPreferences) c0m4.get()).edit();
        c48cEdit.CkF(this.A02, str);
        c48cEdit.commit();
    }
}
