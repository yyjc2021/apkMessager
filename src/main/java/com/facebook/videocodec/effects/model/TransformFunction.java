package com.facebook.videocodec.effects.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC36440HSv;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C36455HTq;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes8.dex */
public final class TransformFunction implements Parcelable {
    public static final Parcelable.Creator CREATOR = C36455HTq.A00(3);
    public long A00;
    public ImmutableList A01;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:48:0x004a A[Catch: Exception -> 0x0060, TRY_LEAVE, TryCatch #0 {Exception -> 0x0060, blocks: (B:32:0x0006, B:34:0x000e, B:42:0x002e, B:44:0x0036, B:48:0x004a, B:39:0x0021, B:41:0x0029, B:45:0x0041), top: B:54:0x0006 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            long jA16 = 0;
            ImmutableList immutableListM410of = ImmutableList.m410of();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        int iA03 = ECG.A03(abstractC78133k5, strA1q);
                        if (iA03 != 346370495) {
                            if (iA03 == 493928335 && strA1q.equals("bezier_curve")) {
                                immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, Float.class);
                                C2N6.A07(immutableListM410of, "bezierCurve");
                            } else {
                                abstractC78133k5.A2B();
                            }
                        } else if (strA1q.equals("time_duration_ms")) {
                            jA16 = abstractC78133k5.A16();
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, TransformFunction.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            TransformFunction transformFunction = new TransformFunction();
            C2N6.A07(immutableListM410of, "bezierCurve");
            transformFunction.A01 = immutableListM410of;
            transformFunction.A00 = jA16;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return transformFunction;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            TransformFunction transformFunction = (TransformFunction) obj;
            c4mk.A0m();
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "bezier_curve", transformFunction.A01);
            long j = transformFunction.A00;
            c4mk.A16("time_duration_ms");
            c4mk.A0u(j);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof TransformFunction) {
                TransformFunction transformFunction = (TransformFunction) obj;
                if (!C24750yX.areEqual(this.A01, transformFunction.A01) || this.A00 != transformFunction.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A01(C2N6.A03(this.A01), this.A00);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C4GG c4ggA0a = C18P.A0a(parcel, this.A01);
        while (c4ggA0a.hasNext()) {
            AbstractC36440HSv.A0u(parcel, c4ggA0a);
        }
        parcel.writeLong(this.A00);
    }
}
