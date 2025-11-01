package p000X;

import android.content.Intent;
import com.facebook.payments.checkout.addcard.AddCardActivity;

/* loaded from: classes9.dex */
public final class Nw5 implements InterfaceC50535OXi {
    public final /* synthetic */ AddCardActivity A00;

    public Nw5(AddCardActivity addCardActivity) {
        this.A00 = addCardActivity;
    }

    @Override // p000X.InterfaceC50535OXi
    public void Btl() throws C0FX {
        Intent intentA03 = AbstractC76803hP.A03();
        C21760sC c21760sC = AbstractC21730s9.A00;
        AddCardActivity addCardActivity = this.A00;
        c21760sC.A00(addCardActivity, intentA03, 0);
        addCardActivity.finish();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0012  */
    @Override // p000X.InterfaceC50535OXi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Btm(Intent intent) throws C0FX {
        boolean z;
        String stringExtra = intent != null ? intent.getStringExtra("encoded_credential_id") : null;
        if (stringExtra != null) {
            z = stringExtra.length() == 0;
        }
        AddCardActivity addCardActivity = this.A00;
        AbstractC21730s9.A00.A00(addCardActivity, AbstractC76803hP.A03(), z ? 0 : -1);
        addCardActivity.finish();
    }

    @Override // p000X.InterfaceC50535OXi
    public void C6i(boolean z) {
    }
}
