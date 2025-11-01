package p000X;

import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.5Rq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C113035Rq extends MutableLiveData implements CallerContextable {
    public static final String __redex_internal_original_name = "ThreadSummaryResource";
    public Context A00;
    public Context A01;
    public FbUserSession A02;
    public C4EB A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public ThreadKey A07;
    public boolean A08;

    public final void A00() {
        if (this.A08) {
            return;
        }
        this.A08 = true;
        C113085Ry c113085RyA02 = ((C5Rw) this.A06.A00.get()).A02(this.A07);
        c113085RyA02.A02 = true;
        c113085RyA02.A01 = CallerContext.A06(C113035Rq.class);
        c113085RyA02.A03(new C8s4(this, 2));
    }

    @Override // androidx.lifecycle.LiveData
    public void onActive() {
        this.A03.Cm1();
        A00();
    }

    @Override // androidx.lifecycle.LiveData
    public void onInactive() {
        this.A03.DGl();
    }
}
