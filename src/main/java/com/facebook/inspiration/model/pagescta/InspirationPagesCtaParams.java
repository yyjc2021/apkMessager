package com.facebook.inspiration.model.pagescta;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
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
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54145QqH;
import p000X.ECH;
import p000X.ECK;
import p000X.EnumC39391nP;
import p000X.EnumC52190Pev;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationPagesCtaParams implements Parcelable {
    public static volatile EnumC52190Pev A08;
    public static final Parcelable.Creator CREATOR = C54145QqH.A04(96);
    public EnumC52190Pev A00;
    public ImmutableList A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public Set A07;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001f A[Catch: Exception -> 0x00ce, TryCatch #0 {Exception -> 0x00ce, blocks: (B:3:0x000c, B:5:0x0014, B:6:0x001c, B:7:0x001f, B:11:0x002b, B:13:0x0033, B:14:0x0042, B:16:0x004b, B:17:0x0056, B:19:0x005e, B:20:0x0065, B:22:0x006d, B:23:0x0072, B:25:0x007b, B:26:0x0080, B:28:0x0089, B:29:0x008e, B:31:0x0096, B:8:0x0022), top: B:37:0x000c }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            EnumC52190Pev enumC52190Pev = null;
            ImmutableList immutableListA01 = null;
            String strA042 = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            String strA043 = "";
            String strA044 = "";
            String strA0z = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1725739484:
                                if (!strA0q.equals("pages_cta_type")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    enumC52190Pev = (EnumC52190Pev) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC52190Pev.class);
                                    hashSetA0x = AbstractC44815L6u.A0p(enumC52190Pev, "pagesCtaType", hashSetA0x);
                                    break;
                                }
                            case -1199651392:
                                if (strA0q.equals("tooltip_description")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA044, "tooltipDescription");
                                    break;
                                }
                                break;
                            case -701285:
                                if (strA0q.equals("structured_cta_list")) {
                                    immutableListA01 = AbstractC39481nm.A01(abstractC78133k5, c4mv, InspirationPagesStructuredCtaModel.class);
                                    break;
                                }
                                break;
                            case 3321850:
                                if (strA0q.equals("link")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 3575610:
                                if (strA0q.equals("type")) {
                                    strA0z = ECH.A0z(abstractC78133k5, "type");
                                    break;
                                }
                                break;
                            case 110371416:
                                if (strA0q.equals("title")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1186582995:
                                if (strA0q.equals("link_title")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA043, "linkTitle");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationPagesCtaParams.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            InspirationPagesCtaParams inspirationPagesCtaParams = new InspirationPagesCtaParams();
            inspirationPagesCtaParams.A02 = strA04;
            C2N6.A07(strA043, "linkTitle");
            inspirationPagesCtaParams.A03 = strA043;
            inspirationPagesCtaParams.A00 = enumC52190Pev;
            inspirationPagesCtaParams.A01 = immutableListA01;
            inspirationPagesCtaParams.A04 = strA042;
            C2N6.A07(strA044, "tooltipDescription");
            inspirationPagesCtaParams.A05 = strA044;
            C2N6.A07(strA0z, "type");
            inspirationPagesCtaParams.A06 = strA0z;
            inspirationPagesCtaParams.A07 = Collections.unmodifiableSet(hashSetA0x);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return inspirationPagesCtaParams;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationPagesCtaParams inspirationPagesCtaParams = (InspirationPagesCtaParams) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "link", inspirationPagesCtaParams.A02);
            AbstractC39481nm.A0E(c4mk, "link_title", inspirationPagesCtaParams.A03);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationPagesCtaParams.A00(), "pages_cta_type");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "structured_cta_list", inspirationPagesCtaParams.A01);
            AbstractC39481nm.A0E(c4mk, "title", inspirationPagesCtaParams.A04);
            AbstractC39481nm.A0E(c4mk, "tooltip_description", inspirationPagesCtaParams.A05);
            AbstractC39481nm.A0E(c4mk, "type", inspirationPagesCtaParams.A06);
            c4mk.A0j();
        }
    }

    public EnumC52190Pev A00() {
        if (this.A07.contains("pagesCtaType")) {
            return this.A00;
        }
        if (A08 == null) {
            synchronized (this) {
                if (A08 == null) {
                    A08 = EnumC52190Pev.A0C;
                }
            }
        }
        return A08;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationPagesCtaParams) {
                InspirationPagesCtaParams inspirationPagesCtaParams = (InspirationPagesCtaParams) obj;
                if (!C24750yX.areEqual(this.A02, inspirationPagesCtaParams.A02) || !C24750yX.areEqual(this.A03, inspirationPagesCtaParams.A03) || A00() != inspirationPagesCtaParams.A00() || !C24750yX.areEqual(this.A01, inspirationPagesCtaParams.A01) || !C24750yX.areEqual(this.A04, inspirationPagesCtaParams.A04) || !C24750yX.areEqual(this.A05, inspirationPagesCtaParams.A05) || !C24750yX.areEqual(this.A06, inspirationPagesCtaParams.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A01, (C2N6.A04(this.A03, C2N6.A03(this.A02)) * 31) + AbstractC165647oU.A08(A00())))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A02);
        parcel.writeString(this.A03);
        C18P.A0x(parcel, this.A00);
        ImmutableList immutableList = this.A01;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                parcel.writeParcelable((InspirationPagesStructuredCtaModel) c4ggA16.next(), i);
            }
        }
        C18P.A10(parcel, this.A04);
        parcel.writeString(this.A05);
        parcel.writeString(this.A06);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A07);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
