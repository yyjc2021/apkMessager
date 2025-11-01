package com.facebook.inspiration.model.movableoverlay;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.photos.creativeediting.model.rect.PersistableRect;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC22362AkN;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44815L6u;
import p000X.AbstractC50866Og1;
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
import p000X.ECJ;
import p000X.EnumC39391nP;
import p000X.Pe4;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class SnapbackStrategy implements Parcelable {
    public static volatile Pe4 A06;
    public static volatile Pe4 A07;
    public static volatile Pe4 A08;
    public static volatile PersistableRect A09;
    public static volatile PersistableRect A0A;
    public static final Parcelable.Creator CREATOR = C54145QqH.A04(86);
    public Pe4 A00;
    public Pe4 A01;
    public Pe4 A02;
    public PersistableRect A03;
    public PersistableRect A04;
    public Set A05;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:43:0x001c A[Catch: Exception -> 0x0099, TryCatch #0 {Exception -> 0x0099, blocks: (B:39:0x0009, B:41:0x0011, B:42:0x0019, B:43:0x001c, B:47:0x0028, B:49:0x0030, B:59:0x0077, B:50:0x003e, B:52:0x0046, B:53:0x0054, B:55:0x005c, B:56:0x0066, B:58:0x006e, B:60:0x007c, B:62:0x0084, B:44:0x001f), top: B:68:0x0009 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String str;
            PersistableRect persistableRectA0X = null;
            PersistableRect persistableRectA0X2 = null;
            Pe4 pe4 = null;
            Pe4 pe42 = null;
            Pe4 pe43 = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case 943870740:
                                if (strA0q.equals("rotation_strategy")) {
                                    pe42 = (Pe4) AbstractC39481nm.A03(abstractC78133k5, c4mv, Pe4.class);
                                    str = "rotationStrategy";
                                    C2N6.A07(pe42, "rotationStrategy");
                                    hashSetA0x = AbstractC22362AkN.A13(str, hashSetA0x);
                                    break;
                                }
                                abstractC78133k5.A2B();
                                break;
                            case 1057398472:
                                if (strA0q.equals("scale_strategy")) {
                                    pe43 = (Pe4) AbstractC39481nm.A03(abstractC78133k5, c4mv, Pe4.class);
                                    str = "scaleStrategy";
                                    C2N6.A07(pe43, "scaleStrategy");
                                    hashSetA0x = AbstractC22362AkN.A13(str, hashSetA0x);
                                    break;
                                }
                                abstractC78133k5.A2B();
                                break;
                            case 1224347739:
                                if (strA0q.equals("custom_moving_bound")) {
                                    persistableRectA0X = AbstractC50866Og1.A0X(abstractC78133k5, c4mv);
                                    str = "customMovingBound";
                                    C2N6.A07(persistableRectA0X, "customMovingBound");
                                    hashSetA0x = AbstractC22362AkN.A13(str, hashSetA0x);
                                    break;
                                }
                                abstractC78133k5.A2B();
                                break;
                            case 1273800620:
                                if (strA0q.equals("guideline_side_offset")) {
                                    persistableRectA0X2 = AbstractC50866Og1.A0X(abstractC78133k5, c4mv);
                                    str = "guidelineSideOffset";
                                    C2N6.A07(persistableRectA0X2, "guidelineSideOffset");
                                    hashSetA0x = AbstractC22362AkN.A13(str, hashSetA0x);
                                    break;
                                }
                                abstractC78133k5.A2B();
                                break;
                            case 1445549089:
                                if (!strA0q.equals("move_strategy")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    pe4 = (Pe4) AbstractC39481nm.A03(abstractC78133k5, c4mv, Pe4.class);
                                    hashSetA0x = AbstractC44815L6u.A0p(pe4, "moveStrategy", hashSetA0x);
                                    break;
                                }
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, SnapbackStrategy.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new SnapbackStrategy(pe4, pe42, pe43, persistableRectA0X, persistableRectA0X2, hashSetA0x);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            SnapbackStrategy snapbackStrategy = (SnapbackStrategy) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, snapbackStrategy.A03(), "custom_moving_bound");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, snapbackStrategy.A04(), "guideline_side_offset");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, snapbackStrategy.A00(), "move_strategy");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, snapbackStrategy.A01(), "rotation_strategy");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, snapbackStrategy.A02(), "scale_strategy");
            c4mk.A0j();
        }
    }

    public SnapbackStrategy(Pe4 pe4, Pe4 pe42, Pe4 pe43, PersistableRect persistableRect, PersistableRect persistableRect2, Set set) {
        this.A03 = persistableRect;
        this.A04 = persistableRect2;
        this.A00 = pe4;
        this.A01 = pe42;
        this.A02 = pe43;
        this.A05 = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public Pe4 A00() {
        if (this.A05.contains("moveStrategy")) {
            return this.A00;
        }
        if (A06 == null) {
            synchronized (this) {
                if (A06 == null) {
                    A06 = Pe4.A04;
                }
            }
        }
        return A06;
    }

    public Pe4 A01() {
        if (this.A05.contains("rotationStrategy")) {
            return this.A01;
        }
        if (A07 == null) {
            synchronized (this) {
                if (A07 == null) {
                    A07 = Pe4.A04;
                }
            }
        }
        return A07;
    }

    public Pe4 A02() {
        if (this.A05.contains("scaleStrategy")) {
            return this.A02;
        }
        if (A08 == null) {
            synchronized (this) {
                if (A08 == null) {
                    A08 = Pe4.A04;
                }
            }
        }
        return A08;
    }

    public PersistableRect A03() {
        if (this.A05.contains("customMovingBound")) {
            return this.A03;
        }
        if (A09 == null) {
            synchronized (this) {
                if (A09 == null) {
                    A09 = AbstractC50866Og1.A0W();
                }
            }
        }
        return A09;
    }

    public PersistableRect A04() {
        if (this.A05.contains("guidelineSideOffset")) {
            return this.A04;
        }
        if (A0A == null) {
            synchronized (this) {
                if (A0A == null) {
                    A0A = AbstractC50866Og1.A0W();
                }
            }
        }
        return A0A;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SnapbackStrategy) {
                SnapbackStrategy snapbackStrategy = (SnapbackStrategy) obj;
                if (!C24750yX.areEqual(A03(), snapbackStrategy.A03()) || !C24750yX.areEqual(A04(), snapbackStrategy.A04()) || A00() != snapbackStrategy.A00() || A01() != snapbackStrategy.A01() || A02() != snapbackStrategy.A02()) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = (((C2N6.A04(A04(), C2N6.A03(A03())) * 31) + AbstractC165647oU.A08(A00())) * 31) + AbstractC165647oU.A08(A01());
        return (iA04 * 31) + ECJ.A01(A02());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        AbstractC50866Og1.A12(parcel, this.A03, i);
        AbstractC50866Og1.A12(parcel, this.A04, i);
        C18P.A0x(parcel, this.A00);
        C18P.A0x(parcel, this.A01);
        C18P.A0x(parcel, this.A02);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A05);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
