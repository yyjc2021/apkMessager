package com.facebook.smartcapture.flow;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.smartcapture.experimentation.IdCaptureExperimentConfigProvider;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.C44839L7x;
import p000X.InterfaceC55939Rsq;

/* renamed from: com.facebook.smartcapture.flow.FbCreditCardFlowBuilder$CreditCardIdCaptureExperimentConfigProvider */
/* loaded from: classes9.dex */
public final class C0249x2b6f93b6 implements Parcelable, IdCaptureExperimentConfigProvider {
    public static final C44839L7x CREATOR = C44839L7x.A0H(86);
    public FbCardScannerExperimentConfig A00;

    @Override // com.facebook.smartcapture.experimentation.IdCaptureExperimentConfigProvider
    public InterfaceC55939Rsq AWg() {
        FbCardScannerExperimentConfig fbCardScannerExperimentConfig = this.A00;
        if (fbCardScannerExperimentConfig != null) {
            return fbCardScannerExperimentConfig;
        }
        throw AnonymousClass001.A0O();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A00, i);
    }
}
