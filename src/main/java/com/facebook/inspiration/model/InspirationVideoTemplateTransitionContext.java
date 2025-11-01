package com.facebook.inspiration.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C53702QYd;
import p000X.C54144QqG;
import p000X.EnumC39391nP;
import p000X.PhA;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationVideoTemplateTransitionContext implements Parcelable {
    public static volatile PhA A04;
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(94);
    public PhA A00;
    public Integer A01;
    public Integer A02;
    public Set A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:24:0x0060 A[Catch: Exception -> 0x006a, TRY_LEAVE, TryCatch #0 {Exception -> 0x006a, blocks: (B:3:0x0005, B:5:0x000d, B:18:0x0049, B:20:0x0051, B:24:0x0060, B:12:0x0025, B:14:0x002d, B:15:0x0034, B:17:0x003d, B:21:0x0057), top: B:30:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            C53702QYd c53702QYd = new C53702QYd();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -1973557276) {
                            if (iHashCode != -798784899) {
                                if (iHashCode == 467410100 && strA0q.equals("out_clip_index")) {
                                    c53702QYd.A02 = AbstractC50866Og1.A0l(abstractC78133k5, c4mv);
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA0q.equals("in_clip_index")) {
                                c53702QYd.A01 = AbstractC50866Og1.A0l(abstractC78133k5, c4mv);
                            }
                        } else if (strA0q.equals("transition_type")) {
                            c53702QYd.A00((PhA) AbstractC39481nm.A03(abstractC78133k5, c4mv, PhA.class));
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationVideoTemplateTransitionContext.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationVideoTemplateTransitionContext(c53702QYd);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationVideoTemplateTransitionContext inspirationVideoTemplateTransitionContext = (InspirationVideoTemplateTransitionContext) obj;
            c4mk.A0m();
            AbstractC39481nm.A0C(c4mk, inspirationVideoTemplateTransitionContext.A01, "in_clip_index");
            AbstractC39481nm.A0C(c4mk, inspirationVideoTemplateTransitionContext.A02, "out_clip_index");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationVideoTemplateTransitionContext.A00(), "transition_type");
            c4mk.A0j();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0035, code lost:
    
        if (r2 != null) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0038, code lost:
    
        if (r3 != null) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
    
        redex.C$StoreFenceHelper.DUMMY_VOLATILE = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003d, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InspirationVideoTemplateTransitionContext(C53702QYd c53702QYd) {
        this.A01 = c53702QYd.A01;
        this.A02 = c53702QYd.A02;
        this.A00 = c53702QYd.A00;
        this.A03 = Collections.unmodifiableSet(c53702QYd.A03);
        PhA phAA00 = A00();
        Integer num = this.A01;
        Integer num2 = this.A02;
        if (phAA00 != null) {
            int iOrdinal = phAA00.ordinal();
            if (iOrdinal != 2) {
                if (iOrdinal != 1) {
                    if (iOrdinal == 3) {
                    }
                }
            } else if (num != null) {
            }
        }
        throw C18N.A0k();
    }

    public PhA A00() {
        if (this.A03.contains("transitionType")) {
            return this.A00;
        }
        if (A04 == null) {
            synchronized (this) {
                if (A04 == null) {
                    A04 = PhA.IN_BETWEEN;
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
            if (obj instanceof InspirationVideoTemplateTransitionContext) {
                InspirationVideoTemplateTransitionContext inspirationVideoTemplateTransitionContext = (InspirationVideoTemplateTransitionContext) obj;
                if (!C24750yX.areEqual(this.A01, inspirationVideoTemplateTransitionContext.A01) || !C24750yX.areEqual(this.A02, inspirationVideoTemplateTransitionContext.A02) || A00() != inspirationVideoTemplateTransitionContext.A00()) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A02, C2N6.A03(this.A01));
        return (iA04 * 31) + AbstractC165647oU.A08(A00());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0y(parcel, this.A01);
        C18P.A0y(parcel, this.A02);
        C18P.A0x(parcel, this.A00);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A03);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002d, code lost:
    
        if (r2 != null) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0030, code lost:
    
        if (r3 != null) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0032, code lost:
    
        redex.C$StoreFenceHelper.DUMMY_VOLATILE = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0035, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InspirationVideoTemplateTransitionContext(PhA phA, Integer num, Integer num2, Set set) {
        this.A01 = num;
        this.A02 = num2;
        this.A00 = phA;
        this.A03 = Collections.unmodifiableSet(set);
        PhA phAA00 = A00();
        Integer num3 = this.A01;
        Integer num4 = this.A02;
        if (phAA00 != null) {
            int iOrdinal = phAA00.ordinal();
            if (iOrdinal != 2) {
                if (iOrdinal != 1) {
                    if (iOrdinal == 3) {
                    }
                }
            } else if (num3 != null) {
            }
        }
        throw C18N.A0k();
    }
}
