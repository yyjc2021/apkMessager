package p000X;

import android.content.Context;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.publicchats.broadcastchats.join.DiscoverablePublicBroadcastChatJoinNuxFragment;

/* renamed from: X.DaM, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28429DaM implements InterfaceC30531Og {
    public final Context A00;
    public final ThreadKey A01;
    public final InterfaceC90084Ig A02;

    public C28429DaM(Context context, ThreadKey threadKey, InterfaceC90084Ig interfaceC90084Ig) {
        C18Q.A0W(context, threadKey, interfaceC90084Ig);
        this.A00 = context;
        this.A01 = threadKey;
        this.A02 = interfaceC90084Ig;
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0I(interfaceC872644c, str);
        if (!AbstractC22353AkE.A1b(str)) {
            throw C18P.A0c(str);
        }
        C0X0 c0x0BjJ = this.A02.BjJ();
        if (c0x0BjJ != null) {
            C27777D3q c27777D3q = DiscoverablePublicBroadcastChatJoinNuxFragment.A02;
            C27777D3q.A00(c0x0BjJ);
        }
    }
}
