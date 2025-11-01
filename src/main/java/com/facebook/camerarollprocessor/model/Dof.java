package com.facebook.camerarollprocessor.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC36440HSv;
import p000X.AbstractC39461ni;
import p000X.AbstractC44814L6t;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.EnumC39391nP;
import p000X.L85;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class Dof implements Parcelable {
    public static final Parcelable.Creator CREATOR = L85.A00(99);
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public float A05;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0019 A[Catch: Exception -> 0x0088, TryCatch #0 {Exception -> 0x0088, blocks: (B:3:0x0006, B:5:0x000e, B:6:0x0016, B:7:0x0019, B:11:0x0025, B:13:0x002d, B:14:0x0032, B:16:0x003a, B:17:0x003f, B:19:0x0047, B:20:0x004c, B:22:0x0054, B:23:0x0059, B:25:0x0061, B:26:0x0066, B:28:0x006e, B:8:0x001c), top: B:34:0x0006 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            float fA1e = 0.0f;
            float fA1e2 = 0.0f;
            float fA1e3 = 0.0f;
            float fA1e4 = 0.0f;
            float fA1e5 = 0.0f;
            float fA1e6 = 0.0f;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1323384657:
                                if (!strA1q.equals("dof_heave")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    fA1e = abstractC78133k5.A1e();
                                    break;
                                }
                            case -1315859652:
                                if (strA1q.equals("dof_pitch")) {
                                    fA1e2 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case -1312733398:
                                if (strA1q.equals("dof_surge")) {
                                    fA1e4 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 927449345:
                                if (strA1q.equals("dof_roll")) {
                                    fA1e3 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 927486496:
                                if (strA1q.equals("dof_sway")) {
                                    fA1e5 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 1831039339:
                                if (strA1q.equals("dof_yaw")) {
                                    fA1e6 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, Dof.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            Dof dof = new Dof();
            dof.A00 = fA1e;
            dof.A01 = fA1e2;
            dof.A02 = fA1e3;
            dof.A03 = fA1e4;
            dof.A04 = fA1e5;
            dof.A05 = fA1e6;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return dof;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            Dof dof = (Dof) obj;
            c4mk.A0m();
            float f = dof.A00;
            c4mk.A16("dof_heave");
            c4mk.A0p(f);
            float f2 = dof.A01;
            c4mk.A16("dof_pitch");
            c4mk.A0p(f2);
            float f3 = dof.A02;
            c4mk.A16("dof_roll");
            c4mk.A0p(f3);
            float f4 = dof.A03;
            c4mk.A16("dof_surge");
            c4mk.A0p(f4);
            float f5 = dof.A04;
            c4mk.A16("dof_sway");
            c4mk.A0p(f5);
            AbstractC44814L6t.A1M(c4mk, "dof_yaw", dof.A05);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof Dof) {
                Dof dof = (Dof) obj;
                if (this.A00 != dof.A00 || this.A01 != dof.A01 || this.A02 != dof.A02 || this.A03 != dof.A03 || this.A04 != dof.A04 || this.A05 != dof.A05) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36440HSv.A05(AbstractC36440HSv.A05(AbstractC36440HSv.A05(AbstractC36440HSv.A05(AbstractC36440HSv.A05(Float.floatToIntBits(this.A00) + 31, this.A01), this.A02), this.A03), this.A04), this.A05);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.A00);
        parcel.writeFloat(this.A01);
        parcel.writeFloat(this.A02);
        parcel.writeFloat(this.A03);
        parcel.writeFloat(this.A04);
        parcel.writeFloat(this.A05);
    }
}
