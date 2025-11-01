package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93734aB;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54143QqF;
import p000X.EnumC39391nP;
import p000X.SY2;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InlineSproutsMetadata implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(28);
    public SY2 A00;
    public Integer A01;
    public String A02;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:24:0x0056 A[Catch: Exception -> 0x0069, TRY_LEAVE, TryCatch #0 {Exception -> 0x0069, blocks: (B:3:0x0003, B:5:0x000b, B:18:0x0041, B:20:0x0049, B:24:0x0056, B:12:0x0023, B:14:0x002b, B:15:0x0030, B:17:0x0038, B:21:0x004d), top: B:30:0x0003 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            Integer numA0l = null;
            SY2 sy2 = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -1390617967) {
                            if (iHashCode != -169226211) {
                                if (iHashCode == 1615269514 && strA0q.equals("display_text")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA0q.equals("icon_color")) {
                                numA0l = AbstractC50866Og1.A0l(abstractC78133k5, c4mv);
                            }
                        } else if (strA0q.equals("icon_name")) {
                            sy2 = (SY2) AbstractC39481nm.A03(abstractC78133k5, c4mv, SY2.class);
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InlineSproutsMetadata.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            InlineSproutsMetadata inlineSproutsMetadata = new InlineSproutsMetadata();
            inlineSproutsMetadata.A02 = strA04;
            inlineSproutsMetadata.A01 = numA0l;
            inlineSproutsMetadata.A00 = sy2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return inlineSproutsMetadata;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InlineSproutsMetadata inlineSproutsMetadata = (InlineSproutsMetadata) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "display_text", inlineSproutsMetadata.A02);
            AbstractC39481nm.A0C(c4mk, inlineSproutsMetadata.A01, "icon_color");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inlineSproutsMetadata.A00, "icon_name");
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InlineSproutsMetadata) {
                InlineSproutsMetadata inlineSproutsMetadata = (InlineSproutsMetadata) obj;
                if (!C24750yX.areEqual(this.A02, inlineSproutsMetadata.A02) || !C24750yX.areEqual(this.A01, inlineSproutsMetadata.A01) || this.A00 != inlineSproutsMetadata.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A01, C2N6.A03(this.A02));
        return (iA04 * 31) + AbstractC165647oU.A08(this.A00);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A02);
        C18P.A0y(parcel, this.A01);
        SY2 sy2 = this.A00;
        if (sy2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            AbstractC93734aB.A1J(parcel, sy2);
        }
    }
}
