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
import p000X.AbstractC165647oU;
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
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54145QqH;
import p000X.ECG;
import p000X.EnumC39391nP;
import p000X.PhX;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class InspirationOverlayGenericInteractiveStickerInfo implements Parcelable {
    public static volatile PhX A03;
    public static volatile InspirationOverlayPosition A04;
    public static final Parcelable.Creator CREATOR = new C54145QqH(51);
    public PhX A00;
    public InspirationOverlayPosition A01;
    public Set A02;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:23:0x0065 A[Catch: Exception -> 0x006f, TRY_LEAVE, TryCatch #0 {Exception -> 0x006f, blocks: (B:3:0x0006, B:5:0x000e, B:9:0x0020, B:11:0x0026, B:13:0x0035, B:19:0x0059, B:23:0x0065, B:14:0x003a, B:16:0x0042, B:18:0x0055, B:20:0x005c), top: B:29:0x0006 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String str;
            InspirationOverlayPosition inspirationOverlayPositionA0M = null;
            PhX phX = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        int iA03 = ECG.A03(abstractC78133k5, strA1q);
                        if (iA03 != -2030994180) {
                            if (iA03 == -561815496 && AbstractC44813L6s.A1R(strA1q)) {
                                inspirationOverlayPositionA0M = AbstractC44814L6t.A0M(abstractC78133k5, c4mv);
                                str = "overlayPosition";
                                C2N6.A07(inspirationOverlayPositionA0M, "overlayPosition");
                                if (!hashSetA0x.contains("overlayPosition")) {
                                    hashSetA0x = C18N.A0y(hashSetA0x);
                                    hashSetA0x.add(str);
                                }
                            } else {
                                abstractC78133k5.A2B();
                            }
                        } else if (strA1q.equals("sticker_type")) {
                            phX = (PhX) AbstractC39481nm.A03(abstractC78133k5, c4mv, PhX.class);
                            str = "stickerType";
                            C2N6.A07(phX, "stickerType");
                            if (!hashSetA0x.contains("stickerType")) {
                                hashSetA0x = C18N.A0y(hashSetA0x);
                                hashSetA0x.add(str);
                            }
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationOverlayGenericInteractiveStickerInfo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationOverlayGenericInteractiveStickerInfo(phX, inspirationOverlayPositionA0M, hashSetA0x);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationOverlayGenericInteractiveStickerInfo inspirationOverlayGenericInteractiveStickerInfo = (InspirationOverlayGenericInteractiveStickerInfo) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationOverlayGenericInteractiveStickerInfo.A01(), "overlay_position");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationOverlayGenericInteractiveStickerInfo.A00(), "sticker_type");
            c4mk.A0j();
        }
    }

    public InspirationOverlayGenericInteractiveStickerInfo(PhX phX, InspirationOverlayPosition inspirationOverlayPosition, Set set) {
        this.A01 = inspirationOverlayPosition;
        this.A00 = phX;
        this.A02 = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public PhX A00() {
        if (this.A02.contains("stickerType")) {
            return this.A00;
        }
        if (A03 == null) {
            synchronized (this) {
                if (A03 == null) {
                    A03 = PhX.A17;
                }
            }
        }
        return A03;
    }

    public InspirationOverlayPosition A01() {
        if (AbstractC44813L6s.A1S(this.A02)) {
            return this.A01;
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
            if (obj instanceof InspirationOverlayGenericInteractiveStickerInfo) {
                InspirationOverlayGenericInteractiveStickerInfo inspirationOverlayGenericInteractiveStickerInfo = (InspirationOverlayGenericInteractiveStickerInfo) obj;
                if (!C24750yX.areEqual(A01(), inspirationOverlayGenericInteractiveStickerInfo.A01()) || A00() != inspirationOverlayGenericInteractiveStickerInfo.A00()) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = C2N6.A03(A01());
        return (iA03 * 31) + AbstractC165647oU.A08(A00());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        AbstractC44815L6u.A0y(parcel, this.A01, i);
        C18P.A0x(parcel, this.A00);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A02);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
