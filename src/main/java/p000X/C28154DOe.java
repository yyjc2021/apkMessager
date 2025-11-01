package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.stickers.model.Sticker;

/* renamed from: X.DOe */
/* loaded from: classes6.dex */
public final class C28154DOe implements InterfaceC30115E9b {
    public final /* synthetic */ B51 A00;

    public C28154DOe(B51 b51) {
        this.A00 = b51;
    }

    @Override // p000X.InterfaceC30115E9b
    public void BvW(Sticker sticker) {
        C24750yX.A0G(sticker, 0);
        B51 b51 = this.A00;
        Context context = b51.getContext();
        if (context != null) {
            A6P a6p = (A6P) C28231Dh.A01(context, 69572);
            FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(b51.A0F);
            if (fbUserSessionA0C == null) {
                throw AnonymousClass001.A0O();
            }
            ThreadKey threadKey = (ThreadKey) b51.A0G.getValue();
            String str = sticker.A0D;
            C5QF c5qfA04 = A6P.A04(fbUserSessionA0C, threadKey, a6p);
            c5qfA04.A1w = str;
            B51.A03(b51, AbstractC93734aB.A0g(c5qfA04), "MONTAGE_STICKER_AVATAR_QUICK_REACTION");
        }
    }

    @Override // p000X.InterfaceC30115E9b
    public void CO4() {
    }
}
