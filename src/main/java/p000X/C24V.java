package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import java.util.Set;

/* renamed from: X.24V */
/* loaded from: classes2.dex */
public final class C24V {
    public static C24V A04;
    public final FbUserSession A00;
    public final C24W A01;
    public final C06I A02;
    public final Set A03;

    public C24V(FbUserSession fbUserSession) {
        Set set = (Set) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 79);
        C06I c06i = (C06I) C272118f.A01(3);
        C24W c24w = (C24W) C272118f.A01(65678);
        this.A03 = set;
        this.A02 = c06i;
        this.A01 = c24w;
        A04 = this;
        this.A00 = fbUserSession;
    }
}
