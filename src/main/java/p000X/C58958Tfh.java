package p000X;

import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Tfh, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58958Tfh implements HP2 {
    public C4G2 A00;
    public U9Y A02;
    public FbUserSession A03;
    public final C273418w A06 = AbstractC165607oQ.A0J();
    public final C273418w A05 = C273518x.A00(16424);
    public AnonymousClass644 A01 = AnonymousClass644.A02;
    public EnumC476227t A04 = EnumC476227t.A02;

    @NeverInline
    public C58958Tfh() {
    }

    @Override // p000X.HP2
    public void BeH() {
        C271918d c271918dA00 = C271918d.A00(99616);
        C4EX c4ex = (C4EX) c271918dA00.get();
        C4G2 c56487SAb = this.A00;
        if (c56487SAb == null) {
            c56487SAb = new C56487SAb(this, 1);
            this.A00 = c56487SAb;
        }
        c4ex.Cwp(c56487SAb);
        C4EX c4ex2 = (C4EX) c271918dA00.get();
        EnumC476227t enumC476227t = this.A04;
        FbUserSession fbUserSession = this.A03;
        if (fbUserSession == null) {
            throw AnonymousClass001.A0O();
        }
        c4ex2.DCN(new C476327u(fbUserSession, enumC476227t, false, false));
    }

    @Override // p000X.HP2
    public AnonymousClass644 DC7(FbUserSession fbUserSession, U9Y u9y, EnumC476227t enumC476227t) {
        C24750yX.A0H(enumC476227t, 0, fbUserSession);
        this.A02 = u9y;
        this.A04 = enumC476227t;
        this.A03 = fbUserSession;
        C271918d c271918dA00 = C271918d.A00(99616);
        C4EX c4ex = (C4EX) c271918dA00.get();
        C4G2 c56487SAb = this.A00;
        if (c56487SAb == null) {
            c56487SAb = new C56487SAb(this, 1);
            this.A00 = c56487SAb;
        }
        c4ex.Cwp(c56487SAb);
        ((C4EX) c271918dA00.get()).DCN(new C476327u(fbUserSession, enumC476227t, false, false));
        return this.A01;
    }
}
