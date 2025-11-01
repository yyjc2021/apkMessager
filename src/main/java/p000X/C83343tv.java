package p000X;

import android.graphics.RectF;
import android.net.Uri;
import android.os.Parcelable;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.ExifOrientation;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.attachments.AudioAttachmentData;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.attachments.ImageAttachmentUris;
import com.facebook.messaging.attachments.VideoAttachmentData;
import com.facebook.messaging.composer.mediaclips.avataraudiomessages.msys.data.AvatarAudioMessagePose;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.attachment.AttachmentImageMap;
import com.facebook.messaging.model.attachment.AudioData;
import com.facebook.messaging.model.attachment.ImageData;
import com.facebook.messaging.model.attachment.ImageUrl;
import com.facebook.messaging.model.attachment.VideoData;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessageRepliedTo;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.threadview.model.audio.WaveformData;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.regex.Pattern;

/* renamed from: X.3tv */
/* loaded from: classes3.dex */
public final class C83343tv {
    public static final Pattern A0A = Pattern.compile("_[ts]\\.jpg$");
    public static final Pattern A0B = Pattern.compile("\\/[ts]([^/]+\\.jpg)$");
    public final C82883ss A08 = (C82883ss) C272118f.A01(32873);
    public final C82893st A09 = (C82893st) C272118f.A01(32874);
    public final C82903su A07 = (C82903su) C272118f.A01(32875);
    public final C83353tw A02 = (C83353tw) C272118f.A01(32880);
    public final C83363tx A04 = (C83363tx) C272118f.A01(32881);
    public final C0M4 A01 = new C271818c(65727);
    public final C83383tz A03 = (C83383tz) AbstractC272018e.A05(100073);
    public final C0M4 A00 = new C271818c(67424);
    public final C0M4 A06 = new C271818c(69370);
    public final Set A05 = new C0SN(0);

    private Uri A00(Attachment attachment, String str, String str2) {
        Uri.Builder builderA01 = AbstractC29281Ij.A0A(str2) ? this.A02.A01(null) : this.A02.A01(str2);
        if (str != null && !str.startsWith("m_")) {
            str = AbstractC10760Rg.A0Z("m_", str);
        }
        builderA01.appendQueryParameter("mid", str);
        builderA01.appendQueryParameter("aid", attachment != null ? attachment.A0K : ConstantsKt.CAMERA_ID_BACK);
        return builderA01.build();
    }

