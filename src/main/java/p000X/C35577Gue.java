package p000X;

import android.content.Intent;
import android.view.View;
import com.facebook.messaging.messengerprefs.advancedcrypto.securityalerts.SecurityAlertsActivity;

/* renamed from: X.Gue, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35577Gue implements UBW {
    public final /* synthetic */ int A00;
    public final /* synthetic */ Intent A01;
    public final /* synthetic */ C273418w A02;
    public final /* synthetic */ String A03;

    public C35577Gue(Intent intent, C273418w c273418w, String str, int i) {
        this.A01 = intent;
        this.A00 = i;
        this.A03 = str;
        this.A02 = c273418w;
    }

    @Override // p000X.UBW
    public final void onClick(View view) {
        C24750yX.A0G(view, 0);
        AbstractC93754aD.A0c(this.A02).A0B(view.getContext(), this.A01);
        C66D.A00(SecurityAlertsActivity.A02, C18N.A0l(this.A00), this.A03, 7L);
    }
}
