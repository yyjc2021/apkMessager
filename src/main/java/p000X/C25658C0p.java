package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.C0p */
/* loaded from: classes6.dex */
public final class C25658C0p extends AbstractC26080CQx {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ E9I A01;
    public final /* synthetic */ CXX A02;
    public final /* synthetic */ String A03;

    public C25658C0p(FbUserSession fbUserSession, E9I e9i, CXX cxx, String str, String str2) {
        this.A03 = str;
        this.A02 = cxx;
        this.A00 = fbUserSession;
        this.A01 = e9i;
        AbstractC22357AkI.A1P(str2);
        super.A00 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
