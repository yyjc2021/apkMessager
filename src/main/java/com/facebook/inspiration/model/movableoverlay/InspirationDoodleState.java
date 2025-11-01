package com.facebook.inspiration.model.movableoverlay;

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
import p000X.AbstractC36440HSv;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44814L6t;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C53723QZe;
import p000X.C54062QnS;
import p000X.C54145QqH;
import p000X.ECJ;
import p000X.EnumC39391nP;
import p000X.EnumC40020Iyj;
import p000X.PeP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationDoodleState implements Parcelable {
    public static volatile EnumC40020Iyj A05;
    public static volatile Integer A06;
    public static final Parcelable.Creator CREATOR = C54145QqH.A04(29);
    public float A00;
    public PeP A01;
    public EnumC40020Iyj A02;
    public Integer A03;
    public Set A04;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:19:0x004a A[Catch: Exception -> 0x0054, TRY_LEAVE, TryCatch #0 {Exception -> 0x0054, blocks: (B:3:0x0005, B:5:0x000d, B:13:0x0033, B:15:0x003b, B:19:0x004a, B:10:0x0020, B:12:0x0028, B:16:0x0041), top: B:25:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            C53723QZe c53723QZe = new C53723QZe();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -698769116) {
                            if (iHashCode == -241402625 && strA0q.equals("stroke_width")) {
                                c53723QZe.A00 = abstractC78133k5.A1e();
                            } else {
                                abstractC78133k5.A2B();
                            }
                        } else if (strA0q.equals("drawing_mode")) {
                            c53723QZe.A01 = (PeP) AbstractC39481nm.A03(abstractC78133k5, c4mv, PeP.class);
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationDoodleState.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationDoodleState(c53723QZe);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationDoodleState inspirationDoodleState = (InspirationDoodleState) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationDoodleState.A01, "drawing_mode");
            AbstractC44814L6t.A1M(c4mk, "stroke_width", inspirationDoodleState.A00);
        }
    }

    public InspirationDoodleState(C53723QZe c53723QZe) {
        this.A02 = c53723QZe.A02;
        this.A03 = c53723QZe.A03;
        this.A01 = c53723QZe.A01;
        this.A00 = c53723QZe.A00;
        this.A04 = Collections.unmodifiableSet(c53723QZe.A04);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public int A00() {
        Integer num;
        if (this.A04.contains("colorSelection")) {
            num = this.A03;
        } else {
            if (A06 == null) {
                synchronized (this) {
                    if (A06 == null) {
                        A06 = Integer.valueOf(C54062QnS.A0O);
                    }
                }
            }
            num = A06;
        }
        return num.intValue();
    }

    public EnumC40020Iyj A01() {
        if (this.A04.contains("brushTypeID")) {
            return this.A02;
        }
        if (A05 == null) {
            synchronized (this) {
                if (A05 == null) {
                    A05 = EnumC40020Iyj.A04;
                }
            }
        }
        return A05;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationDoodleState) {
                InspirationDoodleState inspirationDoodleState = (InspirationDoodleState) obj;
                if (A01() != inspirationDoodleState.A01() || A00() != inspirationDoodleState.A00() || this.A01 != inspirationDoodleState.A01 || this.A00 != inspirationDoodleState.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36440HSv.A05(((((AbstractC165647oU.A08(A01()) + 31) * 31) + A00()) * 31) + ECJ.A01(this.A01), this.A00);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0x(parcel, this.A02);
        C18P.A0y(parcel, this.A03);
        C18P.A0x(parcel, this.A01);
        parcel.writeFloat(this.A00);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A04);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
