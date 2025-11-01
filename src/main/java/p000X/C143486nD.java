package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.ExecutorService;

/* renamed from: X.6nD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C143486nD {
    public ImmutableList A00;
    public final Context A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final ExecutorService A04;

    public C143486nD(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A02 = fbUserSession;
        this.A03 = C273518x.A00(16963);
        this.A04 = (ExecutorService) C272118f.A01(16421);
        this.A01 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
    }
}
