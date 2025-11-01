package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.blocking.params.BlockUnblockParams;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.selfremediation.block.user.BlockUserFragment;
import com.facebook.messaging.wellbeing.selfremediation.block.user.BlockUserPersistingState;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import java.util.HashSet;

/* renamed from: X.Gjz, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35068Gjz implements U9U {
    public final /* synthetic */ C0X0 A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ BlockUnblockParams A02;
    public final /* synthetic */ ThreadSummary A03;
    public final /* synthetic */ FNA A04;
    public final /* synthetic */ C34424GQq A05;

    public C35068Gjz(C0X0 c0x0, FbUserSession fbUserSession, BlockUnblockParams blockUnblockParams, ThreadSummary threadSummary, FNA fna, C34424GQq c34424GQq) {
        this.A02 = blockUnblockParams;
        this.A03 = threadSummary;
        this.A04 = fna;
        this.A00 = c0x0;
        this.A05 = c34424GQq;
        this.A01 = fbUserSession;
    }

    @Override // p000X.U9U
    public void onFailure(Throwable th) {
    }

    @Override // p000X.U9U
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws NumberFormatException {
        User user = (User) obj;
        C24750yX.A0G(user, 0);
        C34424GQq c34424GQq = this.A05;
        FbUserSession fbUserSession = this.A01;
        ThreadSummary threadSummary = this.A03;
        if (C34424GQq.A02(threadSummary, c34424GQq, user)) {
            C34424GQq.A00(this.A00, fbUserSession, threadSummary, this.A04, null, c34424GQq, null, user);
            return;
        }
        BlockUnblockParams blockUnblockParams = this.A02;
        FNA fna = this.A04;
        C24750yX.A0H(blockUnblockParams, 0, fna);
        Bundle bundleA0G = C18N.A0G();
        HashSet hashSetA0x = AnonymousClass001.A0x();
        UserKey userKey = blockUnblockParams.A00;
        C2N6.A07(userKey, "userKey");
        String str = blockUnblockParams.A02;
        C2N6.A07(str, "userName");
        String str2 = blockUnblockParams.A01;
        C2N6.A07(str2, "userDisplayOrFullName");
        bundleA0G.putParcelable("saved_presenter_state", new BlockUserPersistingState(null, threadSummary, fna, null, userKey, null, str2, str, AbstractC93764aE.A0e("entryPoint", hashSetA0x, hashSetA0x), true, false, false));
        bundleA0G.putParcelable("color_scheme", null);
        BlockUserFragment blockUserFragment = new BlockUserFragment();
        blockUserFragment.setArguments(bundleA0G);
        blockUserFragment.A0x(this.A00, "BlockUserFragment");
    }
}
