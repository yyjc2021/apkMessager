package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.user.model.User;
import java.util.concurrent.Executor;

/* loaded from: classes9.dex */
public final class NOx {
    public C35291fi A00;
    public FbUserSession A01;
    public C1CI A02;
    public C0M4 A03;
    public NDA A04;
    public C47775Mnz A05;
    public MediaResource A06;
    public C2NI A07;
    public Integer A08;
    public Executor A09;
    public InterfaceC12750aj A0A;
    public Integer A0B;

    private void A00() {
        C47775Mnz c47775Mnz = this.A05;
        FbUserSession fbUserSession = this.A01;
        MediaResource mediaResource = this.A06;
        c47775Mnz.A00 = mediaResource;
        C1E6.A0E(LFk.A00(this, 22), ((HRG) C1C7.A04(fbUserSession, 132652)).DCr(mediaResource), this.A09);
    }

    public static void A01(NOx nOx) {
        User user = (User) nOx.A0A.get();
        if (user != null) {
            nOx.A07.A00(user.A0n);
        }
    }

    public static void A02(NOx nOx) {
        nOx.A08 = C0RG.A0C;
        C47775Mnz c47775Mnz = nOx.A05;
        FbUserSession fbUserSession = nOx.A01;
        if (c47775Mnz.A00 != null) {
            ((HRG) C1C7.A04(fbUserSession, 132652)).AEI(c47775Mnz.A00);
        }
        c47775Mnz.A00 = null;
        NDA nda = nOx.A04;
        C47g c47g = nda.A00;
        if (c47g != null) {
            c47g.A01();
            nda.A00 = null;
        }
        ((C45E) nOx.A03.get()).Blr(fbUserSession);
        A04(nOx, false);
        A01(nOx);
    }

    public static void A03(NOx nOx) {
        nOx.A08 = C0RG.A00;
        nOx.A06 = null;
        C47775Mnz c47775Mnz = nOx.A05;
        FbUserSession fbUserSession = nOx.A01;
        if (c47775Mnz.A00 != null) {
            ((HRG) C1C7.A04(fbUserSession, 132652)).AEI(c47775Mnz.A00);
        }
        c47775Mnz.A00 = null;
        NDA nda = nOx.A04;
        C47g c47g = nda.A00;
        if (c47g != null) {
            c47g.A01();
            nda.A00 = null;
        }
    }

    public static void A04(NOx nOx, boolean z) {
        C2R7 c2r7A0H = ECF.A0H("profile_picture_background_upload_result");
        c2r7A0H.A0E("pigeon_reserved_keyword_module", "messenger_profile_picture_background_upload");
        c2r7A0H.A0G("success", z);
        Integer num = nOx.A0B;
        if (num != null) {
            c2r7A0H.A0E("entrypoint", 1 - num.intValue() != 0 ? "MESSENGER_IG_REG_PROFILE" : "NUX_CAMERA");
        }
        C45064LNh.A00(nOx.A00).A03(c2r7A0H);
    }

    private void A05(boolean z) {
        C2R7 c2r7A0H = ECF.A0H("profile_picture_background_upload_submit");
        c2r7A0H.A0E("pigeon_reserved_keyword_module", "messenger_profile_picture_background_upload");
        c2r7A0H.A0G("is_retry", z);
        Integer num = this.A0B;
        if (num != null) {
            c2r7A0H.A0E("entrypoint", 1 - num.intValue() != 0 ? "MESSENGER_IG_REG_PROFILE" : "NUX_CAMERA");
        }
        C45064LNh.A00(this.A00).A03(c2r7A0H);
    }

    public synchronized void A06(MediaResource mediaResource, Integer num) {
        this.A02.A01();
        C0CO.A06(C18O.A1W(mediaResource.A0R, C5VO.A08), "The resource should be treated as an ENT_PHOTO to be a valid profile picture candidate.");
        this.A0B = num;
        if (mediaResource.equals(this.A06)) {
            A07();
        } else {
            A03(this);
            this.A08 = C0RG.A01;
            this.A06 = mediaResource;
            A00();
            A01(this);
            A05(false);
        }
    }

    public synchronized boolean A07() {
        this.A02.A01();
        if (this.A06 == null) {
            return false;
        }
        int iIntValue = this.A08.intValue();
        if (iIntValue == 0 || iIntValue == 2) {
            this.A08 = C0RG.A01;
            A00();
        }
        A05(true);
        return true;
    }
}
