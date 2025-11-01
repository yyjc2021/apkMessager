package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.8Kh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C176188Kh extends AbstractC191338zW {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C188478uY A07;
    public final Context A08;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C176188Kh(Context context, FbUserSession fbUserSession, String str) {
        super(str);
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(context, 2);
        this.A00 = fbUserSession;
        this.A08 = context;
        this.A07 = new C188478uY(this, 3);
        this.A05 = AbstractC29061Hl.A00(context, fbUserSession, 68177);
        this.A06 = C273318u.A01(context, 66460);
        this.A01 = C273318u.A01(context, 68437);
        this.A03 = C273318u.A01(context, 69531);
        this.A04 = AbstractC29061Hl.A00(context, fbUserSession, 68132);
        this.A02 = AbstractC29061Hl.A00(context, fbUserSession, 65971);
    }
}
