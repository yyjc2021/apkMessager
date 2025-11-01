package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rtc.interfaces.RtcCallStartParams;
import com.google.common.collect.ImmutableList;
import java.util.Collection;

/* renamed from: X.93q */
/* loaded from: classes5.dex */
public final class C1921193q extends C8r3 {
    public int A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C188518uc A0C;
    public final C0K4 A0D;
    public final C0K4 A0E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1921193q(FbUserSession fbUserSession) {
        super("CountdownRsysPresenter");
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
        this.A07 = AbstractC165607oQ.A0S(fbUserSession);
        this.A06 = AbstractC165607oQ.A0T(fbUserSession);
        this.A0C = new C188518uc(this, 5);
        this.A0E = C187138rF.A01(this, 9);
        this.A0D = C187138rF.A01(this, 8);
        this.A08 = C273318u.A00(147967);
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 66419);
        this.A03 = C273318u.A00(66848);
        this.A0B = AbstractC29061Hl.A02(fbUserSession, 16670);
        this.A09 = AbstractC29061Hl.A02(fbUserSession, 66443);
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 68132);
        this.A0A = C273318u.A00(66391);
        this.A05 = AbstractC29061Hl.A02(fbUserSession, 66483);
        this.A00 = 3;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(C1921193q c1921193q) {
        boolean z;
        InterfaceC78183kB interfaceC78183kBA0O;
        RtcCallStartParams rtcCallStartParams = AbstractC165637oT.A0m(c1921193q.A07).A08;
        if (rtcCallStartParams != null) {
            C0M4 c0m4 = c1921193q.A09.A00;
            C53062Yh c53062Yh = ((C8LI) c0m4.get()).A00;
            String strA01 = c53062Yh != null ? ((C125465vQ) C273418w.A0D(c1921193q.A0A)).A01(c53062Yh, 3) : null;
            if (!(((C8HR) C273418w.A0D(c1921193q.A05)).A00 instanceof C8HS)) {
                if (C8r3.A0T(c1921193q)) {
                    z = ((C1921593v) C8r3.A0O(c1921193q)).A04;
                    if (z) {
                    }
                    boolean zA1X = AbstractC165637oT.A1X(c1921193q.A04);
                    boolean z2 = rtcCallStartParams.A0M;
                    C273418w.A0G(c1921193q.A03);
                    interfaceC78183kBA0O = ((C8LI) c0m4.get()).A01;
                    if (interfaceC78183kBA0O == null) {
                        ImmutableList immutableList = rtcCallStartParams.A04;
                        C24750yX.A0C(immutableList);
                        interfaceC78183kBA0O = ((C36571hz) C273418w.A0D(c1921193q.A0B)).A0O(ImmutableList.copyOf((Collection) C09O.A03(C09O.A0A(C21802Aad.A00, C09O.A05(new C22819AsD(c1921193q, 34), new C18160ll(immutableList, 0))))), false);
                    }
                    C273418w.A0G(c1921193q.A08);
                    c1921193q.A0a(new C1921593v(interfaceC78183kBA0O, strA01, i, z, z2, zA1X));
                }
                z = false;
                boolean zA1X2 = AbstractC165637oT.A1X(c1921193q.A04);
                boolean z22 = rtcCallStartParams.A0M;
                C273418w.A0G(c1921193q.A03);
                interfaceC78183kBA0O = ((C8LI) c0m4.get()).A01;
                if (interfaceC78183kBA0O == null) {
                }
                C273418w.A0G(c1921193q.A08);
                c1921193q.A0a(new C1921593v(interfaceC78183kBA0O, strA01, i, z, z22, zA1X2));
            }
            z = true;
            int i = (!C8r3.A0T(c1921193q) || ((C1921593v) C8r3.A0O(c1921193q)).A04) ? c1921193q.A00 : 0;
            boolean zA1X22 = AbstractC165637oT.A1X(c1921193q.A04);
            boolean z222 = rtcCallStartParams.A0M;
            C273418w.A0G(c1921193q.A03);
            interfaceC78183kBA0O = ((C8LI) c0m4.get()).A01;
            if (interfaceC78183kBA0O == null) {
            }
            C273418w.A0G(c1921193q.A08);
            c1921193q.A0a(new C1921593v(interfaceC78183kBA0O, strA01, i, z, z222, zA1X22));
        }
    }
}
