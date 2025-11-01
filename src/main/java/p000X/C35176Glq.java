package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.wellbeing.selfremediation.block.user.BlockUserFragment;

/* renamed from: X.Glq, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35176Glq implements E9X {
    public final /* synthetic */ BlockUserFragment A00;

    public C35176Glq(BlockUserFragment blockUserFragment) {
        this.A00 = blockUserFragment;
    }

    @Override // p000X.E9X
    public void Bzl() {
        BlockUserFragment blockUserFragment = this.A00;
        C34217GDa c34217GDa = blockUserFragment.A02;
        String str = "upsellAfterBlockHandler";
        if (c34217GDa != null) {
            FbUserSession fbUserSession = blockUserFragment.A00;
            if (fbUserSession != null) {
                c34217GDa.A01(fbUserSession);
                return;
            }
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.E9X
    public void CPS() {
        BlockUserFragment blockUserFragment = this.A00;
        C34217GDa c34217GDa = blockUserFragment.A02;
        String str = "upsellAfterBlockHandler";
        if (c34217GDa != null) {
            FbUserSession fbUserSession = blockUserFragment.A00;
            if (fbUserSession != null) {
                c34217GDa.A02(fbUserSession);
                return;
            }
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
