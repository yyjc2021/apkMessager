package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.location.platform.api.Location;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50865Og0;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECK;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class ComposerLocation implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(74);
    public double A00;
    public double A01;
    public float A02;
    public long A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001a A[Catch: Exception -> 0x006c, TryCatch #0 {Exception -> 0x006c, blocks: (B:3:0x0007, B:5:0x000f, B:6:0x0017, B:7:0x001a, B:11:0x0026, B:13:0x002e, B:14:0x0033, B:16:0x003b, B:17:0x0040, B:19:0x0049, B:20:0x004e, B:22:0x0056, B:8:0x001d), top: B:28:0x0007 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            float fA1e = 0.0f;
            double dA12 = 0.0d;
            double dA122 = 0.0d;
            long jA16 = 0;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -2131707655:
                                if (!strA0q.equals(Location.ACCURACY)) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    fA1e = abstractC78133k5.A1e();
                                    break;
                                }
                            case -1439978388:
                                if (strA0q.equals(Location.LATITUDE)) {
                                    dA12 = abstractC78133k5.A12();
                                    break;
                                }
                                break;
                            case 3560141:
                                if (strA0q.equals("time")) {
                                    jA16 = abstractC78133k5.A16();
                                    break;
                                }
                                break;
                            case 137365935:
                                if (strA0q.equals("longitude")) {
                                    dA122 = abstractC78133k5.A12();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerLocation.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerLocation composerLocation = new ComposerLocation();
            composerLocation.A02 = fA1e;
            composerLocation.A00 = dA12;
            composerLocation.A01 = dA122;
            composerLocation.A03 = jA16;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerLocation;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerLocation composerLocation = (ComposerLocation) obj;
            c4mk.A0m();
            float f = composerLocation.A02;
            c4mk.A16(Location.ACCURACY);
            c4mk.A0p(f);
            double d = composerLocation.A00;
            c4mk.A16(Location.LATITUDE);
            c4mk.A0o(d);
            double d2 = composerLocation.A01;
            c4mk.A16("longitude");
            c4mk.A0o(d2);
            ECK.A1X(c4mk, "time", composerLocation.A03);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerLocation) {
                ComposerLocation composerLocation = (ComposerLocation) obj;
                if (this.A02 != composerLocation.A02 || this.A00 != composerLocation.A00 || this.A01 != composerLocation.A01 || this.A03 != composerLocation.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A01(C2N6.A00(this.A01, C2N6.A00(this.A00, AbstractC50865Og0.A01(this.A02))), this.A03);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.A02);
        parcel.writeDouble(this.A00);
        parcel.writeDouble(this.A01);
        parcel.writeLong(this.A03);
    }
}
