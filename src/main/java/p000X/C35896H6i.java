package p000X;

import android.content.Context;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.util.ExifOrientation;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.attachment.VideoData;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.xapp.messaging.threadview.model.video.VideoAttachment;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* renamed from: X.H6i */
/* loaded from: classes7.dex */
public final class C35896H6i implements InterfaceC22148AgY {
    public Context A00;
    public C273418w A01;
    public C273418w A02;
    public Set A03;

    private final Uri A00(Attachment attachment, boolean z) {
        VideoData videoData = attachment.A08;
        if (videoData != null) {
            Uri uri = videoData.A0B;
            if (!C0CU.A02(uri)) {
                C24750yX.A0F(uri);
                return uri;
            }
        }
        C1921994c c1921994c = (C1921994c) C273418w.A0D(this.A02);
        Uri.Builder builderAZK = ((InterfaceC76523fT) AbstractC272018e.A05(98451)).AZK();
        builderAZK.appendEncodedPath(AbstractC76793hO.A00(574));
        FbUserSession fbUserSession = c1921994c.A00;
        if (!((FbUserSessionImpl) fbUserSession).A04) {
            builderAZK.appendQueryParameter("access_token", C1CL.A00(fbUserSession).mAuthToken);
        }
        Uri.Builder builderAppendQueryParameter = builderAZK.appendQueryParameter("id", attachment.A0H).appendQueryParameter("preview", String.valueOf(z));
        if (videoData != null) {
            builderAppendQueryParameter.appendQueryParameter("video", videoData.A0B.getLastPathSegment());
        }
        return ECG.A06(builderAppendQueryParameter);
    }

