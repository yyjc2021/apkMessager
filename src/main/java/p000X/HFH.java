package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;

/* loaded from: classes7.dex */
public final class HFH implements Runnable {
    public static final String __redex_internal_original_name = "XMAAttachmentCache$refetchThreadVideoUriViaGraphql$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ C139336fj A03;
    public final /* synthetic */ Message A04;
    public final /* synthetic */ Integer A05;
    public final /* synthetic */ String A06;

    public HFH(FbUserSession fbUserSession, C139336fj c139336fj, Message message, Integer num, String str, int i, int i2) {
        this.A03 = c139336fj;
        this.A02 = fbUserSession;
        this.A05 = num;
        this.A04 = message;
        this.A06 = str;
        this.A00 = i;
        this.A01 = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C139336fj c139336fj = this.A03;
        C139336fj.A01(this.A02, c139336fj, this.A04, this.A05, this.A06, this.A00, this.A01);
    }
}
