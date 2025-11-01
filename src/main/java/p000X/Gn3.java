package p000X;

import com.facebook.messaging.model.messages.Message;
import java.util.List;

/* loaded from: classes7.dex */
public final class Gn3 implements HNB {
    public final /* synthetic */ Message A00;
    public final /* synthetic */ C30274EGc A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ List A03;

    public Gn3(Message message, C30274EGc c30274EGc, String str, List list) {
        this.A00 = message;
        this.A01 = c30274EGc;
        this.A03 = list;
        this.A02 = str;
    }

    @Override // p000X.HNB
    public final void Bpp() {
        Message message = this.A00;
        if (AbstractC29281Ij.A0A(AbstractC93734aB.A13(message))) {
            return;
        }
        C30274EGc.A00(message, this.A01, this.A02, this.A03);
    }
}
