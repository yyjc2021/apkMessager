package com.facebook.messaging.composer.params;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.share.model.ComposerAppAttribution;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4M6;

/* loaded from: classes3.dex */
public final class ComposerInitParams implements Parcelable {
    public static volatile ComposerInitParamsSpec$ComposerLaunchSource A0F;
    public static final Parcelable.Creator CREATOR = new C4M6(7);
    public final ComposerInitParamsSpec$ComposerLaunchSource A00;
    public final ComposerAppAttribution A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final Set A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;
    public final boolean A0D;
    public final boolean A0E;

    public ComposerInitParams(Parcel parcel) {
        getClass().getClassLoader();
        if (parcel.readInt() == 0) {
            this.A01 = null;
        } else {
            this.A01 = (ComposerAppAttribution) ComposerAppAttribution.CREATOR.createFromParcel(parcel);
        }
        this.A06 = AnonymousClass001.A1P(parcel.readInt(), 1);
        if (parcel.readInt() == 0) {
            this.A00 = null;
        } else {
            this.A00 = ComposerInitParamsSpec$ComposerLaunchSource.values()[parcel.readInt()];
        }
        if (parcel.readInt() == 0) {
            this.A02 = null;
        } else {
            this.A02 = parcel.readString();
        }
        this.A07 = C18P.A1T(parcel);
        this.A08 = C18P.A1T(parcel);
        if (parcel.readInt() == 0) {
            this.A03 = null;
        } else {
            this.A03 = parcel.readString();
        }
        this.A09 = C18P.A1T(parcel);
        this.A04 = parcel.readInt() != 0 ? parcel.readString() : null;
        this.A0A = C18P.A1T(parcel);
        this.A0B = C18P.A1T(parcel);
        this.A0C = C18P.A1T(parcel);
        this.A0D = C18P.A1T(parcel);
        this.A0E = parcel.readInt() == 1;
        HashSet hashSetA0x = AnonymousClass001.A0x();
        int i = parcel.readInt();
        for (int i2 = 0; i2 < i; i2++) {
            hashSetA0x.add(parcel.readString());
        }
        this.A05 = Collections.unmodifiableSet(hashSetA0x);
    }

    public ComposerInitParams(ComposerInitParamsSpec$ComposerLaunchSource composerInitParamsSpec$ComposerLaunchSource, ComposerAppAttribution composerAppAttribution, String str, String str2, String str3, Set set, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9) {
        this.A01 = composerAppAttribution;
        this.A06 = z;
        this.A00 = composerInitParamsSpec$ComposerLaunchSource;
        this.A02 = str;
        this.A07 = z2;
        this.A08 = z3;
        this.A03 = str2;
        this.A09 = z4;
        this.A04 = str3;
        this.A0A = z5;
        this.A0B = z6;
        this.A0C = z7;
        this.A0D = z8;
        this.A0E = z9;
        this.A05 = Collections.unmodifiableSet(set);
    }

    public ComposerInitParamsSpec$ComposerLaunchSource A00() {
        if (this.A05.contains("composerLaunchSource")) {
            return this.A00;
        }
        if (A0F == null) {
            synchronized (this) {
                if (A0F == null) {
                    A0F = ComposerInitParamsSpec$ComposerLaunchSource.A06;
                }
            }
        }
        return A0F;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerInitParams) {
                ComposerInitParams composerInitParams = (ComposerInitParams) obj;
                if (!C24750yX.areEqual(this.A01, composerInitParams.A01) || this.A06 != composerInitParams.A06 || A00() != composerInitParams.A00() || !C24750yX.areEqual(this.A02, composerInitParams.A02) || this.A07 != composerInitParams.A07 || this.A08 != composerInitParams.A08 || !C24750yX.areEqual(this.A03, composerInitParams.A03) || this.A09 != composerInitParams.A09 || !C24750yX.areEqual(this.A04, composerInitParams.A04) || this.A0A != composerInitParams.A0A || this.A0B != composerInitParams.A0B || this.A0C != composerInitParams.A0C || this.A0D != composerInitParams.A0D || this.A0E != composerInitParams.A0E) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA02 = C2N6.A02(C2N6.A03(this.A01), this.A06);
        ComposerInitParamsSpec$ComposerLaunchSource composerInitParamsSpec$ComposerLaunchSourceA00 = A00();
        return C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A04, C2N6.A02(C2N6.A04(this.A03, C2N6.A02(C2N6.A02(C2N6.A04(this.A02, (iA02 * 31) + (composerInitParamsSpec$ComposerLaunchSourceA00 == null ? -1 : composerInitParamsSpec$ComposerLaunchSourceA00.ordinal())), this.A07), this.A08)), this.A09)), this.A0A), this.A0B), this.A0C), this.A0D), this.A0E);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ComposerAppAttribution composerAppAttribution = this.A01;
        if (composerAppAttribution == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            composerAppAttribution.writeToParcel(parcel, i);
        }
        parcel.writeInt(this.A06 ? 1 : 0);
        ComposerInitParamsSpec$ComposerLaunchSource composerInitParamsSpec$ComposerLaunchSource = this.A00;
        if (composerInitParamsSpec$ComposerLaunchSource == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(composerInitParamsSpec$ComposerLaunchSource.ordinal());
        }
        C18P.A10(parcel, this.A02);
        parcel.writeInt(this.A07 ? 1 : 0);
        parcel.writeInt(this.A08 ? 1 : 0);
        C18P.A10(parcel, this.A03);
        parcel.writeInt(this.A09 ? 1 : 0);
        C18P.A10(parcel, this.A04);
        parcel.writeInt(this.A0A ? 1 : 0);
        parcel.writeInt(this.A0B ? 1 : 0);
        parcel.writeInt(this.A0C ? 1 : 0);
        parcel.writeInt(this.A0D ? 1 : 0);
        parcel.writeInt(this.A0E ? 1 : 0);
        Set set = this.A05;
        parcel.writeInt(set.size());
        Iterator it = set.iterator();
        while (it.hasNext()) {
            parcel.writeString(AnonymousClass001.A0h(it));
        }
    }
}
