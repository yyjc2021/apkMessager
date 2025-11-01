package p000X;

import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.1vW */
/* loaded from: classes2.dex */
public final class C43421vW {
    public final C273418w A00 = C273518x.A00(68296);
    public final C0K4 A01 = AnonymousClass016.A01(C43431vX.A00);

    @NeverInline
    public static final C5Rt A00(FbUserSession fbUserSession, C43421vW c43421vW, ThreadKey threadKey) {
        return C5Rs.A00(new C61862rG(13, AbstractC29061Hl.A02(fbUserSession, 66234), threadKey), new C61792r9(c43421vW, 10));
    }

    public LiveData A01(FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(threadKey, 1);
        this.A00.A00.get();
        return C43331vN.A00(fbUserSession) ? new C145036po(fbUserSession, this, threadKey) : A00(fbUserSession, this, threadKey);
    }
}
