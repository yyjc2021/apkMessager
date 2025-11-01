package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import java.io.File;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class KHI implements InterfaceC55815RqB {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C41996JtR A02;
    public final /* synthetic */ File A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ Function1 A05;
    public final /* synthetic */ boolean A06;

    public KHI(Context context, FbUserSession fbUserSession, C41996JtR c41996JtR, File file, String str, Function1 function1, boolean z) {
        this.A03 = file;
        this.A02 = c41996JtR;
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A04 = str;
        this.A06 = z;
        this.A05 = function1;
    }

    @Override // p000X.InterfaceC55815RqB
    public void CRK(Uri uri) {
        if (!this.A06) {
            ((EEN) C273418w.A0D(this.A02.A03)).A00(this.A00, 2132035238);
        }
        this.A05.invoke(AbstractC93754aD.A0y("reason for failure", AnonymousClass001.A0Z(uri, "Unable to save file for uri: ", AnonymousClass001.A0k()), C18N.A17("save result", "false")));
    }

    @Override // p000X.InterfaceC55815RqB
    public void CRL(Uri uri) throws Exception {
        L9Q l9q = new L9Q(this.A03, true);
        C41996JtR c41996JtR = this.A02;
        FbUserSession fbUserSession = this.A01;
        C41996JtR.A00(this.A00, uri, fbUserSession, l9q, c41996JtR, this.A04, this.A05, this.A06, true);
    }
}
