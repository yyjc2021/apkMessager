package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.60R, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C60R {
    public final InterfaceC162507iq A00;
    public final InterfaceC162507iq A01;
    public final C1277360a A02;

    public C60R(FbUserSession fbUserSession, Context context) {
        C23J c23j = new C23J(C60P.A07);
        C23J c23j2 = new C23J(C33901cz.A01);
        C60S c60s = new C60S(context, fbUserSession, c23j, c23j2);
        this.A00 = new C60Z(c23j);
        this.A01 = new C60Z(c23j2);
        this.A02 = new C1277360a(c60s);
    }
}
