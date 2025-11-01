package p000X;

import android.content.Context;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.ExifOrientation;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.model.MediaUploadResult;
import com.facebook.xapp.messaging.threadview.model.video.VideoAttachment;
import java.io.IOException;

/* renamed from: X.6yh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C150036yh implements InterfaceC30102E8o {
    public final FbUserSession A00;
    public final C51X A01 = (C51X) C272118f.A01(68224);
    public final C5VN A02 = (C5VN) C272118f.A01(49287);
    public final C150046yi A03;
    public final C150006ye A04;

    public C150036yh(FbUserSession fbUserSession, Context context) {
        this.A04 = (C150006ye) AbstractC272018e.A07(context, 67170);
        this.A03 = (C150046yi) AbstractC272018e.A07(context, 67171);
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC30102E8o
    public Message A4r(ThreadKey threadKey, InterfaceC164647mX interfaceC164647mX) throws IOException {
        C113945We c113945We;
        VideoAttachment videoAttachment;
        MediaResource mediaResourceA0p;
        C24750yX.A0I(interfaceC164647mX, threadKey);
        if (!(interfaceC164647mX instanceof C113945We) || (videoAttachment = (c113945We = (C113945We) interfaceC164647mX).A00) == null || (mediaResourceA0p = videoAttachment.A0E) == null) {
            return null;
        }
        C150046yi c150046yi = this.A03;
        Uri uri = mediaResourceA0p.A0G;
        C24750yX.A0G(uri, 0);
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        int i = 0;
        try {
            try {
                mediaMetadataRetriever.setDataSource((Context) AbstractC93744aC.A0f(c150046yi.A00, 66026), uri);
                String strExtractMetadata = mediaMetadataRetriever.extractMetadata(24);
                if (strExtractMetadata != null) {
                    i = Integer.parseInt(strExtractMetadata);
                }
            } catch (IllegalArgumentException e) {
                C18960nH.A0H("VideoRotationHelper", "IllegalArgumentException thrown when getting media rotation. Probably an invalid Uri", e);
            } catch (RuntimeException e2) {
                C18960nH.A0H("VideoRotationHelper", "RuntimeException thrown when getting media rotation.", e2);
            }
            if (i > 0) {
                ExifOrientation exifOrientationA02 = C0RE.A02(ExifOrientation.A04, i);
                C5VS c5vs = new C5VS();
                c5vs.A07(C5VO.A0I);
                c5vs.A08(mediaResourceA0p);
                c5vs.A04(exifOrientationA02);
                mediaResourceA0p = AbstractC93734aB.A0p(c5vs);
            }
            String strValueOf = c113945We.A0A;
            if (strValueOf == null) {
                strValueOf = String.valueOf(this.A01.A02());
            }
            C5VS c5vsA01 = C5VS.A01(mediaResourceA0p);
            c5vsA01.A07(C5VO.A0I);
            c5vsA01.A0z = strValueOf;
            c5vsA01.A0U = new MediaUploadResult(videoAttachment.A0G);
            C5VN c5vn = this.A02;
            FbUserSession fbUserSession = this.A00;
            c5vn.A0C(fbUserSession, c5vsA01);
            return this.A04.A00(fbUserSession, threadKey, AbstractC93734aB.A0p(c5vsA01), AbstractC156447Ve.A00(interfaceC164647mX), strValueOf);
        } finally {
            mediaMetadataRetriever.release();
        }
    }
}
