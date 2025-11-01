package com.facebook.messaging.photos.view;

import android.content.Context;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.attachments.VideoAttachmentData;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.photos.service.MediaMessageItem;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.model.MediaUploadResult;
import com.facebook.secure.secrettypes.SecretString;
import com.facebook.user.model.UserKey;
import com.facebook.video.engine.api.VideoDataSource;
import p000X.AV8;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C118395hd;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C40881JWk;
import p000X.C4GG;
import p000X.C5VO;
import p000X.C5VS;
import p000X.C5VT;
import p000X.EGL;

/* loaded from: classes5.dex */
public final class VideoMessageItem implements MediaMessageItem {
    public static final Parcelable.Creator CREATOR = new EGL(9);
    public MediaResource A00;
    public boolean A01;
    public final VideoAttachmentData A02;
    public final Message A03;

    public VideoMessageItem(VideoAttachmentData videoAttachmentData, Message message) {
        Uri uri;
        C24750yX.A0H(videoAttachmentData, 1, message);
        this.A02 = videoAttachmentData;
        this.A03 = message;
        VideoDataSource videoDataSourceA00 = videoAttachmentData.A00();
        if (videoDataSourceA00 == null || (uri = videoDataSourceA00.A07) == null) {
            MediaResource mediaResource = videoAttachmentData.A0I;
            if (mediaResource == null) {
                throw AnonymousClass001.A0O();
            }
            uri = mediaResource.A0G;
        }
        MediaUploadResult mediaUploadResult = new MediaUploadResult(videoAttachmentData.A0K);
        C5VS c5vsA00 = C5VS.A00();
        c5vsA00.A07(C5VO.A0I);
        c5vsA00.A03(uri);
        c5vsA00.A06(C5VT.A03);
        c5vsA00.A02 = videoAttachmentData.A0B;
        c5vsA00.A08 = videoAttachmentData.A04;
        c5vsA00.A01 = videoAttachmentData.A05;
        c5vsA00.A0F = videoAttachmentData.A0F;
        c5vsA00.A0U = mediaUploadResult;
        c5vsA00.A06 = message.A05;
        C4GG c4ggA0e = C18N.A0e(message.A10);
        while (c4ggA0e.hasNext()) {
            Attachment attachment = (Attachment) c4ggA0e.next();
            if (C24750yX.areEqual(attachment.A0H, this.A02.A0K)) {
                c5vsA00.A0o = attachment.A0E;
                c5vsA00.A0y = attachment.A0P;
            }
        }
        this.A00 = AbstractC93734aB.A0p(c5vsA00);
        this.A01 = true;
    }

    @Override // com.facebook.messaging.photos.service.MediaMessageItem
    public void AEy(Context context, FbUserSession fbUserSession, C40881JWk c40881JWk) {
        C24750yX.A0G(fbUserSession, 0);
        C273418w.A0E(C273518x.A00(16422)).execute(new AV8(context, fbUserSession, C273318u.A01(context, 66826), c40881JWk, this));
    }

    @Override // com.facebook.messaging.photos.service.MediaMessageItem
    public Uri AsZ() {
        return this.A00.A0G;
    }

    @Override // com.facebook.messaging.photos.service.MediaMessageItem
    public int AuJ() {
        return 0;
    }

    @Override // com.facebook.messaging.photos.service.MediaMessageItem
    public String AyR() {
        return this.A00.A02();
    }

    @Override // com.facebook.messaging.photos.service.MediaMessageItem
    public MediaResource Ayd() {
        return this.A00;
    }

    @Override // com.facebook.messaging.photos.service.MediaMessageItem
    public String AzM() {
        return this.A03.A1f;
    }

    @Override // com.facebook.messaging.photos.service.MediaMessageItem
    public Message AzZ() {
        return this.A03;
    }

    @Override // com.facebook.messaging.photos.service.MediaMessageItem
    public int B3e() {
        return this.A02.A08;
    }

    @Override // com.facebook.messaging.photos.service.MediaMessageItem
    public int B3h() {
        return this.A02.A0C;
    }

    @Override // com.facebook.messaging.photos.service.MediaMessageItem
    public String BDX() {
        SecretString secretString;
        String str;
        ParticipantInfo participantInfo = this.A03.A0L;
        return (participantInfo == null || (secretString = participantInfo.A0A) == null || (str = secretString.A00) == null) ? "" : str;
    }

    @Override // com.facebook.messaging.photos.service.MediaMessageItem
    public UserKey BDY() {
        UserKey userKey;
        ParticipantInfo participantInfo = this.A03.A0L;
        if (participantInfo == null || (userKey = participantInfo.A0G) == null) {
            throw AnonymousClass001.A0O();
        }
        return userKey;
    }

    @Override // com.facebook.messaging.photos.service.MediaMessageItem
    public Uri BJV() {
        return this.A02.A0F;
    }

    @Override // com.facebook.messaging.photos.service.MediaMessageItem
    public MediaResource BMD() {
        return this.A02.A0I;
    }

    @Override // com.facebook.messaging.photos.service.MediaMessageItem
    public boolean BV8() {
        return C118395hd.A01(this.A03);
    }

    @Override // com.facebook.messaging.photos.service.MediaMessageItem
    public boolean BWc() {
        return false;
    }

    @Override // com.facebook.messaging.photos.service.MediaMessageItem
    public boolean BXn() {
        return this.A01;
    }

    @Override // com.facebook.messaging.photos.service.MediaMessageItem
    public boolean BY4() {
        return false;
    }

    @Override // com.facebook.messaging.photos.service.MediaMessageItem
    public boolean BZv() {
        return false;
    }

    @Override // com.facebook.messaging.photos.service.MediaMessageItem
    public void CzI() {
        this.A01 = false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A02, i);
        parcel.writeParcelable(this.A03, i);
        parcel.writeParcelable(this.A00, i);
    }
}
