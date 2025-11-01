package com.facebook.inspiration.model.movableoverlay;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.inspiration.model.movableoverlay.common.InspirationOverlayPosition;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44813L6s;
import p000X.AbstractC44814L6t;
import p000X.AbstractC44815L6u;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C53551QNq;
import p000X.C54145QqH;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationOverlayCommunityInfo implements Parcelable {
    public static volatile InspirationOverlayPosition A04;
    public static final Parcelable.Creator CREATOR = C54145QqH.A04(45);
    public InspirationOverlayPosition A00;
    public String A01;
    public String A02;
    public Set A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:24:0x005f A[Catch: Exception -> 0x0069, TRY_LEAVE, TryCatch #0 {Exception -> 0x0069, blocks: (B:3:0x0005, B:5:0x000d, B:18:0x0049, B:20:0x004f, B:24:0x005f, B:12:0x0025, B:14:0x002e, B:15:0x0035, B:17:0x003d, B:21:0x0056), top: B:30:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            C53551QNq c53551QNq = new C53551QNq();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -1679569615) {
                            if (iHashCode != -1562235024) {
                                if (iHashCode == -561815496 && AbstractC44813L6s.A1R(strA0q)) {
                                    c53551QNq.A00(AbstractC44814L6t.A0M(abstractC78133k5, c4mv));
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA0q.equals("thread_id")) {
                                c53551QNq.A02 = AbstractC39481nm.A04(abstractC78133k5);
                            }
                        } else if (strA0q.equals("community_id")) {
                            String strA04 = AbstractC39481nm.A04(abstractC78133k5);
                            c53551QNq.A01 = strA04;
                            C2N6.A07(strA04, "communityId");
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationOverlayCommunityInfo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationOverlayCommunityInfo(c53551QNq);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationOverlayCommunityInfo inspirationOverlayCommunityInfo = (InspirationOverlayCommunityInfo) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "community_id", inspirationOverlayCommunityInfo.A01);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationOverlayCommunityInfo.A00(), "overlay_position");
            AbstractC39481nm.A0E(c4mk, "thread_id", inspirationOverlayCommunityInfo.A02);
            c4mk.A0j();
        }
    }

    public InspirationOverlayCommunityInfo(C53551QNq c53551QNq) {
        String str = c53551QNq.A01;
        C2N6.A07(str, "communityId");
        this.A01 = str;
        this.A00 = c53551QNq.A00;
        this.A02 = c53551QNq.A02;
        this.A03 = Collections.unmodifiableSet(c53551QNq.A03);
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
            if (obj instanceof InspirationOverlayCommunityInfo) {
                InspirationOverlayCommunityInfo inspirationOverlayCommunityInfo = (InspirationOverlayCommunityInfo) obj;
                if (!C24750yX.areEqual(this.A01, inspirationOverlayCommunityInfo.A01) || !C24750yX.areEqual(A00(), inspirationOverlayCommunityInfo.A00()) || !C24750yX.areEqual(this.A02, inspirationOverlayCommunityInfo.A02)) {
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
        parcel.writeString(this.A01);
        AbstractC44815L6u.A0y(parcel, this.A00, i);
        C18P.A10(parcel, this.A02);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A03);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
