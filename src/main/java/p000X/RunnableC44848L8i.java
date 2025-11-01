package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.L8i */
/* loaded from: classes9.dex */
public final class RunnableC44848L8i extends AbstractC44847L8h implements Runnable {
    public static final String __redex_internal_original_name = "FacebookPushServerRegisterJobImpl";
    public final InterfaceC50450OTf A00;
    public final FbUserSession A09;
    public final InterfaceC50466OUd A0A;
    public final EnumC32161Yh A0B;
    public final C0M4 A04 = C271818c.A00(49264);
    public final C0M4 A05 = C271818c.A00(16413);
    public final C0M4 A02 = C271818c.A00(16424);
    public final C0M4 A06 = C271818c.A00(66068);
    public final C0M4 A08 = C271818c.A00(68228);
    public final C0M4 A01 = C271818c.A00(81921);
    public final C0M4 A07 = C271818c.A00(131141);
    public final C0M4 A03 = ECK.A0P();

    public RunnableC44848L8i(FbUserSession fbUserSession, InterfaceC50450OTf interfaceC50450OTf, InterfaceC50466OUd interfaceC50466OUd, EnumC32161Yh enumC32161Yh) {
        this.A09 = fbUserSession;
        this.A00 = interfaceC50450OTf;
        this.A0B = enumC32161Yh;
        this.A0A = interfaceC50466OUd;
    }

    @Override // java.lang.Runnable
    public void run() {
        C18O.A12(this.A02);
        FbUserSession fbUserSession = this.A09;
        C5HH c5hh = (C5HH) this.A04.get();
        if (A06(fbUserSession, this.A0A, this.A0B, c5hh)) {
            return;
        }
        this.A00.CAi(false);
    }
}
