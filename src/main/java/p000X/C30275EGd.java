package p000X;

import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.EGd, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30275EGd implements C4LW {
    public final /* synthetic */ Intent A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C40991qj A02;
    public final /* synthetic */ C34108G5t A03;
    public final /* synthetic */ Message A04;
    public final /* synthetic */ ThreadKey A05;
    public final /* synthetic */ EnumC83273tb A06;
    public final /* synthetic */ boolean A07;
    public final /* synthetic */ boolean A08;
    public final /* synthetic */ boolean A09;
    public final /* synthetic */ boolean A0A;

    public C30275EGd(Intent intent, FbUserSession fbUserSession, C40991qj c40991qj, C34108G5t c34108G5t, Message message, ThreadKey threadKey, EnumC83273tb enumC83273tb, boolean z, boolean z2, boolean z3, boolean z4) {
        this.A03 = c34108G5t;
        this.A08 = z;
        this.A01 = fbUserSession;
        this.A05 = threadKey;
        this.A07 = z2;
        this.A0A = z3;
        this.A02 = c40991qj;
        this.A09 = z4;
        this.A00 = intent;
        this.A04 = message;
        this.A06 = enumC83273tb;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        if (!this.A08) {
            this.A03.A03.get();
            return;
        }
        C18960nH.A0Q("RemoteInputReplyIntentHandler", th, "Failed to send remote input reply");
        C34108G5t c34108G5t = this.A03;
        AbstractC165617oR.A1T(ECF.A10(c34108G5t.A09), 2132021675);
        c34108G5t.A03.get();
        ThreadKey threadKey = this.A05;
        if (this.A09) {
            ((C82823sl) c34108G5t.A04.get()).A0I(this.A04, threadKey, this.A06, "reply", false);
        }
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        if (!this.A08) {
            this.A03.A03.get();
            return;
        }
        boolean z = this.A07;
        if (!z) {
            AbstractC165617oR.A1T(ECF.A10(this.A03.A09), 2132021674);
        }
        ThreadKey threadKey = this.A05;
        if (threadKey.A15() || !this.A0A) {
            this.A02.A04(threadKey, AbstractC22353AkE.A0q(z));
        }
        C34108G5t c34108G5t = this.A03;
        c34108G5t.A03.get();
        if (this.A09) {
            String stringExtra = this.A00.getStringExtra("sender_id");
            C82823sl c82823sl = (C82823sl) c34108G5t.A04.get();
            Message message = this.A04;
            EnumC83273tb enumC83273tb = this.A06;
            c82823sl.A0I(message, threadKey, enumC83273tb, "reply", true);
            C5JT c5jt = (C5JT) c34108G5t.A05.get();
            if (enumC83273tb == EnumC83273tb.A2d) {
                if (stringExtra != null) {
                    C5JT.A02(threadKey, c5jt, "notification_reply_action_success", stringExtra);
                } else {
                    C5JT.A01(threadKey, c5jt, "notification_reply_action_success");
                }
            }
        }
    }
}
