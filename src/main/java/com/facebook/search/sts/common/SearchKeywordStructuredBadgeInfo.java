package com.facebook.search.sts.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44815L6u;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C44839L7x;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.ECH;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class SearchKeywordStructuredBadgeInfo implements Parcelable {
    public static volatile SearchKeywordStructuredText A03;
    public static final Parcelable.Creator CREATOR = C44839L7x.A0H(59);
    public SearchKeywordStructuredText A00;
    public String A01;
    public Set A02;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:19:0x004f A[Catch: Exception -> 0x006c, TRY_LEAVE, TryCatch #0 {Exception -> 0x006c, blocks: (B:3:0x0007, B:5:0x000f, B:13:0x0030, B:15:0x0038, B:19:0x004f, B:10:0x0022, B:12:0x002b, B:16:0x0046), top: B:25:0x0007 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            SearchKeywordStructuredText searchKeywordStructuredText = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            String strA0z = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        int iA03 = ECG.A03(abstractC78133k5, strA1q);
                        if (iA03 != 3556653) {
                            if (iA03 == 1254729563 && strA1q.equals("structured_text")) {
                                searchKeywordStructuredText = (SearchKeywordStructuredText) AbstractC39481nm.A03(abstractC78133k5, c4mv, SearchKeywordStructuredText.class);
                                hashSetA0x = AbstractC44815L6u.A0p(searchKeywordStructuredText, "structuredText", hashSetA0x);
                            } else {
                                abstractC78133k5.A2B();
                            }
                        } else if (strA1q.equals("text")) {
                            strA0z = ECH.A0z(abstractC78133k5, "text");
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, SearchKeywordStructuredBadgeInfo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            SearchKeywordStructuredBadgeInfo searchKeywordStructuredBadgeInfo = new SearchKeywordStructuredBadgeInfo();
            searchKeywordStructuredBadgeInfo.A00 = searchKeywordStructuredText;
            C2N6.A07(strA0z, "text");
            searchKeywordStructuredBadgeInfo.A01 = strA0z;
            searchKeywordStructuredBadgeInfo.A02 = Collections.unmodifiableSet(hashSetA0x);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return searchKeywordStructuredBadgeInfo;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            SearchKeywordStructuredBadgeInfo searchKeywordStructuredBadgeInfo = (SearchKeywordStructuredBadgeInfo) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, searchKeywordStructuredBadgeInfo.A00(), "structured_text");
            AbstractC39481nm.A0E(c4mk, "text", searchKeywordStructuredBadgeInfo.A01);
            c4mk.A0j();
        }
    }

    public SearchKeywordStructuredBadgeInfo(Parcel parcel) {
        this.A00 = parcel.readInt() == 0 ? null : (SearchKeywordStructuredText) parcel.readParcelable(C18O.A0Q(this));
        this.A01 = parcel.readString();
        HashSet hashSetA0x = AnonymousClass001.A0x();
        int i = parcel.readInt();
        int iA02 = 0;
        while (iA02 < i) {
            iA02 = C18O.A02(parcel, hashSetA0x, iA02);
        }
        this.A02 = Collections.unmodifiableSet(hashSetA0x);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public SearchKeywordStructuredText A00() {
        if (this.A02.contains("structuredText")) {
            return this.A00;
        }
        if (A03 == null) {
            synchronized (this) {
                if (A03 == null) {
                    ImmutableList.m410of();
                    ImmutableList immutableListM410of = ImmutableList.m410of();
                    C2N6.A07(immutableListM410of, "icons");
                    SearchKeywordStructuredText searchKeywordStructuredText = new SearchKeywordStructuredText();
                    C2N6.A07(immutableListM410of, "icons");
                    searchKeywordStructuredText.A00 = immutableListM410of;
                    searchKeywordStructuredText.A01 = "";
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    A03 = searchKeywordStructuredText;
                }
            }
        }
        return A03;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SearchKeywordStructuredBadgeInfo) {
                SearchKeywordStructuredBadgeInfo searchKeywordStructuredBadgeInfo = (SearchKeywordStructuredBadgeInfo) obj;
                if (!C24750yX.areEqual(A00(), searchKeywordStructuredBadgeInfo.A00()) || !C24750yX.areEqual(this.A01, searchKeywordStructuredBadgeInfo.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A03(A00()));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        AbstractC44815L6u.A0w(parcel, this.A00, i);
        parcel.writeString(this.A01);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A02);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
