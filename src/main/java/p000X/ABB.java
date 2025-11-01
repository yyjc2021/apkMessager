package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes5.dex */
public final class ABB implements L0J {
    public static final String __redex_internal_original_name = "AiSearchUrlHandler$launchUriWithZeroRating$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ Uri A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ C187228rQ A03;
    public final /* synthetic */ InterfaceC15950gF A04;

    public ABB(Context context, Uri uri, FbUserSession fbUserSession, C187228rQ c187228rQ, InterfaceC15950gF interfaceC15950gF) {
        this.A00 = context;
        this.A02 = fbUserSession;
        this.A01 = uri;
        this.A03 = c187228rQ;
        this.A04 = interfaceC15950gF;
    }

    @Override // p000X.L0J
    public void Bt5() {
    }

    @Override // p000X.L0J
    public void BxF(Object obj) {
        Context context = this.A00;
        FbUserSession fbUserSession = this.A02;
        Uri uri = this.A01;
        C187228rQ c187228rQ = this.A03;
        if (this.A04.Bd4(context, uri)) {
            return;
        }
        c187228rQ.A02(context, uri, fbUserSession);
    }
}
