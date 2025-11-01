package p000X;

import android.view.View;
import com.facebook.messaging.model.messages.MessengerCallLogProperties;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.AUm */
/* loaded from: classes5.dex */
public final class RunnableC21640AUm implements Runnable {
    public static final String __redex_internal_original_name = "AbstractGroupRtcCtaHandler$invoke$1";
    public final /* synthetic */ View A00;
    public final /* synthetic */ C273418w A01;
    public final /* synthetic */ MessengerCallLogProperties A02;
    public final /* synthetic */ ThreadKey A03;

    public RunnableC21640AUm(View view, C273418w c273418w, MessengerCallLogProperties messengerCallLogProperties, ThreadKey threadKey) {
        this.A00 = view;
        this.A02 = messengerCallLogProperties;
        this.A03 = threadKey;
        this.A01 = c273418w;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((C208709vs) C273418w.A0D(this.A01)).A00(AbstractC93734aB.A0B(this.A00), C1BN.A02(), this.A02, this.A03, "admin_message_group_join", null);
    }
}
