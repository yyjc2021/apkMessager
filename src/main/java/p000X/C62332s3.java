package p000X;

import com.facebook.common.jniexecutors.NativeRunnable;
import com.facebook.common.jniexecutors.PooledNativeRunnable;

/* renamed from: X.2s3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C62332s3 extends C0NI {

    /* renamed from: $t */
    public final int f153$t;

    public C62332s3(int i) {
        this.f153$t = i;
    }

    @Override // p000X.C0LH
    public /* bridge */ /* synthetic */ Object AJB() {
        return this.f153$t != 0 ? new C51802Rf() : new PooledNativeRunnable(null);
    }

    @Override // p000X.C0NI, p000X.C0LH
    public /* bridge */ /* synthetic */ void Boy(Object obj) {
        if (this.f153$t == 0) {
            ((NativeRunnable) obj).mNativeExecutor = null;
        }
    }

    @Override // p000X.C0LH
    public /* bridge */ /* synthetic */ void COl(Object obj) {
        if (this.f153$t != 0) {
            C51802Rf c51802Rf = (C51802Rf) obj;
            if (c51802Rf != null) {
                c51802Rf.A05 = null;
                c51802Rf.A08 = false;
                c51802Rf.A02 = 0L;
                c51802Rf.A03 = 0L;
                c51802Rf.A04 = 0L;
                c51802Rf.A00 = -1;
                c51802Rf.A01 = -1;
                c51802Rf.A07.clear();
                c51802Rf.A06.clear();
                return;
            }
            C24750yX.A08();
        } else {
            NativeRunnable nativeRunnable = (NativeRunnable) obj;
            if (nativeRunnable != null) {
                nativeRunnable.mHybridData = null;
                return;
            }
            AnonymousClass066.A00(nativeRunnable);
        }
        throw C0RU.createAndThrow();
    }
}
