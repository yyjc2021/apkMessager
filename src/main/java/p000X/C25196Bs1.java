package p000X;

import android.content.Context;
import android.net.Uri;
import android.text.SpannableString;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.google.common.collect.ImmutableList;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Bs1, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25196Bs1 extends C1H4 {
    public final InterfaceC30155EAp A00;
    public final MigColorScheme A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;
    public final boolean A09;
    public final FbUserSession A0A;

    public C25196Bs1(FbUserSession fbUserSession, InterfaceC30155EAp interfaceC30155EAp, MigColorScheme migColorScheme, String str, String str2, String str3, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        C18P.A1I(fbUserSession, migColorScheme);
        C24750yX.A0G(interfaceC30155EAp, 7);
        this.A0A = fbUserSession;
        this.A01 = migColorScheme;
        this.A04 = str;
        this.A05 = z;
        this.A09 = z2;
        this.A07 = z3;
        this.A00 = interfaceC30155EAp;
        this.A02 = str2;
        this.A03 = str3;
        this.A08 = z4;
        this.A06 = z5;
    }

    private final InterfaceC163557ke A05(EnumC34131dQ enumC34131dQ, C45761zk c45761zk, InterfaceC881248q interfaceC881248q, UBW ubw, String str) {
        C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
        c1083656wA0c.A00 = str.hashCode();
        c1083656wA0c.A08(str);
        C158027b5 c158027b5 = C5D0.A05;
        Context contextA00 = AbstractC480329m.A00(interfaceC881248q);
        int iA04 = c45761zk.A04(enumC34131dQ);
        MigColorScheme migColorScheme = this.A01;
        c1083656wA0c.A03 = c158027b5.A02(contextA00, "", iA04, migColorScheme.B7P());
        c1083656wA0c.A05(migColorScheme);
        c1083656wA0c.A04 = ubw;
        return AbstractC22353AkE.A0W(c1083656wA0c);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        String str;
        C45761zk c45761zkA0K = AbstractC22360AkL.A0K(c479229a, 0);
        C140926iV c140926iVA0d = AbstractC22359AkK.A0d();
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, new C22370AkW(this, 3));
        Function1 function1A012 = AbstractC76923hg.A01(c479229a, new C22370AkW(this, 6));
        Function1 function1A013 = AbstractC76923hg.A01(c479229a, new C22370AkW(this, 4));
        Function1 function1A014 = AbstractC76923hg.A01(c479229a, new C22370AkW(this, 7));
        Function1 function1A015 = AbstractC76923hg.A01(c479229a, new C22370AkW(this, 5));
        C29Y c29y = C29X.A02;
        MigColorScheme migColorScheme = this.A01;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A00, AbstractC165607oQ.A0f(migColorScheme.BHB()), 2));
        Integer num = C0RG.A01;
        C29X c29xA0R = AbstractC165637oT.A0R(AbstractC165637oT.A0P(c29xA0d, num, 0), num, 2, true);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A0A;
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C29X c29xA00 = C61682qx.A00(null, C0RG.A04, 0, AbstractC22357AkI.A08());
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        C41681s6 c41681s64 = c2h4A0V3.A00;
        C58H c58hA05 = C58G.A05(c41681s64);
        String strA08 = AbstractC480029j.A08(c2h4A0V3, 2132023345);
        C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
        c1083656wA0c.A00 = strA08.hashCode();
        c1083656wA0c.A08(strA08);
        boolean z = this.A05;
        String str2 = "";
        if (z && (str = this.A04) != null) {
            str2 = str;
        }
        c1083656wA0c.A07(str2);
        c1083656wA0c.A05(migColorScheme);
        if (this.A09) {
            AbstractC22355AkG.A1S(c1083656wA0c, D12.A00(migColorScheme, "link_toggle_transition_key", "", z));
            DRS.A02(c1083656wA0c, this, 109);
        }
        c58hA05.A2P(AbstractC22353AkE.A0W(c1083656wA0c));
        C18O.A13(c58hA05, EnumC45451zD.A07, AnonymousClass277.LEFT);
        c2h4A0V3.A00(c58hA05.A2N());
        String str3 = this.A02;
        if (str3 != null) {
            C0DK c0dkA0D = AbstractC22361AkM.A0D(c41681s64.A0C, str3);
            if (!this.A08) {
                String str4 = this.A03;
                Uri uriA01 = (str4 == null || str4.length() == 0) ? null : C0C4.A01(new AnonymousClass154(), str4);
                if (uriA01 != null) {
                    c0dkA0D.A06(new C23034Avn(uriA01, fbUserSession, c2h4A0V3, this, c140926iVA0d), "[learn_more]", AbstractC480029j.A08(c2h4A0V3, 2132023341), 33);
                } else {
                    c0dkA0D.A07("[learn_more]", "");
                }
            }
            C58H c58hA052 = C58G.A05(c41681s64);
            int i = D9Y.A00;
            int i2 = D9Y.A01;
            LightColorScheme.A00();
            SpannableString spannableStringA00 = c0dkA0D.A00();
            C24750yX.A0G(spannableStringA00, 0);
            AbstractC22359AkK.A1L(c2h4A0V3, D9Y.A00(C29V.A0B, C29T.A02, migColorScheme, spannableStringA00, i2, i, i2, -1L, true), c58hA052);
        }
        AbstractC22354AkF.A1J(c41681s63, c2h4A0V3, c2h4A0V2, c29xA00);
        AbstractC165627oS.A1G(new C22721AqR(null, migColorScheme, 0), c41681s62, c2h4A0V2, c2h4A0V);
        if (z) {
            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
            builderA0x.add((Object) A05(EnumC34131dQ.A2H, c45761zkA0K, c2h4A0V, new C28947DjN(function1A01), AbstractC480029j.A08(c2h4A0V, 2132023338)));
            builderA0x.add((Object) A05(EnumC34131dQ.A0R, c45761zkA0K, c2h4A0V, new C28947DjN(function1A012), AbstractC480029j.A08(c2h4A0V, 2132023340)));
            if (this.A06) {
                builderA0x.add((Object) A05(EnumC34131dQ.A6X, c45761zkA0K, c2h4A0V, new C28947DjN(function1A013), AbstractC480029j.A08(c2h4A0V, 2132023343)));
            }
            builderA0x.add((Object) A05(EnumC34131dQ.A6j, c45761zkA0K, c2h4A0V, new C28947DjN(function1A014), AbstractC480029j.A08(c2h4A0V, 2132023344)));
            if (this.A07) {
                builderA0x.add((Object) A05(EnumC34131dQ.A7m, c45761zkA0K, c2h4A0V, new C28947DjN(function1A015), AbstractC480029j.A08(c2h4A0V, 2132023342)));
            }
            C22957AuU c22957AuUA05 = C22945AuI.A05(c41681s62);
            c22957AuUA05.A0J();
            c22957AuUA05.A2O(builderA0x.build());
            c2h4A0V.A00(C22957AuU.A06(c22957AuUA05));
        }
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0R);
    }
}
