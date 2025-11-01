package com.facebook.ipc.composer.model.composedtext;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.graphql.model.GraphQLEntity;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44815L6u;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18M;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54143QqF;
import p000X.ECK;
import p000X.EnumC39391nP;
import p000X.PgL;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class ComposedEntityRange implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(48);
    public int A00;
    public int A01;
    public PgL A02;
    public GraphQLEntity A03;
    public String A04;
    public String A05;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0019 A[Catch: Exception -> 0x0085, TryCatch #0 {Exception -> 0x0085, blocks: (B:3:0x0006, B:5:0x000e, B:6:0x0016, B:7:0x0019, B:11:0x0025, B:13:0x002d, B:14:0x0032, B:16:0x003a, B:17:0x003f, B:19:0x0047, B:20:0x0050, B:22:0x0058, B:23:0x005d, B:25:0x0065, B:26:0x006a, B:28:0x0076, B:8:0x001c), top: B:34:0x0006 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            GraphQLEntity graphQLEntity = null;
            String strA04 = null;
            String strA042 = null;
            PgL pgL = null;
            int iA1y = 0;
            int iA1y2 = 0;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1780366478:
                                if (!strA0q.equals("entity_map_value")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -1423090528:
                                if (strA0q.equals("entity_map_key")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1298275357:
                                if (strA0q.equals("entity")) {
                                    graphQLEntity = (GraphQLEntity) AbstractC39481nm.A03(abstractC78133k5, c4mv, GraphQLEntity.class);
                                    break;
                                }
                                break;
                            case -1106363674:
                                if (strA0q.equals("length")) {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -1019779949:
                                if (strA0q.equals("offset")) {
                                    iA1y2 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 1281710614:
                                if (strA0q.equals(C18M.A00(44))) {
                                    pgL = (PgL) AbstractC39481nm.A03(abstractC78133k5, c4mv, PgL.class);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposedEntityRange.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new ComposedEntityRange(pgL, graphQLEntity, strA04, strA042, iA1y, iA1y2);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposedEntityRange composedEntityRange = (ComposedEntityRange) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composedEntityRange.A03, "entity");
            AbstractC39481nm.A0E(c4mk, "entity_map_key", composedEntityRange.A04);
            AbstractC39481nm.A0E(c4mk, "entity_map_value", composedEntityRange.A05);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composedEntityRange.A02, C18M.A00(44));
            int i = composedEntityRange.A00;
            c4mk.A16("length");
            c4mk.A0q(i);
            ECK.A1W(c4mk, "offset", composedEntityRange.A01);
        }
    }

    public ComposedEntityRange(PgL pgL, GraphQLEntity graphQLEntity, String str, String str2, int i, int i2) {
        this.A03 = graphQLEntity;
        this.A04 = str;
        this.A05 = str2;
        this.A02 = pgL;
        this.A00 = i;
        this.A01 = i2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposedEntityRange) {
                ComposedEntityRange composedEntityRange = (ComposedEntityRange) obj;
                if (!C24750yX.areEqual(this.A03, composedEntityRange.A03) || !C24750yX.areEqual(this.A04, composedEntityRange.A04) || !C24750yX.areEqual(this.A05, composedEntityRange.A05) || this.A02 != composedEntityRange.A02 || this.A00 != composedEntityRange.A00 || this.A01 != composedEntityRange.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A03(this.A03)));
        return (((((iA04 * 31) + AbstractC165647oU.A08(this.A02)) * 31) + this.A00) * 31) + this.A01;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        AbstractC44815L6u.A0x(parcel, this.A03);
        C18P.A10(parcel, this.A04);
        C18P.A10(parcel, this.A05);
        C18P.A0x(parcel, this.A02);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
    }
}
