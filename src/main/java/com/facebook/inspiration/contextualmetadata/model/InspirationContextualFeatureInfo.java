package com.facebook.inspiration.contextualmetadata.model;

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
import p000X.C54144QqG;
import p000X.ECJ;
import p000X.EnumC39391nP;
import p000X.EnumC52170Pea;
import p000X.EnumC52210Pfz;
import p000X.QZY;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationContextualFeatureInfo implements Parcelable {
    public static volatile EnumC52210Pfz A04;
    public static volatile EnumC52170Pea A05;
    public static volatile InspirationContextualFeatureData A06;
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(41);
    public EnumC52210Pfz A00;
    public EnumC52170Pea A01;
    public InspirationContextualFeatureData A02;
    public Set A03;

    public class Deserializer extends JsonDeserializer {
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String str;
            QZY qzy = new QZY();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != 1208719187) {
                            if (iHashCode != 1209016884) {
                                if (iHashCode == 1209218787 && strA0q.equals("feature_type")) {
                                    EnumC52170Pea enumC52170Pea = (EnumC52170Pea) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC52170Pea.class);
                                    qzy.A01 = enumC52170Pea;
                                    str = "featureType";
                                    C2N6.A07(enumC52170Pea, "featureType");
                                    QZY.A00(qzy, str);
                                }
                            } else if (strA0q.equals("feature_name")) {
                                qzy.A01((EnumC52210Pfz) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC52210Pfz.class));
                            }
                            abstractC78133k5.A2B();
                        } else {
                            if (strA0q.equals("feature_data")) {
                                InspirationContextualFeatureData inspirationContextualFeatureData = (InspirationContextualFeatureData) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationContextualFeatureData.class);
                                qzy.A02 = inspirationContextualFeatureData;
                                str = "featureData";
                                C2N6.A07(inspirationContextualFeatureData, "featureData");
                                QZY.A00(qzy, str);
                            }
                            abstractC78133k5.A2B();
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationContextualFeatureInfo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationContextualFeatureInfo(qzy);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationContextualFeatureInfo inspirationContextualFeatureInfo = (InspirationContextualFeatureInfo) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationContextualFeatureInfo.A02(), "feature_data");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationContextualFeatureInfo.A00(), "feature_name");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationContextualFeatureInfo.A01(), "feature_type");
            c4mk.A0j();
        }
    }

    public InspirationContextualFeatureInfo(QZY qzy) {
        this.A02 = qzy.A02;
        this.A00 = qzy.A00;
        this.A01 = qzy.A01;
        this.A03 = Collections.unmodifiableSet(qzy.A03);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public EnumC52210Pfz A00() {
        if (this.A03.contains("featureName")) {
            return this.A00;
        }
        if (A04 == null) {
            synchronized (this) {
                if (A04 == null) {
                    A04 = EnumC52210Pfz.A03;
                }
            }
        }
        return A04;
    }

    public EnumC52170Pea A01() {
        if (this.A03.contains("featureType")) {
            return this.A01;
        }
        if (A05 == null) {
            synchronized (this) {
                if (A05 == null) {
                    A05 = EnumC52170Pea.A03;
                }
            }
        }
        return A05;
    }

    public InspirationContextualFeatureData A02() {
        if (this.A03.contains("featureData")) {
            return this.A02;
        }
        if (A06 == null) {
            synchronized (this) {
                if (A06 == null) {
                    A06 = new InspirationContextualFeatureData();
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
            if (obj instanceof InspirationContextualFeatureInfo) {
                InspirationContextualFeatureInfo inspirationContextualFeatureInfo = (InspirationContextualFeatureInfo) obj;
                if (!C24750yX.areEqual(A02(), inspirationContextualFeatureInfo.A02()) || A00() != inspirationContextualFeatureInfo.A00() || A01() != inspirationContextualFeatureInfo.A01()) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = (C2N6.A03(A02()) * 31) + AbstractC165647oU.A08(A00());
        return (iA03 * 31) + ECJ.A01(A01());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0w(parcel, this.A02, i);
        C18P.A0x(parcel, this.A00);
        C18P.A0x(parcel, this.A01);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A03);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
