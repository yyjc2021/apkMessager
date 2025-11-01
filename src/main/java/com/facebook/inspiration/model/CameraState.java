package com.facebook.inspiration.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC36440HSv;
import p000X.AbstractC93754aD;
import p000X.C0RG;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C53987QkS;
import p000X.C54144QqG;
import p000X.InterfaceC56083RvY;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class CameraState implements Parcelable, InterfaceC56083RvY {
    public static volatile Integer A0E;
    public static volatile Integer A0F;
    public static volatile Integer A0G;
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(52);
    public float A00;
    public int A01;
    public Integer A02;
    public Integer A03;
    public Integer A04;
    public String A05;
    public Set A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;

    public CameraState(C53987QkS c53987QkS) {
        this.A02 = c53987QkS.A02;
        this.A03 = c53987QkS.A03;
        this.A07 = c53987QkS.A07;
        this.A05 = c53987QkS.A05;
        this.A08 = c53987QkS.A08;
        this.A09 = c53987QkS.A09;
        this.A0A = c53987QkS.A0A;
        this.A0B = c53987QkS.A0B;
        this.A0C = c53987QkS.A0C;
        this.A0D = c53987QkS.A0D;
        this.A01 = c53987QkS.A01;
        this.A04 = c53987QkS.A04;
        this.A00 = c53987QkS.A00;
        this.A06 = Collections.unmodifiableSet(c53987QkS.A06);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC56083RvY
    public Integer Ae9() {
        if (this.A06.contains("captureReason")) {
            return this.A02;
        }
        if (A0E == null) {
            synchronized (this) {
                if (A0E == null) {
                    A0E = C0RG.A0C;
                }
            }
        }
        return A0E;
    }

    @Override // p000X.InterfaceC56083RvY
    public Integer AeA() {
        if (this.A06.contains("captureState")) {
            return this.A03;
        }
        if (A0F == null) {
            synchronized (this) {
                if (A0F == null) {
                    A0F = C0RG.A00;
                }
            }
        }
        return A0F;
    }

    @Override // p000X.InterfaceC56083RvY
    public Integer BDb() {
        if (this.A06.contains("shootingMode")) {
            return this.A04;
        }
        if (A0G == null) {
            synchronized (this) {
                if (A0G == null) {
                    A0G = C0RG.A00;
                }
            }
        }
        return A0G;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CameraState) {
                CameraState cameraState = (CameraState) obj;
                if (Ae9() != cameraState.Ae9() || AeA() != cameraState.AeA() || this.A07 != cameraState.A07 || !C24750yX.areEqual(this.A05, cameraState.A05) || this.A08 != cameraState.A08 || this.A09 != cameraState.A09 || this.A0A != cameraState.A0A || this.A0B != cameraState.A0B || this.A0C != cameraState.A0C || this.A0D != cameraState.A0D || this.A01 != cameraState.A01 || BDb() != cameraState.BDb() || this.A00 != cameraState.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA02 = (C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A05, C2N6.A02(((AbstractC165647oU.A09(Ae9()) + 31) * 31) + AbstractC165647oU.A09(AeA()), this.A07)), this.A08), this.A09), this.A0A), this.A0B), this.A0C), this.A0D) * 31) + this.A01;
        Integer numBDb = BDb();
        return AbstractC36440HSv.A05((iA02 * 31) + (numBDb != null ? numBDb.intValue() : -1), this.A00);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0y(parcel, this.A02);
        C18P.A0y(parcel, this.A03);
        parcel.writeInt(this.A07 ? 1 : 0);
        C18P.A10(parcel, this.A05);
        parcel.writeInt(this.A08 ? 1 : 0);
        parcel.writeInt(this.A09 ? 1 : 0);
        parcel.writeInt(this.A0A ? 1 : 0);
        parcel.writeInt(this.A0B ? 1 : 0);
        parcel.writeInt(this.A0C ? 1 : 0);
        parcel.writeInt(this.A0D ? 1 : 0);
        parcel.writeInt(this.A01);
        C18P.A0y(parcel, this.A04);
        parcel.writeFloat(this.A00);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A06);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
