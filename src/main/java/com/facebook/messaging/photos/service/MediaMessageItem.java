package com.facebook.messaging.photos.service;

import android.content.Context;
import android.net.Uri;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.user.model.UserKey;
import p000X.C40881JWk;

/* loaded from: classes5.dex */
public interface MediaMessageItem extends Parcelable {
    void AEy(Context context, FbUserSession fbUserSession, C40881JWk c40881JWk);

    Uri AsZ();

    int AuJ();

    String AyR();

    MediaResource Ayd();

    String AzM();

    Message AzZ();

    int B3e();

    int B3h();

    String BDX();

    UserKey BDY();

    Uri BJV();

    MediaResource BMD();

    boolean BV8();

    boolean BWc();

    boolean BXn();

    boolean BY4();

    boolean BZv();

    void CzI();
}