    public static ImageAttachmentData A01(MediaResource mediaResource) {
        int i;
        int i2;
        ImageAttachmentUris imageAttachmentUris = new ImageAttachmentUris(mediaResource.A0G);
        ExifOrientation exifOrientation = mediaResource.A0H;
        if (exifOrientation == ExifOrientation.A07 || exifOrientation == ExifOrientation.A06 || exifOrientation == ExifOrientation.A08 || exifOrientation == ExifOrientation.A09) {
            i = mediaResource.A00;
            i2 = mediaResource.A04;
        } else {
            i = mediaResource.A04;
            i2 = mediaResource.A00;
        }
        boolean z = mediaResource.A1C;
        String str = mediaResource.A0p;
        boolean z2 = mediaResource.A0R == C5VO.A0H;
        String str2 = mediaResource.A0y;
        return new ImageAttachmentData(null, imageAttachmentUris, null, null, mediaResource, null, null, str, null, null, str2 != null ? str2 : null, null, i2, i, 0L, false, false, z2, false, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:157:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x00ec  */
    /* JADX WARN: Type inference failed for: r0v14, types: [com.facebook.messaging.model.attachment.ImageUrl] */
    /* JADX WARN: Type inference failed for: r0v18, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r0v21, types: [com.facebook.messaging.model.attachment.ImageUrl] */
    /* JADX WARN: Type inference failed for: r0v24, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r0v33 */
    /* JADX WARN: Type inference failed for: r0v36, types: [com.facebook.messaging.model.attachment.ImageUrl] */
    /* JADX WARN: Type inference failed for: r0v40, types: [com.facebook.messaging.model.attachment.ImageUrl] */
    /* JADX WARN: Type inference failed for: r0v45, types: [com.facebook.messaging.model.attachment.ImageUrl] */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.facebook.messaging.model.attachment.ImageUrl] */
    /* JADX WARN: Type inference failed for: r0v50, types: [com.facebook.messaging.model.attachment.ImageUrl] */
    /* JADX WARN: Type inference failed for: r0v60 */
    /* JADX WARN: Type inference failed for: r0v61 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private ImageAttachmentUris A02(FbUserSession fbUserSession, Attachment attachment, AttachmentImageMap attachmentImageMap, String str, boolean z) {
        C131126Ev c131126Ev;
        Object objA00;
        boolean z2;
        Uri uriA04 = null;
        if (attachmentImageMap == null) {
            return null;
        }
        Uri uriA00 = z ? A00(attachment, str, null) : null;
        Object objA01 = AbstractC131116Eu.A01(attachmentImageMap);
        if (objA01 != 0) {
            c131126Ev = new C131126Ev();
            objA00 = attachmentImageMap.A00(C2d6.A02);
            if (objA00 != 0) {
                Uri uriA042 = C0C4.A04(objA00.A02);
                objA01 = uriA042;
                if (uriA042 != null) {
                    c131126Ev.A02 = uriA042;
                    objA00 = attachmentImageMap.A00(C2d6.A05);
                    if (objA00 != 0) {
                        c131126Ev.A04 = C0C4.A02(new C83953vD((C0NH) this.A01.get(), "SecureUriParser"), objA00.A02);
                        objA00 = attachmentImageMap.A00(C2d6.A04);
                        if (objA00 != 0) {
                            String str2 = objA00.A02;
                            Uri uriA043 = null;
                            try {
                                uriA043 = C0C4.A04(str2);
                            } catch (SecurityException | UnsupportedOperationException unused) {
                            }
                            c131126Ev.A03 = uriA043;
                            objA00 = attachmentImageMap.A00(C2d6.A03);
                            if (objA00 != 0) {
                                String str3 = objA00.A02;
                                Uri uriA044 = null;
                                try {
                                    uriA044 = C0C4.A04(str3);
                                } catch (SecurityException | UnsupportedOperationException unused2) {
                                }
                                c131126Ev.A01 = uriA044;
                                C2d6 c2d6 = C2d6.A01;
                                ImageUrl imageUrlA00 = attachmentImageMap.A00(c2d6);
                                if (imageUrlA00 != null && imageUrlA00.A02 != null) {
                                    ImageUrl imageUrlA002 = attachmentImageMap.A00(c2d6);
                                    Preconditions.checkNotNull(imageUrlA002);
                                    try {
                                        uriA04 = C0C4.A04(imageUrlA002.A02);
                                    } catch (SecurityException | UnsupportedOperationException unused3) {
                                    }
                                }
                                c131126Ev.A00 = uriA04;
                                c131126Ev.A05 = uriA00;
                                return new ImageAttachmentUris(c131126Ev);
                            }
                        }
                    }
                }
                Preconditions.checkNotNull(objA01);
            }
            Preconditions.checkNotNull(objA00);
        } else {
            for (C2d6 c2d62 : C2d6.values()) {
                ImageUrl imageUrlA003 = attachmentImageMap.A00(c2d62);
                C2d6 c2d63 = C2d6.A02;
                if (imageUrlA003 != null) {
                    String str4 = imageUrlA003.A02;
                    z2 = true;
                    if (str4 == null) {
                    }
                    if (c2d62 != c2d63) {
                        if (!z2) {
                            if (attachment.A06 != null) {
                                this.A00.get();
                                C24750yX.A0G(fbUserSession, 0);
                                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36319987211976569L)) {
                                    ImageUrl imageUrlA004 = attachmentImageMap.A00(c2d63);
                                    if (imageUrlA004 != null && imageUrlA004.A02 != null) {
                                        c131126Ev = new C131126Ev();
                                        objA00 = attachmentImageMap.A00(c2d63);
                                        if (objA00 == 0) {
                                            Preconditions.checkNotNull(objA00);
                                        } else {
                                            String strA0Z = objA00.A02;
                                            if (strA0Z != null) {
                                                if (strA0Z.startsWith("/")) {
                                                    strA0Z = AbstractC10760Rg.A0Z("file://", strA0Z);
                                                }
                                                objA00 = 0;
                                                try {
                                                    objA00 = C0C4.A04(strA0Z);
                                                } catch (SecurityException | UnsupportedOperationException unused4) {
                                                }
                                                if (objA00 != 0) {
                                                    c131126Ev.A02 = objA00;
                                                    C2d6 c2d64 = C2d6.A03;
                                                    ImageUrl imageUrlA005 = attachmentImageMap.A00(c2d64);
                                                    if (imageUrlA005 != null && imageUrlA005.A02 != null) {
                                                        objA00 = attachmentImageMap.A00(c2d64);
                                                        if (objA00 != 0) {
                                                            strA0Z = objA00.A02;
                                                            if (strA0Z != null) {
                                                                if (strA0Z.startsWith("/")) {
                                                                    strA0Z = AbstractC10760Rg.A0Z("file://", strA0Z);
                                                                }
                                                                try {
                                                                    uriA04 = C0C4.A04(strA0Z);
                                                                } catch (SecurityException | UnsupportedOperationException unused5) {
                                                                }
                                                            }
                                                        }
                                                    }
                                                    c131126Ev.A01 = uriA04;
                                                }
                                                Preconditions.checkNotNull(objA00);
                                            }
                                            Preconditions.checkNotNull(strA0Z);
                                        }
                                    }
                                }
                                C18960nH.A04(C83343tv.class, AbstractC131116Eu.A00(attachmentImageMap, str));
                                if (uriA00 == null) {
                                    return null;
                                }
                                c131126Ev = new C131126Ev();
                                c131126Ev.A02 = uriA00;
                                c131126Ev.A05 = uriA00;
                            }
                            return new ImageAttachmentUris(c131126Ev);
                        }
                    } else {
                        if (z2) {
                            if (attachment.A06 != null) {
                            }
                            return new ImageAttachmentUris(c131126Ev);
                        }
                    }
                }
                z2 = false;
                if (c2d62 != c2d63) {
                }
            }
            c131126Ev = new C131126Ev();
            objA00 = attachmentImageMap.A00(C2d6.A02);
            if (objA00 != 0) {
                Uri uriA045 = C0C4.A04(objA00.A02);
                objA01 = uriA045;
                if (uriA045 != null) {
                    c131126Ev.A02 = uriA045;
                    return new ImageAttachmentUris(c131126Ev);
                }
                Preconditions.checkNotNull(objA01);
            }
            Preconditions.checkNotNull(objA00);
        }
        throw C0RU.createAndThrow();
    }

    public static VideoAttachmentData A03(C83343tv c83343tv, Message message) {
        String strA0t;
        InterfaceC22304AjR interfaceC22304AjR = message.A09;
        Preconditions.checkNotNull(interfaceC22304AjR);
        C118265hN c118265hNBG0 = interfaceC22304AjR.BG0();
        Preconditions.checkNotNull(c118265hNBG0);
        C138736ef c138736efAyI = c118265hNBG0.AyI();
        if (c138736efAyI == null) {
            return null;
        }
        ImmutableList immutableListA07 = c83343tv.A07(c138736efAyI, message);
        HT4 ht4A0J = C18N.A0J(c138736efAyI, C119085j7.class, -1967793586, 537206042);
        if (ht4A0J == null) {
            ht4A0J = c138736efAyI.A0x();
        }
        Uri uri = null;
        AnonymousClass492 anonymousClass492 = AnonymousClass492.FACEBOOK_STORY_ATTACHMENT;
        int intValue = c138736efAyI.getIntValue(113126854);
        int intValue2 = c138736efAyI.getIntValue(-1221029593);
        String strA0m = c138736efAyI.A0m();
        Preconditions.checkNotNull(strA0m);
        int intValue3 = c138736efAyI.getIntValue(115581542);
        EnumC55022cq enumC55022cq = EnumC55022cq.VIDEO_ATTACHMENT;
        if (ht4A0J != null && (strA0t = ht4A0J.A0t(116076)) != null) {
            try {
                Uri uriA04 = C0C4.A04(strA0t);
                if (uriA04 != null) {
                    uri = uriA04;
                }
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
        }
        return new VideoAttachmentData(null, null, uri, anonymousClass492, enumC55022cq, null, null, null, strA0m, null, null, null, null, immutableListA07, 0, 0, intValue3, -1, 0, 0, intValue2, 0, 0, 0, intValue, false, false, false);
    }

    private AvatarAudioMessagePose A04(AudioData audioData, Message message) {
        C2A9 c2a9A04;
        Long l = audioData.A06;
        if (l != null) {
            long jLongValue = l.longValue();
            if (jLongValue <= 2147483647L) {
                String str = audioData.A08;
                if (!AbstractC29281Ij.A0A(str)) {
                    String str2 = audioData.A0B;
                    if (!AbstractC29281Ij.A0A(str2)) {
                        String str3 = audioData.A07;
                        if (!AbstractC29281Ij.A0A(str3)) {
                            String str4 = audioData.A0A;
                            if (!AbstractC29281Ij.A0A(str4)) {
                                int i = AvatarAudioMessagePose.A0J;
                                return new AvatarAudioMessagePose(str, null, str2, null, "", str3, str4, audioData.A09, AbstractC1519478z.A00(jLongValue), 0L);
                            }
                        }
                    }
                }
                ArrayList arrayList = ((C209609xw) this.A06.get()).A01;
                if (arrayList != null && ((c2a9A04 = message.A04()) == C2A9.A0M || c2a9A04 == C2A9.A0A)) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        AvatarAudioMessagePose avatarAudioMessagePose = (AvatarAudioMessagePose) it.next();
                        if (avatarAudioMessagePose.A00 == jLongValue) {
                            return avatarAudioMessagePose;
                        }
                    }
                }
            }
        }
        return null;
    }

    public static VideoDataSource A05(C138736ef c138736ef) {
        String strA0t = c138736ef.A0t(752641086);
        if (strA0t != null) {
            try {
                Uri uriA04 = C0C4.A04(strA0t);
                if (uriA04 != null) {
                    Parcelable.Creator creator = VideoDataSource.CREATOR;
                    C45V c45v = new C45V();
                    c45v.A03 = uriA04;
                    c45v.A04 = C4DM.A05;
                    c45v.A07 = c138736ef.A0t(-659020924);
                    return new VideoDataSource(c45v);
                }
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
        }
        return null;
    }

    public static VideoDataSource A06(MediaResource mediaResource) {
        RectF rectF = new RectF(VideoDataSource.A0D);
        Uri uri = mediaResource.A0G;
        C4DM c4dm = C4DM.A03;
        RectF rectF2 = mediaResource.A0C;
        if (rectF2 != null) {
            rectF = rectF2;
        }
        return new VideoDataSource(rectF, null, uri, c4dm, mediaResource.A17 ? EnumC90224Ix.A02 : EnumC90224Ix.A03, null);
    }

    private ImmutableList A07(C138736ef c138736ef, Message message) {
        C118265hN c118265hNBG0;
        C138736ef c138736efAyI;
        VideoDataSource videoDataSourceA05;
        VideoDataSource videoDataSourceA06;
        MediaResource mediaResource = (MediaResource) AbstractC53412Zr.A09(C4IA.A01(message), null);
        Attachment attachment = (Attachment) AbstractC53412Zr.A09(message.A10, null);
        ImmutableList.Builder builder = ImmutableList.builder();
        if (mediaResource != null) {
            if (c138736ef != null) {
                videoDataSourceA06 = A05(c138736ef);
                if (videoDataSourceA06 != null) {
                }
            } else {
                videoDataSourceA06 = A06(mediaResource);
            }
            builder.add((Object) videoDataSourceA06);
        }
        if (attachment != null) {
            builder.add((Object) A0D(attachment));
        }
        InterfaceC22304AjR interfaceC22304AjR = message.A09;
        if (interfaceC22304AjR != null && (c118265hNBG0 = interfaceC22304AjR.BG0()) != null && (c138736efAyI = c118265hNBG0.AyI()) != null && (videoDataSourceA05 = A05(c138736efAyI)) != null) {
            builder.add((Object) videoDataSourceA05);
        }
        return builder.build();
    }

    public int A08(Message message) {
        ImmutableList immutableList = message.A10;
        int i = 0;
        if (!immutableList.isEmpty() || !C4IA.A01(message).isEmpty()) {
            C4GG it = immutableList.iterator();
            while (it.hasNext()) {
                if (C82903su.A01((Attachment) it.next())) {
                    i++;
                }
            }
            if (i <= 0) {
                C4GG it2 = C4IA.A01(message).iterator();
                while (it2.hasNext()) {
                    if (C183888l0.A02((MediaResource) it2.next())) {
                        i++;
                    }
                }
            }
        }
        return i;
    }

    @NeverInline
    public int A09(MessageRepliedTo messageRepliedTo) {
        ImmutableList immutableList = messageRepliedTo.A07;
        int i = 0;
        if (!C0DB.A01(immutableList)) {
            C4GG it = immutableList.iterator();
            while (it.hasNext()) {
                if (C82903su.A01((Attachment) it.next())) {
                    i++;
                }
            }
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AudioAttachmentData A0A(Message message, String str) {
        long jA00;
        String str2;
        WaveformData waveformData;
        boolean z;
        String str3;
        if (C82883ss.A00(this.A08, message) == C4DA.AUDIO_CLIP) {
            ImmutableList immutableListA01 = C4IA.A01(message);
            boolean z2 = false;
            if (!immutableListA01.isEmpty()) {
                MediaResource mediaResource = (MediaResource) immutableListA01.get(0);
                long jA002 = mediaResource.A08;
                Uri uri = mediaResource.A0G;
                String str4 = mediaResource.A0p;
                WaveformData waveformData2 = mediaResource.A0a;
                ImmutableList immutableList = message.A10;
                String str5 = "";
                if (immutableList.isEmpty()) {
                    str3 = "";
                } else {
                    Attachment attachment = (Attachment) immutableList.get(0);
                    if (jA002 == 0) {
                        AudioData audioData = attachment.A05;
                        if (audioData != null) {
                            jA002 = audioData.A00;
                            if (jA002 <= 0) {
                                jA002 = C95v.A00(attachment.A0I);
                            }
                        }
                    }
                    AudioData audioData2 = attachment.A05;
                    if (audioData2 != null) {
                        z2 = audioData2.A05;
                        str5 = audioData2.A04;
                        waveformData2 = audioData2.A03;
                        str3 = attachment.A0N;
                        avatarAudioMessagePoseA04 = A04(audioData2, message);
                    } else {
                        str3 = "";
                    }
                    String str6 = attachment.A0E;
                    if (str6 != null) {
                        str4 = str6;
                    }
                }
                return new AudioAttachmentData(uri, avatarAudioMessagePoseA04, waveformData2, str5, str4, str3, null, jA002, z2);
            }
            ImmutableList immutableList2 = message.A10;
            if (!immutableList2.isEmpty()) {
                Attachment attachment2 = (Attachment) immutableList2.get(0);
                AudioData audioData3 = attachment2.A05;
                if (audioData3 != null) {
                    jA00 = audioData3.A00;
                    if (jA00 <= 0) {
                        jA00 = C95v.A00(attachment2.A0I);
                    }
                }
                Uri uriA00 = null;
                if (audioData3 != null) {
                    z = audioData3.A05;
                    str2 = audioData3.A04;
                    waveformData = audioData3.A03;
                    Uri uri2 = audioData3.A02;
                    if (uri2 != null && uri2.getPath() != null && !uri2.getPath().isEmpty() && !C0CU.A02(uri2)) {
                        uriA00 = uri2;
                    }
                    avatarAudioMessagePoseA04 = audioData3.A06 != null ? A04(audioData3, message) : null;
                    if (uriA00 == null) {
                    }
                    return new AudioAttachmentData(uriA00, avatarAudioMessagePoseA04, waveformData, str2, attachment2.A0E, attachment2.A0N, attachment2.A0B, jA00, z);
                }
                str2 = "";
                waveformData = null;
                z = false;
                uriA00 = A00(attachment2, message.A1f, str);
                return new AudioAttachmentData(uriA00, avatarAudioMessagePoseA04, waveformData, str2, attachment2.A0E, attachment2.A0N, attachment2.A0B, jA00, z);
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x00d1, code lost:
    
        if (r46 != null) goto L61;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ImageAttachmentData A0B(FbUserSession fbUserSession, Attachment attachment, MediaResource mediaResource, String str) {
        ImageAttachmentUris imageAttachmentUris;
        ImageData imageData;
        C8VT c8vt;
        C8VT c8vt2 = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        Integer num = null;
        int i = 0;
        boolean z = false;
        boolean zA00 = false;
        String str6 = null;
        String str7 = null;
        long j = 0;
        boolean z2 = false;
        MediaResource mediaResource2 = null;
        int i2 = 0;
        if (attachment != null && (imageData = attachment.A07) != null) {
            i2 = imageData.A01;
            i = imageData.A00;
            str4 = attachment.A0H;
            mediaResource2 = mediaResource;
            z2 = imageData.A07;
            str7 = imageData.A06;
            str2 = imageData.A05;
            str6 = attachment.A0N;
            zA00 = attachment.A00();
            ImmutableMap immutableMap = attachment.A09;
            zEquals = immutableMap != null ? ConstantsKt.CAMERA_ID_BACK.equals(immutableMap.get("is_thumbnail")) : false;
            j = attachment.A02;
            str3 = attachment.A0E;
            str5 = attachment.A0J;
            num = attachment.A0A;
            z = attachment.A04 == EnumC55002cn.SELFIE_STICKER;
            z = attachment.A0R;
            if (str != null) {
                AttachmentImageMap attachmentImageMap = imageData.A03;
                ImageAttachmentUris imageAttachmentUrisA02 = A02(fbUserSession, attachment, attachmentImageMap, str, true);
                imageAttachmentUris = imageAttachmentUrisA02 != null ? imageAttachmentUrisA02 : null;
                AttachmentImageMap attachmentImageMap2 = imageData.A02;
                ImageAttachmentUris imageAttachmentUrisA022 = A02(fbUserSession, attachment, attachmentImageMap2, str, false);
                imageAttachmentUris = imageAttachmentUrisA022 != null ? imageAttachmentUrisA022 : null;
                c8vt = attachmentImageMap != null ? attachmentImageMap.A00 : null;
                if (attachmentImageMap2 != null && (c8vt = attachmentImageMap2.A00) != null) {
                    c8vt2 = c8vt;
                }
                if (imageAttachmentUris == null) {
                    Uri uriA00 = A00(attachment, str, null);
                    C131126Ev c131126Ev = new C131126Ev();
                    c131126Ev.A02 = uriA00;
                    c131126Ev.A05 = uriA00;
                    imageAttachmentUris = new ImageAttachmentUris(c131126Ev);
                }
            }
            Preconditions.checkNotNull(str);
            throw C0RU.createAndThrow();
        }
        return new ImageAttachmentData(imageAttachmentUris, imageAttachmentUris, c8vt2, c8vt, mediaResource2, num, str2, str3, str4, str5, str6, str7, i, i2, j, z, zA00, z, zEquals, z2);
    }

    public VideoAttachmentData A0C(Message message) {
        boolean z;
        if (message == null) {
            return null;
        }
        if (!C82893st.A01(message)) {
            if (C82893st.A00(message)) {
                return A03(this, message);
            }
            return null;
        }
        Attachment attachment = (Attachment) AbstractC53412Zr.A09(message.A10, null);
        MediaResource mediaResource = (MediaResource) AbstractC53412Zr.A09(C4IA.A01(message), null);
        ImmutableList immutableListA07 = A07(null, message);
        int iA00 = 0;
        String str = null;
        String str2 = null;
        int i = 0;
        String str3 = null;
        Integer num = null;
        int i2 = 0;
        boolean z2 = false;
        boolean zA00 = false;
        Uri uri = null;
        int i3 = 0;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        int i4 = 0;
        boolean z3 = false;
        EnumC55022cq enumC55022cqA00 = null;
        Uri uri2 = null;
        MediaResource mediaResource2 = null;
        int i5 = 0;
        AnonymousClass492 anonymousClass492 = AnonymousClass492.MESSAGE_ATTACHMENT;
        if (mediaResource != null) {
            Preconditions.checkArgument(C183888l0.A03(mediaResource));
            C83363tx c83363tx = this.A04;
            int i6 = mediaResource.A04;
            int i7 = mediaResource.A00;
            int iA002 = C0RE.A00(mediaResource.A0H);
            RectF rectF = mediaResource.A0C;
            Preconditions.checkNotNull(rectF);
            Op0 op0 = Op0.A03;
            C24750yX.A0G(rectF, 3);
            ImmutableList immutableListM410of = ImmutableList.m410of();
            C24750yX.A0C(immutableListM410of);
            C50932OhE c50932OhEA00 = AbstractC50878OgF.A00(rectF, c83363tx, op0, immutableListM410of, 0.0f, i6, i7, iA002, 0, -1, false);
            ExifOrientation exifOrientationA02 = C0RE.A02(ExifOrientation.A04, (c50932OhEA00.A0C + c50932OhEA00.A07) % HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH);
            i5 = c50932OhEA00.A0D;
            i2 = c50932OhEA00.A0B;
            if (exifOrientationA02 == ExifOrientation.A07 || exifOrientationA02 == ExifOrientation.A06) {
                i5 = i2;
                i2 = i5;
            }
            enumC55022cqA00 = AbstractC30402ELl.A00(mediaResource);
            iA00 = mediaResource.A00();
            i = (int) mediaResource.A07;
            uri2 = mediaResource.A0F;
            str = mediaResource.A0p;
            str6 = mediaResource.A0z;
            str2 = "";
            mediaResource2 = mediaResource;
            int i8 = mediaResource.A02;
            i = i8 > 0 ? i8 : 0;
            int i9 = mediaResource.A01;
            i = i9 > 0 ? i9 : -1;
            str4 = mediaResource.A0y;
        }
        if (attachment != null) {
            zA00 = attachment.A00();
            str = attachment.A0E;
            str4 = attachment.A0N;
            str6 = attachment.A0P;
            z3 = attachment.A0S;
            Capabilities capabilities = message.A0i;
            if (capabilities != null && capabilities.A00(136) && this.A03.A03) {
                z = true;
                z3 = true;
            } else {
                z = false;
            }
            VideoData videoData = attachment.A08;
            if (videoData != null) {
                iA00 = videoData.A02;
                if (iA00 == 0) {
                    iA00 = (int) (videoData.A03 * 1000);
                }
                i5 = videoData.A08;
                i2 = videoData.A05;
                i4 = videoData.A07;
                i = attachment.A00;
                uri2 = videoData.A0C;
                uri = videoData.A0A;
                str5 = videoData.A0F;
                enumC55022cqA00 = videoData.A0D;
                str2 = attachment.A0H;
                num = attachment.A0A;
                str3 = attachment.A0J;
                z2 = attachment.A0R;
                i3 = z ? 3 : videoData.A06;
            } else {
                Set set = this.A05;
                String str7 = message.A1f;
                if (!set.contains(str7)) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Attachment without videoData info:\n");
                    sbA0k.append("fbid: ");
                    sbA0k.append(attachment.A0H);
                    sbA0k.append("\nfilename: ");
                    sbA0k.append(attachment.A0I);
                    sbA0k.append("\nfileSize: ");
                    sbA0k.append(attachment.A00);
                    sbA0k.append("\nid: ");
                    sbA0k.append(attachment.A0K);
                    sbA0k.append("\nmimeType: ");
                    sbA0k.append(str4);
                    AnonymousClass001.A1F("\n\nmessage info:", "\nid: ", str7, sbA0k);
                    sbA0k.append("\nmsgType: ");
                    sbA0k.append(message.A04());
                    sbA0k.append("\nchannelSource: ");
                    C18N.A0I(this.A01).DBI("MESSENGER_INLINE_VIDEO_ATTACHMENT_WITHOUT_VIDEO_DATA", AnonymousClass001.A0b(message.A02(), sbA0k));
                    set.add(str7);
                }
            }
        }
        return new VideoAttachmentData(null, uri, uri2, anonymousClass492, enumC55022cqA00, mediaResource2, num, str, str2, str3, str4, str5, str6, immutableListA07, 0, 0, iA00, i, i, 0, i2, i3, i4, i, i5, z2, zA00, z3);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public VideoDataSource A0D(Attachment attachment) {
        Uri uriBuild;
        Uri uri;
        VideoData videoData = attachment.A08;
        if (videoData != null) {
            uriBuild = videoData.A0B;
            if (C0CU.A02(uriBuild)) {
                String str = videoData.A0G;
                if (str != null) {
                    C83353tw c83353tw = this.A02;
                    Uri uriA04 = null;
                    try {
                        uriA04 = C0C4.A04(str);
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                    Uri.Builder builder = null;
                    if (uriA04 != null) {
                        Uri.Builder builderEncodedFragment = C83353tw.A01.buildUpon().encodedPath(uriA04.getEncodedPath()).encodedQuery(uriA04.getEncodedQuery()).encodedFragment(uriA04.getEncodedFragment());
                        if (!TextUtils.isEmpty(str)) {
                            builderEncodedFragment.appendQueryParameter("device_id", C30851Pw.A00((C30851Pw) c83353tw.A00.get()).A01);
                            C83353tw.A00(builderEncodedFragment, null);
                        }
                        builder = builderEncodedFragment;
                    }
                    Preconditions.checkNotNull(builder);
                    uriBuild = builder.build();
                } else {
                    Uri.Builder builderAZK = ((InterfaceC76523fT) AbstractC272018e.A05(98451)).AZK();
                    builderAZK.appendEncodedPath("method/messaging.attachmentRedirect");
                    C83353tw.A00(builderAZK, null);
                    builderAZK.appendQueryParameter("id", attachment.A0H);
                    builderAZK.appendQueryParameter("preview", "false");
                    if (videoData != null) {
                        builderAZK.appendQueryParameter("video", videoData.A0B.getLastPathSegment());
                    }
                    uriBuild = builderAZK.build();
                }
            }
        }
        Parcelable.Creator creator = VideoDataSource.CREATOR;
        C45V c45v = new C45V();
        c45v.A03 = uriBuild;
        c45v.A04 = C4DM.A05;
        if (videoData != null && (uri = videoData.A09) != null) {
            c45v.A02 = uri;
        }
        ImmutableMap immutableMap = attachment.A09;
        if (immutableMap != null && immutableMap.containsKey("dash_manifest")) {
            c45v.A07 = (String) immutableMap.get("dash_manifest");
        }
        return new VideoDataSource(c45v);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ImmutableList A0E(Message message) {
        ImmutableList.Builder builder;
        String str = message.A1f;
        if (str != null) {
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A00(), 65552);
            FbUserSession fbUserSession = C19p.A07;
            FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
            C2A9 c2a9A04 = message.A04();
            if (c2a9A04 == C2A9.A0Q) {
                return ImmutableList.m411of((Object) A0B(fbUserSessionA06, null, null, str));
            }
            ImmutableList immutableList = message.A10;
            if (!immutableList.isEmpty() || !C4IA.A01(message).isEmpty()) {
                if (message.A1b == null && (c2a9A04 == C2A9.A0M || c2a9A04 == C2A9.A0A || (immutableList.isEmpty() && !C4IA.A01(message).isEmpty()))) {
                    builder = ImmutableList.builder();
                    C4GG it = C4IA.A01(message).iterator();
                    while (it.hasNext()) {
                        MediaResource mediaResource = (MediaResource) it.next();
                        if (C183888l0.A02(mediaResource)) {
                            builder.add((Object) A01(mediaResource));
                        }
                    }
                } else {
                    builder = ImmutableList.builder();
                    ImmutableList immutableListA01 = C4IA.A01(message);
                    if (!immutableListA01.isEmpty()) {
                        boolean z = immutableListA01.size() == immutableList.size();
                        for (int i = 0; i < immutableList.size(); i++) {
                            Attachment attachment = (Attachment) immutableList.get(i);
                            MediaResource mediaResource2 = z ? (MediaResource) immutableListA01.get(i) : null;
                            if (!C82903su.A01(attachment)) {
                                this.A00.get();
                                if (C82903su.A00(attachment) || (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313527580957962L) && attachment.A04 == EnumC55002cn.SELFIE_STICKER)) {
                                    builder.add((Object) A0B(fbUserSessionA06, attachment, mediaResource2, str));
                                }
                            }
                        }
                    }
                }
                return builder.build();
            }
        }
        return ImmutableList.m410of();
    }

    public ImmutableList A0F(Message message) {
        InterfaceC22304AjR interfaceC22304AjR;
        ImageAttachmentData imageAttachmentData;
        C138736ef c138736efAyI;
        C119085j7 c119085j7A0x;
        if (message.A1f == null || (interfaceC22304AjR = message.A09) == null) {
            return ImmutableList.m410of();
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        ImageAttachmentUris imageAttachmentUris = null;
        C118265hN c118265hNBG0 = interfaceC22304AjR.BG0();
        if (c118265hNBG0 == null || (c138736efAyI = c118265hNBG0.AyI()) == null || (c119085j7A0x = c138736efAyI.A0x()) == null) {
            imageAttachmentData = new ImageAttachmentData(null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0L, false, false, false, false, false);
        } else {
            String strA0m = c138736efAyI.A0m();
            String str = strA0m != null ? strA0m : null;
            String strA0t = c119085j7A0x.A0t(116076);
            if (strA0t != null) {
                try {
                    Uri uriA04 = C0C4.A04(strA0t);
                    if (uriA04 != null) {
                        C131126Ev c131126Ev = new C131126Ev();
                        c131126Ev.A02 = uriA04;
                        imageAttachmentUris = new ImageAttachmentUris(c131126Ev);
                    }
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
            }
            imageAttachmentData = new ImageAttachmentData(null, imageAttachmentUris, null, null, null, null, null, null, str, null, null, null, c119085j7A0x.getIntValue(-1221029593), c119085j7A0x.getIntValue(113126854), 0L, false, false, false, false, false);
        }
        builder.add((Object) imageAttachmentData);
        return builder.build();
    }

    public boolean A0G(Message message) {
        C4GG it = message.A10.iterator();
        while (it.hasNext()) {
            if (C82903su.A00((Attachment) it.next())) {
                return true;
            }
        }
        C4GG it2 = C4IA.A01(message).iterator();
        while (it2.hasNext()) {
            if (((MediaResource) it2.next()).A03()) {
                return true;
            }
        }
        return false;
    }

    public boolean A0H(Message message) {
        if (message.A04() != C2A9.A0Q) {
            ImmutableList immutableList = message.A10;
            if (!immutableList.isEmpty() || !C4IA.A01(message).isEmpty()) {
                C4GG it = immutableList.iterator();
                while (it.hasNext()) {
                    if (C82903su.A01((Attachment) it.next())) {
                        return true;
                    }
                }
                C4GG it2 = C4IA.A01(message).iterator();
                while (it2.hasNext()) {
                    if (C183888l0.A02((MediaResource) it2.next())) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0I(Message message) {
        EnumC55002cn enumC55002cn;
        if (C82883ss.A00(this.A08, message) == C4DA.NORMAL) {
            C4GG it = message.A10.iterator();
            while (it.hasNext()) {
                Attachment attachment = (Attachment) it.next();
                this.A00.get();
                if (!C82903su.A00(attachment) && !C82903su.A01(attachment) && (enumC55002cn = attachment.A04) != EnumC55002cn.SELFIE_STICKER && attachment.A06 == null && (message.A09 != null || enumC55002cn != EnumC55002cn.NONE)) {
                    if (attachment.A0C == null) {
                        return true;
                    }
                }
            }
            if (message.A09 == null) {
                C4GG it2 = C4IA.A01(message).iterator();
                while (it2.hasNext()) {
                    C5VO c5vo = ((MediaResource) it2.next()).A0R;
                    if (c5vo != C5VO.A0F) {
                        if (c5vo == C5VO.A0I && !C82893st.A01(message)) {
                            return true;
                        }
                    }
                }
                return false;
            }
        }
        return true;
    }

    public boolean A0J(Message message) {
        ImmutableList immutableList = message.A10;
        if (!immutableList.isEmpty() || !C4IA.A01(message).isEmpty()) {
            C4GG it = immutableList.iterator();
            while (it.hasNext()) {
                String str = ((Attachment) it.next()).A0N;
                if (str != null && str.startsWith("video/")) {
                    return true;
                }
            }
            C4GG it2 = C4IA.A01(message).iterator();
            while (it2.hasNext()) {
                if (C183888l0.A03((MediaResource) it2.next())) {
                    return true;
                }
            }
        }
        return false;
    }
}
