package p000X;

import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import java.lang.ref.WeakReference;

/* renamed from: X.6uP */
/* loaded from: classes4.dex */
public final class C147536uP extends AnonymousClass799 {
    public final WeakReference A00;
    public final FbUserSession A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C147536uP(FbUserSession fbUserSession, C147526uN c147526uN) {
        super(c147526uN);
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
        Fragment fragment = c147526uN.A02;
        if (fragment == null) {
            throw AnonymousClass001.A0O();
        }
        this.A00 = new WeakReference(fragment);
    }
}
