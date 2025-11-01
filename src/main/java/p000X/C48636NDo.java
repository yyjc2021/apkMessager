package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.NDo, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48636NDo {
    public final long A04;
    public final FbUserSession A05;
    public final /* synthetic */ C1079655a A06;
    public long A02 = 0;
    public long A00 = 0;
    public boolean A03 = false;
    public long A01 = 0;

    public C48636NDo(FbUserSession fbUserSession, C1079655a c1079655a, int i) {
        this.A06 = c1079655a;
        this.A05 = fbUserSession;
        this.A04 = i;
    }

    public static void A00(C48636NDo c48636NDo) {
        if (c48636NDo.A04 == c48636NDo.A00 + c48636NDo.A02 + c48636NDo.A01) {
            c48636NDo.A06.A02(c48636NDo, C0RG.A0N);
        }
    }
}
