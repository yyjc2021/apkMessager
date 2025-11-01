package p000X;

import android.content.Context;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.inject.FbInjector;

/* renamed from: X.4gW */
/* loaded from: classes4.dex */
public final class C97004gW implements C45X, CallerContextable {
    public static final String __redex_internal_original_name = "VideoServiceAppStateListener";
    public Context A00;
    public final C0M4 A01 = C271818c.A00(147528);
    public final C0M4 A02;
    public final C0M4 A03;

    public C97004gW() {
        Context contextA00 = FbInjector.A00();
        this.A00 = contextA00;
        this.A03 = new C27801Bb(contextA00, 65619);
        this.A02 = AbstractC93744aC.A0G();
    }

    @Override // p000X.C45X
    public String BEC() {
        return __redex_internal_original_name;
    }

    @Override // p000X.C45X
    public void init() {
        int iA03 = C0DX.A03(-1586201346);
        C1Dq.A01(C1Dq.A00(this.A03.get()), new C187698sN(C1BN.A01(), this, 4), "com.facebook.common.appstate.AppStateManager.USER_ENTERED_APP");
        C0DX.A09(-2083520092, iA03);
    }
}
