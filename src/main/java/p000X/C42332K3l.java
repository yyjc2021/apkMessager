package p000X;

import com.facebook.locationsharing.core.models.LiveLocationSession;
import com.google.common.collect.ImmutableCollection;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.K3l, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42332K3l implements HRT, InterfaceC36417HRx {

    /* renamed from: $t */
    public final int f2357$t;
    public final Object A00;
    public final Object A01;
    public final String A02;

    public C42332K3l(C38823Iad c38823Iad, SettableFuture settableFuture, String str, int i) {
        this.f2357$t = i;
        this.A00 = c38823Iad;
        this.A02 = str;
        this.A01 = settableFuture;
    }

    @Override // p000X.HRT
    public void onError(Throwable th) {
        if (this.f2357$t != 0) {
            C18960nH.A0R("ShareLocationRequestHandler", th, "Error checking existing live location sessions");
            ((AbstractC62992t9) this.A01).set(C18N.A0g());
        } else {
            C18960nH.A0R("ShareLocationRequestHandler", th, "Error finding active live location session");
            ((AbstractC62992t9) this.A01).setException(th);
        }
    }

    @Override // p000X.InterfaceC36417HRx
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        LiveLocationSession liveLocationSession;
        boolean z;
        int i = this.f2357$t;
        C4GG it = ((ImmutableCollection) obj).iterator();
        if (i == 0) {
            while (true) {
                if (!it.hasNext()) {
                    liveLocationSession = null;
                    break;
                }
                liveLocationSession = (LiveLocationSession) it.next();
                if (this.A02.equals(liveLocationSession.A05) && JDI.A00(liveLocationSession)) {
                    break;
                }
            }
            ((AbstractC62992t9) this.A01).set(liveLocationSession);
            return;
        }
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            LiveLocationSession liveLocationSession2 = (LiveLocationSession) it.next();
            if (this.A02.equals(liveLocationSession2.A05) && JDI.A00(liveLocationSession2)) {
                z = true;
                break;
            }
        }
        ((AbstractC62992t9) this.A01).set(Boolean.valueOf(z));
    }
}
