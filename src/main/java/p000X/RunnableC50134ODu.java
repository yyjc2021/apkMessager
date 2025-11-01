package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableSet;

/* renamed from: X.ODu */
/* loaded from: classes9.dex */
public final class RunnableC50134ODu implements Runnable {
    public static final String __redex_internal_original_name = "FamilyDeviceIdChangedTokenRefresher$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ Ny0 A01;
    public final /* synthetic */ ImmutableSet A02;

    public RunnableC50134ODu(FbUserSession fbUserSession, Ny0 ny0, ImmutableSet immutableSet) {
        this.A01 = ny0;
        this.A00 = fbUserSession;
        this.A02 = immutableSet;
    }

    @Override // java.lang.Runnable
    public void run() {
        Ny0 ny0 = this.A01;
        ((C273618z) ny0.A00.get()).A02();
        Ny0.A00(this.A00, ny0, this.A02);
    }
}
