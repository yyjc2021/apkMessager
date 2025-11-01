package com.facebook.smartcapture.flow;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.smartcapture.camera.sizesetter.FixedSizes;
import com.facebook.smartcapture.download.FbVoltronAndNmlModulesDownloader;
import com.facebook.smartcapture.experimentation.IdCaptureExperimentConfigProvider;
import com.facebook.smartcapture.logging.SmartCaptureLoggerProvider;
import com.facebook.smartcapture.p109ui.DefaultIdCaptureUi;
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
import p000X.AnonymousClass001;
import p000X.C0RG;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C44839L7x;
import p000X.ECI;
import p000X.ECJ;
import p000X.PeF;
import p000X.Pf7;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class IdCaptureConfig implements Parcelable {
    public static volatile PeF A0S;
    public static volatile Pf7 A0T;
    public static volatile StringOverrideFactory A0U;
    public static volatile Integer A0V;
    public static final Parcelable.Creator CREATOR = new C44839L7x(87);
    public int A00;
    public long A01;
    public long A02;
    public Bundle A03;
    public FixedSizes A04;
    public PeF A05;
    public Pf7 A06;
    public FbVoltronAndNmlModulesDownloader A07;
    public IdCaptureExperimentConfigProvider A08;
    public SmartCaptureLoggerProvider A09;
    public DefaultResourcesProvider A0A;
    public StringOverrideFactory A0B;
    public DefaultIdCaptureUi A0C;
    public Integer A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public String A0I;
    public String A0J;
    public Set A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;

    public IdCaptureConfig(Parcel parcel) {
        ClassLoader classLoaderA0Q = C18O.A0Q(this);
        if (parcel.readInt() == 0) {
            this.A0E = null;
        } else {
            this.A0E = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A05 = null;
        } else {
            this.A05 = PeF.values()[parcel.readInt()];
        }
        if (parcel.readInt() == 0) {
            this.A0C = null;
        } else {
            this.A0C = (DefaultIdCaptureUi) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() != 0) {
            parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A0D = null;
        } else {
            this.A0D = AbstractC22359AkK.A0u(parcel, 2);
        }
        if (parcel.readInt() == 0) {
            this.A08 = null;
        } else {
            this.A08 = (IdCaptureExperimentConfigProvider) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A06 = null;
        } else {
            this.A06 = Pf7.values()[parcel.readInt()];
        }
        if (parcel.readInt() == 0) {
            this.A04 = null;
        } else {
            this.A04 = (FixedSizes) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A0F = null;
        } else {
            this.A0F = parcel.readString();
        }
        this.A0L = AnonymousClass001.A1P(parcel.readInt(), 1);
        this.A0M = C18P.A1T(parcel);
        this.A0N = C18P.A1T(parcel);
        this.A0O = C18P.A1T(parcel);
        this.A0P = C18P.A1T(parcel);
        this.A0Q = C18P.A1T(parcel);
        this.A0R = ECI.A1Y(parcel);
        if (parcel.readInt() == 0) {
            this.A09 = null;
        } else {
            this.A09 = (SmartCaptureLoggerProvider) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A0G = null;
        } else {
            this.A0G = parcel.readString();
        }
        this.A01 = parcel.readLong();
        if (parcel.readInt() == 0) {
            this.A07 = null;
        } else {
            this.A07 = (FbVoltronAndNmlModulesDownloader) parcel.readParcelable(classLoaderA0Q);
        }
        this.A0H = parcel.readString();
        if (parcel.readInt() == 0) {
            this.A0I = null;
        } else {
            this.A0I = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A0A = null;
        } else {
            this.A0A = (DefaultResourcesProvider) parcel.readParcelable(classLoaderA0Q);
        }
        if (parcel.readInt() == 0) {
            this.A0J = null;
        } else {
            this.A0J = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A0B = null;
        } else {
            this.A0B = (StringOverrideFactory) parcel.readParcelable(classLoaderA0Q);
        }
        this.A02 = parcel.readLong();
        this.A03 = parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null;
        this.A00 = parcel.readInt();
        HashSet hashSetA0x = AnonymousClass001.A0x();
        int i = parcel.readInt();
        for (int i2 = 0; i2 < i; i2++) {
            AbstractC50863Ofy.A1J(parcel, hashSetA0x);
        }
        this.A0K = Collections.unmodifiableSet(hashSetA0x);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public PeF A00() {
        if (this.A0K.contains("captureMode")) {
            return this.A05;
        }
        if (A0S == null) {
            synchronized (this) {
                if (A0S == null) {
                    A0S = PeF.A03;
                }
            }
        }
        return A0S;
    }

    public Pf7 A01() {
        if (this.A0K.contains("featureLevel")) {
            return this.A06;
        }
        if (A0T == null) {
            synchronized (this) {
                if (A0T == null) {
                    A0T = Pf7.A02;
                }
            }
        }
        return A0T;
    }

    public StringOverrideFactory A02() {
        if (this.A0K.contains("stringOverrideFactory")) {
            return this.A0B;
        }
        if (A0U == null) {
            synchronized (this) {
                if (A0U == null) {
                    A0U = new StringNoOverrideFactory();
                }
            }
        }
        return A0U;
    }

    public Integer A03() {
        if (this.A0K.contains("designSystem")) {
            return this.A0D;
        }
        if (A0V == null) {
            synchronized (this) {
                if (A0V == null) {
                    A0V = C0RG.A00;
                }
            }
        }
        return A0V;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof IdCaptureConfig) {
                IdCaptureConfig idCaptureConfig = (IdCaptureConfig) obj;
                if (!C24750yX.areEqual(this.A0E, idCaptureConfig.A0E) || A00() != idCaptureConfig.A00() || !C24750yX.areEqual(this.A0C, idCaptureConfig.A0C) || A03() != idCaptureConfig.A03() || !C24750yX.areEqual(this.A08, idCaptureConfig.A08) || A01() != idCaptureConfig.A01() || !C24750yX.areEqual(this.A04, idCaptureConfig.A04) || !C24750yX.areEqual(this.A0F, idCaptureConfig.A0F) || this.A0L != idCaptureConfig.A0L || this.A0M != idCaptureConfig.A0M || this.A0N != idCaptureConfig.A0N || this.A0O != idCaptureConfig.A0O || this.A0P != idCaptureConfig.A0P || this.A0Q != idCaptureConfig.A0Q || this.A0R != idCaptureConfig.A0R || !C24750yX.areEqual(this.A09, idCaptureConfig.A09) || !C24750yX.areEqual(this.A0G, idCaptureConfig.A0G) || this.A01 != idCaptureConfig.A01 || !C24750yX.areEqual(this.A07, idCaptureConfig.A07) || !C24750yX.areEqual(this.A0H, idCaptureConfig.A0H) || !C24750yX.areEqual(this.A0I, idCaptureConfig.A0I) || !C24750yX.areEqual(this.A0A, idCaptureConfig.A0A) || !C24750yX.areEqual(this.A0J, idCaptureConfig.A0J) || !C24750yX.areEqual(A02(), idCaptureConfig.A02()) || this.A02 != idCaptureConfig.A02 || !C24750yX.areEqual(this.A03, idCaptureConfig.A03) || this.A00 != idCaptureConfig.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C2N6.A04(this.A03, C2N6.A01(C2N6.A04(A02(), C2N6.A04(this.A0J, C2N6.A04(this.A0A, C2N6.A04(this.A0I, C2N6.A04(this.A0H, C2N6.A04(this.A07, C2N6.A01(C2N6.A04(this.A0G, C2N6.A04(this.A09, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A0F, C2N6.A04(this.A04, (C2N6.A04(this.A08, (C2N6.A04(this.A0C, (C2N6.A03(this.A0E) * 31) + AbstractC165647oU.A08(A00())) * 31 * 31) + AbstractC165647oU.A09(A03())) * 31) + ECJ.A01(A01()))), this.A0L), this.A0M), this.A0N), this.A0O), this.A0P), this.A0Q), this.A0R))), this.A01))))))), this.A02)) * 31) + this.A00;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A0E);
        C18P.A0x(parcel, this.A05);
        C18P.A0w(parcel, this.A0C, i);
        parcel.writeInt(0);
        C18P.A0y(parcel, this.A0D);
        C18P.A0w(parcel, this.A08, i);
        C18P.A0x(parcel, this.A06);
        C18P.A0w(parcel, this.A04, i);
        C18P.A10(parcel, this.A0F);
        parcel.writeInt(this.A0L ? 1 : 0);
        parcel.writeInt(this.A0M ? 1 : 0);
        parcel.writeInt(this.A0N ? 1 : 0);
        parcel.writeInt(this.A0O ? 1 : 0);
        parcel.writeInt(this.A0P ? 1 : 0);
        parcel.writeInt(this.A0Q ? 1 : 0);
        parcel.writeInt(this.A0R ? 1 : 0);
        C18P.A0w(parcel, this.A09, i);
        C18P.A10(parcel, this.A0G);
        parcel.writeLong(this.A01);
        C18P.A0w(parcel, this.A07, i);
        parcel.writeString(this.A0H);
        C18P.A10(parcel, this.A0I);
        C18P.A0w(parcel, this.A0A, i);
        C18P.A10(parcel, this.A0J);
        C18P.A0w(parcel, this.A0B, i);
        parcel.writeLong(this.A02);
        Bundle bundle = this.A03;
        if (bundle == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            bundle.writeToParcel(parcel, i);
        }
        parcel.writeInt(this.A00);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A0K);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
