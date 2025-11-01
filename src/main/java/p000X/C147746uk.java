package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;

/* renamed from: X.6uk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C147746uk implements C4EX, CallerContextable {
    public static final String __redex_internal_original_name = "StickerPackMetadataLoader";
    public C475727j A00;
    public C4G2 A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04 = C273518x.A00(16398);

    public C147746uk(FbUserSession fbUserSession, Context context) {
        this.A02 = fbUserSession;
        this.A03 = C273318u.A01(context, 65947);
    }

    @Override // p000X.C4EX
    public void AEA() {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C4EX
    public void Cwp(C4G2 c4g2) {
        this.A01 = c4g2;
    }

    @Override // p000X.C4EX
    public /* bridge */ /* synthetic */ void DCN(Object obj) {
        throw C0RU.createAndThrow();
    }
}
