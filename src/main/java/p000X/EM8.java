package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.attachments.VideoAttachmentData;
import com.facebook.messaging.media.prefetch.XMACacheData;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.exoserviceclient.FbVpsController;
import com.google.common.collect.ImmutableMap;
import java.io.IOException;

/* loaded from: classes7.dex */
public final class EM8 implements Runnable {
    public static final String __redex_internal_original_name = "MediaPrefetchHandler$4";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ VideoAttachmentData A01;
    public final /* synthetic */ C123085qr A02;
    public final /* synthetic */ Message A03;
    public final /* synthetic */ Integer A04;
    public final /* synthetic */ boolean A05;
    public final /* synthetic */ boolean A06;

    public EM8(FbUserSession fbUserSession, VideoAttachmentData videoAttachmentData, C123085qr c123085qr, Message message, Integer num, boolean z, boolean z2) {
        this.A02 = c123085qr;
        this.A01 = videoAttachmentData;
        this.A03 = message;
        this.A00 = fbUserSession;
        this.A04 = num;
        this.A05 = z;
        this.A06 = z2;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x019c  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() throws IOException {
        boolean z;
        boolean z2;
        String str;
        boolean z3;
        boolean z4;
        String str2;
        C118265hN c118265hNBG0;
        ImmutableMap immutableMap;
        C123085qr c123085qr = this.A02;
        long jA0D = C18P.A0D(c123085qr.A02);
        if (jA0D - C123085qr.A0J > 90000) {
            C0M4 c0m4 = c123085qr.A03;
            if (((FbVpsController) c0m4.get()).A0L()) {
                c0m4.get();
                C123085qr.A0J = jA0D;
            }
        }
        VideoAttachmentData videoAttachmentData = this.A01;
        VideoDataSource videoDataSourceA00 = videoAttachmentData.A00();
        if (videoDataSourceA00 == null || C0CP.A03(videoDataSourceA00.A07)) {
            return;
        }
        String str3 = videoAttachmentData.A0K;
        Message message = this.A03;
        InterfaceC22304AjR interfaceC22304AjR = message.A09;
        if (interfaceC22304AjR == null) {
            C0M4 c0m42 = c123085qr.A0E;
            C139336fj c139336fj = (C139336fj) c0m42.get();
            FbUserSession fbUserSession = this.A00;
            if (c139336fj.A03(fbUserSession, str3) == null) {
                Attachment attachment = (Attachment) AbstractC53412Zr.A09(message.A10, null);
                if (attachment != null && (immutableMap = attachment.A09) != null && immutableMap.containsKey("dash_manifest")) {
                    C45V c45vA00 = C4NU.A00(videoDataSourceA00);
                    c45vA00.A07 = AbstractC165607oQ.A1A(immutableMap, "dash_manifest");
                    videoDataSourceA00 = new VideoDataSource(c45vA00);
                }
                String str4 = videoDataSourceA00.A0B;
                if (str4 != null) {
                    ((C139336fj) c0m42.get()).A07(fbUserSession, new XMACacheData(str4, String.valueOf(videoDataSourceA00.A07)), str3);
                }
            }
        }
        FbUserSession fbUserSession2 = this.A00;
        Integer num = this.A04;
        boolean z5 = this.A05;
        boolean z6 = this.A06;
        if (interfaceC22304AjR == null || (c118265hNBG0 = interfaceC22304AjR.BG0()) == null) {
            z = false;
        } else {
            z = true;
            if (c118265hNBG0.AyI() == null) {
            }
        }
        Attachment attachment2 = (Attachment) AbstractC53412Zr.A09(message.A10, null);
        ParticipantInfo participantInfo = message.A0L;
        if (participantInfo != null) {
            z2 = participantInfo.A08 == C1CR.A05;
        }
        boolean z7 = interfaceC22304AjR == null && (attachment2 == null || !attachment2.A00()) && !z2;
        if (z || z7) {
            C0M4 c0m43 = c123085qr.A0E;
            XMACacheData xMACacheDataA03 = ((C139336fj) c0m43.get()).A03(fbUserSession2, str3);
            if (xMACacheDataA03 == null || !AbstractC29281Ij.A09(xMACacheDataA03.dashManifest)) {
                if (AbstractC29281Ij.A09(videoDataSourceA00.A0B) || C123085qr.A09(videoDataSourceA00)) {
                    if (xMACacheDataA03 != null) {
                        str = xMACacheDataA03.dashManifest;
                        if (AbstractC29281Ij.A09(str) && !C123085qr.A08(c123085qr, xMACacheDataA03)) {
                            if (!z6) {
                                ((C139336fj) c0m43.get()).A06(xMACacheDataA03, str3);
                            }
                        }
                    }
                    if (z) {
                        C139336fj c139336fj2 = (C139336fj) c0m43.get();
                        c0m43.get();
                        c139336fj2.A05(fbUserSession2, message, num, str3, 0, 500);
                    } else if (z7) {
                        C139336fj c139336fj3 = (C139336fj) c0m43.get();
                        c0m43.get();
                        c139336fj3.A04(fbUserSession2, message, num, str3, 0, 500);
                    }
                }
            } else if (C0CU.A02(videoDataSourceA00.A07)) {
                str = xMACacheDataA03.progressiveUrl;
                if (AbstractC29281Ij.A09(str)) {
                    if (z) {
                    }
                } else if (z) {
                }
            }
        }
        XMACacheData xMACacheDataA032 = ((C139336fj) c123085qr.A0E.get()).A03(fbUserSession2, str3);
        String str5 = videoDataSourceA00.A0B;
        boolean z8 = false;
        if (str5 != null) {
            z3 = C123085qr.A09(videoDataSourceA00);
        }
        if (xMACacheDataA032 == null || xMACacheDataA032.dashManifest == null) {
            z4 = true;
        } else {
            z4 = false;
            if (C123085qr.A08(c123085qr, xMACacheDataA032)) {
            }
        }
        if (z5) {
            C0M4 c0m44 = c123085qr.A0D;
            c0m44.get();
            C28061Ce c28061Ce = C111485Kq.A02;
            ((C111485Kq) c0m44.get()).A02(str3, ((C6GH) c123085qr.A08.get()).A06(message));
        }
        if (z3) {
            if (z4) {
                Uri uri = videoDataSourceA00.A07;
                boolean zA02 = C0CU.A02(uri);
                if (xMACacheDataA032 != null && xMACacheDataA032.progressiveUrl != null && !C123085qr.A08(c123085qr, xMACacheDataA032)) {
                    z8 = true;
                }
                if (zA02) {
                    if (!z8 || (str2 = xMACacheDataA032.progressiveUrl) == null) {
                        return;
                    } else {
                        uri = Uri.parse(str2);
                    }
                }
                if (uri != null) {
                    C123085qr.A02(uri, fbUserSession2, c123085qr, num, str3, null, z5);
                    return;
                }
                return;
            }
            str5 = xMACacheDataA032.dashManifest;
        }
        if (str5 != null) {
            C123085qr.A02(Uri.EMPTY, fbUserSession2, c123085qr, num, str3, str5, z5);
        }
    }
}
