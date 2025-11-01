package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;

/* renamed from: X.BgX, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24484BgX extends C1H4 {
    public FbUserSession A00;
    public C26807Cjs A01;
    public MigColorScheme A02;
    public Boolean A03;
    public List A04;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0, types: [X.4Ce] */
    /* JADX WARN: Type inference failed for: r16v0, types: [X.4Eq] */
    /* JADX WARN: Type inference failed for: r17v0, types: [X.2Sx] */
    /* JADX WARN: Type inference failed for: r18v0, types: [X.29X] */
    /* JADX WARN: Type inference failed for: r19v0, types: [X.5i8] */
    /* JADX WARN: Type inference failed for: r22v0, types: [X.5mo] */
    /* JADX WARN: Type inference failed for: r23v0, types: [X.Con] */
    /* JADX WARN: Type inference failed for: r24v0, types: [X.2H6] */
    /* JADX WARN: Type inference failed for: r25v0, types: [X.2H6] */
    /* JADX WARN: Type inference failed for: r26v0, types: [X.2H6] */
    /* JADX WARN: Type inference failed for: r27v0, types: [X.2H6] */
    /* JADX WARN: Type inference failed for: r28v0, types: [X.2H6] */
    /* JADX WARN: Type inference failed for: r29v0, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r30v0, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r31v0, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r32v0, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r33v0, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r34v0, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r35v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r36v0, types: [kotlin.jvm.functions.Function0] */
    /* JADX WARN: Type inference failed for: r37v0, types: [kotlin.jvm.functions.Function0] */
    /* JADX WARN: Type inference failed for: r38v0, types: [X.08R] */
    /* JADX WARN: Type inference failed for: r39v0, types: [X.08R] */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C4CK c4ck;
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s6 = c2h4A0V.A00;
        AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s6);
        List list = this.A04;
        if (list == null || list.isEmpty()) {
            C2HE c2heA05 = C2H9.A05(anonymousClass655A0Y.A00, 0);
            EnumC45451zD enumC45451zD = EnumC45451zD.A03;
            AbstractC93744aC.A1D(c2heA05, enumC45451zD);
            AbstractC165617oR.A1D(c2heA05, enumC45451zD);
            c2heA05.A0F();
            c2heA05.A0J();
            c2heA05.A2p(this.A02);
            c2heA05.A2v(false);
            c2heA05.A2h(AbstractC22359AkK.A1Y(this.A03) ? 2132018074 : 2132018075);
            c2heA05.A2b();
            c2heA05.A2V();
            c4ck = null;
            AnonymousClass655.A00(c2heA05.A2N(), anonymousClass655A0Y, null, false);
        } else {
            c4ck = null;
            AnonymousClass655.A02(anonymousClass655A0Y, list, C29819Dz0.A00, C22602AoL.A01(this, 39));
        }
        return AbstractC22354AkF.A0Y(new C120995n2(c4fk, c4ck, c4ck, c4ck, c4ck, c4ck, c4ck, AnonymousClass657.A06(c41681s6, c77983jn, AbstractC165617oR.A02(c2h4A0V, jA04), z), anonymousClass655A0Y.A01, c4ck, c4ck, c4ck, c4ck, c4ck, c4ck, c4ck, c4ck, c4ck, c4ck, c4ck, c4ck, c4ck, c4ck, c4ck, c4ck, c4ck, c4ck, true, true, true, true, true, false, false), c41681s6A0N, c2h4A0V);
    }
}
