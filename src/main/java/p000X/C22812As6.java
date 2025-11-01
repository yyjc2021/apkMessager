package p000X;

import android.R;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.composer.platformmenu.row.PlatformMenuOptionsRow;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;

/* renamed from: X.As6, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22812As6 extends C1H4 {
    public final C136926bK A00;
    public final PlatformMenuOptionsRow A01;
    public final FbUserSession A02;
    public final MigColorScheme A03;

    public C22812As6(FbUserSession fbUserSession, C136926bK c136926bK, PlatformMenuOptionsRow platformMenuOptionsRow, MigColorScheme migColorScheme) {
        C24750yX.A0G(platformMenuOptionsRow, 2);
        this.A02 = fbUserSession;
        this.A01 = platformMenuOptionsRow;
        this.A03 = migColorScheme;
        this.A00 = c136926bK;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00ad  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        String str;
        AnonymousClass271 anonymousClass271A0V;
        C2GF c2gfA0E;
        EnumC34131dQ enumC34131dQ;
        int i;
        C45761zk c45761zkA0K = AbstractC22360AkL.A0K(c479229a, 0);
        C29Y c29y = C29X.A02;
        C29X c29xA01 = C61692qy.A01(C61692qy.A01(AbstractC22361AkM.A0Q(C0RG.A0C, 0, AbstractC22357AkI.A07()), C0RG.A1G, new C29969E3k(48, c479229a, this), 2), C0RG.A00, AbstractC480029j.A06(c479229a, R.attr.selectableItemBackground), 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        PlatformMenuOptionsRow platformMenuOptionsRow = this.A01;
        MigColorScheme migColorScheme = this.A03;
        CallToAction callToAction = platformMenuOptionsRow.A00;
        C3jX c3jX = callToAction.A07;
        if (c3jX == null) {
            str = callToAction.A0I;
            if (str == null) {
                str = "";
            }
            C41681s6 c41681s6AgU = c2h4A0V.AgU();
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6AgU);
            C2HE c2heA0o = AbstractC165607oQ.A0o(c2h4A0V2.A00, false);
            c2heA0o.A0u(16.0f);
            AbstractC22358AkJ.A1Q(c2heA0o, str);
            AbstractC22358AkJ.A1H(c2h4A0V2, migColorScheme, c2heA0o);
            anonymousClass271A0V = C2H5.A0V(c41681s6AgU, c2h4A0V2);
        } else {
            int iOrdinal = c3jX.ordinal();
            if (iOrdinal != 28) {
                if (iOrdinal == 29) {
                    enumC34131dQ = EnumC34131dQ.A5e;
                    i = 2132030391;
                }
                str = callToAction.A0I;
                if (str == null) {
                }
                C41681s6 c41681s6AgU2 = c2h4A0V.AgU();
                C2H4 c2h4A0V22 = AbstractC165627oS.A0V(c41681s6AgU2);
                C2HE c2heA0o2 = AbstractC165607oQ.A0o(c2h4A0V22.A00, false);
                c2heA0o2.A0u(16.0f);
                AbstractC22358AkJ.A1Q(c2heA0o2, str);
                AbstractC22358AkJ.A1H(c2h4A0V22, migColorScheme, c2heA0o2);
                anonymousClass271A0V = C2H5.A0V(c41681s6AgU2, c2h4A0V22);
            } else {
                enumC34131dQ = EnumC34131dQ.A02;
                i = 2132030390;
            }
            String strA08 = AbstractC480029j.A08(c2h4A0V, i);
            C41681s6 c41681s6AgU3 = c2h4A0V.AgU();
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s6AgU3);
            C41681s6 c41681s62 = c2h4A0V3.A00;
            C2GG c2ggA05 = C2GF.A05(c41681s62);
            c2ggA05.A0w(8.0f);
            AbstractC165617oR.A16(c2ggA05, enumC34131dQ, c45761zkA0K);
            AbstractC22354AkF.A1C(c2ggA05, migColorScheme);
            AbstractC165617oR.A17(c2ggA05, c2h4A0V3);
            C2HE c2heA0o3 = AbstractC165607oQ.A0o(c41681s62, false);
            c2heA0o3.A0u(8.0f);
            AbstractC22358AkJ.A1Q(c2heA0o3, strA08);
            AbstractC22358AkJ.A1H(c2h4A0V3, migColorScheme, c2heA0o3);
            anonymousClass271A0V = C2H5.A0V(c41681s6AgU3, c2h4A0V3);
        }
        c2h4A0V.A00(anonymousClass271A0V);
        if (C3jX.A07 == c3jX) {
            C2GG c2ggA0K = AbstractC22353AkE.A0K(c2h4A0V);
            c2ggA0K.A0O();
            c2ggA0K.A2S(C01892.msgr_ic_chevron_right);
            AbstractC22354AkF.A1D(c2ggA0K, migColorScheme);
            c2gfA0E = AbstractC22352AkD.A0E(c2ggA0K);
        } else {
            c2gfA0E = null;
        }
        c2h4A0V.A00(c2gfA0E);
        return C2H5.A0X(c41681s6, c2h4A0V, c29xA01);
    }
}
