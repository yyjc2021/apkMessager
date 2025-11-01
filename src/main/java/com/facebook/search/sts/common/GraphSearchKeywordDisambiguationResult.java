package com.facebook.search.sts.common;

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
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C44839L7x;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.ECK;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class GraphSearchKeywordDisambiguationResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = C44839L7x.A0H(55);
    public ImmutableList A00;

    public class Deserializer extends JsonDeserializer {
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            ImmutableList immutableListA01 = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        if (ECG.A03(abstractC78133k5, strA1q) == 1747963031 && strA1q.equals("disambiguation_list")) {
                            immutableListA01 = AbstractC39481nm.A01(abstractC78133k5, c4mv, GraphSearchKeywordDisambiguationInfo.class);
                        } else {
                            abstractC78133k5.A2B();
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, GraphSearchKeywordDisambiguationResult.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            GraphSearchKeywordDisambiguationResult graphSearchKeywordDisambiguationResult = new GraphSearchKeywordDisambiguationResult();
            graphSearchKeywordDisambiguationResult.A00 = immutableListA01;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return graphSearchKeywordDisambiguationResult;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            c4mk.A0m();
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "disambiguation_list", ((GraphSearchKeywordDisambiguationResult) obj).A00);
            c4mk.A0j();
        }
    }

    public GraphSearchKeywordDisambiguationResult(Parcel parcel) {
        ImmutableList immutableListCopyOf;
        ClassLoader classLoaderA0Q = C18O.A0Q(this);
        if (parcel.readInt() == 0) {
            immutableListCopyOf = null;
        } else {
            int i = parcel.readInt();
            ArrayList arrayListA0u = AnonymousClass001.A0u(i);
            int iA01 = 0;
            while (iA01 < i) {
                iA01 = C18O.A01(parcel, classLoaderA0Q, arrayListA0u, iA01);
            }
            immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0u);
        }
        this.A00 = immutableListCopyOf;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof GraphSearchKeywordDisambiguationResult) && C24750yX.areEqual(this.A00, ((GraphSearchKeywordDisambiguationResult) obj).A00));
    }

    public int hashCode() {
        return C2N6.A03(this.A00);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ImmutableList immutableList = this.A00;
        if (immutableList == null) {
            parcel.writeInt(0);
            return;
        }
        C4GG c4ggA16 = ECK.A16(parcel, immutableList);
        while (c4ggA16.hasNext()) {
            parcel.writeParcelable((GraphSearchKeywordDisambiguationInfo) c4ggA16.next(), i);
        }
    }
}
