package com.facebook.inspiration.wysiwyg.texteditor.model;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50865Og0;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18M;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECH;
import p000X.EnumC39391nP;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class StyleCollectionCacheData {
    public final ImmutableList A00;
    public final ImmutableList A01;
    public final String A02;
    public final String A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001e A[Catch: Exception -> 0x0077, TryCatch #0 {Exception -> 0x0077, blocks: (B:3:0x000b, B:5:0x0013, B:6:0x001b, B:7:0x001e, B:11:0x002a, B:13:0x0032, B:14:0x0040, B:16:0x0048, B:17:0x0052, B:19:0x005a, B:20:0x005f, B:22:0x0067, B:8:0x0021), top: B:28:0x000b }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            ImmutableList immutableListM410of = ImmutableList.m410of();
            String strA04 = "";
            String strA0z = "";
            ImmutableList immutableListM410of2 = ImmutableList.m410of();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1327808931:
                                if (!strA0q.equals("collection_categories")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    immutableListM410of = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    C2N6.A07(immutableListM410of, "collectionCategories");
                                    break;
                                }
                            case -1097462182:
                                if (strA0q.equals("locale")) {
                                    strA0z = ECH.A0z(abstractC78133k5, "locale");
                                    break;
                                }
                                break;
                            case -891774750:
                                if (strA0q.equals("styles")) {
                                    immutableListM410of2 = AbstractC39481nm.A01(abstractC78133k5, c4mv, StyleCacheData.class);
                                    C2N6.A07(immutableListM410of2, "styles");
                                    break;
                                }
                                break;
                            case 1060304780:
                                if (strA0q.equals("collection_name")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, C18M.A00(78));
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, StyleCollectionCacheData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new StyleCollectionCacheData(immutableListM410of, immutableListM410of2, strA04, strA0z);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            StyleCollectionCacheData styleCollectionCacheData = (StyleCollectionCacheData) obj;
            c4mk.A0m();
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "collection_categories", styleCollectionCacheData.A00);
            AbstractC39481nm.A0E(c4mk, "collection_name", styleCollectionCacheData.A02);
            AbstractC39481nm.A0E(c4mk, "locale", styleCollectionCacheData.A03);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "styles", styleCollectionCacheData.A01);
            c4mk.A0j();
        }
    }

    public StyleCollectionCacheData(ImmutableList immutableList, ImmutableList immutableList2, String str, String str2) {
        C2N6.A07(immutableList, "collectionCategories");
        this.A00 = immutableList;
        C2N6.A07(str, C18M.A00(78));
        this.A02 = str;
        C2N6.A07(str2, "locale");
        this.A03 = str2;
        C2N6.A07(immutableList2, "styles");
        this.A01 = immutableList2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof StyleCollectionCacheData) {
                StyleCollectionCacheData styleCollectionCacheData = (StyleCollectionCacheData) obj;
                if (!C24750yX.areEqual(this.A00, styleCollectionCacheData.A00) || !C24750yX.areEqual(this.A02, styleCollectionCacheData.A02) || !C24750yX.areEqual(this.A03, styleCollectionCacheData.A03) || !C24750yX.areEqual(this.A01, styleCollectionCacheData.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A03(this.A00))));
    }
}
