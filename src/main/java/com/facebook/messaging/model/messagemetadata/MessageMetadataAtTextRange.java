package com.facebook.messaging.model.messagemetadata;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.messagemetadata.common.MessageMetadata;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import p000X.AbstractC38141kx;
import p000X.C0FA;
import p000X.C0NH;
import p000X.C24750yX;
import p000X.C47P;
import p000X.EDQ;
import p000X.FLN;
import p000X.SqA;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class MessageMetadataAtTextRange implements Parcelable {
    public static ImmutableMap A04;
    public static final Parcelable.Creator CREATOR = EDQ.A00(25);
    public int A00;
    public int A01;
    public FLN A02;
    public MessageMetadata A03;

    public static final ImmutableList A00(C0NH c0nh, C47P c47p, String str) {
        ImmutableList immutableListM410of;
        Object next;
        boolean zA0Q = C24750yX.A0Q(0, c47p, c0nh);
        if (str == null || str.length() == 0) {
            immutableListM410of = ImmutableList.m410of();
        } else {
            ImmutableList.Builder builder = ImmutableList.builder();
            try {
                AbstractC38141kx abstractC38141kxA0F = c47p.A0F(str);
                if (abstractC38141kxA0F != null) {
                    Iterator it = abstractC38141kxA0F.iterator();
                    C24750yX.A0C(it);
                    while (it.hasNext()) {
                        AbstractC38141kx abstractC38141kx = (AbstractC38141kx) it.next();
                        C24750yX.A0F(abstractC38141kx);
                        C24750yX.A0G(abstractC38141kx, zA0Q ? 1 : 0);
                        int iA02 = C0FA.A02(abstractC38141kx.A0G("type"), 0);
                        Iterator<E> it2 = FLN.A00.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it2.next();
                            if (((FLN) next).value == iA02) {
                                break;
                            }
                        }
                        FLN fln = (FLN) next;
                        if (fln == null) {
                            fln = FLN.A04;
                        }
                        MessageMetadata messageMetadataA00 = SqA.A00(c0nh, abstractC38141kx.A0G("data"));
                        if (messageMetadataA00 != null) {
                            int iA022 = C0FA.A02(abstractC38141kx.A0G("offset"), 0);
                            int iA023 = C0FA.A02(abstractC38141kx.A0G("length"), 0);
                            MessageMetadataAtTextRange messageMetadataAtTextRange = new MessageMetadataAtTextRange();
                            messageMetadataAtTextRange.A02 = fln;
                            messageMetadataAtTextRange.A01 = iA022;
                            messageMetadataAtTextRange.A00 = iA023;
                            messageMetadataAtTextRange.A03 = messageMetadataA00;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            builder.add((Object) messageMetadataAtTextRange);
                        }
                    }
                }
            } catch (IOException e) {
                c0nh.softReport("MessageMetadataAtTextRange", "Error while parsing MessageMetadataAtTextRange", e);
            }
            immutableListM410of = builder.build();
        }
        C24750yX.A0C(immutableListM410of);
        return immutableListM410of;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof MessageMetadataAtTextRange)) {
            return false;
        }
        MessageMetadataAtTextRange messageMetadataAtTextRange = (MessageMetadataAtTextRange) obj;
        return this.A02.value == messageMetadataAtTextRange.A02.value && this.A01 == messageMetadataAtTextRange.A01 && this.A00 == messageMetadataAtTextRange.A00 && C24750yX.areEqual(this.A03, messageMetadataAtTextRange.A03);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.A02.value), Integer.valueOf(this.A01), Integer.valueOf(this.A00), this.A03});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A02.value);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A00);
        parcel.writeParcelable(this.A03, i);
    }
}
