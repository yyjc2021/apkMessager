package com.facebook.interstitial.triggers;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.tigon.tigonhuc.HucClient;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C23Z;
import p000X.C24750yX;
import p000X.C464422o;
import p000X.C61592qo;

/* loaded from: classes2.dex */
public final class InterstitialTrigger implements Comparable, Parcelable {
    public static final C464422o A03 = new C464422o();
    public static final Parcelable.Creator CREATOR = new C61592qo(12);
    public final int A00;
    public final InterstitialTriggerContext A01;
    public final String A02;

    @NeverInline
    public InterstitialTrigger(Parcel parcel) {
        String string = parcel.readString();
        if (string == null) {
            throw AnonymousClass001.A0O();
        }
        this.A00 = C23Z.A00(string);
        this.A02 = parcel.readString();
        this.A01 = (InterstitialTriggerContext) C18O.A07(parcel, InterstitialTriggerContext.class);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        C24750yX.A0G(obj, 0);
        return toString().compareTo(obj.toString());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj instanceof InterstitialTrigger) {
            return C24750yX.areEqual(toString(), obj.toString());
        }
        return false;
    }

    public int hashCode() {
        return toString().hashCode();
    }

    public String toString() {
        String str = this.A02;
        int i = this.A00;
        return str != null ? AbstractC10760Rg.A0b(C23Z.A0A(i), str, ':') : C23Z.A0A(i);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(C23Z.A0A(this.A00));
        parcel.writeString(this.A02);
        parcel.writeParcelable(this.A01, i);
    }

    public InterstitialTrigger(InterstitialTrigger interstitialTrigger, InterstitialTriggerContext interstitialTriggerContext) {
        C24750yX.A0G(interstitialTrigger, 1);
        this.A00 = interstitialTrigger.A00;
        this.A02 = interstitialTrigger.A02;
        this.A01 = interstitialTriggerContext;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JsonCreator
    public InterstitialTrigger(@JsonProperty("action") String str, @JsonProperty("activity_class") String str2) {
        this(C23Z.A00(str), str2);
        C24750yX.A0G(str, 1);
    }

    public InterstitialTrigger(int i, String str) {
        this.A02 = str;
        this.A00 = i;
        this.A01 = null;
    }

    public InterstitialTrigger() {
        this(HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS, (String) null);
    }
}
