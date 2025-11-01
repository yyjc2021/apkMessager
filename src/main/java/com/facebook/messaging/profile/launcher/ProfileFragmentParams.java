package com.facebook.messaging.profile.launcher;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.facebook.xapp.messaging.profile.logging.ContextualProfileLoggingData;
import com.google.common.collect.RegularImmutableMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC22352AkD;
import p000X.AbstractC93754aD;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.ECF;
import p000X.ECG;
import p000X.EGL;
import p000X.EnumC28011By;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class ProfileFragmentParams implements Parcelable {
    public static volatile User A07;
    public static volatile ContextualProfileLoggingData A08;
    public static final Parcelable.Creator CREATOR = EGL.A00(24);
    public EnumC28011By A00;
    public MigColorScheme A01;
    public User A02;
    public ParcelableSecondaryData A03;
    public ContextualProfileLoggingData A04;
    public String A05;
    public Set A06;

    public ProfileFragmentParams(EnumC28011By enumC28011By, MigColorScheme migColorScheme, User user, ParcelableSecondaryData parcelableSecondaryData, ContextualProfileLoggingData contextualProfileLoggingData, String str, Set set) {
        this.A01 = migColorScheme;
        this.A03 = parcelableSecondaryData;
        this.A00 = enumC28011By;
        this.A04 = contextualProfileLoggingData;
        this.A05 = str;
        this.A02 = user;
        this.A06 = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public User A00() {
        if (this.A06.contains("user")) {
            return this.A02;
        }
        if (A07 == null) {
            synchronized (this) {
                if (A07 == null) {
                    A07 = ECF.A11(AbstractC22352AkD.A0g());
                }
            }
        }
        return A07;
    }

    public ContextualProfileLoggingData A01() {
        if (this.A06.contains("loggingData")) {
            return this.A04;
        }
        if (A08 == null) {
            synchronized (this) {
                if (A08 == null) {
                    A08 = ECG.A0g(null, RegularImmutableMap.A03, XplatRemoteAsset.UNKNOWN, "");
                }
            }
        }
        return A08;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ProfileFragmentParams) {
                ProfileFragmentParams profileFragmentParams = (ProfileFragmentParams) obj;
                if (!C24750yX.areEqual(this.A01, profileFragmentParams.A01) || !C24750yX.areEqual(this.A03, profileFragmentParams.A03) || this.A00 != profileFragmentParams.A00 || !C24750yX.areEqual(A01(), profileFragmentParams.A01()) || !C24750yX.areEqual(this.A05, profileFragmentParams.A05) || !C24750yX.areEqual(A00(), profileFragmentParams.A00())) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(A00(), C2N6.A04(this.A05, C2N6.A04(A01(), (C2N6.A04(this.A03, C2N6.A03(this.A01)) * 31) + AbstractC165647oU.A08(this.A00))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0w(parcel, this.A01, i);
        ParcelableSecondaryData parcelableSecondaryData = this.A03;
        if (parcelableSecondaryData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcelableSecondaryData.writeToParcel(parcel, i);
        }
        C18P.A0x(parcel, this.A00);
        ContextualProfileLoggingData contextualProfileLoggingData = this.A04;
        if (contextualProfileLoggingData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            contextualProfileLoggingData.writeToParcel(parcel, i);
        }
        C18P.A10(parcel, this.A05);
        C18P.A0w(parcel, this.A02, i);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A06);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
