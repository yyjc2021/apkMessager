package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes7.dex */
public final class G8P {
    public final /* synthetic */ C25242Bsv A00;

    public G8P(C25242Bsv c25242Bsv) {
        this.A00 = c25242Bsv;
    }

    public void A00(Integer num) {
        CX6 cx6A07;
        CLN cln;
        Integer numA00;
        int iIntValue;
        C24750yX.A0G(num, 0);
        F32 f32 = (F32) this.A00.A01.getValue();
        ((InterfaceC22288Aj8) C273418w.A0D(f32.A0M)).BfH(AbstractC26490CeP.A00(num));
        if (((C209649yE) f32.A0Y.getValue()).A05(f32.A00, num)) {
            return;
        }
        switch (num.intValue()) {
            case 0:
                cx6A07 = F32.A07(f32);
                cln = CLN.A07;
                break;
            case 1:
                F32.A0B(f32);
                return;
            case 2:
            case 10:
            case 11:
            case 12:
            case 13:
            default:
                return;
            case 3:
                if (f32.A0V().isPresent()) {
                    C21064A0u c21064A0u = (C21064A0u) C273418w.A0D(f32.A03);
                    FbUserSession fbUserSession = f32.A01;
                    boolean z = !((C8GS) C273418w.A0D(f32.A04)).A03();
                    C24750yX.A0G(fbUserSession, 0);
                    InterfaceC76673fl interfaceC76673fl = c21064A0u.A00.A00.A00;
                    C21064A0u.A00(fbUserSession, c21064A0u, z ? "enable_avatar_mode_did_tap" : AbstractC165597oP.A00(181), ((C40531pn) ((C49W) C1C7.A03(interfaceC76673fl, fbUserSession, 65713))).A0V ? "video_drawer_details" : "audio_drawer_details");
                    ((InterfaceC22288Aj8) C1C7.A03(interfaceC76673fl, fbUserSession, 65971)).BfP("AVATAR_HALO_DRAWER_DETAILS");
                    ((C8GS) C273418w.A0D(f32.A04)).A02(InterfaceC36421HSb.A00(f32), new C207029ru(AbstractC165597oP.A00(554), ((C49W) C273418w.A0D(f32.A0L)).BYq()), ((AbstractC191338zW) f32).A01);
                    return;
                }
                return;
            case 4:
                GS8 gs8 = (GS8) C273418w.A0D(f32.A0Q);
                String strA09 = AbstractC165627oS.A0j(f32.A0P).A09();
                if (strA09 == null) {
                    strA09 = "";
                }
                String strA04 = gs8.A04(strA09);
                Intent intentA06 = AbstractC22362AkN.A06();
                intentA06.putExtra("android.intent.extra.TEXT", strA04);
                C09a.A00().A0A().A0B(InterfaceC36421HSb.A00(f32), Intent.createChooser(intentA06, null));
                return;
            case 5:
                cx6A07 = F32.A07(f32);
                cln = CLN.A09;
                break;
            case 6:
                C32969FgL c32969FgL = (C32969FgL) C273418w.A0D(f32.A0I);
                Context contextA00 = InterfaceC36421HSb.A00(f32);
                FbUserSession fbUserSession2 = f32.A01;
                C24750yX.A0G(fbUserSession2, 1);
                C40611px c40611px = (C40611px) AbstractC93754aD.A0m(c32969FgL.A00, fbUserSession2, 66479);
                C52W c52w = (C52W) C273418w.A0D(c32969FgL.A01);
                N3P n3p = new N3P();
                n3p.A00(contextA00);
                ECK.A1S(n3p, c52w, c40611px.A0I() ? FN1.A0h : FN1.A0k);
                return;
            case 7:
                if (f32.A0V().isPresent() && (numA00 = ((GAE) f32.A0a.getValue()).A00()) != null && (iIntValue = numA00.intValue()) != -1) {
                    if (iIntValue == 0) {
                        cx6A07 = F32.A07(f32);
                        cln = CLN.A05;
                        break;
                    } else if (iIntValue == 1) {
                        ((C32969FgL) C273418w.A0D(f32.A0I)).A01(InterfaceC36421HSb.A00(f32), f32.A01, ECH.A0J(f32.A0B), AbstractC165627oS.A0o(f32.A09));
                        return;
                    } else {
                        if (iIntValue != 2) {
                            throw C18N.A16();
                        }
                        ((C32969FgL) C273418w.A0D(f32.A0I)).A00(InterfaceC36421HSb.A00(f32), f32.A01, ECH.A0J(f32.A0B), AbstractC165627oS.A0o(f32.A09));
                        return;
                    }
                } else {
                    return;
                }
                break;
            case 8:
                C8JM c8jm = (C8JM) C273418w.A0D(f32.A0R);
                String strA092 = AbstractC165627oS.A0j(f32.A0P).A09();
                String strA00 = AbstractC165597oP.A00(603);
                C8JM.A09(c8jm, strA00, strA092, "halo_drawer");
                AbstractC165627oS.A1P(C78343kV.A03, strA00, strA092);
                ((C209349xP) C273418w.A0D(f32.A0O)).A01(InterfaceC36421HSb.A00(f32), GUS.A00(f32, 79), f32.A01);
                return;
            case 9:
                boolean z2 = !((C189728wg) C273418w.A0D(f32.A0G)).A01(f32.A01);
                ((C209419xX) C273418w.A0D(f32.A0F)).A02(z2, C0RG.A0N);
                ((C190238xc) C273418w.A0D(f32.A0H)).A03(z2);
                ((InterfaceC22288Aj8) C273418w.A0D(f32.A0M)).Bgi(z2);
                ((InterfaceC22288Aj8) C273418w.A0D(f32.A0M)).BfP(AbstractC165597oP.A00(389));
                return;
            case 14:
                cx6A07 = F32.A07(f32);
                cln = CLN.A04;
                break;
            case 15:
                cx6A07 = F32.A07(f32);
                cln = CLN.A06;
                break;
        }
        cx6A07.A00(cln);
    }
}
