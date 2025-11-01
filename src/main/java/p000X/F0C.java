package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes7.dex */
public final class F0C extends AbstractC23113AxP {
    public long A00;
    public long A01;
    public Context A02;
    public FbUserSession A03;
    public C273418w A04;
    public InterfaceC76223ei A05;

    @Override // androidx.lifecycle.LiveData
    public void onActive() {
        AbstractC45281yp.A00(this.A05, (C4GJ) AbstractC29061Hl.A04(this.A02, this.A03, 16585));
    }

    @Override // androidx.lifecycle.LiveData
    public void onInactive() {
        AbstractC45281yp.A01(this.A05, (C4GJ) AbstractC29061Hl.A04(this.A02, this.A03, 16585));
    }
}
