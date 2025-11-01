package p000X;

import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.6Ts, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C134706Ts implements U89 {
    public final C273418w A00 = C273518x.A00(3);
    public final Fragment A01;
    public final FbUserSession A02;
    public final InterfaceC164467mE A03;

    public C134706Ts(Fragment fragment, FbUserSession fbUserSession, InterfaceC164467mE interfaceC164467mE) {
        this.A02 = fbUserSession;
        this.A03 = interfaceC164467mE;
        this.A01 = fragment;
    }

    @Override // p000X.U89
    public void BdK(Intent intent) {
        AbstractC93754aD.A0c(this.A00).A0B(this.A03.getContext(), intent);
    }
}
