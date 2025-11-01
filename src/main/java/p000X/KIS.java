package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;

/* loaded from: classes8.dex */
public final class KIS implements L6W {
    public final C0M4 A01 = C271818c.A00(67099);
    public final C0M4 A00 = C271918d.A00(115231);

    @Override // p000X.L6W
    public boolean ADb(Uri uri, FbUserSession fbUserSession) {
        this.A01.get();
        return ((L6W) this.A00.get()).ADb(uri, fbUserSession);
    }

    @Override // p000X.InterfaceC89504Fm
    public boolean CQz(FbUserSession fbUserSession, ImmutableList immutableList) {
        this.A01.get();
        return ((InterfaceC89504Fm) this.A00.get()).CQz(fbUserSession, immutableList);
    }

    @Override // p000X.L6W
    public JSE Csr(Uri uri) {
        this.A01.get();
        return ((L6W) this.A00.get()).Csr(uri);
    }

    @Override // p000X.L6W
    public JSE Css(String str) {
        this.A01.get();
        return ((L6W) this.A00.get()).Css(str);
    }
}
