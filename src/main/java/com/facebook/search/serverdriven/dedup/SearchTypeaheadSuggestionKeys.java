package com.facebook.search.serverdriven.dedup;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.privacy.e2ee.genericimpl.store.PublicKeyStoreImplKt;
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
import p000X.C44839L7x;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.ECI;
import p000X.ECK;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class SearchTypeaheadSuggestionKeys implements Parcelable {
    public static final Parcelable.Creator CREATOR = C44839L7x.A0H(52);
    public int A00;
    public ImmutableList A01;
    public String A02;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:58:0x0055 A[Catch: Exception -> 0x0068, TRY_LEAVE, TryCatch #0 {Exception -> 0x0068, blocks: (B:37:0x0003, B:39:0x000b, B:52:0x003f, B:54:0x0048, B:58:0x0055, B:46:0x0023, B:48:0x002b, B:49:0x0032, B:51:0x003a, B:55:0x004c), top: B:64:0x0003 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            ImmutableList immutableListA01 = null;
            int iA1y = 0;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        int iA03 = ECG.A03(abstractC78133k5, strA1q);
                        if (iA03 != -436626591) {
                            if (iA03 != 3288564) {
                                if (iA03 == 3559906 && strA1q.equals("tier")) {
                                    iA1y = abstractC78133k5.A1y();
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA1q.equals(PublicKeyStoreImplKt.DEVICE_TO_DEVICE_KEYS_VALUE)) {
                                immutableListA01 = AbstractC39481nm.A01(abstractC78133k5, c4mv, String.class);
                            }
                        } else if (strA1q.equals("default_key")) {
                            strA04 = AbstractC39481nm.A04(abstractC78133k5);
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, SearchTypeaheadSuggestionKeys.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            SearchTypeaheadSuggestionKeys searchTypeaheadSuggestionKeys = new SearchTypeaheadSuggestionKeys();
            searchTypeaheadSuggestionKeys.A02 = strA04;
            searchTypeaheadSuggestionKeys.A01 = immutableListA01;
            searchTypeaheadSuggestionKeys.A00 = iA1y;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return searchTypeaheadSuggestionKeys;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            SearchTypeaheadSuggestionKeys searchTypeaheadSuggestionKeys = (SearchTypeaheadSuggestionKeys) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "default_key", searchTypeaheadSuggestionKeys.A02);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, PublicKeyStoreImplKt.DEVICE_TO_DEVICE_KEYS_VALUE, searchTypeaheadSuggestionKeys.A01);
            ECK.A1W(c4mk, "tier", searchTypeaheadSuggestionKeys.A00);
        }
    }

    public SearchTypeaheadSuggestionKeys(Parcel parcel) {
        ImmutableList immutableListCopyOf = null;
        if (ECI.A03(parcel, this) == 0) {
            this.A02 = null;
        } else {
            this.A02 = parcel.readString();
        }
        if (parcel.readInt() != 0) {
            int i = parcel.readInt();
            ArrayList arrayListA0u = AnonymousClass001.A0u(i);
            int iA02 = 0;
            while (iA02 < i) {
                iA02 = C18O.A02(parcel, arrayListA0u, iA02);
            }
            immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0u);
        }
        this.A01 = immutableListCopyOf;
        this.A00 = parcel.readInt();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SearchTypeaheadSuggestionKeys) {
                SearchTypeaheadSuggestionKeys searchTypeaheadSuggestionKeys = (SearchTypeaheadSuggestionKeys) obj;
                if (!C24750yX.areEqual(this.A02, searchTypeaheadSuggestionKeys.A02) || !C24750yX.areEqual(this.A01, searchTypeaheadSuggestionKeys.A01) || this.A00 != searchTypeaheadSuggestionKeys.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C2N6.A04(this.A01, C2N6.A03(this.A02)) * 31) + this.A00;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A02);
        ImmutableList immutableList = this.A01;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                C18O.A0z(parcel, c4ggA16);
            }
        }
        parcel.writeInt(this.A00);
    }
}
