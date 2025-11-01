package com.facebook.widget.titlebar;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import java.util.Arrays;
import p000X.C24750yX;
import p000X.C36455HTq;
import p000X.JUQ;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class TitleBarButtonSpec implements Parcelable {
    public static final TitleBarButtonSpec A0Q;
    public static final Parcelable.Creator CREATOR;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A06;
    public View A09;
    public String A0A;
    public String A0C;
    public String A0E;
    public boolean A0I;
    public boolean A0L = false;
    public boolean A0G = false;
    public int A05 = -1;
    public boolean A0K = false;
    public boolean A0N = false;
    public boolean A0P = true;
    public boolean A0H = false;
    public int A07 = -1;
    public int A08 = 2;
    public boolean A0O = false;
    public String A0D = null;
    public boolean A0M = false;
    public boolean A0J = false;
    public int A00 = 0;
    public String A0B = null;
    public String A0F = null;

    static {
        JUQ juq = new JUQ();
        juq.A08 = false;
        A0Q = new TitleBarButtonSpec(juq);
        CREATOR = C36455HTq.A00(18);
    }

    public TitleBarButtonSpec(JUQ juq) {
        this.A04 = -1;
        this.A06 = juq.A00;
        this.A0A = juq.A05;
        this.A0E = juq.A07;
        this.A01 = juq.A01;
        this.A0C = juq.A06;
        this.A09 = juq.A04;
        this.A0I = juq.A08;
        this.A03 = juq.A03;
        this.A02 = juq.A02;
        this.A04 = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof TitleBarButtonSpec) {
                TitleBarButtonSpec titleBarButtonSpec = (TitleBarButtonSpec) obj;
                if (this.A06 != titleBarButtonSpec.A06 || this.A0L != titleBarButtonSpec.A0L || this.A0G != titleBarButtonSpec.A0G || !C24750yX.areEqual(this.A0A, titleBarButtonSpec.A0A) || this.A05 != titleBarButtonSpec.A05 || !C24750yX.areEqual(this.A0E, titleBarButtonSpec.A0E) || this.A01 != titleBarButtonSpec.A01 || !C24750yX.areEqual(this.A0C, titleBarButtonSpec.A0C) || this.A03 != titleBarButtonSpec.A03 || !C24750yX.areEqual(this.A09, titleBarButtonSpec.A09) || this.A02 != titleBarButtonSpec.A02 || this.A0N != titleBarButtonSpec.A0N || this.A04 != titleBarButtonSpec.A04 || this.A0P != titleBarButtonSpec.A0P || this.A0K != titleBarButtonSpec.A0K || this.A0I != titleBarButtonSpec.A0I || this.A0H != titleBarButtonSpec.A0H || this.A07 != titleBarButtonSpec.A07 || this.A08 != titleBarButtonSpec.A08 || this.A0O != titleBarButtonSpec.A0O || !C24750yX.areEqual(this.A0D, titleBarButtonSpec.A0D) || this.A00 != titleBarButtonSpec.A00 || !C24750yX.areEqual(this.A0B, titleBarButtonSpec.A0B) || !C24750yX.areEqual(this.A0F, titleBarButtonSpec.A0F)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.A06), null, Boolean.valueOf(this.A0L), Boolean.valueOf(this.A0G), this.A0A, Integer.valueOf(this.A05), this.A0E, Integer.valueOf(this.A01), this.A0C, Integer.valueOf(this.A03), this.A09, Integer.valueOf(this.A02), Boolean.valueOf(this.A0N), Integer.valueOf(this.A04), Boolean.valueOf(this.A0P), Boolean.valueOf(this.A0K), Boolean.valueOf(this.A0I), Boolean.valueOf(this.A0H), Integer.valueOf(this.A07), Integer.valueOf(this.A08), Boolean.valueOf(this.A0O), this.A0D, Integer.valueOf(this.A00), this.A0B, this.A0F});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A06);
        parcel.writeInt(this.A0L ? 1 : 0);
        parcel.writeInt(this.A0G ? 1 : 0);
        parcel.writeString(this.A0A);
        parcel.writeInt(this.A05);
        parcel.writeString(this.A0E);
        parcel.writeInt(this.A01);
        parcel.writeString(this.A0C);
        parcel.writeInt(this.A03);
        parcel.writeInt(this.A02);
        parcel.writeInt(this.A0N ? 1 : 0);
        parcel.writeInt(this.A04);
        parcel.writeInt(this.A0P ? 1 : 0);
        parcel.writeInt(this.A0H ? 1 : 0);
        parcel.writeInt(this.A07);
        parcel.writeInt(this.A08);
        parcel.writeInt(this.A0K ? 1 : 0);
        parcel.writeInt(this.A0I ? 1 : 0);
        parcel.writeInt(this.A0O ? 1 : 0);
        parcel.writeString(this.A0D);
        parcel.writeInt(this.A0M ? 1 : 0);
        parcel.writeInt(this.A0J ? 1 : 0);
        parcel.writeInt(this.A00);
        parcel.writeString(this.A0B);
        parcel.writeString(this.A0F);
    }
}
