package p000X;

import android.util.Base64;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.Pxm, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53009Pxm {
    public static final C51763P0z A00(Integer num, Long l, Long l2, Long l3, Long l4, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, boolean z, boolean z2) {
        Iterator itA0Q;
        byte[] bArrDecode;
        byte[] bArrDecode2;
        byte[] bArrDecode3;
        byte[] bArrDecode4;
        String strA0L;
        String strA0L2;
        String strA0L3;
        String strA0L4;
        if (!z && str == null && str3 == null && str4 == null && str5 == null && str6 == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = null;
        if (str != null) {
            LinkedHashMap linkedHashMapA10 = C18N.A10();
            try {
                AbstractC38141kx abstractC38141kxA0F = C37991kY.A00().A0F(str);
                if (abstractC38141kxA0F != null && (itA0Q = abstractC38141kxA0F.A0Q()) != null) {
                    while (itA0Q.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA0Q);
                        Object key = entryA13.getKey();
                        C24750yX.A0C(key);
                        int i2 = Integer.parseInt((String) key);
                        AbstractC38141kx abstractC38141kx = (AbstractC38141kx) entryA13.getValue();
                        AbstractC38141kx abstractC38141kxA0G = abstractC38141kx.A0G("media_type");
                        Integer numValueOf = abstractC38141kxA0G != null ? Integer.valueOf(abstractC38141kxA0G.A06()) : null;
                        AbstractC38141kx abstractC38141kxA0G2 = abstractC38141kx.A0G("media_key");
                        if (abstractC38141kxA0G2 == null || (strA0L4 = abstractC38141kxA0G2.A0L()) == null) {
                            bArrDecode = null;
                        } else {
                            bArrDecode = Base64.decode(strA0L4, 0);
                            C24750yX.A0C(bArrDecode);
                        }
                        AbstractC38141kx abstractC38141kxA0G3 = abstractC38141kx.A0G(AbstractC36434HSp.A00(341));
                        Long lValueOf = abstractC38141kxA0G3 != null ? Long.valueOf(abstractC38141kxA0G3.A0A()) : null;
                        AbstractC38141kx abstractC38141kxA0G4 = abstractC38141kx.A0G(AbstractC36434HSp.A00(384));
                        if (abstractC38141kxA0G4 == null || (strA0L3 = abstractC38141kxA0G4.A0L()) == null) {
                            bArrDecode2 = null;
                        } else {
                            bArrDecode2 = Base64.decode(strA0L3, 0);
                            C24750yX.A0C(bArrDecode2);
                        }
                        AbstractC38141kx abstractC38141kxA0G5 = abstractC38141kx.A0G(AbstractC36434HSp.A00(304));
                        if (abstractC38141kxA0G5 == null || (strA0L2 = abstractC38141kxA0G5.A0L()) == null) {
                            bArrDecode3 = null;
                        } else {
                            bArrDecode3 = Base64.decode(strA0L2, 0);
                            C24750yX.A0C(bArrDecode3);
                        }
                        AbstractC38141kx abstractC38141kxA0G6 = abstractC38141kx.A0G("direct_path");
                        String strA0L5 = abstractC38141kxA0G6 != null ? abstractC38141kxA0G6.A0L() : null;
                        AbstractC38141kx abstractC38141kxA0G7 = abstractC38141kx.A0G("object_id");
                        String strA0L6 = abstractC38141kxA0G7 != null ? abstractC38141kxA0G7.A0L() : null;
                        AbstractC38141kx abstractC38141kxA0G8 = abstractC38141kx.A0G("side_car");
                        if (abstractC38141kxA0G8 == null || (strA0L = abstractC38141kxA0G8.A0L()) == null) {
                            bArrDecode4 = null;
                        } else {
                            bArrDecode4 = Base64.decode(strA0L, 0);
                            C24750yX.A0C(bArrDecode4);
                        }
                        AbstractC38141kx abstractC38141kxA0G9 = abstractC38141kx.A0G("scan_lengths");
                        String strA0L7 = abstractC38141kxA0G9 != null ? abstractC38141kxA0G9.A0L() : null;
                        if (bArrDecode == null || lValueOf == null || numValueOf == null || bArrDecode2 == null || bArrDecode3 == null || strA0L5 == null) {
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append("No mandatory fields for actMetadata, mediaKey is null: ");
                            sbA0k.append(AnonymousClass001.A1T(bArrDecode));
                            sbA0k.append(", mediaKeyTimestamp is null: ");
                            sbA0k.append(AnonymousClass001.A1T(lValueOf));
                            sbA0k.append(", mediaType is null: ");
                            sbA0k.append(AnonymousClass001.A1T(numValueOf));
                            sbA0k.append(", plainTexthash is null: ");
                            sbA0k.append(AnonymousClass001.A1T(bArrDecode2));
                            sbA0k.append(",encryptedHash is null: ");
                            sbA0k.append(AnonymousClass001.A1T(bArrDecode3));
                            sbA0k.append(",directPath is null: ");
                            sbA0k.append(strA0L5 == null);
                            C18960nH.A0E("[MP] MetadataUtil", AnonymousClass001.A0g(sbA0k, ','));
                        } else {
                            long jLongValue = lValueOf.longValue();
                            int iIntValue = numValueOf.intValue();
                            C51762P0y c51762P0y = new C51762P0y();
                            c51762P0y.A08 = bArrDecode;
                            c51762P0y.A03 = jLongValue;
                            c51762P0y.A00 = iIntValue;
                            c51762P0y.A09 = bArrDecode2;
                            c51762P0y.A07 = bArrDecode3;
                            c51762P0y.A04 = strA0L5;
                            c51762P0y.A0A = bArrDecode4;
                            c51762P0y.A05 = strA0L6;
                            c51762P0y.A06 = strA0L7;
                            c51762P0y.A02 = -1;
                            c51762P0y.A01 = -1;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C18N.A1M(c51762P0y, linkedHashMapA10, i2);
                        }
                    }
                }
                linkedHashMap = linkedHashMapA10;
            } catch (Exception e) {
                C18960nH.A0J("[MP] MetadataUtil", "getActMetadataMap/Failed to parse actMetadataStr", e);
            }
        }
        Integer numValueOf2 = Integer.valueOf(i);
        C51763P0z c51763P0z = new C51763P0z();
        c51763P0z.A0E = z;
        c51763P0z.A03 = l;
        c51763P0z.A0C = linkedHashMap;
        c51763P0z.A00 = numValueOf2;
        c51763P0z.A06 = str2;
        c51763P0z.A0B = str3;
        c51763P0z.A08 = str4;
        c51763P0z.A04 = l3;
        c51763P0z.A0A = str5;
        c51763P0z.A05 = l4;
        c51763P0z.A09 = str6;
        c51763P0z.A02 = l2;
        c51763P0z.A0D = z2;
        c51763P0z.A01 = num;
        c51763P0z.A07 = str7;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c51763P0z;
    }
}
