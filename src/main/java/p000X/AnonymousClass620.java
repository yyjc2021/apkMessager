package p000X;

import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.620, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass620 extends AnonymousClass794 implements InterfaceC165477o2 {
    public static final AnonymousClass289 A03;
    public final C273418w A00;
    public final ThreadKey A01;
    public final QF6 A02;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A03 = new AnonymousClass289(C73L.class, "MessageAsPageComposerDataSource");
    }

    public AnonymousClass620(FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = threadKey;
        this.A00 = AbstractC29061Hl.A02(fbUserSession, 147589);
        this.A02 = new QF6(this);
    }

    @Override // p000X.InterfaceC165477o2
    public AnonymousClass289 Auy() {
        return A03;
    }
}
