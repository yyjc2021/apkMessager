package com.facebook.messaging.notify;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.push.flags.ServerMessageAlertFlags;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.push.constants.PushProperty;
import com.google.common.base.MoreObjects;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.EIV;

/* loaded from: classes7.dex */
public final class TalkMessagingNotification extends SimpleMessageNotification {
    public static final Parcelable.Creator CREATOR = EIV.A00(82);
    public Uri A00;
    public C273418w A01;
    public ServerMessageAlertFlags A02;

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        String str = ((SimpleMessageNotification) this).A00;
        if (str == null) {
            str = "";
        }
        stringHelper.add("messageText", str);
        PushProperty pushProperty = this.A03;
        stringHelper.add("pushProperty", pushProperty != null ? pushProperty.A00() : null);
        stringHelper.add("type", super.A02);
        stringHelper.add(TraceFieldType.Uri, this.A00);
        stringHelper.add("serverMessageAlertFlags", this.A02);
        return C24750yX.A03(stringHelper);
    }

    @Override // com.facebook.messaging.notify.SimpleMessageNotification, com.facebook.messaging.notify.type.MessagingNotification, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.A00, 0);
        parcel.writeParcelable(this.A02, 0);
    }
}
