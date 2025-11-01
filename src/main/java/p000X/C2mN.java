package p000X;

import com.facebook.jni.HybridData;
import com.facebook.tigon.appnetsessionid.SessionIdGenerator;
import com.facebook.tigon.interceptors.appnetsessionid.AppNetSessionIdInterceptor;

/* renamed from: X.2mN */
/* loaded from: classes2.dex */
public final class C2mN {
    private final HybridData initHybrid(SessionIdGenerator sessionIdGenerator, boolean z, boolean z2, boolean z3) {
        return AppNetSessionIdInterceptor.initHybrid(sessionIdGenerator, z, z2, z3);
    }
}
