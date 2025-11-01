package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import java.util.List;

/* renamed from: X.BsM, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25209BsM extends C1H4 {
    public FbUserSession A00;
    public BQX A01;
    public MigColorScheme A02;

    public static final C25292Btt A05(FbUserSession fbUserSession, InterfaceC881248q interfaceC881248q, C25209BsM c25209BsM, Object obj, String str) {
        if (obj == null) {
            return null;
        }
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        DAl dAlA01 = DAl.A01();
        dAlA01.A08(str);
        dAlA01.A02 = AbstractC22743Aqr.A00(obj.toString());
        dAlA01.A07 = c25209BsM.A02;
        InterfaceC163557ke interfaceC163557keA05 = dAlA01.A05();
        C24750yX.A0K(interfaceC163557keA05, "null cannot be cast to non-null type com.facebook.mig.listitem.small.MigSmallListItem");
        return C1086558m.A00(fbUserSession, c41681s6AgU, (C1086658n) interfaceC163557keA05);
    }

    public static final C1729985y A06(Uri uri, FbUserSession fbUserSession, InterfaceC60151UAv interfaceC60151UAv, int i, int i2) {
        return new C1729985y(fbUserSession, CallerContext.A0B("MessageDebugComponent"), interfaceC60151UAv, null, null, C6BA.A01, C24750yX.A03(uri), C24750yX.A03(uri), null, C05A.A0E(), i2 <= 0 ? 1.0f : i / i2, false, false, false);
    }

    public static String A07(int i) {
        switch (i) {
            case 2:
                return "network";
            case 3:
                return "disk";
            case 4:
                return "memory_encoded";
            case 5:
                return C18M.A00(1567);
            case 6:
                return "memory_bitmap_shortcut";
            case 7:
                return "local";
            default:
                return XplatRemoteAsset.UNKNOWN;
        }
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c1gbA06;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29379Drg.A00);
        C2JG c2jgA002 = C2JB.A00(c479229a, C29377Dre.A00);
        C2JG c2jgA003 = C2JB.A00(c479229a, C29378Drf.A00);
        C2JG c2jgA004 = C2JB.A00(c479229a, C29376Drd.A00);
        Object objA05 = AbstractC272018e.A05(49622);
        C29Y c29y = C29X.A02;
        int iBHB = this.A02.BHB();
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22361AkM.A0d(num, iBHB));
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s6 = c479229a.A06;
        AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s6);
        FbUserSession fbUserSession = this.A00;
        BQX bqx = this.A01;
        AnonymousClass655.A00(A05(fbUserSession, anonymousClass655A0Y, this, bqx.A07, "Thread Info"), anonymousClass655A0Y, null, false);
        AnonymousClass655.A00(A05(fbUserSession, anonymousClass655A0Y, this, bqx.A04, "Message Info"), anonymousClass655A0Y, null, false);
        C23928BRf c23928BRf = bqx.A01;
        if (c23928BRf != null) {
            C41681s6 c41681s62 = anonymousClass655A0Y.A00;
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
            String strA0k = c23928BRf.A03;
            if (!AbstractC18130li.A0Q(AbstractC22352AkD.A0j(c2jgA003))) {
                strA0k = AbstractC10760Rg.A0k(strA0k, "\nError : ", AbstractC22352AkD.A0q(c2jgA003));
            }
            c2h4A0V.A00(A05(fbUserSession, c2h4A0V, this, strA0k, "Preview Image"));
            Number number = (Number) c2jgA00.A00();
            if (number != null) {
                String strA0Z = AbstractC10760Rg.A0Z("origin = ", A07(number.intValue()));
                C2HE c2heA0X = AbstractC22364AkP.A0X(c2h4A0V);
                AbstractC165627oS.A1O(c2heA0X, strA0Z);
                c2h4A0V.A00(AbstractC22353AkE.A0g(this.A02, c2heA0X));
            }
            Uri uri = c23928BRf.A02;
            if (uri != null) {
                c2h4A0V.A00(A06(uri, fbUserSession, new C189468wC(c2jgA003, c2jgA00, 4), c23928BRf.A01, c23928BRf.A00));
            }
            AnonymousClass655.A00(C2H5.A03(c41681s62, c2h4A0V), anonymousClass655A0Y, null, false);
        }
        C23928BRf c23928BRf2 = bqx.A00;
        if (c23928BRf2 != null) {
            C41681s6 c41681s63 = anonymousClass655A0Y.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s63);
            String strA0k2 = c23928BRf2.A03;
            if (!AbstractC18130li.A0Q(AbstractC22352AkD.A0j(c2jgA004))) {
                strA0k2 = AbstractC10760Rg.A0k(strA0k2, "\nError : ", AbstractC22352AkD.A0q(c2jgA004));
            }
            c2h4A0V2.A00(A05(fbUserSession, c2h4A0V2, this, strA0k2, "Full Image"));
            Number number2 = (Number) c2jgA002.A00();
            if (number2 != null) {
                String strA0Z2 = AbstractC10760Rg.A0Z("origin = ", A07(number2.intValue()));
                C2HE c2heA0X2 = AbstractC22364AkP.A0X(c2h4A0V2);
                AbstractC165627oS.A1O(c2heA0X2, strA0Z2);
                c2h4A0V2.A00(AbstractC22353AkE.A0g(this.A02, c2heA0X2));
            }
            List list = c23928BRf2.A04;
            if (list.isEmpty()) {
                Uri uri2 = c23928BRf2.A02;
                if (uri2 != null) {
                    c1gbA06 = A06(uri2, fbUserSession, new C189468wC(c2jgA004, c2jgA002, 4), c23928BRf2.A01, c23928BRf2.A00);
                }
                AnonymousClass655.A00(C2H5.A03(c41681s63, c2h4A0V2), anonymousClass655A0Y, null, false);
            } else {
                EnumC44251wz enumC44251wz = EnumC44251wz.A02;
                C29X c29xA0a = AbstractC22362AkN.A0a(null, AbstractC165607oQ.A0s(C0RG.A0C, 0, AbstractC480029j.A05(c2h4A0V2, C01882._name_removed__res_0x7f190013)), num, 0);
                C41681s6 c41681s64 = c2h4A0V2.A00;
                AnonymousClass050 anonymousClass0502 = c41681s64.A03.A01;
                C77983jn c77983jn2 = anonymousClass0502.A02;
                boolean z2 = anonymousClass0502.A0Y;
                AnonymousClass655 anonymousClass655A0Y2 = AbstractC22352AkD.A0Y(c41681s64);
                AnonymousClass655.A02(anonymousClass655A0Y2, list, E0O.A00, new C22608AoS(21, c23928BRf2, this, fbUserSession));
                c1gbA06 = new C120995n2(c4fk, null, null, null, null, c29xA0a, null, AnonymousClass657.A0A(c41681s64, c77983jn2, enumC44251wz, 0, AbstractC165617oR.A02(c2h4A0V2, jA04), false, z2), anonymousClass655A0Y2.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false);
            }
            c2h4A0V2.A00(c1gbA06);
            AnonymousClass655.A00(C2H5.A03(c41681s63, c2h4A0V2), anonymousClass655A0Y, null, false);
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("senderContactId=");
        sbA0k.append(bqx.A03);
        sbA0k.append(", url=");
        sbA0k.append(bqx.A06);
        sbA0k.append(", fallback=");
        sbA0k.append(bqx.A05);
        sbA0k.append(", expirationTsMs=");
        AnonymousClass655.A00(A05(fbUserSession, anonymousClass655A0Y, this, AnonymousClass001.A0b(bqx.A02, sbA0k), "ProfilePicture"), anonymousClass655A0Y, null, false);
        AnonymousClass655.A00(A05(fbUserSession, anonymousClass655A0Y, this, bqx.A08, "VisualMessage"), anonymousClass655A0Y, null, false);
        AnonymousClass655.A02(anonymousClass655A0Y, bqx.A09, E0P.A00, new C22476AmG(45, this, objA05));
        return new C120995n2(c4fk, null, null, null, null, c29xA0d, null, AnonymousClass657.A06(c41681s6, c77983jn, AbstractC165617oR.A02(c479229a, jA04), z), anonymousClass655A0Y.A01, null, null, null, null, null, null, null, null, null, true, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false);
    }
}
