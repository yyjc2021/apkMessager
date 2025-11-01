package com.facebook.xapp.messaging.threadview.model.audio;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C36455HTq;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.ECI;
import p000X.ECK;
import p000X.EnumC39391nP;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes7.dex */
public final class WaveformData implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C36455HTq(63);
    public final int A00;
    public final ImmutableList A01;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:53:0x004c A[Catch: Exception -> 0x0056, TRY_LEAVE, TryCatch #0 {Exception -> 0x0056, blocks: (B:35:0x0005, B:37:0x000d, B:41:0x001f, B:43:0x0027, B:45:0x002f, B:46:0x0036, B:53:0x004c, B:47:0x0037, B:49:0x003f, B:50:0x0043), top: B:59:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            int iA1y = 0;
            ImmutableList immutableListM410of = ImmutableList.m410of();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        int iA03 = ECG.A03(abstractC78133k5, strA1q);
                        if (iA03 != -318580784) {
                            if (iA03 == 778171472 && strA1q.equals("amplitudes")) {
                                immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, Double.class);
                                if (immutableListM410of == null) {
                                    C2N6.A07(immutableListM410of, "amplitudes");
                                    throw C0RU.createAndThrow();
                                }
                            } else {
                                abstractC78133k5.A2B();
                            }
                        } else if (strA1q.equals("sampling_freq")) {
                            iA1y = abstractC78133k5.A1y();
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, WaveformData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new WaveformData(immutableListM410of, iA1y);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            WaveformData waveformData = (WaveformData) obj;
            c4mk.A0m();
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "amplitudes", waveformData.A01);
            ECK.A1W(c4mk, "sampling_freq", waveformData.A00);
        }
    }

    public WaveformData(Parcel parcel) {
        int iA03 = ECI.A03(parcel, this);
        ArrayList arrayListA0u = AnonymousClass001.A0u(iA03);
        for (int i = 0; i < iA03; i++) {
            arrayListA0u.add(Double.valueOf(parcel.readDouble()));
        }
        this.A01 = ImmutableList.copyOf((Collection) arrayListA0u);
        this.A00 = parcel.readInt();
    }

    public WaveformData(ImmutableList immutableList, int i) {
        if (immutableList == null) {
            C2N6.A07(immutableList, "amplitudes");
            throw C0RU.createAndThrow();
        }
        this.A01 = immutableList;
        this.A00 = i;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof WaveformData) {
                WaveformData waveformData = (WaveformData) obj;
                if (!C24750yX.areEqual(this.A01, waveformData.A01) || this.A00 != waveformData.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C2N6.A04(this.A01, 1) * 31) + this.A00;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C4GG c4ggA0a = C18P.A0a(parcel, this.A01);
        while (c4ggA0a.hasNext()) {
            parcel.writeDouble(((Number) c4ggA0a.next()).doubleValue());
        }
        parcel.writeInt(this.A00);
    }
}
