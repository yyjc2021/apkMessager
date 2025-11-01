package p000X;

import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.EOg, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30458EOg extends MutableLiveData {
    public long A00;
    public long A01;
    public Context A02;
    public FbUserSession A03;
    public C273418w A04;
    public C273418w A05;
    public InterfaceC76223ei A06;
    public Integer A07;
    public boolean A08;

    @Override // androidx.lifecycle.LiveData
    public void onActive() {
        AbstractC45281yp.A00(this.A06, (C4GJ) AbstractC29061Hl.A04(this.A02, this.A03, 16585));
    }

    @Override // androidx.lifecycle.LiveData
    public void onInactive() {
        AbstractC45281yp.A01(this.A06, (C4GJ) AbstractC29061Hl.A04(this.A02, this.A03, 16585));
    }
}
