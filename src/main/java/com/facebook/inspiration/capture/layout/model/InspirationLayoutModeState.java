package com.facebook.inspiration.capture.layout.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ipc.media.data.MediaData;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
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
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54144QqG;
import p000X.ECK;
import p000X.EnumC39391nP;
import p000X.Pg8;
import p000X.QYY;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationLayoutModeState implements Parcelable {
    public static volatile Pg8 A03;
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(37);
    public Pg8 A00;
    public ImmutableList A01;
    public Set A02;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:48:0x0052 A[Catch: Exception -> 0x005c, TRY_LEAVE, TryCatch #0 {Exception -> 0x005c, blocks: (B:32:0x0005, B:34:0x000d, B:42:0x0036, B:44:0x003e, B:48:0x0052, B:39:0x0020, B:41:0x0028, B:45:0x0049), top: B:54:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            QYY qyy = new QYY();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -1315450358) {
                            if (iHashCode == -464988219 && strA0q.equals("selected_layout_configuration")) {
                                qyy.A00((Pg8) AbstractC39481nm.A03(abstractC78133k5, c4mv, Pg8.class));
                            } else {
                                abstractC78133k5.A2B();
                            }
                        } else if (strA0q.equals("section_media")) {
                            ImmutableList immutableListA01 = AbstractC39481nm.A01(abstractC78133k5, c4mv, MediaData.class);
                            qyy.A01 = immutableListA01;
                            C2N6.A07(immutableListA01, "sectionMedia");
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationLayoutModeState.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationLayoutModeState(qyy);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationLayoutModeState inspirationLayoutModeState = (InspirationLayoutModeState) obj;
            c4mk.A0m();
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "section_media", inspirationLayoutModeState.A01);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationLayoutModeState.A00(), "selected_layout_configuration");
            c4mk.A0j();
        }
    }

    public InspirationLayoutModeState(QYY qyy) {
        ImmutableList immutableList = qyy.A01;
        C2N6.A07(immutableList, "sectionMedia");
        this.A01 = immutableList;
        this.A00 = qyy.A00;
        this.A02 = Collections.unmodifiableSet(qyy.A02);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public Pg8 A00() {
        if (this.A02.contains("selectedLayoutConfiguration")) {
            return this.A00;
        }
        if (A03 == null) {
            synchronized (this) {
                if (A03 == null) {
                    A03 = Pg8.A0B;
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
            if (obj instanceof InspirationLayoutModeState) {
                InspirationLayoutModeState inspirationLayoutModeState = (InspirationLayoutModeState) obj;
                if (!C24750yX.areEqual(this.A01, inspirationLayoutModeState.A01) || A00() != inspirationLayoutModeState.A00()) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = C2N6.A03(this.A01);
        return (iA03 * 31) + AbstractC165647oU.A08(A00());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C4GG c4ggA0a = C18P.A0a(parcel, this.A01);
        while (c4ggA0a.hasNext()) {
            AbstractC50866Og1.A18(parcel, c4ggA0a, i);
        }
        parcel.writeInt(ECK.A02(parcel, this.A00));
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A02);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
