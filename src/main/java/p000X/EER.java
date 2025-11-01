package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import java.util.Arrays;

/* loaded from: classes7.dex */
public final class EER {
    public final int A00;
    public final Uri A01;
    public final FbUserSession A02;
    public final String A03;

    public EER(Uri uri, FbUserSession fbUserSession, String str, int i) {
        this.A03 = str;
        this.A01 = uri;
        this.A02 = fbUserSession;
        this.A00 = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0020, code lost:
    
        if (r1.equals(r0) == false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof EER)) {
                EER eer = (EER) obj;
                if (C24750yX.areEqual(this.A03, eer.A03)) {
                    Uri uri = this.A01;
                    Uri uri2 = eer.A01;
                    if (uri == null) {
                        if (uri2 != null) {
                            return false;
                        }
                    }
                    FbUserSession fbUserSession = this.A02;
                    FbUserSession fbUserSession2 = eer.A02;
                    if (fbUserSession != null) {
                        if (!fbUserSession.equals(fbUserSession2)) {
                            return false;
                        }
                    } else if (fbUserSession2 != null) {
                        return false;
                    }
                    if (this.A00 != eer.A00) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A03, this.A01, this.A02, Integer.valueOf(this.A00), null, getClass()});
    }
}
