package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessageRepliedTo;
import redex.C$StoreFenceHelper;

/* renamed from: X.6Wl */
/* loaded from: classes4.dex */
public final class C135406Wl {
    public C135416Wm A00;
    public C97E A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final Context A05;

    public C135406Wl() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A05 = contextA00;
        this.A04 = C273318u.A00(69122);
        this.A03 = C27791Ba.A00(contextA00, 68369);
        this.A02 = C27791Ba.A00(contextA00, 68367);
        this.A00 = C135416Wm.A01;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C181488gO A00(FbUserSession fbUserSession, C181488gO c181488gO) {
        Message message;
        String str;
        String str2;
        C24750yX.A0G(fbUserSession, 1);
        if (((C182088hX) C273418w.A0D(this.A02)).A01(fbUserSession, c181488gO, null) && (str = (message = c181488gO.A03).A1f) != null) {
            boolean zContains = this.A00.A00.contains(str);
            C8YU c8yu = c181488gO.A04;
            C183788kq c183788kq = (C183788kq) c8yu.A00(C183788kq.class);
            if (c183788kq != null) {
                int i = !c183788kq.A02 ? 0 : 1;
                boolean zA1U = AbstractC93754aD.A1U(zContains ? 1 : 0, i);
                MessageRepliedTo messageRepliedTo = message.A0G;
                boolean z = messageRepliedTo != null && (((str2 = messageRepliedTo.A09) != null && this.A00.A00.contains(str2)) || !messageRepliedTo.A0F);
                C183788kq c183788kq2 = (C183788kq) c8yu.A00(C183788kq.class);
                if (c183788kq2 != null) {
                    boolean z2 = c183788kq2.A01;
                    boolean z3 = z != z2;
                    if (zA1U || z3) {
                        C183788kq c183788kq3 = new C183788kq();
                        c183788kq3.A00 = str;
                        c183788kq3.A02 = zContains;
                        c183788kq3.A01 = z;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return AbstractC93764aE.A0J(c183788kq3, c8yu, c181488gO);
                    }
                }
            }
        }
        return c181488gO;
    }
}
