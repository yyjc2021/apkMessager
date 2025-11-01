package com.facebook.messaging.rtc.safetywarning;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.EGL;
import p000X.EnumC34141dR;
import p000X.InterfaceC21880Abz;

/* loaded from: classes5.dex */
public final class SafetyWarningInterstitialViewState implements Parcelable, InterfaceC21880Abz {
    public static volatile EnumC34141dR A08;
    public static volatile EnumC34141dR A09;
    public static final Parcelable.Creator CREATOR = new EGL(68);
    public EnumC34141dR A00;
    public EnumC34141dR A01;
    public ImmutableList A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public Set A07;

    public EnumC34141dR A00() {
        if (this.A07.contains("acceptIcon")) {
            return this.A00;
        }
        if (A08 == null) {
            synchronized (this) {
                if (A08 == null) {
                    A08 = EnumC34141dR.A1v;
                }
            }
        }
        return A08;
    }

    public EnumC34141dR A01() {
        if (this.A07.contains("rejectIcon")) {
            return this.A01;
        }
        if (A09 == null) {
            synchronized (this) {
                if (A09 == null) {
                    A09 = EnumC34141dR.A1v;
                }
            }
        }
        return A09;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SafetyWarningInterstitialViewState) {
                SafetyWarningInterstitialViewState safetyWarningInterstitialViewState = (SafetyWarningInterstitialViewState) obj;
                if (A00() != safetyWarningInterstitialViewState.A00() || !C24750yX.areEqual(this.A03, safetyWarningInterstitialViewState.A03) || !C24750yX.areEqual(this.A04, safetyWarningInterstitialViewState.A04) || A01() != safetyWarningInterstitialViewState.A01() || !C24750yX.areEqual(this.A05, safetyWarningInterstitialViewState.A05) || !C24750yX.areEqual(this.A06, safetyWarningInterstitialViewState.A06) || !C24750yX.areEqual(this.A02, safetyWarningInterstitialViewState.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A04, C2N6.A04(this.A03, AbstractC165647oU.A08(A00()) + 31));
        EnumC34141dR enumC34141dRA01 = A01();
        return C2N6.A04(this.A02, C2N6.A04(this.A06, C2N6.A04(this.A05, (iA04 * 31) + (enumC34141dRA01 != null ? enumC34141dRA01.ordinal() : -1))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0x(parcel, this.A00);
        parcel.writeString(this.A03);
        parcel.writeString(this.A04);
        C18P.A0x(parcel, this.A01);
        parcel.writeString(this.A05);
        parcel.writeString(this.A06);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A02);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((UserKey) c4ggA0a.next(), i);
        }
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A07);
        while (itA0v.hasNext()) {
            parcel.writeString(AnonymousClass001.A0h(itA0v));
        }
    }
}
