package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.attachments.ImageAttachmentUris;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.video.player.RichVideoPlayer;

/* renamed from: X.9PH */
/* loaded from: classes5.dex */
public final class C9PH extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImageAttachmentData A01;

    public C9PH() {
        super("SelfieStickerComponent");
    }

    @Override // p000X.AbstractC63432tz
    public void A0r(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C44301x5 c44301x5, C49852Hm c49852Hm, int i, int i2) throws Resources.NotFoundException {
        C18O.A1M(c41681s6, 0, c44301x5);
        int dimensionPixelSize = AbstractC165607oQ.A09(c41681s6).getDimensionPixelSize(C01882._name_removed__res_0x7f190119);
        AbstractC53732aN.A05(c44301x5, i, i2, dimensionPixelSize, dimensionPixelSize);
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x004e  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        Uri uri;
        String str;
        C43961wV c43961wV;
        ImageAttachmentUris imageAttachmentUris;
        C197939Vp c197939Vp = (C197939Vp) obj;
        FbUserSession fbUserSession = this.A00;
        ImageAttachmentData imageAttachmentData = this.A01;
        C18Q.A0W(c197939Vp, fbUserSession, imageAttachmentData);
        if (imageAttachmentData.A07 != C8VT.WEBP || (imageAttachmentUris = imageAttachmentData.A05) == null) {
            MediaResource mediaResource = imageAttachmentData.A09;
            if (mediaResource == null || (uri = mediaResource.A0G) == null || !C24750yX.A03(uri).endsWith(".mp4") || uri.getPath() == null || !AnonymousClass001.A1V(uri.getPath())) {
                return;
            }
            String strValueOf = imageAttachmentData.A0C;
            C43961wV c43961wV2 = c197939Vp.A00;
            if (c43961wV2 == null) {
                str = "draweeViewViewStubHolder";
            } else {
                c43961wV2.A03();
                C43961wV c43961wV3 = c197939Vp.A01;
                str = "playerViewStubHolder";
                if (c43961wV3 != null) {
                    RichVideoPlayer richVideoPlayer = (RichVideoPlayer) AbstractC93744aC.A09(c43961wV3);
                    C45V c45v = new C45V();
                    c45v.A03 = uri;
                    c45v.A04 = C0CP.A03(uri) ? C4DM.A03 : C4DM.A05;
                    VideoDataSource videoDataSource = new VideoDataSource(c45v);
                    C6J1 c6j1 = new C6J1();
                    c6j1.A0Z = videoDataSource;
                    c6j1.A27 = true;
                    c6j1.A0v = true;
                    c6j1.A1D = true;
                    if (strValueOf == null) {
                        strValueOf = String.valueOf(uri.hashCode());
                    }
                    c6j1.A03(strValueOf);
                    VideoPlayerParams videoPlayerParams = new VideoPlayerParams(c6j1);
                    C6J8 c6j8 = new C6J8(fbUserSession);
                    c6j8.A02 = videoPlayerParams;
                    richVideoPlayer.A0P(c6j8.A01());
                    richVideoPlayer.ChJ(EnumC105054wK.A09);
                    c43961wV = c197939Vp.A01;
                    if (c43961wV != null) {
                        c43961wV.A04();
                        return;
                    }
                }
            }
        } else {
            C2CD c2cdA04 = C2F8.A01(imageAttachmentUris.A02).A04();
            C43961wV c43961wV4 = c197939Vp.A01;
            str = "playerViewStubHolder";
            if (c43961wV4 != null) {
                if (c43961wV4.A05()) {
                    ((RichVideoPlayer) c43961wV4.A01()).A0J();
                }
                C43961wV c43961wV5 = c197939Vp.A01;
                if (c43961wV5 != null) {
                    c43961wV5.A03();
                    C43961wV c43961wV6 = c197939Vp.A00;
                    str = "draweeViewViewStubHolder";
                    if (c43961wV6 != null) {
                        ((FbDraweeView) AbstractC93744aC.A09(c43961wV6)).A0A(C197939Vp.A02, c2cdA04);
                        c43961wV = c197939Vp.A00;
                        if (c43961wV != null) {
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x001c, code lost:
    
        if (r1.equals(r0) == false) goto L35;
     */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C9PH c9ph = (C9PH) c1gb;
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c9ph.A00;
                if (fbUserSession == null) {
                    if (fbUserSession2 != null) {
                        return false;
                    }
                }
                ImageAttachmentData imageAttachmentData = this.A01;
                ImageAttachmentData imageAttachmentData2 = c9ph.A01;
                if (imageAttachmentData != null) {
                    if (!imageAttachmentData.equals(imageAttachmentData2)) {
                        return false;
                    }
                } else if (imageAttachmentData2 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.VIEW;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        String str;
        C24750yX.A0G(context, 0);
        C197939Vp c197939Vp = new C197939Vp(context, null, 0);
        c197939Vp.A0T(C01932._name_removed__res_0x7f1e0597);
        c197939Vp.A01 = AbstractC93754aD.A0e(c197939Vp, R.id._name_removed__res_0x7f0b1848);
        c197939Vp.A00 = AbstractC93754aD.A0e(c197939Vp, R.id._name_removed__res_0x7f0b071b);
        AbstractC93754aD.A13(context);
        C43961wV c43961wV = c197939Vp.A01;
        if (c43961wV == null) {
            str = "playerViewStubHolder";
        } else {
            c43961wV.A02 = new AHZ(context, 4);
            C43961wV c43961wV2 = c197939Vp.A00;
            if (c43961wV2 != null) {
                c43961wV2.A02 = new AHY();
                return c197939Vp;
            }
            str = "draweeViewViewStubHolder";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
