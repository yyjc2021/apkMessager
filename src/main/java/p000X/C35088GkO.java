package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.selfremediation.block.user.BlockUserFragment;
import com.facebook.user.model.User;

/* renamed from: X.GkO */
/* loaded from: classes7.dex */
public final class C35088GkO implements InterfaceC75793dd {
    public final /* synthetic */ C0X0 A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ ThreadSummary A02;
    public final /* synthetic */ HPU A03;
    public final /* synthetic */ FNA A04;
    public final /* synthetic */ C34424GQq A05;
    public final /* synthetic */ User A06;

    public C35088GkO(C0X0 c0x0, FbUserSession fbUserSession, ThreadSummary threadSummary, HPU hpu, FNA fna, C34424GQq c34424GQq, User user) {
        this.A05 = c34424GQq;
        this.A01 = fbUserSession;
        this.A06 = user;
        this.A02 = threadSummary;
        this.A04 = fna;
        this.A03 = hpu;
        this.A00 = c0x0;
    }

    @Override // p000X.InterfaceC75793dd
    public final void CQL(User user) throws NumberFormatException {
        ThreadSummary threadSummary;
        FNA fna;
        HPU hpu;
        C0X0 c0x0;
        BlockUserFragment blockUserFragmentA00;
        C34424GQq c34424GQq = this.A05;
        FbUserSession fbUserSession = this.A01;
        User user2 = user;
        if (user != null) {
            threadSummary = this.A02;
            fna = this.A04;
            hpu = this.A03;
            c0x0 = this.A00;
            C24750yX.A0G(fna, 3);
            if (!C34424GQq.A02(threadSummary, c34424GQq, user)) {
                blockUserFragmentA00 = GGH.A00(threadSummary, fna, null, user);
                blockUserFragmentA00.A06 = hpu;
                blockUserFragmentA00.A0x(c0x0, "BlockUserFragment");
                return;
            }
            C34424GQq.A00(c0x0, fbUserSession, threadSummary, fna, null, c34424GQq, null, user2);
        }
        user2 = this.A06;
        threadSummary = this.A02;
        fna = this.A04;
        hpu = this.A03;
        c0x0 = this.A00;
        C24750yX.A0G(fna, 3);
        if (!C34424GQq.A02(threadSummary, c34424GQq, user2)) {
            blockUserFragmentA00 = GGH.A00(threadSummary, fna, null, user2);
            blockUserFragmentA00.A06 = hpu;
            blockUserFragmentA00.A0x(c0x0, "BlockUserFragment");
            return;
        }
        C34424GQq.A00(c0x0, fbUserSession, threadSummary, fna, null, c34424GQq, null, user2);
    }
}
