package p000X;

import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bqp */
/* loaded from: classes6.dex */
public final class C25122Bqp extends C1H4 {
    public FbUserSession A00;
    public C27186CqH A01;
    public DX5 A02;
    public EB0 A03;
    public InterfaceC1518978u A04;
    public C137236bs A05;
    public AnonymousClass705 A06;
    public C146356sR A07;
    public C147186tn A08;
    public Boolean A09;
    public Function1 A0A;
    public boolean A0B;

    /* JADX WARN: Multi-variable type inference failed */
    private final C1H4 A05(FbUserSession fbUserSession) {
        C24565Bhq c24565Bhq;
        AbstractC22355AkG.A12(68418);
        if (!C35791gc.A04(fbUserSession) || this.A06.A03) {
            AnonymousClass705 anonymousClass705 = this.A06;
            C147186tn c147186tn = this.A08;
            C29976E3r c29976E3rA01 = C29976E3r.A01(this, 14);
            C27186CqH c27186CqH = this.A01;
            C18Q.A0W(fbUserSession, anonymousClass705, c147186tn);
            C24565Bhq c24565Bhq2 = new C24565Bhq();
            c24565Bhq2.A00 = fbUserSession;
            c24565Bhq2.A02 = anonymousClass705;
            c24565Bhq2.A03 = c147186tn;
            c24565Bhq2.A04 = c29976E3rA01;
            c24565Bhq2.A01 = c27186CqH;
            c24565Bhq = c24565Bhq2;
        } else {
            C137236bs c137236bs = this.A05;
            InterfaceC1518978u interfaceC1518978u = this.A04;
            C147186tn c147186tn2 = this.A08;
            EB0 eb0 = this.A03;
            AbstractC22363AkO.A1U(fbUserSession, c137236bs, interfaceC1518978u, c147186tn2);
            C24564Bhp c24564Bhp = new C24564Bhp();
            c24564Bhp.A00 = fbUserSession;
            c24564Bhp.A03 = c137236bs;
            c24564Bhp.A02 = interfaceC1518978u;
            c24564Bhp.A04 = c147186tn2;
            c24564Bhp.A01 = eb0;
            c24565Bhq = c24564Bhp;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24565Bhq;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0015  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        C24750yX.A0G(c479229a, 0);
        if (this.A0B) {
            z = AbstractC22357AkI.A1X(c479229a.A06);
        }
        C1H4 c1h4A05 = null;
        C29X c29xA0S = C29X.A02;
        if (z) {
            c29xA0S = AbstractC165637oT.A0S(null, C0RG.A0C, C2H0.RTL);
        }
        FbUserSession fbUserSession = this.A00;
        C41681s6 c41681s6 = c479229a.A06;
        C137236bs c137236bs = this.A05;
        C146356sR c146356sR = this.A07;
        AnonymousClass705 anonymousClass705 = this.A06;
        C147186tn c147186tn = this.A08;
        C1H4 c1h4A052 = null;
        C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(C29976E3r.A01(this, 15));
        String str = (String) this.A02.A03.getValue();
        if (z) {
            c1h4A05 = A05(fbUserSession);
        } else {
            c1h4A052 = A05(fbUserSession);
        }
        return new C168937v6(null, null, fbUserSession, c1h4A05, c1h4A052, null, null, c41681s6, c49332FjA0b, c29xA0S, null, c137236bs, anonymousClass705, c146356sR, c147186tn, null, this.A09, str, null, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2147481600, 3, false, false, false);
    }
}
