package p000X;

import android.net.Uri;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.bitmaps.Dimension;
import com.facebook.bitmaps.exceptions.ImageResizingException;
import com.facebook.common.util.ExifOrientation;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.messaging.media.photoquality.PhotoQuality;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.base.Preconditions;
import java.io.File;

/* renamed from: X.NmG */
/* loaded from: classes9.dex */
public final class C49331NmG implements C4G0, InterfaceC50454OTk {
    public FbUserSession A00;
    public C0M4 A01;
    public C48657NEw A02;
    public C117295fK A03;
    public C5VN A04;

    @Override // p000X.InterfaceC50454OTk
    public boolean AEC(FbUserSession fbUserSession, String str) {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:91:0x00c5, code lost:
    
        if (r10 != null) goto L92;
     */
    @Override // p000X.C4G0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public OperationResult BQf(C1NL c1nl) throws Exception {
        C7Qi c7QiA00;
        EnumC37701k2 enumC37701k2;
        String str;
        C7Qi c7QiA002;
        String str2 = c1nl.A06;
        if (!C18M.A00(530).equals(str2) && !C18M.A00(531).equals(str2)) {
            throw AbstractC10760Rg.A04("Unknown operation type: ", str2);
        }
        Bundle bundle = c1nl.A00;
        MediaResource mediaResource = (MediaResource) bundle.getParcelable("mediaResource");
        Preconditions.checkNotNull(mediaResource);
        if (C183888l0.A02(mediaResource)) {
            C5VN c5vn = this.A04;
            FbUserSession fbUserSession = this.A00;
            MediaResource mediaResourceA09 = c5vn.A09(fbUserSession, mediaResource);
            PhotoQuality photoQuality = (PhotoQuality) bundle.getParcelable("photoQuality");
            if (photoQuality != null) {
                int i = bundle.getInt("phase");
                C117295fK c117295fK = this.A03;
                if (i != 2 && (c7QiA002 = C117295fK.A00(c117295fK, mediaResourceA09)) != null) {
                    C117295fK.A03(c7QiA002.A01, c7QiA002.A02, "compression_start");
                }
                Uri uri = mediaResourceA09.A0G;
                int i2 = photoQuality.A01;
                int i3 = photoQuality.A00;
                MSQ msqA00 = this.A02.A00(uri, this.A00, C0RG.A00, AbstractC10760Rg.A0i("media_upload", "_", i), ".jpg", i2, i3);
                int iIntValue = msqA00.A02.intValue();
                if (iIntValue != 0) {
                    if (iIntValue == 1) {
                        Exception exc = msqA00.A01;
                        if (!(exc instanceof ImageResizingException) || ((ImageResizingException) exc).mRetryMightWork || exc == null) {
                            long j = mediaResourceA09.A07;
                            if (j > 0 && j <= 25000000) {
                                if (exc != null) {
                                    c117295fK.A0G(mediaResourceA09, exc, i, true);
                                }
                                enumC37701k2 = EnumC37701k2.OTHER;
                                str = "Resize failed with null result.";
                            }
                        }
                        c117295fK.A0G(mediaResourceA09, exc, i, false);
                        throw exc;
                    }
                    C18N.A0I(this.A01).DBR("photo_resize_invalid_state", "Result state unknown");
                    throw AnonymousClass001.A0P(ECE.A00(398));
                }
                File file = msqA00.A00;
                if (file != null && i != 2 && (c7QiA00 = C117295fK.A00(c117295fK, mediaResourceA09)) != null) {
                    C2R7 c2r7 = c7QiA00.A01;
                    C117295fK.A03(c2r7, c7QiA00.A02, "compression_finish");
                    c2r7.A0G("resize_skipped_from_cache", false);
                    c2r7.A0C(AbstractC93724aA.A00(393), i2);
                    c2r7.A0C("compression_quality", i3);
                    Dimension dimensionA03 = C54035Qmg.A03(file.getPath());
                    c2r7.A0C(AbstractC93724aA.A00(1114), dimensionA03.A01);
                    c2r7.A0C(AbstractC93724aA.A00(1113), dimensionA03.A00);
                }
                File file2 = msqA00.A00;
                if (file2 == null) {
                    return OperationResult.A00;
                }
                C5VS c5vs = new C5VS();
                c5vs.A08(mediaResourceA09);
                c5vs.A0S = mediaResourceA09;
                c5vs.A03(Uri.fromFile(file2));
                c5vs.A0x = mediaResourceA09.A0y;
                c5vs.A04 = 0;
                c5vs.A00 = 0;
                c5vs.A04(ExifOrientation.A0A);
                c5vs.A07 = 0L;
                return OperationResult.A05(c5vn.A09(fbUserSession, new MediaResource(c5vs)));
            }
            enumC37701k2 = EnumC37701k2.OTHER;
            str = "PhotoQuality is required but was null.";
        } else {
            enumC37701k2 = EnumC37701k2.OTHER;
            str = "MediaResource is not a photo.";
        }
        return OperationResult.A03(enumC37701k2, str);
    }
}
