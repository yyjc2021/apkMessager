package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.base.Function;

/* renamed from: X.KIz, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42727KIz implements Function {
    public final FbUserSession A00;
    public final C40825JUc A01;
    public final /* synthetic */ JTO A02;

    public C42727KIz(FbUserSession fbUserSession, JTO jto, C40825JUc c40825JUc) {
        this.A02 = jto;
        this.A00 = fbUserSession;
        this.A01 = c40825JUc;
    }

    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        return JTO.A00((Uri) obj, this.A00, this.A02, this.A01, null);
    }
}
