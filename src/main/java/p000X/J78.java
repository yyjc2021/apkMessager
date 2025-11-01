package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.payments.p2p.messenger.core.prefs.transactions.MessengerPayHistoryActivity;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes8.dex */
public final class J78 {
    public Context A00;
    public InterfaceC76673fl A01;

    @NeverInline
    public Intent A00(EnumC46559MFm enumC46559MFm) {
        Intent intentA0E = C18N.A0E(this.A00, MessengerPayHistoryActivity.class);
        intentA0E.putExtra("messenger_pay_history_mode", enumC46559MFm);
        return intentA0E;
    }
}
