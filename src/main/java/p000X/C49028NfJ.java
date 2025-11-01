package p000X;

import android.content.Intent;
import com.facebook.base.fragment.NavigableFragment;
import com.facebook.messaging.zombification.MessengerOnlyPhoneReconfirmationActivity;

/* renamed from: X.NfJ */
/* loaded from: classes9.dex */
public final class C49028NfJ implements OT6 {
    public final /* synthetic */ MessengerOnlyPhoneReconfirmationActivity A00;

    public C49028NfJ(MessengerOnlyPhoneReconfirmationActivity messengerOnlyPhoneReconfirmationActivity) {
        this.A00 = messengerOnlyPhoneReconfirmationActivity;
    }

    @Override // p000X.OT6
    public void C5p(Intent intent, NavigableFragment navigableFragment) {
        MessengerOnlyPhoneReconfirmationActivity messengerOnlyPhoneReconfirmationActivity = this.A00;
        if (!AnonymousClass001.A1W("phone_reconfirmation_complete", intent)) {
            LSz.A02(intent, messengerOnlyPhoneReconfirmationActivity.A01, null);
            return;
        }
        messengerOnlyPhoneReconfirmationActivity.A03.A01();
        String stringExtra = intent.getStringExtra("complete_method");
        boolean zA1Z = AbstractC44811L6q.A1Z("should_redirect_to_login", intent);
        NGg nGg = messengerOnlyPhoneReconfirmationActivity.A02;
        messengerOnlyPhoneReconfirmationActivity.A2g();
        C2R7 c2r7A0H = ECF.A0H("phone_reconfirmation_completed");
        c2r7A0H.A0E("recovery_method", stringExtra);
        NGg.A00(c2r7A0H, nGg, null, null);
        if (zA1Z) {
            AbstractC22359AkK.A1Q(messengerOnlyPhoneReconfirmationActivity.A04.edit(), C34317GHx.A02);
            messengerOnlyPhoneReconfirmationActivity.A00.A00(messengerOnlyPhoneReconfirmationActivity);
        }
        messengerOnlyPhoneReconfirmationActivity.finish();
    }
}
