package p000X;

import android.content.ContentResolver;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;

/* renamed from: X.FdW */
/* loaded from: classes7.dex */
public final class C32859FdW {
    public FbUserSession A00;
    public C0M4 A01;

    public void A00() {
        if (((ContentResolver) C28231Dh.A01(FbInjector.A00(), 131205)).delete(((C32792Fby) C1C7.A04(this.A00, 99408)).A02, null, null) < 0) {
            throw AnonymousClass001.A0T("Failed to delete threads database");
        }
    }
}
