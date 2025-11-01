package com.facebook.messaging.photos.view;

import android.content.Context;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.photos.service.MediaMessageItem;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.secure.secrettypes.SecretString;
import com.facebook.user.model.UserKey;
import p000X.AV7;
import p000X.AbstractC157557aE;
import p000X.AnonymousClass001;
import p000X.C118395hd;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C40881JWk;
import p000X.EGL;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class DefaultPhotoMessageItem implements MediaMessageItem, Parcelable {
    public static final Parcelable.Creator CREATOR = new EGL(8);
    public ImageAttachmentData A00;
    public Message A01;
    public MediaResource A02;
    public boolean A03;
    public boolean A04;

    public DefaultPhotoMessageItem(ImageAttachmentData imageAttachmentData, Message message) {
        C24750yX.A0G(imageAttachmentData, 1);
        this.A04 = true;
        this.A03 = true;
        this.A00 = imageAttachmentData;
        this.A01 = message;
        this.A02 = AbstractC157557aE.A00(imageAttachmentData, message);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // com.facebook.messaging.photos.service.MediaMessageItem
    public void AEy(Context context, FbUserSession fbUserSession, C40881JWk c40881JWk) {
        C24750yX.A0G(fbUserSession, 0);
        C273418w.A0E(C273518x.A00(16422)).execute(new AV7(context, fbUserSession, C273318u.A01(context, 66826), c40881JWk, this));
    }

    @Override // com.facebook.messaging.photos.service.MediaMessageItem
    public Uri AsZ() {
        return this.A02.A0G;
    }

    @Override // com.facebook.messaging.photos.service.MediaMessageItem
    public int AuJ() {
        return 0;
    }

    @Override // com.facebook.messaging.photos.service.MediaMessageItem
    public String AyR() {
        return this.A02.A02();
    }

    @Override // com.facebook.messaging.photos.service.MediaMessageItem
    public MediaResource Ayd() {
        return this.A02;
    }

    @Override // com.facebook.messaging.photos.service.MediaMessageItem
    public String AzM() {
        return this.A01.A1f;
    }

    @Override // com.facebook.messaging.photos.service.MediaMessageItem
    public Message AzZ() {
        return this.A01;
    }

    @Override // com.facebook.messaging.photos.service.MediaMessageItem
    public int B3e() {
        return this.A00.A02;
    }

    @Override // com.facebook.messaging.photos.service.MediaMessageItem
    public int B3h() {
        return this.A00.A03;
    }

    @Override // com.facebook.messaging.photos.service.MediaMessageItem
    public String BDX() {
        SecretString secretString;
        String str;
        ParticipantInfo participantInfo = this.A01.A0L;
        return (participantInfo == null || (secretString = participantInfo.A0A) == null || (str = secretString.A00) == null) ? "" : str;
    }

    @Override // com.facebook.messaging.photos.service.MediaMessageItem
    public UserKey BDY() {
        UserKey userKey;
        ParticipantInfo participantInfo = this.A01.A0L;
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
        return this.A00.A09;
    }

    @Override // com.facebook.messaging.photos.service.MediaMessageItem
    public boolean BV8() {
        return C118395hd.A01(this.A01);
    }

    @Override // com.facebook.messaging.photos.service.MediaMessageItem
    public boolean BWc() {
        return this.A02.A15;
    }

    @Override // com.facebook.messaging.photos.service.MediaMessageItem
    public boolean BXn() {
        return this.A03;
    }

    @Override // com.facebook.messaging.photos.service.MediaMessageItem
    public boolean BY4() {
        return false;
    }

    @Override // com.facebook.messaging.photos.service.MediaMessageItem
    public boolean BZv() {
        return this.A04;
    }

    @Override // com.facebook.messaging.photos.service.MediaMessageItem
    public void CzI() {
        this.A03 = false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A00, i);
        parcel.writeParcelable(this.A02, i);
        parcel.writeParcelable(this.A01, i);
    }
}
