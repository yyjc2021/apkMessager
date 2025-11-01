package com.facebook.inspiration.model.pagescta;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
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
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationPagesStructuredCtaModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54145QqH.A04(97);
    public String A00;
    public String A01;
    public String A02;
    public String A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:29:0x0064 A[Catch: Exception -> 0x0079, TRY_LEAVE, TryCatch #0 {Exception -> 0x0079, blocks: (B:3:0x0004, B:5:0x000c, B:23:0x004e, B:25:0x0057, B:29:0x0064, B:14:0x0028, B:16:0x0031, B:17:0x0036, B:19:0x003c, B:20:0x0041, B:22:0x0049, B:26:0x005b), top: B:35:0x0004 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            String strA042 = null;
            String strA043 = null;
            String strA044 = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -42298471) {
                            if (iHashCode != 3355) {
                                if (iHashCode != 116079) {
                                    if (iHashCode == 110371416 && strA0q.equals("title")) {
                                        strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    } else {
                                        abstractC78133k5.A2B();
                                    }
                                } else if (strA0q.equals("url")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                }
                            } else if (AbstractC44810L6p.A1V(strA0q)) {
                                strA04 = AbstractC39481nm.A04(abstractC78133k5);
                            }
                        } else if (strA0q.equals("sub_title")) {
                            strA042 = AbstractC39481nm.A04(abstractC78133k5);
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationPagesStructuredCtaModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            InspirationPagesStructuredCtaModel inspirationPagesStructuredCtaModel = new InspirationPagesStructuredCtaModel();
            inspirationPagesStructuredCtaModel.A00 = strA04;
            inspirationPagesStructuredCtaModel.A01 = strA042;
            inspirationPagesStructuredCtaModel.A02 = strA043;
            inspirationPagesStructuredCtaModel.A03 = strA044;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return inspirationPagesStructuredCtaModel;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationPagesStructuredCtaModel inspirationPagesStructuredCtaModel = (InspirationPagesStructuredCtaModel) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "id", inspirationPagesStructuredCtaModel.A00);
            AbstractC39481nm.A0E(c4mk, "sub_title", inspirationPagesStructuredCtaModel.A01);
            AbstractC39481nm.A0E(c4mk, "title", inspirationPagesStructuredCtaModel.A02);
            AbstractC39481nm.A0E(c4mk, "url", inspirationPagesStructuredCtaModel.A03);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationPagesStructuredCtaModel) {
                InspirationPagesStructuredCtaModel inspirationPagesStructuredCtaModel = (InspirationPagesStructuredCtaModel) obj;
                if (!C24750yX.areEqual(this.A00, inspirationPagesStructuredCtaModel.A00) || !C24750yX.areEqual(this.A01, inspirationPagesStructuredCtaModel.A01) || !C24750yX.areEqual(this.A02, inspirationPagesStructuredCtaModel.A02) || !C24750yX.areEqual(this.A03, inspirationPagesStructuredCtaModel.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A00);
        C18P.A10(parcel, this.A01);
        C18P.A10(parcel, this.A02);
        String str = this.A03;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
