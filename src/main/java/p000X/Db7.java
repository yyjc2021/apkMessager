package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.reactions.model.Reaction;

/* loaded from: classes6.dex */
public final class Db7 implements InterfaceC22056Aes {
    public final /* synthetic */ C24762Bl1 A00;
    public final /* synthetic */ C48363N0d A01;
    public final /* synthetic */ C51S A02;
    public final /* synthetic */ String A03;

    public Db7(C24762Bl1 c24762Bl1, C48363N0d c48363N0d, C51S c51s, String str) {
        this.A00 = c24762Bl1;
        this.A02 = c51s;
        this.A01 = c48363N0d;
        this.A03 = str;
    }

    @Override // p000X.InterfaceC22056Aes
    public void CNu(Reaction reaction) {
        Long l;
        C24750yX.A0G(reaction, 0);
        C24762Bl1 c24762Bl1 = this.A00;
        Long l2 = c24762Bl1.A05;
        if (l2 == null || (l = c24762Bl1.A04) == null) {
            return;
        }
        ThreadKey threadKeyA02 = this.A02.A02(l2.longValue());
        if (threadKeyA02 == null) {
            throw AnonymousClass001.A0O();
        }
        this.A01.A01(threadKeyA02, reaction.A01, this.A03, l.longValue());
    }
}
