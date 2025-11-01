package com.facebook.messaging.model.messages;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import p000X.C0RU;
import p000X.C18O;
import p000X.C61592qo;

/* loaded from: classes2.dex */
public final class MessageDraft implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C61592qo(32);
    public final int A00;
    public final ImmutableList A01;
    public final Long A02;
    public final String A03;
    public final List A04;

    public MessageDraft(Parcel parcel) {
        this.A03 = parcel.readString();
        this.A01 = ImmutableList.copyOf((Collection) C18O.A0p(parcel, ProfileRange.class));
        this.A00 = parcel.readInt();
        this.A04 = C18O.A0p(parcel, MediaResource.class);
        this.A02 = C18O.A0a(parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MessageDraft) {
                MessageDraft messageDraft = (MessageDraft) obj;
                if (!Objects.equal(this.A03, messageDraft.A03) || !Objects.equal(this.A04, messageDraft.A04) || this.A00 != messageDraft.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A03, this.A04, Integer.valueOf(this.A00)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A03);
        parcel.writeList(this.A01);
        parcel.writeInt(this.A00);
        parcel.writeList(this.A04);
        parcel.writeLong(this.A02.longValue());
    }

    public MessageDraft(ImmutableList immutableList, String str, List list, int i, long j) {
        if (list != null) {
            this.A03 = str;
            this.A01 = immutableList == null ? ImmutableList.m410of() : immutableList;
            this.A00 = i;
            this.A04 = list;
            this.A02 = Long.valueOf(j);
            return;
        }
        Preconditions.checkNotNull(list);
        throw C0RU.createAndThrow();
    }
}
