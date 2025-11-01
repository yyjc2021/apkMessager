package com.facebook.p104rp.platform.metaai.rsys.voicestate;

import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import p000X.AbstractC93764aE;
import p000X.C0JW;
import p000X.C24750yX;

/* loaded from: classes6.dex */
public final class ImagineViewModel extends C0JW {

    @SerializedName("imagine_raw_data")
    public final ImagineRawData[] imagineRawData;

    public ImagineViewModel(ImagineRawData[] imagineRawDataArr) {
        this.imagineRawData = imagineRawDataArr;
    }

    public static /* synthetic */ ImagineViewModel copy$default(ImagineViewModel imagineViewModel, ImagineRawData[] imagineRawDataArr, int i, Object obj) {
        if ((i & 1) != 0) {
            imagineRawDataArr = imagineViewModel.imagineRawData;
        }
        return new ImagineViewModel(imagineRawDataArr);
    }

    public final ImagineRawData[] component1() {
        return this.imagineRawData;
    }

    public final ImagineViewModel copy(ImagineRawData[] imagineRawDataArr) {
        return new ImagineViewModel(imagineRawDataArr);
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof ImagineViewModel) && C24750yX.areEqual(this.imagineRawData, ((ImagineViewModel) obj).imagineRawData));
    }

    public final ImagineRawData[] getImagineRawData() {
        return this.imagineRawData;
    }

    public int hashCode() {
        ImagineRawData[] imagineRawDataArr = this.imagineRawData;
        if (imagineRawDataArr == null) {
            return 0;
        }
        return Arrays.hashCode(imagineRawDataArr);
    }

    public String toString() {
        return AbstractC93764aE.A0b("ImagineViewModel(imagineRawData=", Arrays.toString(this.imagineRawData));
    }
}
