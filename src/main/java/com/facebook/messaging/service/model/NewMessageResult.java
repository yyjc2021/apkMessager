package com.facebook.messaging.service.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.fbservice.results.BaseResult;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.EnumC94414bQ;
import p000X.GUZ;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class NewMessageResult extends BaseResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = GUZ.A01(13);
    public int A00;
    public Message A01;
    public MessagesCollection A02;
    public ThreadSummary A03;
    public String A04;
    public boolean A05;

    public NewMessageResult(EnumC94414bQ enumC94414bQ, Message message, MessagesCollection messagesCollection, ThreadSummary threadSummary, long j) {
        super(enumC94414bQ, j);
        this.A01 = message;
        this.A02 = messagesCollection;
        this.A03 = threadSummary;
        this.A04 = "";
        this.A00 = -1;
        this.A05 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.facebook.fbservice.results.BaseResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.A01, i);
        parcel.writeParcelable(this.A02, i);
        parcel.writeParcelable(this.A03, i);
        parcel.writeString(this.A04);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A05 ? 1 : 0);
    }
}
