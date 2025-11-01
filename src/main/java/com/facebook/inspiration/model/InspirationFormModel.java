package com.facebook.inspiration.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.inspiration.capture.layout.model.InspirationLayoutModeState;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C53722QZd;
import p000X.C54144QqG;
import p000X.ECJ;
import p000X.ECL;
import p000X.EnumC39391nP;
import p000X.EnumC52187Pes;
import p000X.QYY;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationFormModel implements Parcelable {
    public static volatile InspirationLayoutModeState A05;
    public static volatile EnumC52187Pes A06;
    public static volatile ImmutableMap A07;
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(70);
    public InspirationLayoutModeState A00;
    public EnumC52187Pes A01;
    public ImmutableList A02;
    public ImmutableMap A03;
    public Set A04;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:24:0x006b A[Catch: Exception -> 0x0075, TRY_LEAVE, TryCatch #0 {Exception -> 0x0075, blocks: (B:3:0x0005, B:5:0x000d, B:18:0x004d, B:20:0x0055, B:24:0x006b, B:12:0x0025, B:14:0x002d, B:15:0x0039, B:17:0x0041, B:21:0x0062), top: B:30:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            C53722QZd c53722QZd = new C53722QZd();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -1046970404) {
                            if (iHashCode != 259061546) {
                                if (iHashCode == 891438526 && strA0q.equals("sorted_enabled_form_types")) {
                                    ImmutableList immutableListA01 = AbstractC39481nm.A01(abstractC78133k5, c4mv, EnumC52187Pes.class);
                                    c53722QZd.A02 = immutableListA01;
                                    C2N6.A07(immutableListA01, "sortedEnabledFormTypes");
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA0q.equals("layout_mode_state")) {
                                c53722QZd.A00((InspirationLayoutModeState) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationLayoutModeState.class));
                            }
                        } else if (strA0q.equals("active_form_type")) {
                            c53722QZd.A01((EnumC52187Pes) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC52187Pes.class));
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationFormModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationFormModel(c53722QZd);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationFormModel inspirationFormModel = (InspirationFormModel) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationFormModel.A01(), "active_form_type");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationFormModel.A00(), "layout_mode_state");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "sorted_enabled_form_types", inspirationFormModel.A02);
            c4mk.A0j();
        }
    }

    public InspirationFormModel(C53722QZd c53722QZd) {
        this.A01 = c53722QZd.A01;
        this.A00 = c53722QZd.A00;
        this.A03 = c53722QZd.A03;
        ImmutableList immutableList = c53722QZd.A02;
        C2N6.A07(immutableList, "sortedEnabledFormTypes");
        this.A02 = immutableList;
        this.A04 = Collections.unmodifiableSet(c53722QZd.A04);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    private ImmutableMap A02() {
        if (this.A04.contains("savedInstances")) {
            return this.A03;
        }
        if (A07 == null) {
            synchronized (this) {
                if (A07 == null) {
                    ImmutableMap immutableMap = RegularImmutableMap.A03;
                    C24750yX.A0C(immutableMap);
                    A07 = immutableMap;
                }
            }
        }
        return A07;
    }

    public InspirationLayoutModeState A00() {
        if (this.A04.contains("layoutModeState")) {
            return this.A00;
        }
        if (A05 == null) {
            synchronized (this) {
                if (A05 == null) {
                    A05 = new InspirationLayoutModeState(new QYY());
                }
            }
        }
        return A05;
    }

    public EnumC52187Pes A01() {
        if (this.A04.contains("activeFormType")) {
            return this.A01;
        }
        if (A06 == null) {
            synchronized (this) {
                if (A06 == null) {
                    A06 = EnumC52187Pes.A0A;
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
            if (obj instanceof InspirationFormModel) {
                InspirationFormModel inspirationFormModel = (InspirationFormModel) obj;
                if (A01() != inspirationFormModel.A01() || !C24750yX.areEqual(A00(), inspirationFormModel.A00()) || !C24750yX.areEqual(A02(), inspirationFormModel.A02()) || !C24750yX.areEqual(this.A02, inspirationFormModel.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(A02(), C2N6.A04(A00(), AbstractC165647oU.A08(A01()) + 31)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0x(parcel, this.A01);
        InspirationLayoutModeState inspirationLayoutModeState = this.A00;
        if (inspirationLayoutModeState == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationLayoutModeState.writeToParcel(parcel, i);
        }
        ImmutableMap immutableMap = this.A03;
        if (immutableMap == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C4GG c4ggA0Y = ECJ.A0Y(parcel, immutableMap);
            while (c4ggA0Y.hasNext()) {
                parcel.writeString((String) ECL.A0B(parcel, c4ggA0Y));
            }
        }
        C4GG c4ggA0a = C18P.A0a(parcel, this.A02);
        while (c4ggA0a.hasNext()) {
            AbstractC93734aB.A1J(parcel, (EnumC52187Pes) c4ggA0a.next());
        }
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A04);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
