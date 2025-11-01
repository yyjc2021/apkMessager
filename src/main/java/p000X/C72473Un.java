package p000X;

import com.google.android.gms.common.ConnectionResult;

/* renamed from: X.3Un, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C72473Un implements C4ES {
    public final /* synthetic */ C4LL A00;

    public C72473Un(C4LL c4ll) {
        this.A00 = c4ll;
    }

    @Override // p000X.C4ES
    public final void CPU(ConnectionResult connectionResult) {
        if (connectionResult.A01 == 0) {
            C4LL c4ll = this.A00;
            c4ll.B9V(null, ((AbstractC63342tl) c4ll).A01);
        } else {
            AnonymousClass487 anonymousClass487 = this.A00.A0I;
            if (anonymousClass487 != null) {
                ((C35041fE) anonymousClass487).A00.Bxa(connectionResult);
            }
        }
    }
}
