package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.3Iq, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3Iq {
    public View A00;
    public ThreadKey A01;
    public C53434QHd A02;
    public final Context A03;
    public final AbstractC90674Kz A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C1731786q A0B;
    public final C0K4 A0C;
    public final C0K4 A0D;
    public final FbUserSession A0E;

    public C3Iq(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, C1731786q c1731786q) {
        this.A0E = fbUserSession;
        this.A03 = context;
        this.A04 = abstractC90674Kz;
        this.A0B = c1731786q;
        Integer num = C0RG.A0C;
        this.A0D = AnonymousClass016.A00(num, new C22382Aki(this, 45));
        this.A08 = C273318u.A01(context, 49373);
        this.A0C = AnonymousClass016.A00(num, new C22382Aki(this, 44));
        this.A05 = C273518x.A00(67762);
        this.A06 = C273518x.A00(67779);
        this.A0A = C273318u.A01(context, 82937);
        this.A09 = C273518x.A00(82938);
        this.A07 = C273318u.A01(context, 66203);
    }
}
