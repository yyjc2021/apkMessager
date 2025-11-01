package com.facebook.pages.app.search.labels.model;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC22351AkC;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44809L6o;
import p000X.AbstractC44810L6p;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECF;
import p000X.ECH;
import p000X.EnumC39391nP;
import p000X.PeD;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class SearchableLabelModel {
    public static volatile PeD A05;
    public static volatile CustomerLabel A06;
    public int A00;
    public PeD A01;
    public CustomerLabel A02;
    public String A03;
    public Set A04;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:34:0x0098 A[Catch: Exception -> 0x00b6, TRY_LEAVE, TryCatch #0 {Exception -> 0x00b6, blocks: (B:3:0x0009, B:5:0x0011, B:28:0x007f, B:30:0x008b, B:34:0x0098, B:14:0x002d, B:16:0x0035, B:18:0x0046, B:27:0x007b, B:19:0x004b, B:21:0x0053, B:22:0x0058, B:24:0x0064, B:26:0x0077, B:31:0x008f), top: B:40:0x0009 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String str;
            CustomerLabel customerLabel = null;
            PeD peD = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            int iA1y = 1;
            String strA0z = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -539219087) {
                            if (iHashCode != 3355) {
                                if (iHashCode == 102727412) {
                                    str = "label";
                                    if (strA0q.equals("label")) {
                                        customerLabel = (CustomerLabel) AbstractC39481nm.A03(abstractC78133k5, c4mv, CustomerLabel.class);
                                        C2N6.A07(customerLabel, "label");
                                        if (!hashSetA0x.contains("label")) {
                                            hashSetA0x = C18N.A0y(hashSetA0x);
                                            hashSetA0x.add(str);
                                        }
                                    }
                                } else if (iHashCode == 945242160 && strA0q.equals(AbstractC22351AkC.A00(56))) {
                                    iA1y = abstractC78133k5.A1y();
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA0q.equals("id")) {
                                strA0z = ECH.A0z(abstractC78133k5, "id");
                            }
                        } else if (strA0q.equals(AbstractC44809L6o.A00(69))) {
                            peD = (PeD) AbstractC39481nm.A03(abstractC78133k5, c4mv, PeD.class);
                            str = "searchType";
                            C2N6.A07(peD, "searchType");
                            if (!hashSetA0x.contains("searchType")) {
                                hashSetA0x = C18N.A0y(hashSetA0x);
                                hashSetA0x.add(str);
                            }
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, SearchableLabelModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            SearchableLabelModel searchableLabelModel = new SearchableLabelModel();
            searchableLabelModel.A00 = iA1y;
            ECF.A1W(strA0z);
            searchableLabelModel.A03 = strA0z;
            searchableLabelModel.A02 = customerLabel;
            searchableLabelModel.A01 = peD;
            searchableLabelModel.A04 = Collections.unmodifiableSet(hashSetA0x);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return searchableLabelModel;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            SearchableLabelModel searchableLabelModel = (SearchableLabelModel) obj;
            c4mk.A0m();
            String strA00 = AbstractC22351AkC.A00(56);
            int i = searchableLabelModel.A00;
            c4mk.A16(strA00);
            c4mk.A0q(i);
            AbstractC39481nm.A0E(c4mk, "id", searchableLabelModel.A03);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, searchableLabelModel.A01(), "label");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, searchableLabelModel.A00(), AbstractC44809L6o.A00(69));
            c4mk.A0j();
        }
    }

    public PeD A00() {
        if (this.A04.contains("searchType")) {
            return this.A01;
        }
        if (A05 == null) {
            synchronized (this) {
                if (A05 == null) {
                    A05 = PeD.A02;
                }
            }
        }
        return A05;
    }

    public CustomerLabel A01() {
        if (this.A04.contains("label")) {
            return this.A02;
        }
        if (A06 == null) {
            synchronized (this) {
                if (A06 == null) {
                    A06 = new CustomerLabel(null, null, null, "", AnonymousClass001.A0x(), 0L, false, false, false, false, false, false);
                }
            }
        }
        return A06;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SearchableLabelModel) {
                SearchableLabelModel searchableLabelModel = (SearchableLabelModel) obj;
                if (this.A00 != searchableLabelModel.A00 || !C24750yX.areEqual(this.A03, searchableLabelModel.A03) || !C24750yX.areEqual(A01(), searchableLabelModel.A01()) || A00() != searchableLabelModel.A00()) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(A01(), C2N6.A04(this.A03, this.A00 + 31));
        return (iA04 * 31) + AbstractC165647oU.A08(A00());
    }
}
