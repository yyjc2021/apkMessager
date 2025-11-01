package p000X;

import android.graphics.RectF;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.ExifOrientation;
import com.facebook.messaging.attachments.VideoAttachmentData;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.attachment.VideoData;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.64M */
/* loaded from: classes4.dex */
public final class C64M {
    public final Set A03 = new C0SN(0);
    public final C273418w A00 = C273518x.A00(32875);
    public final C273418w A02 = C273518x.A00(65727);
    public final C273418w A01 = C273518x.A00(32879);

    public final VideoAttachmentData A00(FbUserSession fbUserSession, MontageCard montageCard) {
        EnumC54922cc enumC54922cc;
        C24750yX.A0G(fbUserSession, 0);
        if (montageCard == null || (enumC54922cc = montageCard.A07) != EnumC54922cc.A06) {
            return null;
        }
        ImmutableList immutableListA01 = montageCard.A0B;
        ImmutableList immutableListA012 = immutableListA01;
        if (immutableListA01 == null) {
            immutableListA01 = montageCard.A01();
        }
        Attachment attachment = (Attachment) AbstractC53412Zr.A09(immutableListA01, null);
        ImmutableList immutableListA02 = montageCard.A0C;
        MediaResource mediaResource = (MediaResource) AbstractC53412Zr.A09(immutableListA02 != null ? immutableListA02 : montageCard.A02(), null);
        if (immutableListA02 == null) {
            immutableListA02 = montageCard.A02();
        }
        MediaResource mediaResource2 = (MediaResource) AbstractC53412Zr.A09(immutableListA02, null);
        if (immutableListA012 == null) {
            immutableListA012 = montageCard.A01();
        }
        Attachment attachment2 = (Attachment) AbstractC53412Zr.A09(immutableListA012, null);
        ImmutableList.Builder builder = ImmutableList.builder();
        if (mediaResource2 != null) {
            C273418w.A0G(this.A01);
            builder.add((Object) C83343tv.A06(mediaResource2));
        }
        if (attachment2 != null) {
            builder.add((Object) ((C83343tv) this.A01.A00.get()).A0D(attachment2));
        }
        ImmutableList immutableListBuild = builder.build();
        C24750yX.A0C(immutableListBuild);
        int i = 0;
        int i2 = 0;
        int iA00 = 0;
        String str = null;
        String str2 = null;
        int i3 = 0;
        String str3 = null;
        Integer num = null;
        int i4 = 0;
        Uri uri = null;
        int i5 = 0;
        boolean z = false;
        boolean zA00 = false;
        Uri uri2 = null;
        int i6 = 0;
        String str4 = null;
        String str5 = null;
        int i7 = 0;
        EnumC55022cq enumC55022cqA00 = null;
        Uri uri3 = null;
        MediaResource mediaResource3 = null;
        int i8 = 0;
        int i9 = -1;
        AnonymousClass492 anonymousClass492 = AnonymousClass492.MESSAGE_ATTACHMENT;
        if (mediaResource != null) {
            C83343tv c83343tv = (C83343tv) C273418w.A0D(this.A01);
            Preconditions.checkArgument(C183888l0.A03(mediaResource));
            C83363tx c83363tx = c83343tv.A04;
            int i10 = mediaResource.A04;
            int i11 = mediaResource.A00;
            int iA002 = C0RE.A00(mediaResource.A0H);
            RectF rectF = mediaResource.A0C;
            Preconditions.checkNotNull(rectF);
            Op0 op0 = Op0.A03;
            C24750yX.A0G(rectF, 3);
            C50932OhE c50932OhEA00 = AbstractC50878OgF.A00(rectF, c83363tx, op0, C18N.A0c(), 0.0f, i10, i11, iA002, 0, -1, false);
            ExifOrientation exifOrientationA02 = C0RE.A02(ExifOrientation.A04, (c50932OhEA00.A0C + c50932OhEA00.A07) % HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH);
            i8 = c50932OhEA00.A0D;
            i5 = c50932OhEA00.A0B;
            if (exifOrientationA02 == ExifOrientation.A07 || exifOrientationA02 == ExifOrientation.A06) {
                i8 = i5;
                i5 = i8;
            }
            enumC55022cqA00 = AbstractC30402ELl.A00(mediaResource);
            iA00 = mediaResource.A00();
            i3 = (int) mediaResource.A07;
            uri3 = mediaResource.A0F;
            str = mediaResource.A0p;
            str5 = mediaResource.A0z;
            str2 = "";
            mediaResource3 = mediaResource;
            int i12 = mediaResource.A02;
            i = i12 > 0 ? i12 : 0;
            int i13 = mediaResource.A01;
            if (i13 > 0) {
                i9 = i13;
            }
        }
        if (attachment != null) {
            zA00 = attachment.A00();
            str = attachment.A0E;
            str5 = attachment.A0P;
            VideoData videoData = attachment.A08;
            if (videoData != null) {
                this.A01.A00.get();
                iA00 = videoData.A02;
                if (iA00 == 0) {
                    iA00 = (int) (videoData.A03 * 1000);
                }
                i8 = videoData.A08;
                i5 = videoData.A05;
                i7 = videoData.A07;
                i3 = attachment.A00;
                uri3 = videoData.A0C;
                uri2 = videoData.A0A;
                str4 = videoData.A0F;
                enumC55022cqA00 = videoData.A0D;
                str2 = attachment.A0H;
                num = attachment.A0A;
                str3 = attachment.A0J;
                z = attachment.A0R;
                i6 = videoData.A06;
                i2 = videoData.A01;
                i4 = videoData.A04;
                i = videoData.A00;
                uri = videoData.A09;
            } else {
                Set set = this.A03;
                String str6 = montageCard.A0G;
                if (!set.contains(str6)) {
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
                    AnonymousClass001.A1F(AbstractC76793hO.A00(101), "\nid: ", str6, sbA0k);
                    String strA0Z = AnonymousClass001.A0Z(enumC54922cc, "\ncardType: ", sbA0k);
                    C24750yX.A0C(strA0Z);
                    C273418w.A06(this.A02).DBI("MESSENGER_MONTAGE_INLINE_VIDEO_ATTACHMENT_WITHOUT_VIDEO_DATA", strA0Z);
                    C24750yX.A0C(str6);
                    set.add(str6);
                }
            }
        }
        return new VideoAttachmentData(uri, uri2, uri3, anonymousClass492, enumC55022cqA00, mediaResource3, num, str, str2, str3, null, str4, str5, immutableListBuild, i, i2, iA00, i9, i3, i4, i5, i6, i7, i, i8, z, zA00, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ImmutableList A01(FbUserSession fbUserSession, MontageCard montageCard) {
        ImmutableList immutableListM410of;
        ImmutableList.Builder builder;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(montageCard, 1);
        String str = montageCard.A0G;
        if (str == null || (montageCard.A01().isEmpty() && montageCard.A02().isEmpty())) {
            immutableListM410of = ImmutableList.m410of();
        } else {
            int i = montageCard.A02;
            if ((i == 1 || i == 3 || montageCard.A01().isEmpty()) && !montageCard.A02().isEmpty()) {
                builder = ImmutableList.builder();
                C4GG c4ggA0e = C18N.A0e(montageCard.A02());
                while (c4ggA0e.hasNext()) {
                    MediaResource mediaResourceA0q = AbstractC93734aB.A0q(c4ggA0e);
                    C24750yX.A0F(mediaResourceA0q);
                    if (C183888l0.A02(mediaResourceA0q)) {
                        C273418w.A0G(this.A01);
                        builder.add((Object) C83343tv.A01(mediaResourceA0q));
                    }
                }
            } else {
                builder = ImmutableList.builder();
                ImmutableList immutableListA02 = montageCard.A0C;
                if (immutableListA02 == null) {
                    immutableListA02 = montageCard.A02();
                }
                if (!immutableListA02.isEmpty()) {
                    boolean z = montageCard.A02().size() == montageCard.A01().size();
                    ImmutableList immutableListA01 = montageCard.A0B;
                    if (immutableListA01 == null) {
                        immutableListA01 = montageCard.A01();
                    }
                    int size = immutableListA01.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        Attachment attachment = (Attachment) (immutableListA01 != null ? immutableListA01 : montageCard.A01()).get(i2);
                        MediaResource mediaResourceA0r = z ? AbstractC93734aB.A0r(montageCard.A02(), i2) : null;
                        this.A00.A00.get();
                        if (C82903su.A01(attachment)) {
                            builder.add((Object) ((C83343tv) this.A01.A00.get()).A0B(fbUserSession, attachment, mediaResourceA0r, str));
                        }
                    }
                }
            }
            immutableListM410of = builder.build();
        }
        C24750yX.A0C(immutableListM410of);
        return immutableListM410of;
    }

    public final boolean A02(MontageCard montageCard) {
        C24750yX.A0G(montageCard, 0);
        C4GG it = montageCard.A01().iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            Attachment attachment = (Attachment) it.next();
            this.A00.A00.get();
            C24750yX.A0F(attachment);
            if (C82903su.A00(attachment)) {
                return true;
            }
        }
        ImmutableList immutableListA02 = montageCard.A02();
        C24750yX.A0C(immutableListA02);
        if (!(immutableListA02 instanceof Collection) || !immutableListA02.isEmpty()) {
            Iterator<E> it2 = immutableListA02.iterator();
            while (it2.hasNext()) {
                if (AbstractC93734aB.A0q(it2).A03()) {
                    return true;
                }
            }
        }
        return false;
    }
}
