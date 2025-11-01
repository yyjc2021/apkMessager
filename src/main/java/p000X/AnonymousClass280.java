package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.280 */
/* loaded from: classes2.dex */
public final class AnonymousClass280 {
    public AnonymousClass281 A00;
    public C122025oq A01;
    public C122025oq A02;
    public C37011il A03;
    public final C0M4 A04;
    public final C0M4 A05;
    public final C0M4 A06;
    public final C0M4 A07;
    public final FbUserSession A08;

    public AnonymousClass280(FbUserSession fbUserSession) {
        this.A08 = fbUserSession;
        Integer num = C1C7.A00;
        C29931Lm c29931Lm = new C29931Lm(fbUserSession, 65960);
        this.A06 = c29931Lm;
        this.A04 = new C29931Lm(fbUserSession, 49454);
        this.A07 = new C29931Lm(fbUserSession, 115245);
        this.A05 = new C271818c(65892);
        this.A00 = new AnonymousClass281(this);
        C465523b c465523b = (C465523b) c29931Lm.get();
        AnonymousClass281 anonymousClass281 = this.A00;
        C24750yX.A0G(anonymousClass281, 0);
        c465523b.A05.add(anonymousClass281);
    }
}
