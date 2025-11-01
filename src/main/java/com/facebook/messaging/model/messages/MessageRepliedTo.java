package com.facebook.messaging.model.messages;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.share.Share;
import com.facebook.user.model.UserKey;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC29281Ij;
import p000X.AbstractC93734aB;
import p000X.C0CV;
import p000X.C0RU;
import p000X.C186178pZ;
import p000X.C18O;
import p000X.C2A7;
import p000X.C2A9;
import p000X.C4IA;
import p000X.C51T;
import p000X.C8WK;
import p000X.EnumC113175So;
import p000X.EnumC182988jL;
import p000X.InterfaceC22304AjR;
import p000X.NQ3;

/* loaded from: classes5.dex */
public final class MessageRepliedTo implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C186178pZ(28);
    public final long A00;
    public final long A01;
    public final InterfaceC22304AjR A02;
    public final C2A9 A03;
    public final ParticipantInfo A04;
    public final EnumC182988jL A05;
    public final EnumC113175So A06;
    public final ImmutableList A07;
    public final ImmutableList A08;
    public final String A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;
    public final String A0D;
    public final String A0E;
    public final boolean A0F;

    public MessageRepliedTo(Parcel parcel) {
        this.A09 = parcel.readString();
        this.A0B = parcel.readString();
        this.A04 = (ParticipantInfo) C18O.A07(parcel, ParticipantInfo.class);
        this.A03 = (C2A9) parcel.readSerializable();
        EnumC182988jL enumC182988jL = (EnumC182988jL) parcel.readSerializable();
        enumC182988jL.getClass();
        this.A05 = enumC182988jL;
        this.A0E = parcel.readString();
        this.A02 = (InterfaceC22304AjR) NQ3.A01(parcel);
        this.A07 = C51T.A01(parcel, Attachment.CREATOR);
        this.A08 = C51T.A01(parcel, Share.CREATOR);
        this.A0D = parcel.readString();
        this.A01 = parcel.readLong();
        String string = parcel.readString();
        string.getClass();
        this.A0C = string;
        this.A0A = parcel.readString();
        this.A00 = parcel.readLong();
        this.A0F = C51T.A0L(parcel);
        EnumC113175So enumC113175So = (EnumC113175So) parcel.readSerializable();
        enumC113175So.getClass();
        this.A06 = enumC113175So;
    }

    public static MessageRepliedTo A00(Message message, EnumC182988jL enumC182988jL) {
        String str = message.A1f;
        String str2 = null;
        if (!AbstractC29281Ij.A0A(str)) {
            ParticipantInfo participantInfo = message.A0L;
            participantInfo.getClass();
            UserKey userKey = participantInfo.A0G;
            if (!AbstractC29281Ij.A0A(userKey.f3830id)) {
                String str3 = userKey.f3830id;
                String strA13 = AbstractC93734aB.A13(message);
                C2A9 c2a9A04 = message.A04();
                InterfaceC22304AjR interfaceC22304AjR = message.A09;
                ImmutableList immutableList = message.A10;
                ImmutableList immutableList2 = message.A19;
                String str4 = message.A1w;
                long j = message.A06;
                String str5 = C4IA.A03(message) ? "DELETED" : "VALID";
                if (C2A7.A0V(message)) {
                    GenericAdminMessageInfo genericAdminMessageInfo = message.A0D;
                    genericAdminMessageInfo.getClass();
                    GenericAdminMessageExtensibleData genericAdminMessageExtensibleData = genericAdminMessageInfo.A03;
                    if (genericAdminMessageExtensibleData == null) {
                        genericAdminMessageExtensibleData = null;
                    }
                    genericAdminMessageExtensibleData.getClass();
                    str2 = ((GroupPollingInfoProperties) genericAdminMessageExtensibleData).A02;
                }
                return new MessageRepliedTo(interfaceC22304AjR, c2a9A04, participantInfo, enumC182988jL, message.A0C(), immutableList, immutableList2, str, str2, str3, str5, str4, strA13, j, message.A1G.booleanValue());
            }
        }
        return null;
    }

    public boolean A01() {
        String strValueOf = String.valueOf(2);
        String str = this.A0C;
        return strValueOf.equals(str) || "DELETED".equals(str) || this.A01 != 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                MessageRepliedTo messageRepliedTo = (MessageRepliedTo) obj;
                if (!Objects.equal(this.A09, messageRepliedTo.A09) || !Objects.equal(this.A0B, messageRepliedTo.A0B) || !Objects.equal(this.A04, messageRepliedTo.A04) || this.A03 != messageRepliedTo.A03 || !Objects.equal(this.A05, messageRepliedTo.A05) || !Objects.equal(this.A0E, messageRepliedTo.A0E) || !Objects.equal(this.A02, messageRepliedTo.A02) || !Objects.equal(this.A07, messageRepliedTo.A07) || !Objects.equal(this.A08, messageRepliedTo.A08) || !Objects.equal(this.A0D, messageRepliedTo.A0D) || this.A01 != messageRepliedTo.A01 || !Objects.equal(this.A0C, messageRepliedTo.A0C) || !Objects.equal(this.A0A, messageRepliedTo.A0A) || !Objects.equal(Long.valueOf(this.A00), Long.valueOf(messageRepliedTo.A00)) || !Objects.equal(Boolean.valueOf(this.A0F), Boolean.valueOf(messageRepliedTo.A0F)) || !Objects.equal(this.A06, messageRepliedTo.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str = this.A09;
        String str2 = this.A0B;
        C2A9 c2a9 = this.A03;
        EnumC182988jL enumC182988jL = this.A05;
        String str3 = this.A0E;
        InterfaceC22304AjR interfaceC22304AjR = this.A02;
        int iHashCode = str != null ? str.hashCode() : 0;
        int iHashCode2 = str2 != null ? str2.hashCode() : 0;
        int iHashCode3 = c2a9 != null ? c2a9.hashCode() : 0;
        int iHashCode4 = enumC182988jL != null ? enumC182988jL.hashCode() : 0;
        int iHashCode5 = ((((((((((iHashCode + 31) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + (str3 != null ? str3.hashCode() : 0)) * 31) + (interfaceC22304AjR != null ? interfaceC22304AjR.hashCode() : 0);
        return ((((iHashCode5 + 31) * 31) + C0CV.A03(this.A07, this.A08, this.A0D, Long.valueOf(this.A01), this.A0C)) * 31) + C0CV.A03(this.A0A, Long.valueOf(this.A00), this.A04, Boolean.valueOf(this.A0F), this.A06);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A09);
        parcel.writeString(this.A0B);
        parcel.writeParcelable(this.A04, i);
        parcel.writeSerializable(this.A03);
        parcel.writeSerializable(this.A05);
        parcel.writeString(this.A0E);
        NQ3.A09(parcel, this.A02);
        C51T.A0A(parcel, this.A07);
        C51T.A0A(parcel, this.A08);
        parcel.writeString(this.A0D);
        parcel.writeLong(this.A01);
        parcel.writeString(this.A0C);
        parcel.writeString(this.A0A);
        parcel.writeLong(this.A00);
        parcel.writeInt(this.A0F ? 1 : 0);
        parcel.writeSerializable(this.A06);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MessageRepliedTo(C8WK c8wk) {
        boolean z;
        String str = c8wk.A09;
        this.A09 = str;
        String str2 = c8wk.A0B;
        this.A0B = str2;
        this.A04 = c8wk.A04;
        C2A9 c2a9 = c8wk.A03;
        this.A03 = c2a9;
        this.A05 = c8wk.A05;
        this.A0E = c8wk.A0E;
        this.A02 = c8wk.A02;
        this.A07 = c8wk.A07;
        this.A08 = c8wk.A08;
        this.A0D = c8wk.A0D;
        this.A01 = c8wk.A01;
        String str3 = c8wk.A0C;
        if (str3 != null) {
            this.A0C = str3;
            this.A0A = c8wk.A0A;
            this.A00 = c8wk.A00;
            this.A0F = c8wk.A0F;
            this.A06 = c8wk.A06;
            boolean zEquals = "DELETED".equals(str3);
            if (str != null && str2 != null) {
                z = true;
                if (c2a9 == null) {
                }
                if (zEquals) {
                    return;
                } else {
                    return;
                }
            }
            z = false;
            if (zEquals && !z) {
                Preconditions.checkArgument(false);
            } else {
                return;
            }
        } else {
            Preconditions.checkNotNull(str3);
        }
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MessageRepliedTo(InterfaceC22304AjR interfaceC22304AjR, C2A9 c2a9, ParticipantInfo participantInfo, EnumC182988jL enumC182988jL, EnumC113175So enumC113175So, ImmutableList immutableList, ImmutableList immutableList2, String str, String str2, String str3, String str4, String str5, String str6, long j, boolean z) {
        boolean z2;
        this.A09 = str;
        this.A0B = str3;
        this.A04 = participantInfo;
        this.A03 = c2a9;
        this.A05 = enumC182988jL;
        this.A0E = str6;
        this.A02 = interfaceC22304AjR;
        this.A07 = immutableList;
        this.A08 = immutableList2;
        this.A0D = str5;
        this.A01 = j;
        this.A0C = str4;
        this.A0A = str2;
        this.A00 = -1L;
        this.A0F = z;
        this.A06 = enumC113175So;
        boolean zEquals = "DELETED".equals(str4);
        if (str == null || str3 == null) {
            z2 = false;
        } else {
            z2 = true;
            if (c2a9 == null) {
            }
        }
        if (zEquals || z2) {
            return;
        }
        Preconditions.checkArgument(false);
        throw C0RU.createAndThrow();
    }
}
