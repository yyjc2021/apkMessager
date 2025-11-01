package com.facebook.messaging.aibot.page.customcommand;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC22361AkM;
import p000X.AbstractC56782gY;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.HVy;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class AiPageCustomCommand extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = HVy.A00(41);
    public int A00;
    public long A01;
    public long A02;
    public String A03;
    public String A04;
    public String A05;
    public boolean A06;

    public AiPageCustomCommand(String str, String str2, String str3, int i, long j, long j2, boolean z) {
        AbstractC22361AkM.A0y(3, str, str2, str3);
        this.A02 = j;
        this.A01 = j2;
        this.A04 = str;
        this.A03 = str2;
        this.A05 = str3;
        this.A06 = z;
        this.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AiPageCustomCommand) {
                AiPageCustomCommand aiPageCustomCommand = (AiPageCustomCommand) obj;
                if (this.A02 != aiPageCustomCommand.A02 || this.A01 != aiPageCustomCommand.A01 || !C24750yX.areEqual(this.A04, aiPageCustomCommand.A04) || !C24750yX.areEqual(this.A03, aiPageCustomCommand.A03) || !C24750yX.areEqual(this.A05, aiPageCustomCommand.A05) || this.A06 != aiPageCustomCommand.A06 || this.A00 != aiPageCustomCommand.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC56782gY.A01(AnonymousClass001.A04(this.A05, AnonymousClass001.A04(this.A03, AnonymousClass001.A04(this.A04, AnonymousClass002.A01(this.A01, AnonymousClass002.A00(this.A02))))), this.A06) + this.A00;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeLong(this.A02);
        parcel.writeLong(this.A01);
        parcel.writeString(this.A04);
        parcel.writeString(this.A03);
        parcel.writeString(this.A05);
        parcel.writeInt(this.A06 ? 1 : 0);
        parcel.writeInt(this.A00);
    }
}