    @Override // p000X.InterfaceC22148AgY
    public /* bridge */ /* synthetic */ AbstractC187598s8 A4j(Message message) {
        Uri uriA04;
        int i;
        int i2;
        ImmutableList immutableList = message.A10;
        if (AbstractC165607oQ.A1a(immutableList) && AbstractC165607oQ.A1a(C4IA.A01(message))) {
            throw C18N.A0k();
        }
        C130846Do c130846Do = new C130846Do();
        Attachment attachment = (Attachment) ECF.A1C(immutableList);
        ImmutableList immutableListA01 = C4IA.A01(message);
        MediaResource mediaResource = (MediaResource) ECF.A1C(immutableListA01);
        MediaResource mediaResource2 = (MediaResource) ECF.A1C(immutableListA01);
        Attachment attachment2 = (Attachment) AbstractC12100Xa.A0V(immutableList);
        ImmutableList.Builder builder = ImmutableList.builder();
        if (mediaResource2 != null) {
            Parcelable.Creator creator = VideoDataSource.CREATOR;
            C45V c45v = new C45V();
            c45v.A03 = mediaResource2.A0G;
            c45v.A04 = C4DM.A03;
            RectF rectF = mediaResource2.A0C;
            if (rectF != null) {
                c45v.A00 = rectF;
            }
            c45v.A05 = mediaResource2.A17 ? EnumC90224Ix.A02 : EnumC90224Ix.A03;
            builder.add((Object) new VideoDataSource(c45v));
        }
        if (attachment2 != null) {
            Uri uriA00 = A00(attachment2, false);
            Parcelable.Creator creator2 = VideoDataSource.CREATOR;
            C45V c45v2 = new C45V();
            c45v2.A03 = uriA00;
            c45v2.A04 = C4DM.A05;
            ImmutableMap immutableMap = attachment2.A09;
            if (immutableMap != null && immutableMap.containsKey("dash_manifest")) {
                c45v2.A07 = AbstractC165607oQ.A1A(immutableMap, "dash_manifest");
            }
            builder.add((Object) new VideoDataSource(c45v2));
        }
        ImmutableList immutableListA012 = C1C4.A01(builder);
        C140756iD c140756iD = new C140756iD();
        c140756iD.A00(immutableListA012);
        if (mediaResource != null) {
            if (!C183888l0.A03(mediaResource)) {
                throw C18N.A0k();
            }
            ExifOrientation exifOrientation = mediaResource.A0H;
            if (exifOrientation == ExifOrientation.A07 || exifOrientation == ExifOrientation.A06) {
                i = mediaResource.A00;
                i2 = mediaResource.A04;
            } else {
                i = mediaResource.A04;
                i2 = mediaResource.A00;
            }
            C5VT c5vt = mediaResource.A0P;
            EnumC55022cq enumC55022cq = c5vt.A00() ? EnumC55022cq.QUICKCAM : c5vt.isVideoMailSource ? EnumC55022cq.VIDEO_MAIL : EnumC55022cq.VIDEO_ATTACHMENT;
            c140756iD.A06 = i;
            c140756iD.A03 = i2;
            c140756iD.A07 = mediaResource.A00();
            c140756iD.A09 = mediaResource.A07;
            c140756iD.A0C = mediaResource.A0F;
            c140756iD.A0D = enumC55022cq;
            c140756iD.A0G = "";
            c140756iD.A0E = mediaResource;
            int i3 = mediaResource.A02;
            if (i3 > 0) {
                c140756iD.A0A = i3;
            }
            int i4 = mediaResource.A01;
            if (i4 > 0) {
                c140756iD.A08 = i4;
            }
        }
        if (attachment != null) {
            c140756iD.A0K = attachment.A00();
            VideoData videoData = attachment.A08;
            if (videoData != null) {
                String str = videoData.A0F;
                if (str != null) {
                    uriA04 = null;
                    try {
                        uriA04 = C0C4.A04(AbstractC10760Rg.A0Z("data:image/jpeg;charset=utf-8;base64,", str));
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                } else {
                    uriA04 = null;
                }
                c140756iD.A06 = videoData.A08;
                c140756iD.A03 = videoData.A05;
                c140756iD.A05 = videoData.A07;
                c140756iD.A07 = TimeUnit.SECONDS.toMillis(videoData.A03);
                c140756iD.A09 = attachment.A00;
                Uri uriA002 = videoData.A0C;
                if (C0CU.A02(uriA002)) {
                    uriA002 = A00(attachment, true);
                }
                c140756iD.A0C = uriA002;
                c140756iD.A0B = uriA04;
                String str2 = attachment.A0H;
                c140756iD.A0G = str2;
                if (str2 == null) {
                    C2N6.A07(str2, "id");
                    throw C0RU.createAndThrow();
                }
                c140756iD.A0D = videoData.A0D;
                c140756iD.A04 = videoData.A06;
            } else {
                Set set = this.A03;
                String str3 = message.A1f;
                if (!AbstractC12100Xa.A15(set, str3)) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append(AbstractC76793hO.A00(109));
                    sbA0k.append("fbid: ");
                    sbA0k.append(attachment.A0H);
                    sbA0k.append(AbstractC76793hO.A00(103));
                    sbA0k.append(attachment.A0I);
                    sbA0k.append(AbstractC76793hO.A00(102));
                    sbA0k.append(attachment.A00);
                    sbA0k.append("\nid: ");
                    sbA0k.append(attachment.A0K);
                    sbA0k.append(AbstractC76793hO.A00(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1));
                    sbA0k.append(attachment.A0N);
                    AnonymousClass001.A1F(AbstractC76793hO.A00(101), "\nid: ", str3, sbA0k);
                    sbA0k.append("\nmsgType: ");
                    sbA0k.append(message.A04());
                    sbA0k.append(AbstractC76793hO.A00(241));
                    sbA0k.append(message.A02());
                    C18960nH.A0G(AbstractC76793hO.A00(309), C24750yX.A03(sbA0k));
                    if (str3 == null) {
                        throw C18N.A0j();
                    }
                    set.add(str3);
                }
            }
        }
        c130846Do.A00 = new VideoAttachment(c140756iD);
        return c130846Do;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0026  */
    @Override // p000X.InterfaceC22148AgY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean BVP(Message message) {
        ImmutableList immutableList = message.A10;
        if (immutableList.size() != 1 || ECF.A0j(immutableList, 0).A08 == null) {
            ImmutableList immutableListA01 = C4IA.A01(message);
            if (immutableListA01.size() == 1 && C183888l0.A03(AbstractC93734aB.A0r(immutableListA01, 0))) {
                C273418w.A0G(this.A01);
                ParticipantInfo participantInfo = message.A0L;
                if (participantInfo != null && participantInfo.A0G.f3830id != null) {
                    return true;
                }
            }
        }
        return false;
    }
}
