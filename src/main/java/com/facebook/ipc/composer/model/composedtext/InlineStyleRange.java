package com.facebook.ipc.composer.model.composedtext;

import android.os.Parcel;
import android.os.Parcelable;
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
import p000X.AbstractC44810L6p;
import p000X.AbstractC44815L6u;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54143QqF;
import p000X.ECK;
import p000X.EnumC39391nP;
import p000X.EnumC40034Iz0;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InlineStyleRange implements Parcelable {
    public static volatile EnumC40034Iz0 A04;
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(50);
    public int A00;
    public int A01;
    public EnumC40034Iz0 A02;
    public Set A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:24:0x0060 A[Catch: Exception -> 0x0079, TRY_LEAVE, TryCatch #0 {Exception -> 0x0079, blocks: (B:3:0x0007, B:5:0x000f, B:18:0x0041, B:20:0x0049, B:24:0x0060, B:12:0x0027, B:14:0x002f, B:15:0x0034, B:17:0x003c, B:21:0x0057), top: B:30:0x0007 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            EnumC40034Iz0 enumC40034Iz0 = null;
            int iA1y = 0;
            int iA1y2 = 0;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -1106363674) {
                            if (iHashCode != -1019779949) {
                                if (iHashCode == 728566923 && strA0q.equals("inline_style")) {
                                    enumC40034Iz0 = (EnumC40034Iz0) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC40034Iz0.class);
                                    hashSetA0x = AbstractC44815L6u.A0p(enumC40034Iz0, "inlineStyle", hashSetA0x);
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA0q.equals("offset")) {
                                iA1y2 = abstractC78133k5.A1y();
                            }
                        } else if (strA0q.equals("length")) {
                            iA1y = abstractC78133k5.A1y();
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InlineStyleRange.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            InlineStyleRange inlineStyleRange = new InlineStyleRange();
            inlineStyleRange.A02 = enumC40034Iz0;
            inlineStyleRange.A00 = iA1y;
            inlineStyleRange.A01 = iA1y2;
            inlineStyleRange.A03 = Collections.unmodifiableSet(hashSetA0x);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return inlineStyleRange;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InlineStyleRange inlineStyleRange = (InlineStyleRange) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inlineStyleRange.A00(), "inline_style");
            int i = inlineStyleRange.A00;
            c4mk.A16("length");
            c4mk.A0q(i);
            ECK.A1W(c4mk, "offset", inlineStyleRange.A01);
        }
    }

    public EnumC40034Iz0 A00() {
        if (this.A03.contains("inlineStyle")) {
            return this.A02;
        }
        if (A04 == null) {
            synchronized (this) {
                if (A04 == null) {
                    A04 = EnumC40034Iz0.A02;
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
            if (obj instanceof InlineStyleRange) {
                InlineStyleRange inlineStyleRange = (InlineStyleRange) obj;
                if (A00() != inlineStyleRange.A00() || this.A00 != inlineStyleRange.A00 || this.A01 != inlineStyleRange.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((AbstractC165647oU.A08(A00()) + 31) * 31) + this.A00) * 31) + this.A01;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(ECK.A02(parcel, this.A02));
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A03);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
