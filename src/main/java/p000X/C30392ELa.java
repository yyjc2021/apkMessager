package p000X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.ELa */
/* loaded from: classes7.dex */
public final class C30392ELa {
    public final C273418w A00;
    public final C273418w A01;

    public C30392ELa(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 100308);
        this.A00 = AbstractC29061Hl.A02(fbUserSession, 100311);
    }

    public final LiveData A00(long j) {
        return ((C32922Fet) C273418w.A0D(this.A00)).A00(j);
    }

    public LiveData A01(ThreadKey threadKey) {
        return ((C32922Fet) C273418w.A0D(this.A00)).A00(threadKey.A0w());
    }

    public final ELZ A02(LifecycleOwner lifecycleOwner, long j) {
        C30396ELf c30396ELf = (C30396ELf) C273418w.A0D(this.A01);
        Lifecycle lifecycle = lifecycleOwner != null ? lifecycleOwner.getLifecycle() : C2BG.A00;
        C24750yX.A0G(lifecycle, 1);
        return new ELZ(lifecycle, c30396ELf.A00, j);
    }
}
