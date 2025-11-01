package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.GzU, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35701GzU implements InterfaceC09450Kv {
    public final C273418w A00 = C273518x.A00(82986);

    @Override // p000X.InterfaceC09450Kv
    public void CO9(Context context, Intent intent, C0NL c0nl) {
        int iA00 = C0D8.A00(1669243022);
        boolean zA0Q = C24750yX.A0Q(0, context, intent);
        C18O.A0M().A0I(context, AnonymousClass001.A08("com.facebook.messaging.messengerprefs.notif.ACTION_MUTE_NOTE_NOTIFICATION"));
        ((AnonymousClass531) AbstractC272018e.A07(context, 67054)).A09("NOTE_UPDATE", intent.getIntExtra("notification_id", 0));
        AbstractC93744aC.A0K(this.A00).A0I(null, (ThreadKey) intent.getParcelableExtra("thread_key"), AbstractC30191ECi.A00(intent), "mute", zA0Q);
        C0D8.A01(1888625846, iA00);
    }
}
