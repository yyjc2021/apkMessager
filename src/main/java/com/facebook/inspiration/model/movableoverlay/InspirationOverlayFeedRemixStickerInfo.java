package com.facebook.inspiration.model.movableoverlay;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.inspiration.model.movableoverlay.common.InspirationOverlayPosition;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44813L6s;
import p000X.AbstractC44814L6t;
import p000X.AbstractC44815L6u;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54145QqH;
import p000X.ECG;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class InspirationOverlayFeedRemixStickerInfo implements Parcelable {
    public static volatile InspirationOverlayPosition A04;
    public static final Parcelable.Creator CREATOR = new C54145QqH(48);
    public InspirationOverlayPosition A00;
    public Double A01;
    public String A02;
    public Set A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:24:0x005e A[Catch: Exception -> 0x0068, TRY_LEAVE, TryCatch #0 {Exception -> 0x0068, blocks: (B:3:0x0007, B:5:0x000f, B:18:0x0045, B:20:0x004d, B:24:0x005e, B:12:0x0027, B:14:0x002f, B:15:0x0034, B:17:0x003a, B:21:0x0055), top: B:30:0x0007 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            Double d = null;
            InspirationOverlayPosition inspirationOverlayPositionA0M = null;
            String strA04 = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        int iA03 = ECG.A03(abstractC78133k5, strA1q);
                        if (iA03 != -561815496) {
                            if (iA03 != -485127607) {
                                if (iA03 == 1933097432 && strA1q.equals("original_width")) {
                                    d = (Double) AbstractC39481nm.A03(abstractC78133k5, c4mv, Double.class);
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA1q.equals("remix_source_id")) {
                                strA04 = AbstractC39481nm.A04(abstractC78133k5);
                            }
                        } else if (AbstractC44813L6s.A1R(strA1q)) {
                            inspirationOverlayPositionA0M = AbstractC44814L6t.A0M(abstractC78133k5, c4mv);
                            hashSetA0x = AbstractC44815L6u.A0p(inspirationOverlayPositionA0M, "overlayPosition", hashSetA0x);
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationOverlayFeedRemixStickerInfo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationOverlayFeedRemixStickerInfo(inspirationOverlayPositionA0M, d, strA04, hashSetA0x);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationOverlayFeedRemixStickerInfo inspirationOverlayFeedRemixStickerInfo = (InspirationOverlayFeedRemixStickerInfo) obj;
            c4mk.A0m();
            AbstractC39481nm.A0A(c4mk, inspirationOverlayFeedRemixStickerInfo.A01, "original_width");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationOverlayFeedRemixStickerInfo.A00(), "overlay_position");
            AbstractC39481nm.A0E(c4mk, "remix_source_id", inspirationOverlayFeedRemixStickerInfo.A02);
            c4mk.A0j();
        }
    }

    public InspirationOverlayFeedRemixStickerInfo(InspirationOverlayPosition inspirationOverlayPosition, Double d, String str, Set set) {
        this.A01 = d;
        this.A00 = inspirationOverlayPosition;
        this.A02 = str;
        this.A03 = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public InspirationOverlayPosition A00() {
        if (AbstractC44813L6s.A1S(this.A03)) {
            return this.A00;
        }
        if (A04 == null) {
            synchronized (this) {
                if (A04 == null) {
                    A04 = AbstractC44814L6t.A0L();
                }
            }
        }
        return A04;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationOverlayFeedRemixStickerInfo) {
                InspirationOverlayFeedRemixStickerInfo inspirationOverlayFeedRemixStickerInfo = (InspirationOverlayFeedRemixStickerInfo) obj;
                if (!C24750yX.areEqual(this.A01, inspirationOverlayFeedRemixStickerInfo.A01) || !C24750yX.areEqual(A00(), inspirationOverlayFeedRemixStickerInfo.A00()) || !C24750yX.areEqual(this.A02, inspirationOverlayFeedRemixStickerInfo.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(A00(), C2N6.A03(this.A01)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        AbstractC44815L6u.A10(parcel, this.A01);
        AbstractC44815L6u.A0y(parcel, this.A00, i);
        C18P.A10(parcel, this.A02);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A03);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
