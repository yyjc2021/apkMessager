package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes8.dex */
public final class JUW {
    public AnonymousClass033 A00;
    public C0SJ A01;
    public FbUserSession A02;
    public C44821y1 A03;
    public C40335JAe A04;
    public JLO A05;
    public C4M3 A06;
    public C40610JLb A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;

    /* JADX WARN: Removed duplicated region for block: B:6:0x000b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(JUW juw) {
        boolean z;
        boolean z2 = juw.A08;
        if (juw.A09) {
            z = juw.A0A;
        }
        juw.A08 = z;
        if (z == z2) {
            juw.A03.A01();
            return;
        }
        C40335JAe c40335JAe = juw.A04;
        if (c40335JAe == null || c40335JAe.A06 == z) {
            return;
        }
        c40335JAe.A06 = z;
        c40335JAe.A01();
    }
}
