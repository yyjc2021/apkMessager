package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.7L9, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7L9 extends AbstractC1518678r {
    public Uri A00;
    public String A01;

    @Override // p000X.InterfaceC164787ml
    public int BK5() {
        return 2132025196;
    }

    @Override // p000X.InterfaceC164787ml
    public String BLV() {
        String str = this.A01;
        return str == null ? "NONE" : str;
    }

    @Override // p000X.InterfaceC164787ml
    public void Cgy(FbUserSession fbUserSession, Context context) {
        Uri uri = this.A00;
        if (uri != null) {
            AbstractC10200Or.A01(context, AbstractC93734aB.A0D(uri));
        }
    }
}
