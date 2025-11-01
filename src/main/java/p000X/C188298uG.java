package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import java.util.Map;

/* renamed from: X.8uG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C188298uG extends C1H4 {
    public final FbUserSession A00;
    public final MigColorScheme A01;
    public final InterfaceC875945w A02;
    public final InterfaceC164647mX A03;
    public final C139186fT A04;
    public final InterfaceC22078AfE A05;
    public final InterfaceC21913AcX A06;
    public final InterfaceC147926v3 A07;
    public final boolean A08;
    public final C83N A09;
    public final Integer A0A;
    public final boolean A0B;
    public final boolean A0C;

    public C188298uG(FbUserSession fbUserSession, MigColorScheme migColorScheme, C83N c83n, InterfaceC875945w interfaceC875945w, InterfaceC164647mX interfaceC164647mX, C139186fT c139186fT, InterfaceC22078AfE interfaceC22078AfE, InterfaceC21913AcX interfaceC21913AcX, InterfaceC147926v3 interfaceC147926v3, Integer num, boolean z, boolean z2, boolean z3) {
        C18Q.A0J(1, fbUserSession, migColorScheme, interfaceC22078AfE, interfaceC875945w);
        C24750yX.A0G(interfaceC147926v3, 5);
        AbstractC165637oT.A1O(interfaceC164647mX, interfaceC21913AcX);
        this.A00 = fbUserSession;
        this.A01 = migColorScheme;
        this.A05 = interfaceC22078AfE;
        this.A02 = interfaceC875945w;
        this.A07 = interfaceC147926v3;
        this.A0C = z;
        this.A04 = c139186fT;
        this.A03 = interfaceC164647mX;
        this.A06 = interfaceC21913AcX;
        this.A08 = z2;
        this.A0A = num;
        this.A0B = z3;
        this.A09 = c83n;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00eb A[PHI: r14
      0x00eb: PHI (r14v2 java.lang.Float) = (r14v1 java.lang.Float), (r14v5 java.lang.Float) binds: [B:12:0x009d, B:36:0x00e9] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        String str;
        Float fAZg;
        C24750yX.A0G(c479229a, 0);
        C139186fT c139186fT = this.A04;
        List list = c139186fT.A08;
        InterfaceC164647mX interfaceC164647mX = this.A03;
        List list2 = (List) C2J4.A00(c479229a, new C188018sx(42, list, this), new Object[]{list, interfaceC164647mX});
        Map map = (Map) C188018sx.A01(c479229a, this, new Object[]{interfaceC164647mX}, 40);
        InterfaceC22064Af0 interfaceC22064Af0 = c139186fT.A05;
        C1GB c1gb = (C1GB) C188018sx.A01(c479229a, this, new Object[]{interfaceC22064Af0, interfaceC164647mX}, 41);
        C186418px c186418px = (C186418px) C187658sI.A01(c479229a, this, new Object[]{interfaceC22064Af0, interfaceC164647mX}, 2);
        FbUserSession fbUserSession = this.A00;
        C41681s6 c41681s6 = c479229a.A06;
        boolean zA1S = AnonymousClass001.A1S(interfaceC22064Af0);
        MigColorScheme migColorSchemeA0Z = AbstractC93754aD.A0Z(c41681s6.A0C, 66204);
        C139816gW c139816gW = c139186fT.A04;
        C1732186w c1732186wA2N = null;
        if (c139816gW != null) {
            C1732286x c1732286xA05 = C1732186w.A05(c41681s6);
            c1732286xA05.A2P(fbUserSession);
            if (!zA1S) {
                migColorSchemeA0Z = this.A01;
            }
            c1732286xA05.A2Q(migColorSchemeA0Z);
            c1732286xA05.A2R(c139816gW.A04);
            String str2 = c139816gW.A03;
            C1732186w c1732186w = c1732286xA05.A01;
            c1732186w.A06 = str2;
            c1732186w.A03 = EnumC188648up.A02;
            Uri uri = c139816gW.A00;
            c1732286xA05.A2S(uri != null ? uri.toString() : null);
            EnumC45451zD enumC45451zD = EnumC45451zD.A04;
            AbstractC165617oR.A1F(c1732286xA05, enumC45451zD);
            AbstractC93744aC.A1D(c1732286xA05, enumC45451zD);
            c1732186w.A00 = AbstractC139906gg.A01(c139816gW.A02);
            c1732186w.A08 = zA1S;
            c1732186wA2N = c1732286xA05.A2N();
        }
        Float fValueOf = null;
        if (interfaceC22064Af0 == null) {
            z = false;
        } else {
            Uri uri2 = c139186fT.A02;
            String string = uri2 != null ? uri2.toString() : null;
            String str3 = c139186fT.A07;
            if ((str3 == null || str3.length() == 0) && (((str = c139186fT.A06) == null || str.length() == 0) && ((string == null || string.length() == 0) && ((list == null || list.isEmpty()) && this.A08 && (fAZg = interfaceC22064Af0.AZg()) != null)))) {
                fValueOf = Float.valueOf(Math.min(fAZg.floatValue() * 250.0f, 240.0f));
            }
            z = true;
            if (!c139186fT.A09) {
            }
        }
        AnonymousClass837 anonymousClass837A05 = AnonymousClass835.A05(c41681s6);
        anonymousClass837A05.A2R(this.A01);
        String str4 = c139186fT.A07;
        AnonymousClass835 anonymousClass835 = anonymousClass837A05.A01;
        anonymousClass835.A0P = str4;
        anonymousClass835.A0D = C29V.A09;
        anonymousClass835.A04 = c139186fT.A01;
        anonymousClass835.A0E = z ? C29T.A02 : C29T.A03;
        anonymousClass835.A0O = c139186fT.A06;
        anonymousClass835.A0C = C29V.A0B;
        anonymousClass835.A03 = c139186fT.A00;
        anonymousClass835.A0S = AbstractC93754aD.A0s(c139186fT.A02);
        anonymousClass835.A0Y = true;
        anonymousClass835.A02 = C18P.A03(this.A0A);
        anonymousClass837A05.A2P(c1732186wA2N);
        anonymousClass837A05.A2Q(c1gb);
        anonymousClass835.A0V = list2;
        anonymousClass835.A0Y = true;
        anonymousClass835.A0W = map;
        anonymousClass835.A0a = this.A0C;
        anonymousClass835.A0c = interfaceC22064Af0 != null;
        anonymousClass835.A0b = z;
        anonymousClass835.A05 = c186418px;
        anonymousClass835.A0J = this.A09;
        if (fValueOf != null) {
            anonymousClass837A05.A0p(fValueOf.floatValue());
        }
        if (!this.A0B) {
            anonymousClass837A05.A0e(240.0f);
        }
        return anonymousClass837A05.A2N();
    }
}
