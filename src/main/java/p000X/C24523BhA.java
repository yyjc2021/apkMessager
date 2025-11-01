package p000X;

import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.BhA, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24523BhA extends C1H4 {
    public FbUserSession A00;
    public EAG A01;
    public BQI A02;
    public MigColorScheme A03;
    public boolean A04;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00bf  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        String strA0n;
        AnonymousClass571 anonymousClass571A00;
        C24750yX.A0G(c479229a, 0);
        BQI bqi = this.A02;
        String strA0r = AbstractC93744aC.A0r(C18N.A0w(C18O.A0w(bqi.A03, "\u00b7", 0), 0));
        C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
        c1083656wA0c.A00 = bqi.A01;
        String str = bqi.A05;
        if (str != null) {
            c1083656wA0c.A03 = AbstractC157497a8.A01(C0C4.A04(str), AbstractC53282Ze.A06, EnumC53302Zg.CIRCULAR, this.A03, "", 0);
        }
        c1083656wA0c.A08(bqi.A04);
        FbUserSession fbUserSession = this.A00;
        C41681s6 c41681s6 = c479229a.A06;
        BQI bqi2 = this.A02;
        String str2 = bqi2.A06;
        if (str2.length() > 0) {
            String str3 = bqi2.A03;
            if (C18O.A1Y(bqi2.A02, true)) {
                Drawable drawableA0A = AbstractC93754aD.A0O().A0A(EnumC34131dQ.A0x, this.A03.BMz());
                int iApplyDimension = (int) TypedValue.applyDimension(1, 15.0f, AbstractC93754aD.A0E().getDisplayMetrics());
                drawableA0A.setBounds(0, 0, iApplyDimension, iApplyDimension);
                anonymousClass571A00 = AnonymousClass570.A00(this.A02.A03);
                int iA00 = EnumC45451zD.A09.A00();
                AnonymousClass571 anonymousClass571A002 = AnonymousClass570.A00(AbstractC10760Rg.A0Z(" \u2022 ", str2));
                C24750yX.A0G(fbUserSession, 0);
                if (anonymousClass571A00 != null) {
                    C109975Do c109975Do = new C109975Do();
                    ((AbstractC158707cQ) c109975Do).A00 = anonymousClass571A00;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c109975Do.A04 = drawableA0A;
                    c109975Do.A02 = iA00;
                    c109975Do.A03 = 2;
                    c109975Do.A01 = 16.0f;
                    c109975Do.A00 = 16.0f;
                    c109975Do.A05 = anonymousClass571A002;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    anonymousClass571A00 = c109975Do;
                }
                c1083656wA0c.A02 = anonymousClass571A00;
                MigColorScheme migColorScheme = this.A03;
                c1083656wA0c.A05(migColorScheme);
                c1083656wA0c.A04 = new DRF(strA0r, this, 2);
                if (this.A04) {
                    String strA08 = AbstractC480029j.A08(c479229a, 2132033682);
                    DFH dfhA01 = DFH.A01(this, 76);
                    C24750yX.A0G(migColorScheme, 2);
                    C5EI c5ei = new C5EI();
                    c5ei.A02 = strA08;
                    c5ei.A01 = migColorScheme;
                    c5ei.A00 = dfhA01;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c1083656wA0c.A02(c5ei);
                }
                C58H c58hA05 = C58G.A05(c41681s6);
                AbstractC22354AkF.A1Q(c58hA05, c1083656wA0c);
                return c58hA05.A2N();
            }
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append((Object) str3);
            strA0n = C18P.A0n(" \u2022 ", str2, sbA0k);
        } else {
            strA0n = bqi2.A03;
        }
        anonymousClass571A00 = AnonymousClass570.A00(strA0n);
        c1083656wA0c.A02 = anonymousClass571A00;
        MigColorScheme migColorScheme2 = this.A03;
        c1083656wA0c.A05(migColorScheme2);
        c1083656wA0c.A04 = new DRF(strA0r, this, 2);
        if (this.A04) {
        }
        C58H c58hA052 = C58G.A05(c41681s6);
        AbstractC22354AkF.A1Q(c58hA052, c1083656wA0c);
        return c58hA052.A2N();
    }
}
