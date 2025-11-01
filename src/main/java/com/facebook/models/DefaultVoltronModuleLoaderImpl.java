package com.facebook.models;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import dalvik.annotation.optimization.NeverInline;
import p000X.AOE;
import p000X.AbstractC165597oP;
import p000X.AnonymousClass001;
import p000X.C02P;
import p000X.C02S;
import p000X.C0M4;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C1BN;
import p000X.C20050pB;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C2AA;
import p000X.C48618NCq;
import p000X.EnumC60882pR;
import p000X.InterfaceC163797l3;

/* loaded from: classes4.dex */
public class DefaultVoltronModuleLoaderImpl implements InterfaceC163797l3 {
    public final C0M4 mFbAppType = new C271818c(131140);
    public final C0M4 mPytorchVoltronModuleLoader = new C271918d(131787);
    public final C0M4 mBackgroundExecutor = new C271818c(16437);

    @NeverInline
    public DefaultVoltronModuleLoaderImpl() {
    }

    @Override // p000X.InterfaceC163797l3
    public ListenableFuture loadModule() {
        SettableFuture settableFutureA0f = C18N.A0f();
        FbUserSession fbUserSessionA01 = C1BN.A01();
        return C2AA.A00(new AOE(3, fbUserSessionA01, this, settableFutureA0f), C48618NCq.A00((C48618NCq) this.mPytorchVoltronModuleLoader.get(), EnumC60882pR.A02, AnonymousClass001.A0t()), C18N.A14(this.mBackgroundExecutor));
    }

    @Override // p000X.InterfaceC163797l3
    public boolean requireLoad() {
        if (((C02S) this.mFbAppType.get()).A02 == C02P.A0Q) {
            return true;
        }
        C1BN.A0B();
        try {
            C20050pB.loadLibrary("dynamic_pytorch_impl", 16);
            return false;
        } catch (Throwable th) {
            C18960nH.A0J("DefaultVoltronModuleLoaderImpl", AbstractC165597oP.A00(70), th);
            return false;
        }
    }
}
