package com.facebook.p104rp.platform.metaai.rsys.voicestate;

import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import p000X.AbstractC10760Rg;
import p000X.C0JW;
import p000X.C24750yX;

/* loaded from: classes6.dex */
public final class ReelsViewModel extends C0JW {

    @SerializedName("reels_data")
    public final ReelsData[] reelsData;

    @SerializedName("reels_urls")
    public final String[] reelsUrls;

    public ReelsViewModel(String[] strArr, ReelsData[] reelsDataArr) {
        this.reelsUrls = strArr;
        this.reelsData = reelsDataArr;
    }

    public static /* synthetic */ ReelsViewModel copy$default(ReelsViewModel reelsViewModel, String[] strArr, ReelsData[] reelsDataArr, int i, Object obj) {
        if ((i & 1) != 0) {
            strArr = reelsViewModel.reelsUrls;
        }
        if ((i & 2) != 0) {
            reelsDataArr = reelsViewModel.reelsData;
        }
        return new ReelsViewModel(strArr, reelsDataArr);
    }

    public final String[] component1() {
        return this.reelsUrls;
    }

    public final ReelsData[] component2() {
        return this.reelsData;
    }

    public final ReelsViewModel copy(String[] strArr, ReelsData[] reelsDataArr) {
        return new ReelsViewModel(strArr, reelsDataArr);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ReelsViewModel) {
                ReelsViewModel reelsViewModel = (ReelsViewModel) obj;
                if (!C24750yX.areEqual(this.reelsUrls, reelsViewModel.reelsUrls) || !C24750yX.areEqual(this.reelsData, reelsViewModel.reelsData)) {
                }
            }
            return false;
        }
        return true;
    }

    public final ReelsData[] getReelsData() {
        return this.reelsData;
    }

    public final String[] getReelsUrls() {
        return this.reelsUrls;
    }

    public int hashCode() {
        String[] strArr = this.reelsUrls;
        int iHashCode = (strArr == null ? 0 : Arrays.hashCode(strArr)) * 31;
        ReelsData[] reelsDataArr = this.reelsData;
        return iHashCode + (reelsDataArr != null ? Arrays.hashCode(reelsDataArr) : 0);
    }

    public String toString() {
        return AbstractC10760Rg.A0y("ReelsViewModel(reelsUrls=", Arrays.toString(this.reelsUrls), ", reelsData=", Arrays.toString(this.reelsData), ')');
    }
}
