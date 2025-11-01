package p000X;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.KIb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42707KIb implements C4H9, InterfaceC881648u {
    public L7H A00;
    public final SettableFuture A01 = C18N.A0f();

    @Override // p000X.C44r
    public void BxP(Bundle bundle) {
        L7H l7h;
        SettableFuture settableFuture = this.A01;
        if (!settableFuture.isDone() && (l7h = this.A00) != null) {
            settableFuture.set(l7h);
        }
        this.A00 = null;
    }

    @Override // p000X.C4F5
    public void Bxa(ConnectionResult connectionResult) {
        this.A00 = null;
        SettableFuture settableFuture = this.A01;
        if (settableFuture.isDone()) {
            return;
        }
        settableFuture.setException(AbstractC10760Rg.A06("onConnectionFailed: ", connectionResult.toString()));
    }

    @Override // p000X.C44r
    public void Bxf(int i) {
        this.A00 = null;
        SettableFuture settableFuture = this.A01;
        if (settableFuture.isDone()) {
            return;
        }
        settableFuture.setException(AnonymousClass001.A0T(AbstractC10760Rg.A0V("onConnectionSuspended: ", i)));
    }
}
