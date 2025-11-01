package com.facebook.xapp.messaging.threadview.theme.custom.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C36455HTq;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.ECH;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes7.dex */
public final class ThreadThemePayload implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C36455HTq(87);
    public long A00;
    public long A01;
    public String A02;
    public String A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:39:0x001a A[Catch: Exception -> 0x0060, TryCatch #0 {Exception -> 0x0060, blocks: (B:35:0x0007, B:37:0x000f, B:38:0x0017, B:39:0x001a, B:43:0x0026, B:45:0x002e, B:46:0x0033, B:48:0x003b, B:49:0x0040, B:51:0x0048, B:52:0x004d, B:54:0x0055, B:40:0x001d), top: B:60:0x0007 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            long jA16 = 0;
            long jA162 = 0;
            String strA0z = "";
            String strA0z2 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -531309313:
                                if (!strA1q.equals("expiration_timestamp_ms")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    jA16 = abstractC78133k5.A16();
                                    break;
                                }
                            case 106079:
                                if (strA1q.equals("key")) {
                                    strA0z = ECH.A0z(abstractC78133k5, "key");
                                    break;
                                }
                                break;
                            case 111972721:
                                if (strA1q.equals("value")) {
                                    strA0z2 = ECH.A0z(abstractC78133k5, "value");
                                    break;
                                }
                                break;
                            case 165695911:
                                if (strA1q.equals("participant_id")) {
                                    jA162 = abstractC78133k5.A16();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ThreadThemePayload.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new ThreadThemePayload(jA16, strA0z, jA162, strA0z2);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ThreadThemePayload threadThemePayload = (ThreadThemePayload) obj;
            c4mk.A0m();
            long j = threadThemePayload.A00;
            c4mk.A16("expiration_timestamp_ms");
            c4mk.A0u(j);
            AbstractC39481nm.A0E(c4mk, "key", threadThemePayload.A02);
            long j2 = threadThemePayload.A01;
            c4mk.A16("participant_id");
            c4mk.A0u(j2);
            AbstractC39481nm.A0E(c4mk, "value", threadThemePayload.A03);
            c4mk.A0j();
        }
    }

    public ThreadThemePayload(long j, String str, long j2, String str2) {
        this.A00 = j;
        C2N6.A07(str, "key");
        this.A02 = str;
        this.A01 = j2;
        C2N6.A07(str2, "value");
        this.A03 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ThreadThemePayload) {
                ThreadThemePayload threadThemePayload = (ThreadThemePayload) obj;
                if (this.A00 != threadThemePayload.A00 || !C24750yX.areEqual(this.A02, threadThemePayload.A02) || this.A01 != threadThemePayload.A01 || !C24750yX.areEqual(this.A03, threadThemePayload.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, C2N6.A01(C2N6.A04(this.A02, C18O.A00(this.A00) + 31), this.A01));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.A00);
        parcel.writeString(this.A02);
        parcel.writeLong(this.A01);
        parcel.writeString(this.A03);
    }
}
