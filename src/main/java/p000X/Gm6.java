package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class Gm6 implements InterfaceC36295HMw {
    public final /* synthetic */ F2m A00;
    public final /* synthetic */ UserKey A01;

    public Gm6(F2m f2m, UserKey userKey) {
        this.A00 = f2m;
        this.A01 = userKey;
    }

    @Override // p000X.InterfaceC36295HMw
    public void CZh(ThreadKey threadKey) {
        F2m f2m = this.A00;
        F2m.A0D(threadKey, f2m, ImmutableList.m411of((Object) this.A01.f3830id), false, true);
        f2m.A1b(threadKey, false);
    }
}
