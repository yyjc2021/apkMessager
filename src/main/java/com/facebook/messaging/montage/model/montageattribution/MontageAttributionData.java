package com.facebook.messaging.montage.model.montageattribution;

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
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C61592qo;
import p000X.ECG;
import p000X.EnumC39391nP;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes2.dex */
public final class MontageAttributionData implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C61592qo(51);
    public final ImmutableList A00;
    public final ImmutableList A01;
    public final String A02;

    /* loaded from: classes7.dex */
    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:58:0x0056 A[Catch: Exception -> 0x0060, TRY_LEAVE, TryCatch #0 {Exception -> 0x0060, blocks: (B:37:0x0003, B:39:0x000b, B:52:0x003f, B:54:0x0047, B:58:0x0056, B:46:0x0023, B:48:0x002b, B:49:0x0030, B:51:0x0038, B:55:0x004d), top: B:64:0x0003 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            ImmutableList immutableListA01 = null;
            ImmutableList immutableListA012 = null;
            String strA04 = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        int iA03 = ECG.A03(abstractC78133k5, strA1q);
                        if (iA03 != -938283306) {
                            if (iA03 != 3556653) {
                                if (iA03 == 703796794 && strA1q.equals("image_ranges")) {
                                    immutableListA01 = AbstractC39481nm.A01(abstractC78133k5, c4mv, ImageAtRange.class);
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA1q.equals("text")) {
                                strA04 = AbstractC39481nm.A04(abstractC78133k5);
                            }
                        } else if (strA1q.equals("ranges")) {
                            immutableListA012 = AbstractC39481nm.A01(abstractC78133k5, c4mv, EntityAtRange.class);
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, MontageAttributionData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new MontageAttributionData(immutableListA01, immutableListA012, strA04);
        }
    }

    /* loaded from: classes7.dex */
    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MontageAttributionData montageAttributionData = (MontageAttributionData) obj;
            c4mk.A0m();
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "image_ranges", montageAttributionData.A00);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "ranges", montageAttributionData.A01);
            AbstractC39481nm.A0E(c4mk, "text", montageAttributionData.A02);
            c4mk.A0j();
        }
    }

    public MontageAttributionData(Parcel parcel) {
        ClassLoader classLoaderA0Q = C18O.A0Q(this);
        int iA01 = 0;
        ImmutableList immutableListCopyOf = null;
        if (parcel.readInt() == 0) {
            this.A00 = null;
        } else {
            int i = parcel.readInt();
            ArrayList arrayListA0u = AnonymousClass001.A0u(i);
            int iA012 = 0;
            while (iA012 < i) {
                iA012 = C18O.A01(parcel, classLoaderA0Q, arrayListA0u, iA012);
            }
            this.A00 = ImmutableList.copyOf((Collection) arrayListA0u);
        }
        if (parcel.readInt() != 0) {
            int i2 = parcel.readInt();
            ArrayList arrayListA0u2 = AnonymousClass001.A0u(i2);
            while (iA01 < i2) {
                iA01 = C18O.A01(parcel, classLoaderA0Q, arrayListA0u2, iA01);
            }
            immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0u2);
        }
        this.A01 = immutableListCopyOf;
        this.A02 = C18P.A0j(parcel);
    }

    public MontageAttributionData(ImmutableList immutableList, ImmutableList immutableList2, String str) {
        this.A00 = immutableList;
        this.A01 = immutableList2;
        this.A02 = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MontageAttributionData) {
                MontageAttributionData montageAttributionData = (MontageAttributionData) obj;
                if (!C24750yX.areEqual(this.A00, montageAttributionData.A00) || !C24750yX.areEqual(this.A01, montageAttributionData.A01) || !C24750yX.areEqual(this.A02, montageAttributionData.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ImmutableList immutableList = this.A00;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C4GG c4ggA0a = C18P.A0a(parcel, immutableList);
            while (c4ggA0a.hasNext()) {
                parcel.writeParcelable((ImageAtRange) c4ggA0a.next(), i);
            }
        }
        ImmutableList immutableList2 = this.A01;
        if (immutableList2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C4GG c4ggA0a2 = C18P.A0a(parcel, immutableList2);
            while (c4ggA0a2.hasNext()) {
                parcel.writeParcelable((EntityAtRange) c4ggA0a2.next(), i);
            }
        }
        String str = this.A02;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
