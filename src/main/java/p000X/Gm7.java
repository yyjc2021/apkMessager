package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;

/* loaded from: classes7.dex */
public final class Gm7 implements InterfaceC36295HMw {
    public final /* synthetic */ F2m A00;
    public final /* synthetic */ User A01;
    public final /* synthetic */ boolean A02;
    public final /* synthetic */ boolean A03;
    public final /* synthetic */ boolean A04;

    public Gm7(F2m f2m, User user, boolean z, boolean z2, boolean z3) {
        this.A00 = f2m;
        this.A01 = user;
        this.A04 = z;
        this.A02 = z2;
        this.A03 = z3;
    }

    @Override // p000X.InterfaceC36295HMw
    public void CZh(ThreadKey threadKey) {
        F2m.A0B(threadKey, this.A00, this.A01, this.A04, this.A02, this.A03);
    }
}
