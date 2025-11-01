package com.facebook.interstitial.triggers;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import java.util.HashMap;
import java.util.Map;
import p000X.AbstractC44809L6o;
import p000X.C0CV;
import p000X.C24750yX;
import p000X.C61592qo;

/* loaded from: classes2.dex */
public final class InterstitialTriggerContext implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C61592qo(13);
    public final ImmutableMap A00;
    public final boolean A01;

    public InterstitialTriggerContext(Parcel parcel) {
        HashMap hashMap = parcel.readHashMap(HashMap.class.getClassLoader());
        C24750yX.A0K(hashMap, AbstractC44809L6o.A00(26));
        this.A00 = ImmutableMap.copyOf((Map) hashMap);
        this.A01 = parcel.readInt() == 1;
    }

    public final String A00(String str) {
        String str2 = (String) this.A00.get(str);
        return str2 == null ? "" : str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        ImmutableMap immutableMap;
        if (!(obj instanceof InterstitialTriggerContext) || (immutableMap = this.A00) == null) {
            return false;
        }
        InterstitialTriggerContext interstitialTriggerContext = (InterstitialTriggerContext) obj;
        return immutableMap.equals(interstitialTriggerContext.A00) && this.A01 == interstitialTriggerContext.A01;
    }

    public int hashCode() {
        return C0CV.A00(this.A00, Boolean.valueOf(this.A01));
    }

    public String toString() {
        return C24750yX.A03(this.A00);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeMap(this.A00);
        parcel.writeInt(this.A01 ? 1 : 0);
    }

    public InterstitialTriggerContext(Map map) {
        this.A00 = ImmutableMap.copyOf(map);
        this.A01 = false;
    }

    public InterstitialTriggerContext(Map map, boolean z) {
        this.A00 = ImmutableMap.copyOf(map);
        this.A01 = true;
    }

    public InterstitialTriggerContext() {
        this.A00 = RegularImmutableMap.A03;
        this.A01 = false;
    }
}
