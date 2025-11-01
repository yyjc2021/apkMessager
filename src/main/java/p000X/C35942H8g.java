package p000X;

import android.content.Intent;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.H8g, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35942H8g implements C4LW {
    public final /* synthetic */ Intent A00;
    public final /* synthetic */ C40991qj A01;
    public final /* synthetic */ C32946Ffl A02;
    public final /* synthetic */ Message A03;
    public final /* synthetic */ ThreadKey A04;
    public final /* synthetic */ EnumC83273tb A05;
    public final /* synthetic */ boolean A06;
    public final /* synthetic */ boolean A07;

    public C35942H8g(Intent intent, C40991qj c40991qj, C32946Ffl c32946Ffl, Message message, ThreadKey threadKey, EnumC83273tb enumC83273tb, boolean z, boolean z2) {
        this.A02 = c32946Ffl;
        this.A06 = z;
        this.A04 = threadKey;
        this.A01 = c40991qj;
        this.A07 = z2;
        this.A00 = intent;
        this.A03 = message;
        this.A05 = enumC83273tb;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        C18960nH.A0Q("LikeIntentHandler", th, "Failed to send like");
        C32946Ffl c32946Ffl = this.A02;
        AbstractC165617oR.A1T(ECF.A10(c32946Ffl.A07), 2132024688);
        if (this.A07) {
            ((C82823sl) c32946Ffl.A02.get()).A0I(this.A03, this.A04, this.A05, "like", false);
        }
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        boolean z = this.A06;
        if (!z) {
            AbstractC165617oR.A1T(ECF.A10(this.A02.A07), 2132024687);
        }
        ThreadKey threadKey = this.A04;
        if (threadKey.A15()) {
            this.A01.A04(threadKey, AbstractC22353AkE.A0q(z));
        }
        if (this.A07) {
            String stringExtra = this.A00.getStringExtra("sender_id");
            C32946Ffl c32946Ffl = this.A02;
            C82823sl c82823sl = (C82823sl) c32946Ffl.A02.get();
            Message message = this.A03;
            EnumC83273tb enumC83273tb = this.A05;
            c82823sl.A0I(message, threadKey, enumC83273tb, "like", true);
            C5JT c5jt = (C5JT) c32946Ffl.A03.get();
            if (enumC83273tb == EnumC83273tb.A2d) {
                if (stringExtra != null) {
                    C5JT.A02(threadKey, c5jt, "notification_like_action_success", stringExtra);
                } else {
                    C5JT.A01(threadKey, c5jt, "notification_like_action_success");
                }
            }
        }
    }
}
