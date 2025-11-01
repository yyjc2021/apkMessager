package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.AFk, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21281AFk implements InterfaceC162707jE {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C6BA A01;
    public final /* synthetic */ C148256vi A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ boolean A04;

    public C21281AFk(FbUserSession fbUserSession, C6BA c6ba, C148256vi c148256vi, String str, boolean z) {
        this.A01 = c6ba;
        this.A03 = str;
        this.A04 = z;
        this.A02 = c148256vi;
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC162707jE
    public /* bridge */ /* synthetic */ Object get() {
        C6BA c6ba = this.A01;
        String strA18 = AbstractC165607oQ.A18(c6ba, this.A03);
        boolean z = this.A04;
        C148256vi c148256vi = this.A02;
        FbUserSession fbUserSession = this.A00;
        try {
            Uri uriA04 = C0C4.A04(strA18);
            if (uriA04 != null) {
                if (z) {
                    C148256vi.A01(uriA04, c148256vi);
                    c148256vi.A08 = true;
                } else {
                    C148256vi.A00(uriA04, fbUserSession, c6ba, c148256vi, false);
                }
            }
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        return C0Es.A00;
    }
}
