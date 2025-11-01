package p000X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.payments.auth.AuthenticationParams;
import com.google.common.base.Preconditions;

/* renamed from: X.Ncj */
/* loaded from: classes9.dex */
public final class C48887Ncj implements Observer {
    public final /* synthetic */ Fragment A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ AuthenticationParams A02;
    public final /* synthetic */ NLQ A03;
    public final /* synthetic */ OY7 A04;
    public final /* synthetic */ boolean A05;

    public C48887Ncj(Fragment fragment, FbUserSession fbUserSession, AuthenticationParams authenticationParams, NLQ nlq, OY7 oy7, boolean z) {
        this.A03 = nlq;
        this.A01 = fbUserSession;
        this.A00 = fragment;
        this.A02 = authenticationParams;
        this.A05 = z;
        this.A04 = oy7;
    }

    @Override // androidx.lifecycle.Observer
    public /* bridge */ /* synthetic */ void onChanged(Object obj) {
        NLQ nlq = this.A03;
        NLQ.A01(this.A00, null, NLQ.A00((MTW) obj, this.A02), nlq, this.A04, this.A05);
        LiveData liveData = nlq.A01;
        Preconditions.checkNotNull(liveData);
        liveData.removeObserver(this);
    }
}
