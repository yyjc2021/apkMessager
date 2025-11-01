package com.facebook.inspiration.model.movableoverlay;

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
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54145QqH;
import p000X.EnumC39391nP;
import p000X.PiW;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class AddYoursTemplatePinnedElement implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54145QqH.A04(16);
    public PiW A00;
    public String A01;
    public String A02;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:24:0x0055 A[Catch: Exception -> 0x0068, TRY_LEAVE, TryCatch #0 {Exception -> 0x0068, blocks: (B:3:0x0003, B:5:0x000b, B:18:0x003b, B:20:0x0044, B:24:0x0055, B:12:0x0022, B:14:0x002b, B:15:0x0030, B:17:0x0036, B:21:0x004c), top: B:30:0x0003 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            PiW piW = null;
            String strA042 = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != 3355) {
                            if (iHashCode != 116079) {
                                if (iHashCode == 3575610 && strA0q.equals("type")) {
                                    piW = (PiW) AbstractC39481nm.A03(abstractC78133k5, c4mv, PiW.class);
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA0q.equals("url")) {
                                strA042 = AbstractC39481nm.A04(abstractC78133k5);
                            }
                        } else if (AbstractC44810L6p.A1V(strA0q)) {
                            strA04 = AbstractC39481nm.A04(abstractC78133k5);
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, AddYoursTemplatePinnedElement.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            AddYoursTemplatePinnedElement addYoursTemplatePinnedElement = new AddYoursTemplatePinnedElement();
            addYoursTemplatePinnedElement.A01 = strA04;
            addYoursTemplatePinnedElement.A00 = piW;
            addYoursTemplatePinnedElement.A02 = strA042;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return addYoursTemplatePinnedElement;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            AddYoursTemplatePinnedElement addYoursTemplatePinnedElement = (AddYoursTemplatePinnedElement) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "id", addYoursTemplatePinnedElement.A01);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, addYoursTemplatePinnedElement.A00, "type");
            AbstractC39481nm.A0E(c4mk, "url", addYoursTemplatePinnedElement.A02);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AddYoursTemplatePinnedElement) {
                AddYoursTemplatePinnedElement addYoursTemplatePinnedElement = (AddYoursTemplatePinnedElement) obj;
                if (!C24750yX.areEqual(this.A01, addYoursTemplatePinnedElement.A01) || this.A00 != addYoursTemplatePinnedElement.A00 || !C24750yX.areEqual(this.A02, addYoursTemplatePinnedElement.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, (C2N6.A03(this.A01) * 31) + AbstractC165647oU.A08(this.A00));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A01);
        C18P.A0x(parcel, this.A00);
        String str = this.A02;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
