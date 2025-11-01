package com.facebook.messaging.integrity.frx.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.C0RG;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.ECJ;
import p000X.ECK;
import p000X.ELt;
import p000X.EnumC113315Th;
import p000X.EnumC113335Tj;
import p000X.GD9;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class FRXParams implements Parcelable {
    public static volatile Integer A0L;
    public static final Parcelable.Creator CREATOR = ELt.A00(64);
    public EnumC113335Tj A00;
    public FRXEvidencePrompt A01;
    public ProactiveWarningParams A02;
    public Message A03;
    public ThreadKey A04;
    public ThreadSummary A05;
    public MigColorScheme A06;
    public User A07;
    public UserKey A08;
    public EnumC113315Th A09;
    public ImmutableList A0A;
    public Integer A0B;
    public String A0C;
    public String A0D;
    public Set A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;

    public FRXParams(GD9 gd9) {
        this.A0C = gd9.A0A;
        this.A0F = gd9.A0D;
        MigColorScheme migColorScheme = gd9.A06;
        C2N6.A07(migColorScheme, "colorScheme");
        this.A06 = migColorScheme;
        EnumC113315Th enumC113315Th = gd9.A08;
        C2N6.A07(enumC113315Th, "fRXEntryPoint");
        this.A09 = enumC113315Th;
        this.A01 = gd9.A01;
        this.A0B = gd9.A09;
        this.A0A = null;
        this.A0G = gd9.A0E;
        EnumC113335Tj enumC113335Tj = gd9.A00;
        C2N6.A07(enumC113335Tj, "location");
        this.A00 = enumC113335Tj;
        this.A03 = gd9.A03;
        String str = gd9.A0B;
        C2N6.A07(str, "objectId");
        this.A0D = str;
        this.A07 = null;
        this.A08 = gd9.A07;
        this.A02 = gd9.A02;
        this.A0H = gd9.A0F;
        this.A0I = gd9.A0G;
        this.A0J = gd9.A0H;
        this.A04 = gd9.A04;
        this.A05 = gd9.A05;
        this.A0K = gd9.A0I;
        this.A0E = Collections.unmodifiableSet(gd9.A0C);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public Integer A00() {
        if (this.A0E.contains("fRXType")) {
            return this.A0B;
        }
        if (A0L == null) {
            synchronized (this) {
                if (A0L == null) {
                    A0L = C0RG.A00;
                }
            }
        }
        return A0L;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FRXParams) {
                FRXParams fRXParams = (FRXParams) obj;
                if (!C24750yX.areEqual(this.A0C, fRXParams.A0C) || this.A0F != fRXParams.A0F || !C24750yX.areEqual(this.A06, fRXParams.A06) || this.A09 != fRXParams.A09 || !C24750yX.areEqual(this.A01, fRXParams.A01) || A00() != fRXParams.A00() || !C24750yX.areEqual(this.A0A, fRXParams.A0A) || this.A0G != fRXParams.A0G || this.A00 != fRXParams.A00 || !C24750yX.areEqual(this.A03, fRXParams.A03) || !C24750yX.areEqual(this.A0D, fRXParams.A0D) || !C24750yX.areEqual(this.A07, fRXParams.A07) || !C24750yX.areEqual(this.A08, fRXParams.A08) || !C24750yX.areEqual(this.A02, fRXParams.A02) || this.A0H != fRXParams.A0H || this.A0I != fRXParams.A0I || this.A0J != fRXParams.A0J || !C24750yX.areEqual(this.A04, fRXParams.A04) || !C24750yX.areEqual(this.A05, fRXParams.A05) || this.A0K != fRXParams.A0K) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A02, C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A04(this.A0D, C2N6.A04(this.A03, (C2N6.A02(C2N6.A04(this.A0A, (C2N6.A04(this.A01, (C2N6.A04(this.A06, C2N6.A02(C2N6.A03(this.A0C), this.A0F)) * 31) + AbstractC165647oU.A08(this.A09)) * 31) + AbstractC165647oU.A09(A00())), this.A0G) * 31) + ECJ.A01(this.A00)))))), this.A0H), this.A0I), this.A0J))), this.A0K);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A0C);
        parcel.writeInt(this.A0F ? 1 : 0);
        parcel.writeParcelable(this.A06, i);
        AbstractC93734aB.A1J(parcel, this.A09);
        C18P.A0w(parcel, this.A01, i);
        C18P.A0y(parcel, this.A0B);
        ImmutableList immutableList = this.A0A;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                ECK.A1O(parcel, c4ggA16, i);
            }
        }
        parcel.writeInt(this.A0G ? 1 : 0);
        AbstractC93734aB.A1J(parcel, this.A00);
        Message message = this.A03;
        if (message == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            message.writeToParcel(parcel, i);
        }
        parcel.writeString(this.A0D);
        C18P.A0w(parcel, this.A07, i);
        C18P.A0w(parcel, this.A08, i);
        C18P.A0w(parcel, this.A02, i);
        parcel.writeInt(this.A0H ? 1 : 0);
        parcel.writeInt(this.A0I ? 1 : 0);
        parcel.writeInt(this.A0J ? 1 : 0);
        ThreadKey threadKey = this.A04;
        if (threadKey == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            threadKey.writeToParcel(parcel, i);
        }
        ThreadSummary threadSummary = this.A05;
        if (threadSummary == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            threadSummary.writeToParcel(parcel, i);
        }
        parcel.writeInt(this.A0K ? 1 : 0);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A0E);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
