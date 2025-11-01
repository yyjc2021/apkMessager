package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.stickers.model.Sticker;

/* renamed from: X.FfT */
/* loaded from: classes7.dex */
public final class C32937FfT {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;

    /* JADX WARN: Removed duplicated region for block: B:96:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0146  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(FbUserSession fbUserSession, Sticker sticker, InterfaceC09350Kg interfaceC09350Kg, boolean z) {
        boolean z2;
        C2CD[] c2cdArrA08;
        Uri uriA04;
        String str = C42811uK.__redex_internal_original_name;
        C42811uK c42811uK = new C42811uK(1, C0AV.A02(interfaceC09350Kg));
        c42811uK.A0G();
        String str2 = "fb_regular_sticker";
        if (sticker.A0A != EnumC143496nE.REGULAR) {
            if (C24750yX.areEqual(sticker.A0F, AbstractC93724aA.A00(559)) || C5x9.A01(sticker) || AbstractC184588mE.A00(sticker)) {
                str2 = "fb_sticker";
            } else {
                AbstractC22360AkL.A1B(this.A02, fbUserSession);
                if (!C18N.A1X(C1CO.A08(), 36322495487167508L)) {
                }
            }
        }
        if (!(!str2.equals("fb_regular_sticker"))) {
            C273418w.A0G(this.A05);
            if (C143076mW.A03(sticker)) {
                AbstractC22360AkL.A1B(this.A02, fbUserSession);
                if (C18N.A1X(C1CO.A08(), 36322495487101971L)) {
                    z2 = true;
                    c2cdArrA08 = ((C143076mW) C273418w.A0D(this.A05)).A05(fbUserSession, sticker);
                } else {
                    z2 = false;
                    c2cdArrA08 = ((C143076mW) C273418w.A0D(this.A05)).A08(sticker);
                }
            }
        }
        C24750yX.A0C(c2cdArrA08);
        C2CD c2cd = c2cdArrA08.length == 0 ? null : c2cdArrA08[0];
        if ((!z || (uriA04 = ((C139276fd) C273418w.A0D(this.A04)).A06(sticker)) == null) && (uriA04 = ((C139276fd) C273418w.A0D(this.A04)).A04(sticker)) == null && (uriA04 = ((C139276fd) C273418w.A0D(this.A04)).A05(sticker)) == null && (uriA04 = ((C139276fd) C273418w.A0D(this.A04)).A0A(sticker)) == null) {
            C273418w.A0G(this.A04);
            uriA04 = sticker.A08;
            String str3 = sticker.A0D;
            if ((C139276fd.A02(uriA04, str3) || uriA04 == null) && (uriA04 = ((C139276fd) C273418w.A0D(this.A04)).A08(sticker)) == null) {
                C273418w.A0G(this.A04);
                uriA04 = sticker.A06;
                if (C139276fd.A02(uriA04, str3)) {
                    uriA04 = null;
                }
            }
        }
        if (c2cd == null || uriA04 == null) {
            c42811uK.resumeWith(null);
        } else {
            C2F8 c2f8A02 = C2F8.A02(c2cd);
            C2CA c2ca = new C2CA();
            c2ca.A08 = true;
            c2ca.A0B = z2;
            c2f8A02.A04 = new C2C8(c2ca);
            C2CD c2cdA04 = c2f8A02.A04();
            String strA00 = ((C32894FeE) C273418w.A0D(this.A03)).A00(fbUserSession, sticker);
            C41739Jmk c41739Jmk = (C41739Jmk) C273418w.A0D(this.A01);
            C24750yX.A0F(c2cdA04);
            c41739Jmk.A02(c2cdA04, new C35887H5z(uriA04, fbUserSession, sticker, this, str2, strA00, c42811uK, z));
        }
        return c42811uK.A0F();
    }
}
