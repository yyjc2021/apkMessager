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
import p000X.AbstractC53798QbU;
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
import p000X.C53750QaH;
import p000X.C54144QqG;
import p000X.EnumC39391nP;
import p000X.EnumC52254Piz;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationEffectWithSource implements Parcelable {
    public static volatile EnumC52254Piz A05;
    public static volatile InspirationEffect A06;
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(65);
    public EnumC52254Piz A00;
    public InspirationEffect A01;
    public String A02;
    public Set A03;
    public boolean A04;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:39:0x0018 A[Catch: Exception -> 0x0073, TryCatch #0 {Exception -> 0x0073, blocks: (B:35:0x0005, B:37:0x000d, B:38:0x0015, B:39:0x0018, B:43:0x0024, B:45:0x002c, B:46:0x0033, B:48:0x003b, B:49:0x0045, B:51:0x004d, B:52:0x0059, B:54:0x0061, B:40:0x001b), top: B:60:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            C53750QaH c53750QaH = new C53750QaH();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1682108282:
                                if (!strA0q.equals("inspiration_effect")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    c53750QaH.A00((InspirationEffect) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationEffect.class));
                                    break;
                                }
                            case -1187369985:
                                if (strA0q.equals("effect_surface")) {
                                    c53750QaH.A01((EnumC52254Piz) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC52254Piz.class));
                                    break;
                                }
                                break;
                            case 50511102:
                                if (strA0q.equals("category")) {
                                    String strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    c53750QaH.A02 = strA04;
                                    C2N6.A07(strA04, "category");
                                    break;
                                }
                                break;
                            case 712092932:
                                if (strA0q.equals("is_default_effect")) {
                                    c53750QaH.A04 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationEffectWithSource.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationEffectWithSource(c53750QaH);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationEffectWithSource inspirationEffectWithSource = (InspirationEffectWithSource) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "category", inspirationEffectWithSource.A02);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationEffectWithSource.A00(), "effect_surface");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationEffectWithSource.A01(), "inspiration_effect");
            AbstractC50866Og1.A1I(c4mk, "is_default_effect", inspirationEffectWithSource.A04);
        }
    }

    public InspirationEffectWithSource(C53750QaH c53750QaH) {
        String str = c53750QaH.A02;
        C2N6.A07(str, "category");
        this.A02 = str;
        this.A00 = c53750QaH.A00;
        this.A01 = c53750QaH.A01;
        this.A04 = c53750QaH.A04;
        this.A03 = Collections.unmodifiableSet(c53750QaH.A03);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public EnumC52254Piz A00() {
        if (this.A03.contains("effectSurface")) {
            return this.A00;
        }
        if (A05 == null) {
            synchronized (this) {
                if (A05 == null) {
                    A05 = EnumC52254Piz.UNSPECIFIED;
                }
            }
        }
        return A05;
    }

    public InspirationEffect A01() {
        if (this.A03.contains("inspirationEffect")) {
            return this.A01;
        }
        if (A06 == null) {
            synchronized (this) {
                if (A06 == null) {
                    A06 = new InspirationEffect(AbstractC53798QbU.A00("1752514608329267"));
                }
            }
        }
        return A06;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationEffectWithSource) {
                InspirationEffectWithSource inspirationEffectWithSource = (InspirationEffectWithSource) obj;
                if (!C24750yX.areEqual(this.A02, inspirationEffectWithSource.A02) || A00() != inspirationEffectWithSource.A00() || !C24750yX.areEqual(A01(), inspirationEffectWithSource.A01()) || this.A04 != inspirationEffectWithSource.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A04(A01(), (C2N6.A03(this.A02) * 31) + AbstractC165647oU.A08(A00())), this.A04);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A02);
        C18P.A0x(parcel, this.A00);
        C18P.A0w(parcel, this.A01, i);
        parcel.writeInt(this.A04 ? 1 : 0);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A03);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
