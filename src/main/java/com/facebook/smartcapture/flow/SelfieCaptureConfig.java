package com.facebook.smartcapture.flow;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.smartcapture.capture.DefaultEvidenceRecorderProvider;
import com.facebook.smartcapture.config.ChallengeProvider;
import com.facebook.smartcapture.experimentation.DefaultSelfieCaptureExperimentConfigProvider;
import com.facebook.smartcapture.facetracker.FaceTrackerModelsProvider;
import com.facebook.smartcapture.facetracker.FbTrackerProvider;
import com.facebook.smartcapture.logging.SmartCaptureLoggerProvider;
import com.facebook.smartcapture.p109ui.DefaultSelfieCaptureUi;
import com.facebook.smartcapture.p109ui.consent.ResolvedConsentTextsProvider;
import com.facebook.smartcapture.resources.DefaultResourcesProvider;
import com.facebook.smartcapture.resources.stringoverride.StringOverrideFactory;
import com.facebook.smartcapture.resources.stringoverride.passthrough.StringNoOverrideFactory;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC22359AkK;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC93754aD;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C0RG;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C44839L7x;
import p000X.ECI;
import p000X.ECJ;
import p000X.EnumC52172Pec;
import p000X.Pds;
import p000X.Pf7;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class SelfieCaptureConfig implements Parcelable {
    public static volatile Pf7 A0c;
    public static volatile StringOverrideFactory A0d;
    public static volatile Integer A0e;
    public static final Parcelable.Creator CREATOR = new C44839L7x(88);
    public int A00;
    public int A01;
    public long A02;
    public Bundle A03;
    public DefaultEvidenceRecorderProvider A04;
    public ChallengeProvider A05;
    public Pf7 A06;
    public EnumC52172Pec A07;
    public Pds A08;
    public DefaultSelfieCaptureExperimentConfigProvider A09;
    public FaceTrackerModelsProvider A0A;
    public FaceTrackerModelsProvider A0B;
    public FbTrackerProvider A0C;
    public SmartCaptureLoggerProvider A0D;
    public DefaultResourcesProvider A0E;
    public StringOverrideFactory A0F;
    public DefaultSelfieCaptureUi A0G;
    public ResolvedConsentTextsProvider A0H;
    public Boolean A0I;
    public Boolean A0J;
    public Boolean A0K;
    public Boolean A0L;
    public Boolean A0M;
    public Integer A0N;
    public Integer A0O;
    public String A0P;
    public String A0Q;
    public String A0R;
    public String A0S;
    public String A0T;
    public String A0U;
    public Set A0V;
    public boolean A0W;
    public boolean A0X;
    public boolean A0Y;
    public boolean A0Z;
    public boolean A0a;
    public boolean A0b;

    public SelfieCaptureConfig(Parcel parcel) {
        ClassLoader classLoaderA0Q = C18O.A0Q(this);
        if (parcel.readInt() == 0) {
            this.A0P = null;
        } else {
            this.A0P = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A05 = null;
        } else {
            this.A05 = (ChallengeProvider) ChallengeProvider.CREATOR.createFromParcel(parcel);
        }
        if (parcel.readInt() != 0) {
            parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A0H = null;
        } else {
            this.A0H = (ResolvedConsentTextsProvider) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A0N = null;
        } else {
            this.A0N = AbstractC22359AkK.A0u(parcel, 2);
        }
        if (parcel.readInt() == 0) {
            this.A0I = null;
        } else {
            this.A0I = Boolean.valueOf(C18P.A1T(parcel));
        }
        if (parcel.readInt() == 0) {
            this.A0Q = null;
        } else {
            this.A0Q = parcel.readString();
        }
        this.A04 = (DefaultEvidenceRecorderProvider) parcel.readParcelable(classLoaderA0Q);
        if (parcel.readInt() == 0) {
            this.A09 = null;
        } else {
            this.A09 = (DefaultSelfieCaptureExperimentConfigProvider) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A0J = null;
        } else {
            this.A0J = Boolean.valueOf(C18P.A1T(parcel));
        }
        if (parcel.readInt() == 0) {
            this.A0A = null;
        } else {
            this.A0A = (FaceTrackerModelsProvider) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A0C = null;
        } else {
            this.A0C = (FbTrackerProvider) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A06 = null;
        } else {
            this.A06 = Pf7.values()[parcel.readInt()];
        }
        if (parcel.readInt() == 0) {
            this.A0K = null;
        } else {
            this.A0K = Boolean.valueOf(C18P.A1T(parcel));
        }
        this.A0W = C18P.A1T(parcel);
        if (parcel.readInt() == 0) {
            this.A0R = null;
        } else {
            this.A0R = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A0B = null;
        } else {
            this.A0B = (FaceTrackerModelsProvider) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A0O = null;
        } else {
            this.A0O = AbstractC22359AkK.A0u(parcel, 3);
        }
        this.A0S = parcel.readString();
        if (parcel.readInt() == 0) {
            this.A0E = null;
        } else {
            this.A0E = (DefaultResourcesProvider) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A07 = null;
        } else {
            this.A07 = EnumC52172Pec.values()[parcel.readInt()];
        }
        if (parcel.readInt() == 0) {
            this.A0G = null;
        } else {
            this.A0G = (DefaultSelfieCaptureUi) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A0T = null;
        } else {
            this.A0T = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A0L = null;
        } else {
            this.A0L = Boolean.valueOf(C18P.A1T(parcel));
        }
        this.A0X = C18P.A1T(parcel);
        this.A0Y = C18P.A1T(parcel);
        this.A0Z = C18P.A1T(parcel);
        this.A0a = C18P.A1T(parcel);
        this.A0b = C18P.A1T(parcel);
        if (parcel.readInt() == 0) {
            this.A0M = null;
        } else {
            this.A0M = Boolean.valueOf(ECI.A1Y(parcel));
        }
        if (parcel.readInt() == 0) {
            this.A0D = null;
        } else {
            this.A0D = (SmartCaptureLoggerProvider) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A0F = null;
        } else {
            this.A0F = (StringOverrideFactory) parcel.readParcelable(classLoaderA0Q);
        }
        this.A02 = parcel.readLong();
        if (parcel.readInt() == 0) {
            this.A03 = null;
        } else {
            this.A03 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
        }
        this.A00 = parcel.readInt();
        this.A01 = parcel.readInt();
        this.A08 = parcel.readInt() != 0 ? Pds.values()[parcel.readInt()] : null;
        this.A0U = C18P.A0j(parcel);
        HashSet hashSetA0x = AnonymousClass001.A0x();
        int i = parcel.readInt();
        for (int i2 = 0; i2 < i; i2++) {
            AbstractC50863Ofy.A1J(parcel, hashSetA0x);
        }
        this.A0V = Collections.unmodifiableSet(hashSetA0x);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public Pf7 A00() {
        if (this.A0V.contains("featureLevel")) {
            return this.A06;
        }
        if (A0c == null) {
            synchronized (this) {
                if (A0c == null) {
                    A0c = Pf7.A02;
                }
            }
        }
        return A0c;
    }

    public StringOverrideFactory A01() {
        if (this.A0V.contains("stringOverrideFactory")) {
            return this.A0F;
        }
        if (A0d == null) {
            synchronized (this) {
                if (A0d == null) {
                    A0d = new StringNoOverrideFactory();
                }
            }
        }
        return A0d;
    }

    public Integer A02() {
        if (this.A0V.contains("designSystem")) {
            return this.A0N;
        }
        if (A0e == null) {
            synchronized (this) {
                if (A0e == null) {
                    A0e = C0RG.A00;
                }
            }
        }
        return A0e;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SelfieCaptureConfig) {
                SelfieCaptureConfig selfieCaptureConfig = (SelfieCaptureConfig) obj;
                if (!C24750yX.areEqual(this.A0P, selfieCaptureConfig.A0P) || !C24750yX.areEqual(this.A05, selfieCaptureConfig.A05) || !C24750yX.areEqual(this.A0H, selfieCaptureConfig.A0H) || A02() != selfieCaptureConfig.A02() || !C24750yX.areEqual(this.A0I, selfieCaptureConfig.A0I) || !C24750yX.areEqual(this.A0Q, selfieCaptureConfig.A0Q) || !C24750yX.areEqual(this.A04, selfieCaptureConfig.A04) || !C24750yX.areEqual(this.A09, selfieCaptureConfig.A09) || !C24750yX.areEqual(this.A0J, selfieCaptureConfig.A0J) || !C24750yX.areEqual(this.A0A, selfieCaptureConfig.A0A) || !C24750yX.areEqual(this.A0C, selfieCaptureConfig.A0C) || A00() != selfieCaptureConfig.A00() || !C24750yX.areEqual(this.A0K, selfieCaptureConfig.A0K) || this.A0W != selfieCaptureConfig.A0W || !C24750yX.areEqual(this.A0R, selfieCaptureConfig.A0R) || !C24750yX.areEqual(this.A0B, selfieCaptureConfig.A0B) || this.A0O != selfieCaptureConfig.A0O || !C24750yX.areEqual(this.A0S, selfieCaptureConfig.A0S) || !C24750yX.areEqual(this.A0E, selfieCaptureConfig.A0E) || this.A07 != selfieCaptureConfig.A07 || !C24750yX.areEqual(this.A0G, selfieCaptureConfig.A0G) || !C24750yX.areEqual(this.A0T, selfieCaptureConfig.A0T) || !C24750yX.areEqual(this.A0L, selfieCaptureConfig.A0L) || this.A0X != selfieCaptureConfig.A0X || this.A0Y != selfieCaptureConfig.A0Y || this.A0Z != selfieCaptureConfig.A0Z || this.A0a != selfieCaptureConfig.A0a || this.A0b != selfieCaptureConfig.A0b || !C24750yX.areEqual(this.A0M, selfieCaptureConfig.A0M) || !C24750yX.areEqual(this.A0D, selfieCaptureConfig.A0D) || !C24750yX.areEqual(A01(), selfieCaptureConfig.A01()) || this.A02 != selfieCaptureConfig.A02 || !C24750yX.areEqual(this.A03, selfieCaptureConfig.A03) || this.A00 != selfieCaptureConfig.A00 || this.A01 != selfieCaptureConfig.A01 || this.A08 != selfieCaptureConfig.A08 || !C24750yX.areEqual(this.A0U, selfieCaptureConfig.A0U)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A0U, (((((C2N6.A04(this.A03, C2N6.A01(C2N6.A04(A01(), C2N6.A04(this.A0D, C2N6.A04(this.A0M, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A0L, C2N6.A04(this.A0T, C2N6.A04(this.A0G, (C2N6.A04(this.A0E, C2N6.A04(this.A0S, (C2N6.A04(this.A0B, C2N6.A04(this.A0R, C2N6.A02(C2N6.A04(this.A0K, (C2N6.A04(this.A0C, C2N6.A04(this.A0A, C2N6.A04(this.A0J, C2N6.A04(this.A09, C2N6.A04(this.A04, C2N6.A04(this.A0Q, C2N6.A04(this.A0I, (C2N6.A04(this.A0H, C2N6.A04(this.A05, C2N6.A03(this.A0P)) * 31) * 31) + AbstractC165647oU.A09(A02())))))))) * 31) + AbstractC165647oU.A08(A00())), this.A0W))) * 31) + AbstractC165647oU.A09(this.A0O))) * 31) + AbstractC165647oU.A08(this.A07)))), this.A0X), this.A0Y), this.A0Z), this.A0a), this.A0b)))), this.A02)) * 31) + this.A00) * 31) + this.A01) * 31) + ECJ.A01(this.A08));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A0P);
        ChallengeProvider challengeProvider = this.A05;
        if (challengeProvider == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            challengeProvider.writeToParcel(parcel, i);
        }
        parcel.writeInt(0);
        C18P.A0w(parcel, this.A0H, i);
        C18P.A0y(parcel, this.A0N);
        AbstractC93764aE.A0o(parcel, this.A0I);
        C18P.A10(parcel, this.A0Q);
        parcel.writeParcelable(this.A04, i);
        C18P.A0w(parcel, this.A09, i);
        AbstractC93764aE.A0o(parcel, this.A0J);
        C18P.A0w(parcel, this.A0A, i);
        C18P.A0w(parcel, this.A0C, i);
        C18P.A0x(parcel, this.A06);
        AbstractC93764aE.A0o(parcel, this.A0K);
        parcel.writeInt(this.A0W ? 1 : 0);
        C18P.A10(parcel, this.A0R);
        C18P.A0w(parcel, this.A0B, i);
        C18P.A0y(parcel, this.A0O);
        parcel.writeString(this.A0S);
        C18P.A0w(parcel, this.A0E, i);
        C18P.A0x(parcel, this.A07);
        C18P.A0w(parcel, this.A0G, i);
        C18P.A10(parcel, this.A0T);
        AbstractC93764aE.A0o(parcel, this.A0L);
        parcel.writeInt(this.A0X ? 1 : 0);
        parcel.writeInt(this.A0Y ? 1 : 0);
        parcel.writeInt(this.A0Z ? 1 : 0);
        parcel.writeInt(this.A0a ? 1 : 0);
        parcel.writeInt(this.A0b ? 1 : 0);
        AbstractC93764aE.A0o(parcel, this.A0M);
        C18P.A0w(parcel, this.A0D, i);
        C18P.A0w(parcel, this.A0F, i);
        parcel.writeLong(this.A02);
        Bundle bundle = this.A03;
        if (bundle == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            bundle.writeToParcel(parcel, i);
        }
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
        C18P.A0x(parcel, this.A08);
        C18P.A10(parcel, this.A0U);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A0V);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
