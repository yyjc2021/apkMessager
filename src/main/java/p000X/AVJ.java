package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;

/* loaded from: classes5.dex */
public final class AVJ implements Runnable {
    public static final String __redex_internal_original_name = "PageAudioCallCTAHandler$invoke$1";
    public final /* synthetic */ View A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C273418w A02;
    public final /* synthetic */ Message A03;
    public final /* synthetic */ C03G A04;
    public final /* synthetic */ C03G A05;

    public AVJ(View view, FbUserSession fbUserSession, C273418w c273418w, Message message, C03G c03g, C03G c03g2) {
        this.A01 = fbUserSession;
        this.A00 = view;
        this.A03 = message;
        this.A05 = c03g;
        this.A04 = c03g2;
        this.A02 = c273418w;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C21082A5y c21082A5y = (C21082A5y) C273418w.A0D(this.A02);
        FbUserSession fbUserSession = this.A01;
        Context contextA0B = AbstractC93734aB.A0B(this.A00);
        Message message = this.A03;
        c21082A5y.A04(contextA0B, fbUserSession, message, message.A0V, (Double) this.A04.element, (String) this.A05.element);
    }
}
