package com.facebook.smartcapture.flow;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C44839L7x;
import p000X.InterfaceC55939Rsq;
import p000X.O03;

/* loaded from: classes9.dex */
public final class FbCardScannerExperimentConfig implements Parcelable, InterfaceC55939Rsq {
    public static final Parcelable.Creator CREATOR = C44839L7x.A0H(85);
    public final float A00;
    public final int A01;
    public final C273418w A02;
    public final boolean A03;

    public FbCardScannerExperimentConfig(int i, float f, boolean z) {
        this.A03 = z;
        this.A01 = i;
        this.A00 = f;
        this.A02 = C273318u.A00(132493);
    }

    @Override // p000X.InterfaceC55939Rsq
    public String Ap0() {
        return ((O03) C273418w.A0D(this.A02)).Ap0();
    }

    @Override // p000X.InterfaceC55939Rsq
    public void BXv() {
        C273418w.A0G(this.A02);
    }

    @Override // p000X.InterfaceC55939Rsq
    public boolean BaL(String str) {
        return ((O03) C273418w.A0D(this.A02)).BaL(str);
    }

    @Override // p000X.InterfaceC55939Rsq
    public void BbH() {
        C273418w.A0G(this.A02);
    }

    @Override // p000X.InterfaceC55939Rsq
    public boolean BbJ() {
        return ((O03) C273418w.A0D(this.A02)).BbJ();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A03 ? 1 : 0);
        parcel.writeInt(this.A01);
        parcel.writeFloat(this.A00);
    }

    public FbCardScannerExperimentConfig() {
        this.A03 = false;
        this.A01 = 1;
        this.A00 = 0.8f;
        this.A02 = C273318u.A00(132493);
    }
}
