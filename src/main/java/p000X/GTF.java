package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.enums.EnumHelper;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.graphservice.tree.TreeBuilderJNI;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.attachment.AttachmentImageMap;
import com.facebook.messaging.model.attachment.ImageData;
import com.facebook.messaging.model.attachment.ImageUrl;
import com.facebook.messaging.model.attachment.VideoData;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.forked.viewer.model.InlineActivityInfo;
import com.facebook.messaging.montage.forked.viewer.model.StoryBackgroundInfo;
import com.facebook.messaging.montage.model.cards.MontageBloksSticker;
import com.facebook.messaging.montage.model.cards.MontageEventsSticker;
import com.facebook.messaging.montage.model.cards.MontageFeedbackOverlay;
import com.facebook.messaging.montage.model.cards.MontageFeedbackPollOption;
import com.facebook.messaging.montage.model.cards.MontageFundraiserSticker;
import com.facebook.messaging.montage.model.cards.MontageLinkSticker;
import com.facebook.messaging.montage.model.cards.MontageMessageReaction;
import com.facebook.messaging.montage.model.cards.MontageReactionSticker;
import com.facebook.messaging.montage.model.cards.MontageSliderSticker;
import com.facebook.messaging.montage.model.cards.MontageStickerAnimationAsset;
import com.facebook.messaging.montage.model.cards.MontageStickerOverlayBounds;
import com.facebook.messaging.montage.model.cards.MontageTagSticker;
import com.facebook.messaging.montage.model.montageattribution.Entity;
import com.facebook.messaging.montage.model.montageattribution.EntityAtRange;
import com.facebook.messaging.montage.model.montageattribution.EntityWithImage;
import com.facebook.messaging.montage.model.montageattribution.Image;
import com.facebook.messaging.montage.model.montageattribution.ImageAtRange;
import com.facebook.messaging.montage.model.montageattribution.MontageAttributionData;
import com.facebook.messaging.montage.model.montagemetadata.MontageActorInfo;
import com.facebook.messaging.montage.model.montagemetadata.MontageMetadata;
import com.facebook.messaging.montage.model.montagemetadata.MontageXRaySmartFeature;
import com.facebook.messenger.plugins.msysopenmessagingattachmentdeletionplugin.MsysOpenMessagingAttachmentDeletionPluginPostmailbox;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.user.model.UserKey;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.user.profilepic.PicSquareUrlWithSize;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.regex.Matcher;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GTF {
    public static final GFC A04 = new GFC();
    public static final String A05;
    public C1Ae A00;
    public C273418w A01;
    public C51432Pj A02;
    public C6GH A03;

    static {
        String name = GTF.class.getName();
        C24750yX.A0C(name);
        A05 = name;
    }

    public static byte A00(ECQ ecq, int i) {
        int iA08 = ecq.A08(i);
        if (iA08 != 0) {
            return ecq.A01.get(iA08 + ecq.A00);
        }
        return (byte) 0;
    }

    public static int A01(int i, ByteBuffer byteBuffer, int i2, int i3) {
        int i4 = i + i2;
        int i5 = i4 + byteBuffer.getInt(i4) + 4 + (i3 * 4);
        return i5 + byteBuffer.getInt(i5);
    }

    public static int A02(ByteBuffer byteBuffer, int i, int i2) {
        int i3 = i + i2;
        return byteBuffer.getInt(i3 + byteBuffer.getInt(i3));
    }

    public static final C58462jc A03(FJX fjx) {
        short sA0F;
        short sA0E;
        short sA0q;
        if (fjx == null) {
            return null;
        }
        int iA07 = fjx.A07();
        String strA0i = iA07 != 0 ? C18O.A0i(fjx, iA07) : null;
        Object obj = HTY.A01;
        TreeBuilderJNI treeBuilderJNIA0T = ECF.A0T(C58482jf.A00(), C64Z.class, strA0i, 1758109738);
        ECF.A1O(treeBuilderJNIA0T, AbstractC165647oU.A0Y(fjx));
        int iA08 = fjx.A08(6);
        if (iA08 != 0) {
            int iA072 = AbstractC165647oU.A07(fjx, iA08);
            ByteBuffer byteBuffer = fjx.A01;
            C64Z c64zA0R = ECF.A0R(C58482jf.A00(), "Image", 1974585833);
            int iA09 = C18N.A09(byteBuffer, iA072);
            c64zA0R.A07(Property.ICON_TEXT_FIT_WIDTH, (4 >= byteBuffer.getShort(iA09) || (sA0q = ECJ.A0q(byteBuffer, iA09)) == 0) ? 0 : ECJ.A02(byteBuffer, sA0q, iA072));
            int iA092 = C18N.A09(byteBuffer, iA072);
            c64zA0R.A07(Property.ICON_TEXT_FIT_HEIGHT, (6 >= byteBuffer.getShort(iA092) || (sA0E = A0E(byteBuffer, iA092)) == 0) ? 0 : ECJ.A02(byteBuffer, sA0E, iA072));
            int iA093 = C18N.A09(byteBuffer, iA072);
            treeBuilderJNIA0T.setTree("image", ECH.A0C(c64zA0R, TraceFieldType.Uri, (8 >= byteBuffer.getShort(iA093) || (sA0F = A0F(byteBuffer, iA093)) == 0) ? null : A0C(byteBuffer, sA0F, iA072), 1974585833));
        }
        treeBuilderJNIA0T.setString(MsysOpenMessagingAttachmentDeletionPluginPostmailbox.PLAYABLE_URL, A09(fjx));
        return (C58462jc) treeBuilderJNIA0T.getResult(C58462jc.class, 1758109738);
    }

    public static final C58462jc A04(FJZ fjz) {
        short sA0q;
        if (fjz == null) {
            return null;
        }
        String strA0Z = AbstractC165647oU.A0Z(fjz, 6);
        Object obj = HTY.A01;
        TreeBuilderJNI treeBuilderJNIA0T = ECF.A0T(C58482jf.A00(), C64Z.class, strA0Z, -671771564);
        int iA08 = fjz.A08(4);
        if (iA08 != 0) {
            int iA07 = AbstractC165647oU.A07(fjz, iA08);
            ByteBuffer byteBuffer = fjz.A01;
            TreeBuilderJNI treeBuilderJNIA0T2 = ECF.A0T(C58482jf.A00(), C64Z.class, AbstractC56223RyW.A00(7), -367490715);
            int iA09 = C18N.A09(byteBuffer, iA07);
            treeBuilderJNIA0T.setTree(AbstractC93724aA.A00(365), ECH.A0C(treeBuilderJNIA0T2, "id", (4 >= byteBuffer.getShort(iA09) || (sA0q = ECJ.A0q(byteBuffer, iA09)) == 0) ? null : A0C(byteBuffer, sA0q, iA07), -367490715));
        }
        return (C58462jc) treeBuilderJNIA0T.getResult(C58462jc.class, -671771564);
    }

    /* JADX WARN: Code restructure failed: missing block: B:2072:0x13a8, code lost:
    
        if (r4.equals(r1) == false) goto L2073;
     */
    /* JADX WARN: Removed duplicated region for block: B:1374:0x05e2  */
    /* JADX WARN: Removed duplicated region for block: B:1377:0x05e8  */
    /* JADX WARN: Removed duplicated region for block: B:1411:0x06d3  */
    /* JADX WARN: Removed duplicated region for block: B:1425:0x0735 A[PHI: r1
      0x0735: PHI (r1v473 short) = (r1v361 short), (r1v518 short) binds: [B:1521:0x0949, B:1424:0x0733] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:1486:0x0884  */
    /* JADX WARN: Removed duplicated region for block: B:1516:0x092a  */
    /* JADX WARN: Removed duplicated region for block: B:1527:0x0959  */
    /* JADX WARN: Removed duplicated region for block: B:1528:0x095c  */
    /* JADX WARN: Removed duplicated region for block: B:1529:0x095f  */
    /* JADX WARN: Removed duplicated region for block: B:1548:0x09b4  */
    /* JADX WARN: Removed duplicated region for block: B:1552:0x09bc  */
    /* JADX WARN: Removed duplicated region for block: B:1585:0x0ab1  */
    /* JADX WARN: Removed duplicated region for block: B:1589:0x0ac1  */
    /* JADX WARN: Removed duplicated region for block: B:1615:0x0b32 A[PHI: r9
      0x0b32: PHI (r9v24 java.lang.String) = (r9v22 java.lang.String), (r9v21 java.lang.String) binds: [B:1614:0x0b2c, B:1582:0x0aa5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:1635:0x0b81  */
    /* JADX WARN: Removed duplicated region for block: B:1638:0x0b8e  */
    /* JADX WARN: Removed duplicated region for block: B:1642:0x0ba2  */
    /* JADX WARN: Removed duplicated region for block: B:1660:0x0c0e  */
    /* JADX WARN: Removed duplicated region for block: B:1667:0x0c4d  */
    /* JADX WARN: Removed duplicated region for block: B:2039:0x1315  */
    /* JADX WARN: Removed duplicated region for block: B:2040:0x1316  */
    /* JADX WARN: Removed duplicated region for block: B:2044:0x1324 A[Catch: Exception -> 0x18b7, TryCatch #4 {Exception -> 0x18b7, blocks: (B:1940:0x119e, B:2098:0x143d, B:2100:0x1444, B:2102:0x1452, B:2104:0x145b, B:2105:0x145f, B:2107:0x146a, B:2108:0x146e, B:2110:0x1476, B:2111:0x147a, B:2113:0x1482, B:2115:0x1490, B:2117:0x14a0, B:2119:0x14a6, B:2120:0x14aa, B:2122:0x14c1, B:2124:0x14c7, B:2125:0x14cb, B:2127:0x14e2, B:2129:0x14e8, B:2130:0x14ec, B:2132:0x14f6, B:2134:0x14fc, B:2135:0x1500, B:2137:0x150a, B:2139:0x1510, B:2140:0x1514, B:2142:0x1526, B:2144:0x1532, B:2146:0x1542, B:2148:0x1548, B:2149:0x154c, B:2151:0x1556, B:2153:0x155c, B:2154:0x1560, B:2156:0x156a, B:2158:0x1570, B:2159:0x1575, B:2161:0x1588, B:2163:0x158e, B:2164:0x1592, B:2166:0x159c, B:2168:0x15a2, B:2169:0x15a6, B:2171:0x15b0, B:2173:0x15b6, B:2174:0x15bb, B:2175:0x15f4, B:2176:0x15f9, B:2322:0x18af, B:2323:0x18b6, B:2317:0x188a, B:2318:0x1892, B:2189:0x1621, B:2191:0x1629, B:2193:0x1633, B:2195:0x163f, B:2197:0x164d, B:2198:0x1651, B:2200:0x1659, B:2201:0x165d, B:2203:0x1665, B:2204:0x1669, B:2206:0x1671, B:2207:0x1675, B:2209:0x1680, B:2210:0x1684, B:2212:0x168c, B:2213:0x1690, B:2215:0x1698, B:2216:0x169c, B:2224:0x16b2, B:2226:0x16b9, B:2228:0x16c3, B:2230:0x16c9, B:2236:0x16d6, B:2238:0x16dd, B:2240:0x16e7, B:2242:0x16ed, B:2243:0x16f2, B:2245:0x16f9, B:2247:0x16ff, B:2248:0x1703, B:2250:0x1709, B:2252:0x170f, B:2253:0x1713, B:2255:0x171b, B:2261:0x172c, B:2319:0x189a, B:2320:0x18a2, B:2262:0x1747, B:2266:0x175e, B:2321:0x18aa, B:2177:0x15fc, B:1944:0x11b0, B:1946:0x11c1, B:1948:0x11ca, B:1951:0x11d5, B:1953:0x11dc, B:1954:0x11e0, B:1959:0x11f1, B:1960:0x11f5, B:1962:0x11ff, B:1963:0x1203, B:1968:0x1211, B:1969:0x1215, B:1971:0x121d, B:1972:0x1221, B:1974:0x1229, B:1978:0x1235, B:2071:0x13a4, B:2092:0x1428, B:2073:0x13aa, B:1985:0x124a, B:1987:0x1252, B:1989:0x125f, B:1990:0x1262, B:1992:0x126f, B:1993:0x1272, B:1995:0x127a, B:1996:0x127e, B:1998:0x128b, B:1999:0x128e, B:2001:0x1296, B:2007:0x12a4, B:2012:0x12ae, B:2014:0x12b4, B:2015:0x12bd, B:2017:0x12cd, B:2019:0x12d1, B:2020:0x12d3, B:2041:0x1318, B:2042:0x131c, B:2044:0x1324, B:2045:0x1328, B:2047:0x132e, B:2049:0x1335, B:2051:0x133b, B:2057:0x1347, B:2060:0x1350, B:2062:0x1356, B:2074:0x13b7, B:2076:0x13c3, B:2077:0x13c7, B:2079:0x13cf, B:2080:0x13d3, B:2082:0x13db, B:2083:0x13df, B:2085:0x1408, B:2087:0x140f, B:2088:0x1413, B:2090:0x1419, B:2091:0x141d, B:2063:0x135b, B:2065:0x1361, B:2021:0x12d8, B:2023:0x12dc, B:2024:0x12df, B:2026:0x12e3, B:2027:0x12e6, B:2029:0x12ee, B:2031:0x12f4, B:2032:0x12f8, B:2033:0x1302, B:2036:0x130a, B:2034:0x1305, B:2068:0x1369, B:2097:0x1437, B:1772:0x0e36, B:1774:0x0e47, B:1775:0x0e4a, B:1780:0x0e55, B:1782:0x0e5d, B:1784:0x0e63, B:1786:0x0e6e, B:1788:0x0e74, B:1790:0x0e7a, B:1791:0x0e7e, B:1793:0x0e89, B:1794:0x0e8d, B:1796:0x0e95, B:1797:0x0e99, B:1799:0x0ea1, B:1801:0x0eb0, B:1803:0x0ec1, B:1805:0x0ec7, B:1806:0x0ecb, B:1808:0x0ee2, B:1810:0x0ee8, B:1811:0x0eec, B:1813:0x0f08, B:1815:0x0f0e, B:1816:0x0f12, B:1818:0x0f1f, B:1820:0x0f25, B:1821:0x0f29, B:1823:0x0f35, B:1825:0x0f3b, B:1826:0x0f3f, B:1828:0x0f55, B:1830:0x0f63, B:1832:0x0f78, B:1834:0x0f7e, B:1835:0x0f82, B:1837:0x0f8e, B:1839:0x0f94, B:1840:0x0f98, B:1842:0x0fa4, B:1844:0x0faa, B:1845:0x0faf, B:1847:0x0fc9, B:1849:0x0fcf, B:1850:0x0fd3, B:1852:0x0fdf, B:1854:0x0fe5, B:1855:0x0fe9, B:1857:0x0ff5, B:1859:0x0ffb, B:1860:0x1000, B:1861:0x1039, B:1931:0x1153, B:1932:0x115c, B:1933:0x1165, B:1873:0x105e, B:1875:0x1066, B:1877:0x1071, B:1879:0x107d, B:1881:0x108b, B:1882:0x108f, B:1884:0x1098, B:1885:0x109c, B:1888:0x10a3, B:1890:0x10aa, B:1892:0x10b4, B:1894:0x10ba, B:1900:0x10c7, B:1902:0x10ce, B:1904:0x10d8, B:1906:0x10de, B:1907:0x10e3, B:1909:0x10ea, B:1911:0x10f4, B:1912:0x10f8, B:1914:0x1100, B:1915:0x1104, B:1917:0x110c, B:1918:0x1110, B:1920:0x1116, B:1924:0x1121, B:1927:0x112a, B:1934:0x116e, B:1935:0x1177, B:1936:0x1180, B:1937:0x118d, B:1938:0x1196), top: B:2335:0x0e31 }] */
    /* JADX WARN: Removed duplicated region for block: B:2046:0x132c  */
    /* JADX WARN: Removed duplicated region for block: B:2051:0x133b A[Catch: Exception -> 0x18b7, TryCatch #4 {Exception -> 0x18b7, blocks: (B:1940:0x119e, B:2098:0x143d, B:2100:0x1444, B:2102:0x1452, B:2104:0x145b, B:2105:0x145f, B:2107:0x146a, B:2108:0x146e, B:2110:0x1476, B:2111:0x147a, B:2113:0x1482, B:2115:0x1490, B:2117:0x14a0, B:2119:0x14a6, B:2120:0x14aa, B:2122:0x14c1, B:2124:0x14c7, B:2125:0x14cb, B:2127:0x14e2, B:2129:0x14e8, B:2130:0x14ec, B:2132:0x14f6, B:2134:0x14fc, B:2135:0x1500, B:2137:0x150a, B:2139:0x1510, B:2140:0x1514, B:2142:0x1526, B:2144:0x1532, B:2146:0x1542, B:2148:0x1548, B:2149:0x154c, B:2151:0x1556, B:2153:0x155c, B:2154:0x1560, B:2156:0x156a, B:2158:0x1570, B:2159:0x1575, B:2161:0x1588, B:2163:0x158e, B:2164:0x1592, B:2166:0x159c, B:2168:0x15a2, B:2169:0x15a6, B:2171:0x15b0, B:2173:0x15b6, B:2174:0x15bb, B:2175:0x15f4, B:2176:0x15f9, B:2322:0x18af, B:2323:0x18b6, B:2317:0x188a, B:2318:0x1892, B:2189:0x1621, B:2191:0x1629, B:2193:0x1633, B:2195:0x163f, B:2197:0x164d, B:2198:0x1651, B:2200:0x1659, B:2201:0x165d, B:2203:0x1665, B:2204:0x1669, B:2206:0x1671, B:2207:0x1675, B:2209:0x1680, B:2210:0x1684, B:2212:0x168c, B:2213:0x1690, B:2215:0x1698, B:2216:0x169c, B:2224:0x16b2, B:2226:0x16b9, B:2228:0x16c3, B:2230:0x16c9, B:2236:0x16d6, B:2238:0x16dd, B:2240:0x16e7, B:2242:0x16ed, B:2243:0x16f2, B:2245:0x16f9, B:2247:0x16ff, B:2248:0x1703, B:2250:0x1709, B:2252:0x170f, B:2253:0x1713, B:2255:0x171b, B:2261:0x172c, B:2319:0x189a, B:2320:0x18a2, B:2262:0x1747, B:2266:0x175e, B:2321:0x18aa, B:2177:0x15fc, B:1944:0x11b0, B:1946:0x11c1, B:1948:0x11ca, B:1951:0x11d5, B:1953:0x11dc, B:1954:0x11e0, B:1959:0x11f1, B:1960:0x11f5, B:1962:0x11ff, B:1963:0x1203, B:1968:0x1211, B:1969:0x1215, B:1971:0x121d, B:1972:0x1221, B:1974:0x1229, B:1978:0x1235, B:2071:0x13a4, B:2092:0x1428, B:2073:0x13aa, B:1985:0x124a, B:1987:0x1252, B:1989:0x125f, B:1990:0x1262, B:1992:0x126f, B:1993:0x1272, B:1995:0x127a, B:1996:0x127e, B:1998:0x128b, B:1999:0x128e, B:2001:0x1296, B:2007:0x12a4, B:2012:0x12ae, B:2014:0x12b4, B:2015:0x12bd, B:2017:0x12cd, B:2019:0x12d1, B:2020:0x12d3, B:2041:0x1318, B:2042:0x131c, B:2044:0x1324, B:2045:0x1328, B:2047:0x132e, B:2049:0x1335, B:2051:0x133b, B:2057:0x1347, B:2060:0x1350, B:2062:0x1356, B:2074:0x13b7, B:2076:0x13c3, B:2077:0x13c7, B:2079:0x13cf, B:2080:0x13d3, B:2082:0x13db, B:2083:0x13df, B:2085:0x1408, B:2087:0x140f, B:2088:0x1413, B:2090:0x1419, B:2091:0x141d, B:2063:0x135b, B:2065:0x1361, B:2021:0x12d8, B:2023:0x12dc, B:2024:0x12df, B:2026:0x12e3, B:2027:0x12e6, B:2029:0x12ee, B:2031:0x12f4, B:2032:0x12f8, B:2033:0x1302, B:2036:0x130a, B:2034:0x1305, B:2068:0x1369, B:2097:0x1437, B:1772:0x0e36, B:1774:0x0e47, B:1775:0x0e4a, B:1780:0x0e55, B:1782:0x0e5d, B:1784:0x0e63, B:1786:0x0e6e, B:1788:0x0e74, B:1790:0x0e7a, B:1791:0x0e7e, B:1793:0x0e89, B:1794:0x0e8d, B:1796:0x0e95, B:1797:0x0e99, B:1799:0x0ea1, B:1801:0x0eb0, B:1803:0x0ec1, B:1805:0x0ec7, B:1806:0x0ecb, B:1808:0x0ee2, B:1810:0x0ee8, B:1811:0x0eec, B:1813:0x0f08, B:1815:0x0f0e, B:1816:0x0f12, B:1818:0x0f1f, B:1820:0x0f25, B:1821:0x0f29, B:1823:0x0f35, B:1825:0x0f3b, B:1826:0x0f3f, B:1828:0x0f55, B:1830:0x0f63, B:1832:0x0f78, B:1834:0x0f7e, B:1835:0x0f82, B:1837:0x0f8e, B:1839:0x0f94, B:1840:0x0f98, B:1842:0x0fa4, B:1844:0x0faa, B:1845:0x0faf, B:1847:0x0fc9, B:1849:0x0fcf, B:1850:0x0fd3, B:1852:0x0fdf, B:1854:0x0fe5, B:1855:0x0fe9, B:1857:0x0ff5, B:1859:0x0ffb, B:1860:0x1000, B:1861:0x1039, B:1931:0x1153, B:1932:0x115c, B:1933:0x1165, B:1873:0x105e, B:1875:0x1066, B:1877:0x1071, B:1879:0x107d, B:1881:0x108b, B:1882:0x108f, B:1884:0x1098, B:1885:0x109c, B:1888:0x10a3, B:1890:0x10aa, B:1892:0x10b4, B:1894:0x10ba, B:1900:0x10c7, B:1902:0x10ce, B:1904:0x10d8, B:1906:0x10de, B:1907:0x10e3, B:1909:0x10ea, B:1911:0x10f4, B:1912:0x10f8, B:1914:0x1100, B:1915:0x1104, B:1917:0x110c, B:1918:0x1110, B:1920:0x1116, B:1924:0x1121, B:1927:0x112a, B:1934:0x116e, B:1935:0x1177, B:1936:0x1180, B:1937:0x118d, B:1938:0x1196), top: B:2335:0x0e31 }] */
    /* JADX WARN: Removed duplicated region for block: B:2054:0x1343  */
    /* JADX WARN: Removed duplicated region for block: B:2055:0x1344  */
    /* JADX WARN: Removed duplicated region for block: B:2060:0x1350 A[Catch: Exception -> 0x18b7, TRY_ENTER, TryCatch #4 {Exception -> 0x18b7, blocks: (B:1940:0x119e, B:2098:0x143d, B:2100:0x1444, B:2102:0x1452, B:2104:0x145b, B:2105:0x145f, B:2107:0x146a, B:2108:0x146e, B:2110:0x1476, B:2111:0x147a, B:2113:0x1482, B:2115:0x1490, B:2117:0x14a0, B:2119:0x14a6, B:2120:0x14aa, B:2122:0x14c1, B:2124:0x14c7, B:2125:0x14cb, B:2127:0x14e2, B:2129:0x14e8, B:2130:0x14ec, B:2132:0x14f6, B:2134:0x14fc, B:2135:0x1500, B:2137:0x150a, B:2139:0x1510, B:2140:0x1514, B:2142:0x1526, B:2144:0x1532, B:2146:0x1542, B:2148:0x1548, B:2149:0x154c, B:2151:0x1556, B:2153:0x155c, B:2154:0x1560, B:2156:0x156a, B:2158:0x1570, B:2159:0x1575, B:2161:0x1588, B:2163:0x158e, B:2164:0x1592, B:2166:0x159c, B:2168:0x15a2, B:2169:0x15a6, B:2171:0x15b0, B:2173:0x15b6, B:2174:0x15bb, B:2175:0x15f4, B:2176:0x15f9, B:2322:0x18af, B:2323:0x18b6, B:2317:0x188a, B:2318:0x1892, B:2189:0x1621, B:2191:0x1629, B:2193:0x1633, B:2195:0x163f, B:2197:0x164d, B:2198:0x1651, B:2200:0x1659, B:2201:0x165d, B:2203:0x1665, B:2204:0x1669, B:2206:0x1671, B:2207:0x1675, B:2209:0x1680, B:2210:0x1684, B:2212:0x168c, B:2213:0x1690, B:2215:0x1698, B:2216:0x169c, B:2224:0x16b2, B:2226:0x16b9, B:2228:0x16c3, B:2230:0x16c9, B:2236:0x16d6, B:2238:0x16dd, B:2240:0x16e7, B:2242:0x16ed, B:2243:0x16f2, B:2245:0x16f9, B:2247:0x16ff, B:2248:0x1703, B:2250:0x1709, B:2252:0x170f, B:2253:0x1713, B:2255:0x171b, B:2261:0x172c, B:2319:0x189a, B:2320:0x18a2, B:2262:0x1747, B:2266:0x175e, B:2321:0x18aa, B:2177:0x15fc, B:1944:0x11b0, B:1946:0x11c1, B:1948:0x11ca, B:1951:0x11d5, B:1953:0x11dc, B:1954:0x11e0, B:1959:0x11f1, B:1960:0x11f5, B:1962:0x11ff, B:1963:0x1203, B:1968:0x1211, B:1969:0x1215, B:1971:0x121d, B:1972:0x1221, B:1974:0x1229, B:1978:0x1235, B:2071:0x13a4, B:2092:0x1428, B:2073:0x13aa, B:1985:0x124a, B:1987:0x1252, B:1989:0x125f, B:1990:0x1262, B:1992:0x126f, B:1993:0x1272, B:1995:0x127a, B:1996:0x127e, B:1998:0x128b, B:1999:0x128e, B:2001:0x1296, B:2007:0x12a4, B:2012:0x12ae, B:2014:0x12b4, B:2015:0x12bd, B:2017:0x12cd, B:2019:0x12d1, B:2020:0x12d3, B:2041:0x1318, B:2042:0x131c, B:2044:0x1324, B:2045:0x1328, B:2047:0x132e, B:2049:0x1335, B:2051:0x133b, B:2057:0x1347, B:2060:0x1350, B:2062:0x1356, B:2074:0x13b7, B:2076:0x13c3, B:2077:0x13c7, B:2079:0x13cf, B:2080:0x13d3, B:2082:0x13db, B:2083:0x13df, B:2085:0x1408, B:2087:0x140f, B:2088:0x1413, B:2090:0x1419, B:2091:0x141d, B:2063:0x135b, B:2065:0x1361, B:2021:0x12d8, B:2023:0x12dc, B:2024:0x12df, B:2026:0x12e3, B:2027:0x12e6, B:2029:0x12ee, B:2031:0x12f4, B:2032:0x12f8, B:2033:0x1302, B:2036:0x130a, B:2034:0x1305, B:2068:0x1369, B:2097:0x1437, B:1772:0x0e36, B:1774:0x0e47, B:1775:0x0e4a, B:1780:0x0e55, B:1782:0x0e5d, B:1784:0x0e63, B:1786:0x0e6e, B:1788:0x0e74, B:1790:0x0e7a, B:1791:0x0e7e, B:1793:0x0e89, B:1794:0x0e8d, B:1796:0x0e95, B:1797:0x0e99, B:1799:0x0ea1, B:1801:0x0eb0, B:1803:0x0ec1, B:1805:0x0ec7, B:1806:0x0ecb, B:1808:0x0ee2, B:1810:0x0ee8, B:1811:0x0eec, B:1813:0x0f08, B:1815:0x0f0e, B:1816:0x0f12, B:1818:0x0f1f, B:1820:0x0f25, B:1821:0x0f29, B:1823:0x0f35, B:1825:0x0f3b, B:1826:0x0f3f, B:1828:0x0f55, B:1830:0x0f63, B:1832:0x0f78, B:1834:0x0f7e, B:1835:0x0f82, B:1837:0x0f8e, B:1839:0x0f94, B:1840:0x0f98, B:1842:0x0fa4, B:1844:0x0faa, B:1845:0x0faf, B:1847:0x0fc9, B:1849:0x0fcf, B:1850:0x0fd3, B:1852:0x0fdf, B:1854:0x0fe5, B:1855:0x0fe9, B:1857:0x0ff5, B:1859:0x0ffb, B:1860:0x1000, B:1861:0x1039, B:1931:0x1153, B:1932:0x115c, B:1933:0x1165, B:1873:0x105e, B:1875:0x1066, B:1877:0x1071, B:1879:0x107d, B:1881:0x108b, B:1882:0x108f, B:1884:0x1098, B:1885:0x109c, B:1888:0x10a3, B:1890:0x10aa, B:1892:0x10b4, B:1894:0x10ba, B:1900:0x10c7, B:1902:0x10ce, B:1904:0x10d8, B:1906:0x10de, B:1907:0x10e3, B:1909:0x10ea, B:1911:0x10f4, B:1912:0x10f8, B:1914:0x1100, B:1915:0x1104, B:1917:0x110c, B:1918:0x1110, B:1920:0x1116, B:1924:0x1121, B:1927:0x112a, B:1934:0x116e, B:1935:0x1177, B:1936:0x1180, B:1937:0x118d, B:1938:0x1196), top: B:2335:0x0e31 }] */
    /* JADX WARN: Removed duplicated region for block: B:2063:0x135b A[Catch: Exception -> 0x18b7, TryCatch #4 {Exception -> 0x18b7, blocks: (B:1940:0x119e, B:2098:0x143d, B:2100:0x1444, B:2102:0x1452, B:2104:0x145b, B:2105:0x145f, B:2107:0x146a, B:2108:0x146e, B:2110:0x1476, B:2111:0x147a, B:2113:0x1482, B:2115:0x1490, B:2117:0x14a0, B:2119:0x14a6, B:2120:0x14aa, B:2122:0x14c1, B:2124:0x14c7, B:2125:0x14cb, B:2127:0x14e2, B:2129:0x14e8, B:2130:0x14ec, B:2132:0x14f6, B:2134:0x14fc, B:2135:0x1500, B:2137:0x150a, B:2139:0x1510, B:2140:0x1514, B:2142:0x1526, B:2144:0x1532, B:2146:0x1542, B:2148:0x1548, B:2149:0x154c, B:2151:0x1556, B:2153:0x155c, B:2154:0x1560, B:2156:0x156a, B:2158:0x1570, B:2159:0x1575, B:2161:0x1588, B:2163:0x158e, B:2164:0x1592, B:2166:0x159c, B:2168:0x15a2, B:2169:0x15a6, B:2171:0x15b0, B:2173:0x15b6, B:2174:0x15bb, B:2175:0x15f4, B:2176:0x15f9, B:2322:0x18af, B:2323:0x18b6, B:2317:0x188a, B:2318:0x1892, B:2189:0x1621, B:2191:0x1629, B:2193:0x1633, B:2195:0x163f, B:2197:0x164d, B:2198:0x1651, B:2200:0x1659, B:2201:0x165d, B:2203:0x1665, B:2204:0x1669, B:2206:0x1671, B:2207:0x1675, B:2209:0x1680, B:2210:0x1684, B:2212:0x168c, B:2213:0x1690, B:2215:0x1698, B:2216:0x169c, B:2224:0x16b2, B:2226:0x16b9, B:2228:0x16c3, B:2230:0x16c9, B:2236:0x16d6, B:2238:0x16dd, B:2240:0x16e7, B:2242:0x16ed, B:2243:0x16f2, B:2245:0x16f9, B:2247:0x16ff, B:2248:0x1703, B:2250:0x1709, B:2252:0x170f, B:2253:0x1713, B:2255:0x171b, B:2261:0x172c, B:2319:0x189a, B:2320:0x18a2, B:2262:0x1747, B:2266:0x175e, B:2321:0x18aa, B:2177:0x15fc, B:1944:0x11b0, B:1946:0x11c1, B:1948:0x11ca, B:1951:0x11d5, B:1953:0x11dc, B:1954:0x11e0, B:1959:0x11f1, B:1960:0x11f5, B:1962:0x11ff, B:1963:0x1203, B:1968:0x1211, B:1969:0x1215, B:1971:0x121d, B:1972:0x1221, B:1974:0x1229, B:1978:0x1235, B:2071:0x13a4, B:2092:0x1428, B:2073:0x13aa, B:1985:0x124a, B:1987:0x1252, B:1989:0x125f, B:1990:0x1262, B:1992:0x126f, B:1993:0x1272, B:1995:0x127a, B:1996:0x127e, B:1998:0x128b, B:1999:0x128e, B:2001:0x1296, B:2007:0x12a4, B:2012:0x12ae, B:2014:0x12b4, B:2015:0x12bd, B:2017:0x12cd, B:2019:0x12d1, B:2020:0x12d3, B:2041:0x1318, B:2042:0x131c, B:2044:0x1324, B:2045:0x1328, B:2047:0x132e, B:2049:0x1335, B:2051:0x133b, B:2057:0x1347, B:2060:0x1350, B:2062:0x1356, B:2074:0x13b7, B:2076:0x13c3, B:2077:0x13c7, B:2079:0x13cf, B:2080:0x13d3, B:2082:0x13db, B:2083:0x13df, B:2085:0x1408, B:2087:0x140f, B:2088:0x1413, B:2090:0x1419, B:2091:0x141d, B:2063:0x135b, B:2065:0x1361, B:2021:0x12d8, B:2023:0x12dc, B:2024:0x12df, B:2026:0x12e3, B:2027:0x12e6, B:2029:0x12ee, B:2031:0x12f4, B:2032:0x12f8, B:2033:0x1302, B:2036:0x130a, B:2034:0x1305, B:2068:0x1369, B:2097:0x1437, B:1772:0x0e36, B:1774:0x0e47, B:1775:0x0e4a, B:1780:0x0e55, B:1782:0x0e5d, B:1784:0x0e63, B:1786:0x0e6e, B:1788:0x0e74, B:1790:0x0e7a, B:1791:0x0e7e, B:1793:0x0e89, B:1794:0x0e8d, B:1796:0x0e95, B:1797:0x0e99, B:1799:0x0ea1, B:1801:0x0eb0, B:1803:0x0ec1, B:1805:0x0ec7, B:1806:0x0ecb, B:1808:0x0ee2, B:1810:0x0ee8, B:1811:0x0eec, B:1813:0x0f08, B:1815:0x0f0e, B:1816:0x0f12, B:1818:0x0f1f, B:1820:0x0f25, B:1821:0x0f29, B:1823:0x0f35, B:1825:0x0f3b, B:1826:0x0f3f, B:1828:0x0f55, B:1830:0x0f63, B:1832:0x0f78, B:1834:0x0f7e, B:1835:0x0f82, B:1837:0x0f8e, B:1839:0x0f94, B:1840:0x0f98, B:1842:0x0fa4, B:1844:0x0faa, B:1845:0x0faf, B:1847:0x0fc9, B:1849:0x0fcf, B:1850:0x0fd3, B:1852:0x0fdf, B:1854:0x0fe5, B:1855:0x0fe9, B:1857:0x0ff5, B:1859:0x0ffb, B:1860:0x1000, B:1861:0x1039, B:1931:0x1153, B:1932:0x115c, B:1933:0x1165, B:1873:0x105e, B:1875:0x1066, B:1877:0x1071, B:1879:0x107d, B:1881:0x108b, B:1882:0x108f, B:1884:0x1098, B:1885:0x109c, B:1888:0x10a3, B:1890:0x10aa, B:1892:0x10b4, B:1894:0x10ba, B:1900:0x10c7, B:1902:0x10ce, B:1904:0x10d8, B:1906:0x10de, B:1907:0x10e3, B:1909:0x10ea, B:1911:0x10f4, B:1912:0x10f8, B:1914:0x1100, B:1915:0x1104, B:1917:0x110c, B:1918:0x1110, B:1920:0x1116, B:1924:0x1121, B:1927:0x112a, B:1934:0x116e, B:1935:0x1177, B:1936:0x1180, B:1937:0x118d, B:1938:0x1196), top: B:2335:0x0e31 }] */
    /* JADX WARN: Removed duplicated region for block: B:2067:0x1367  */
    /* JADX WARN: Removed duplicated region for block: B:2076:0x13c3 A[Catch: Exception -> 0x18b7, TryCatch #4 {Exception -> 0x18b7, blocks: (B:1940:0x119e, B:2098:0x143d, B:2100:0x1444, B:2102:0x1452, B:2104:0x145b, B:2105:0x145f, B:2107:0x146a, B:2108:0x146e, B:2110:0x1476, B:2111:0x147a, B:2113:0x1482, B:2115:0x1490, B:2117:0x14a0, B:2119:0x14a6, B:2120:0x14aa, B:2122:0x14c1, B:2124:0x14c7, B:2125:0x14cb, B:2127:0x14e2, B:2129:0x14e8, B:2130:0x14ec, B:2132:0x14f6, B:2134:0x14fc, B:2135:0x1500, B:2137:0x150a, B:2139:0x1510, B:2140:0x1514, B:2142:0x1526, B:2144:0x1532, B:2146:0x1542, B:2148:0x1548, B:2149:0x154c, B:2151:0x1556, B:2153:0x155c, B:2154:0x1560, B:2156:0x156a, B:2158:0x1570, B:2159:0x1575, B:2161:0x1588, B:2163:0x158e, B:2164:0x1592, B:2166:0x159c, B:2168:0x15a2, B:2169:0x15a6, B:2171:0x15b0, B:2173:0x15b6, B:2174:0x15bb, B:2175:0x15f4, B:2176:0x15f9, B:2322:0x18af, B:2323:0x18b6, B:2317:0x188a, B:2318:0x1892, B:2189:0x1621, B:2191:0x1629, B:2193:0x1633, B:2195:0x163f, B:2197:0x164d, B:2198:0x1651, B:2200:0x1659, B:2201:0x165d, B:2203:0x1665, B:2204:0x1669, B:2206:0x1671, B:2207:0x1675, B:2209:0x1680, B:2210:0x1684, B:2212:0x168c, B:2213:0x1690, B:2215:0x1698, B:2216:0x169c, B:2224:0x16b2, B:2226:0x16b9, B:2228:0x16c3, B:2230:0x16c9, B:2236:0x16d6, B:2238:0x16dd, B:2240:0x16e7, B:2242:0x16ed, B:2243:0x16f2, B:2245:0x16f9, B:2247:0x16ff, B:2248:0x1703, B:2250:0x1709, B:2252:0x170f, B:2253:0x1713, B:2255:0x171b, B:2261:0x172c, B:2319:0x189a, B:2320:0x18a2, B:2262:0x1747, B:2266:0x175e, B:2321:0x18aa, B:2177:0x15fc, B:1944:0x11b0, B:1946:0x11c1, B:1948:0x11ca, B:1951:0x11d5, B:1953:0x11dc, B:1954:0x11e0, B:1959:0x11f1, B:1960:0x11f5, B:1962:0x11ff, B:1963:0x1203, B:1968:0x1211, B:1969:0x1215, B:1971:0x121d, B:1972:0x1221, B:1974:0x1229, B:1978:0x1235, B:2071:0x13a4, B:2092:0x1428, B:2073:0x13aa, B:1985:0x124a, B:1987:0x1252, B:1989:0x125f, B:1990:0x1262, B:1992:0x126f, B:1993:0x1272, B:1995:0x127a, B:1996:0x127e, B:1998:0x128b, B:1999:0x128e, B:2001:0x1296, B:2007:0x12a4, B:2012:0x12ae, B:2014:0x12b4, B:2015:0x12bd, B:2017:0x12cd, B:2019:0x12d1, B:2020:0x12d3, B:2041:0x1318, B:2042:0x131c, B:2044:0x1324, B:2045:0x1328, B:2047:0x132e, B:2049:0x1335, B:2051:0x133b, B:2057:0x1347, B:2060:0x1350, B:2062:0x1356, B:2074:0x13b7, B:2076:0x13c3, B:2077:0x13c7, B:2079:0x13cf, B:2080:0x13d3, B:2082:0x13db, B:2083:0x13df, B:2085:0x1408, B:2087:0x140f, B:2088:0x1413, B:2090:0x1419, B:2091:0x141d, B:2063:0x135b, B:2065:0x1361, B:2021:0x12d8, B:2023:0x12dc, B:2024:0x12df, B:2026:0x12e3, B:2027:0x12e6, B:2029:0x12ee, B:2031:0x12f4, B:2032:0x12f8, B:2033:0x1302, B:2036:0x130a, B:2034:0x1305, B:2068:0x1369, B:2097:0x1437, B:1772:0x0e36, B:1774:0x0e47, B:1775:0x0e4a, B:1780:0x0e55, B:1782:0x0e5d, B:1784:0x0e63, B:1786:0x0e6e, B:1788:0x0e74, B:1790:0x0e7a, B:1791:0x0e7e, B:1793:0x0e89, B:1794:0x0e8d, B:1796:0x0e95, B:1797:0x0e99, B:1799:0x0ea1, B:1801:0x0eb0, B:1803:0x0ec1, B:1805:0x0ec7, B:1806:0x0ecb, B:1808:0x0ee2, B:1810:0x0ee8, B:1811:0x0eec, B:1813:0x0f08, B:1815:0x0f0e, B:1816:0x0f12, B:1818:0x0f1f, B:1820:0x0f25, B:1821:0x0f29, B:1823:0x0f35, B:1825:0x0f3b, B:1826:0x0f3f, B:1828:0x0f55, B:1830:0x0f63, B:1832:0x0f78, B:1834:0x0f7e, B:1835:0x0f82, B:1837:0x0f8e, B:1839:0x0f94, B:1840:0x0f98, B:1842:0x0fa4, B:1844:0x0faa, B:1845:0x0faf, B:1847:0x0fc9, B:1849:0x0fcf, B:1850:0x0fd3, B:1852:0x0fdf, B:1854:0x0fe5, B:1855:0x0fe9, B:1857:0x0ff5, B:1859:0x0ffb, B:1860:0x1000, B:1861:0x1039, B:1931:0x1153, B:1932:0x115c, B:1933:0x1165, B:1873:0x105e, B:1875:0x1066, B:1877:0x1071, B:1879:0x107d, B:1881:0x108b, B:1882:0x108f, B:1884:0x1098, B:1885:0x109c, B:1888:0x10a3, B:1890:0x10aa, B:1892:0x10b4, B:1894:0x10ba, B:1900:0x10c7, B:1902:0x10ce, B:1904:0x10d8, B:1906:0x10de, B:1907:0x10e3, B:1909:0x10ea, B:1911:0x10f4, B:1912:0x10f8, B:1914:0x1100, B:1915:0x1104, B:1917:0x110c, B:1918:0x1110, B:1920:0x1116, B:1924:0x1121, B:1927:0x112a, B:1934:0x116e, B:1935:0x1177, B:1936:0x1180, B:1937:0x118d, B:1938:0x1196), top: B:2335:0x0e31 }] */
    /* JADX WARN: Removed duplicated region for block: B:2079:0x13cf A[Catch: Exception -> 0x18b7, TryCatch #4 {Exception -> 0x18b7, blocks: (B:1940:0x119e, B:2098:0x143d, B:2100:0x1444, B:2102:0x1452, B:2104:0x145b, B:2105:0x145f, B:2107:0x146a, B:2108:0x146e, B:2110:0x1476, B:2111:0x147a, B:2113:0x1482, B:2115:0x1490, B:2117:0x14a0, B:2119:0x14a6, B:2120:0x14aa, B:2122:0x14c1, B:2124:0x14c7, B:2125:0x14cb, B:2127:0x14e2, B:2129:0x14e8, B:2130:0x14ec, B:2132:0x14f6, B:2134:0x14fc, B:2135:0x1500, B:2137:0x150a, B:2139:0x1510, B:2140:0x1514, B:2142:0x1526, B:2144:0x1532, B:2146:0x1542, B:2148:0x1548, B:2149:0x154c, B:2151:0x1556, B:2153:0x155c, B:2154:0x1560, B:2156:0x156a, B:2158:0x1570, B:2159:0x1575, B:2161:0x1588, B:2163:0x158e, B:2164:0x1592, B:2166:0x159c, B:2168:0x15a2, B:2169:0x15a6, B:2171:0x15b0, B:2173:0x15b6, B:2174:0x15bb, B:2175:0x15f4, B:2176:0x15f9, B:2322:0x18af, B:2323:0x18b6, B:2317:0x188a, B:2318:0x1892, B:2189:0x1621, B:2191:0x1629, B:2193:0x1633, B:2195:0x163f, B:2197:0x164d, B:2198:0x1651, B:2200:0x1659, B:2201:0x165d, B:2203:0x1665, B:2204:0x1669, B:2206:0x1671, B:2207:0x1675, B:2209:0x1680, B:2210:0x1684, B:2212:0x168c, B:2213:0x1690, B:2215:0x1698, B:2216:0x169c, B:2224:0x16b2, B:2226:0x16b9, B:2228:0x16c3, B:2230:0x16c9, B:2236:0x16d6, B:2238:0x16dd, B:2240:0x16e7, B:2242:0x16ed, B:2243:0x16f2, B:2245:0x16f9, B:2247:0x16ff, B:2248:0x1703, B:2250:0x1709, B:2252:0x170f, B:2253:0x1713, B:2255:0x171b, B:2261:0x172c, B:2319:0x189a, B:2320:0x18a2, B:2262:0x1747, B:2266:0x175e, B:2321:0x18aa, B:2177:0x15fc, B:1944:0x11b0, B:1946:0x11c1, B:1948:0x11ca, B:1951:0x11d5, B:1953:0x11dc, B:1954:0x11e0, B:1959:0x11f1, B:1960:0x11f5, B:1962:0x11ff, B:1963:0x1203, B:1968:0x1211, B:1969:0x1215, B:1971:0x121d, B:1972:0x1221, B:1974:0x1229, B:1978:0x1235, B:2071:0x13a4, B:2092:0x1428, B:2073:0x13aa, B:1985:0x124a, B:1987:0x1252, B:1989:0x125f, B:1990:0x1262, B:1992:0x126f, B:1993:0x1272, B:1995:0x127a, B:1996:0x127e, B:1998:0x128b, B:1999:0x128e, B:2001:0x1296, B:2007:0x12a4, B:2012:0x12ae, B:2014:0x12b4, B:2015:0x12bd, B:2017:0x12cd, B:2019:0x12d1, B:2020:0x12d3, B:2041:0x1318, B:2042:0x131c, B:2044:0x1324, B:2045:0x1328, B:2047:0x132e, B:2049:0x1335, B:2051:0x133b, B:2057:0x1347, B:2060:0x1350, B:2062:0x1356, B:2074:0x13b7, B:2076:0x13c3, B:2077:0x13c7, B:2079:0x13cf, B:2080:0x13d3, B:2082:0x13db, B:2083:0x13df, B:2085:0x1408, B:2087:0x140f, B:2088:0x1413, B:2090:0x1419, B:2091:0x141d, B:2063:0x135b, B:2065:0x1361, B:2021:0x12d8, B:2023:0x12dc, B:2024:0x12df, B:2026:0x12e3, B:2027:0x12e6, B:2029:0x12ee, B:2031:0x12f4, B:2032:0x12f8, B:2033:0x1302, B:2036:0x130a, B:2034:0x1305, B:2068:0x1369, B:2097:0x1437, B:1772:0x0e36, B:1774:0x0e47, B:1775:0x0e4a, B:1780:0x0e55, B:1782:0x0e5d, B:1784:0x0e63, B:1786:0x0e6e, B:1788:0x0e74, B:1790:0x0e7a, B:1791:0x0e7e, B:1793:0x0e89, B:1794:0x0e8d, B:1796:0x0e95, B:1797:0x0e99, B:1799:0x0ea1, B:1801:0x0eb0, B:1803:0x0ec1, B:1805:0x0ec7, B:1806:0x0ecb, B:1808:0x0ee2, B:1810:0x0ee8, B:1811:0x0eec, B:1813:0x0f08, B:1815:0x0f0e, B:1816:0x0f12, B:1818:0x0f1f, B:1820:0x0f25, B:1821:0x0f29, B:1823:0x0f35, B:1825:0x0f3b, B:1826:0x0f3f, B:1828:0x0f55, B:1830:0x0f63, B:1832:0x0f78, B:1834:0x0f7e, B:1835:0x0f82, B:1837:0x0f8e, B:1839:0x0f94, B:1840:0x0f98, B:1842:0x0fa4, B:1844:0x0faa, B:1845:0x0faf, B:1847:0x0fc9, B:1849:0x0fcf, B:1850:0x0fd3, B:1852:0x0fdf, B:1854:0x0fe5, B:1855:0x0fe9, B:1857:0x0ff5, B:1859:0x0ffb, B:1860:0x1000, B:1861:0x1039, B:1931:0x1153, B:1932:0x115c, B:1933:0x1165, B:1873:0x105e, B:1875:0x1066, B:1877:0x1071, B:1879:0x107d, B:1881:0x108b, B:1882:0x108f, B:1884:0x1098, B:1885:0x109c, B:1888:0x10a3, B:1890:0x10aa, B:1892:0x10b4, B:1894:0x10ba, B:1900:0x10c7, B:1902:0x10ce, B:1904:0x10d8, B:1906:0x10de, B:1907:0x10e3, B:1909:0x10ea, B:1911:0x10f4, B:1912:0x10f8, B:1914:0x1100, B:1915:0x1104, B:1917:0x110c, B:1918:0x1110, B:1920:0x1116, B:1924:0x1121, B:1927:0x112a, B:1934:0x116e, B:1935:0x1177, B:1936:0x1180, B:1937:0x118d, B:1938:0x1196), top: B:2335:0x0e31 }] */
    /* JADX WARN: Removed duplicated region for block: B:2082:0x13db A[Catch: Exception -> 0x18b7, TryCatch #4 {Exception -> 0x18b7, blocks: (B:1940:0x119e, B:2098:0x143d, B:2100:0x1444, B:2102:0x1452, B:2104:0x145b, B:2105:0x145f, B:2107:0x146a, B:2108:0x146e, B:2110:0x1476, B:2111:0x147a, B:2113:0x1482, B:2115:0x1490, B:2117:0x14a0, B:2119:0x14a6, B:2120:0x14aa, B:2122:0x14c1, B:2124:0x14c7, B:2125:0x14cb, B:2127:0x14e2, B:2129:0x14e8, B:2130:0x14ec, B:2132:0x14f6, B:2134:0x14fc, B:2135:0x1500, B:2137:0x150a, B:2139:0x1510, B:2140:0x1514, B:2142:0x1526, B:2144:0x1532, B:2146:0x1542, B:2148:0x1548, B:2149:0x154c, B:2151:0x1556, B:2153:0x155c, B:2154:0x1560, B:2156:0x156a, B:2158:0x1570, B:2159:0x1575, B:2161:0x1588, B:2163:0x158e, B:2164:0x1592, B:2166:0x159c, B:2168:0x15a2, B:2169:0x15a6, B:2171:0x15b0, B:2173:0x15b6, B:2174:0x15bb, B:2175:0x15f4, B:2176:0x15f9, B:2322:0x18af, B:2323:0x18b6, B:2317:0x188a, B:2318:0x1892, B:2189:0x1621, B:2191:0x1629, B:2193:0x1633, B:2195:0x163f, B:2197:0x164d, B:2198:0x1651, B:2200:0x1659, B:2201:0x165d, B:2203:0x1665, B:2204:0x1669, B:2206:0x1671, B:2207:0x1675, B:2209:0x1680, B:2210:0x1684, B:2212:0x168c, B:2213:0x1690, B:2215:0x1698, B:2216:0x169c, B:2224:0x16b2, B:2226:0x16b9, B:2228:0x16c3, B:2230:0x16c9, B:2236:0x16d6, B:2238:0x16dd, B:2240:0x16e7, B:2242:0x16ed, B:2243:0x16f2, B:2245:0x16f9, B:2247:0x16ff, B:2248:0x1703, B:2250:0x1709, B:2252:0x170f, B:2253:0x1713, B:2255:0x171b, B:2261:0x172c, B:2319:0x189a, B:2320:0x18a2, B:2262:0x1747, B:2266:0x175e, B:2321:0x18aa, B:2177:0x15fc, B:1944:0x11b0, B:1946:0x11c1, B:1948:0x11ca, B:1951:0x11d5, B:1953:0x11dc, B:1954:0x11e0, B:1959:0x11f1, B:1960:0x11f5, B:1962:0x11ff, B:1963:0x1203, B:1968:0x1211, B:1969:0x1215, B:1971:0x121d, B:1972:0x1221, B:1974:0x1229, B:1978:0x1235, B:2071:0x13a4, B:2092:0x1428, B:2073:0x13aa, B:1985:0x124a, B:1987:0x1252, B:1989:0x125f, B:1990:0x1262, B:1992:0x126f, B:1993:0x1272, B:1995:0x127a, B:1996:0x127e, B:1998:0x128b, B:1999:0x128e, B:2001:0x1296, B:2007:0x12a4, B:2012:0x12ae, B:2014:0x12b4, B:2015:0x12bd, B:2017:0x12cd, B:2019:0x12d1, B:2020:0x12d3, B:2041:0x1318, B:2042:0x131c, B:2044:0x1324, B:2045:0x1328, B:2047:0x132e, B:2049:0x1335, B:2051:0x133b, B:2057:0x1347, B:2060:0x1350, B:2062:0x1356, B:2074:0x13b7, B:2076:0x13c3, B:2077:0x13c7, B:2079:0x13cf, B:2080:0x13d3, B:2082:0x13db, B:2083:0x13df, B:2085:0x1408, B:2087:0x140f, B:2088:0x1413, B:2090:0x1419, B:2091:0x141d, B:2063:0x135b, B:2065:0x1361, B:2021:0x12d8, B:2023:0x12dc, B:2024:0x12df, B:2026:0x12e3, B:2027:0x12e6, B:2029:0x12ee, B:2031:0x12f4, B:2032:0x12f8, B:2033:0x1302, B:2036:0x130a, B:2034:0x1305, B:2068:0x1369, B:2097:0x1437, B:1772:0x0e36, B:1774:0x0e47, B:1775:0x0e4a, B:1780:0x0e55, B:1782:0x0e5d, B:1784:0x0e63, B:1786:0x0e6e, B:1788:0x0e74, B:1790:0x0e7a, B:1791:0x0e7e, B:1793:0x0e89, B:1794:0x0e8d, B:1796:0x0e95, B:1797:0x0e99, B:1799:0x0ea1, B:1801:0x0eb0, B:1803:0x0ec1, B:1805:0x0ec7, B:1806:0x0ecb, B:1808:0x0ee2, B:1810:0x0ee8, B:1811:0x0eec, B:1813:0x0f08, B:1815:0x0f0e, B:1816:0x0f12, B:1818:0x0f1f, B:1820:0x0f25, B:1821:0x0f29, B:1823:0x0f35, B:1825:0x0f3b, B:1826:0x0f3f, B:1828:0x0f55, B:1830:0x0f63, B:1832:0x0f78, B:1834:0x0f7e, B:1835:0x0f82, B:1837:0x0f8e, B:1839:0x0f94, B:1840:0x0f98, B:1842:0x0fa4, B:1844:0x0faa, B:1845:0x0faf, B:1847:0x0fc9, B:1849:0x0fcf, B:1850:0x0fd3, B:1852:0x0fdf, B:1854:0x0fe5, B:1855:0x0fe9, B:1857:0x0ff5, B:1859:0x0ffb, B:1860:0x1000, B:1861:0x1039, B:1931:0x1153, B:1932:0x115c, B:1933:0x1165, B:1873:0x105e, B:1875:0x1066, B:1877:0x1071, B:1879:0x107d, B:1881:0x108b, B:1882:0x108f, B:1884:0x1098, B:1885:0x109c, B:1888:0x10a3, B:1890:0x10aa, B:1892:0x10b4, B:1894:0x10ba, B:1900:0x10c7, B:1902:0x10ce, B:1904:0x10d8, B:1906:0x10de, B:1907:0x10e3, B:1909:0x10ea, B:1911:0x10f4, B:1912:0x10f8, B:1914:0x1100, B:1915:0x1104, B:1917:0x110c, B:1918:0x1110, B:1920:0x1116, B:1924:0x1121, B:1927:0x112a, B:1934:0x116e, B:1935:0x1177, B:1936:0x1180, B:1937:0x118d, B:1938:0x1196), top: B:2335:0x0e31 }] */
    /* JADX WARN: Removed duplicated region for block: B:2085:0x1408 A[Catch: Exception -> 0x18b7, TryCatch #4 {Exception -> 0x18b7, blocks: (B:1940:0x119e, B:2098:0x143d, B:2100:0x1444, B:2102:0x1452, B:2104:0x145b, B:2105:0x145f, B:2107:0x146a, B:2108:0x146e, B:2110:0x1476, B:2111:0x147a, B:2113:0x1482, B:2115:0x1490, B:2117:0x14a0, B:2119:0x14a6, B:2120:0x14aa, B:2122:0x14c1, B:2124:0x14c7, B:2125:0x14cb, B:2127:0x14e2, B:2129:0x14e8, B:2130:0x14ec, B:2132:0x14f6, B:2134:0x14fc, B:2135:0x1500, B:2137:0x150a, B:2139:0x1510, B:2140:0x1514, B:2142:0x1526, B:2144:0x1532, B:2146:0x1542, B:2148:0x1548, B:2149:0x154c, B:2151:0x1556, B:2153:0x155c, B:2154:0x1560, B:2156:0x156a, B:2158:0x1570, B:2159:0x1575, B:2161:0x1588, B:2163:0x158e, B:2164:0x1592, B:2166:0x159c, B:2168:0x15a2, B:2169:0x15a6, B:2171:0x15b0, B:2173:0x15b6, B:2174:0x15bb, B:2175:0x15f4, B:2176:0x15f9, B:2322:0x18af, B:2323:0x18b6, B:2317:0x188a, B:2318:0x1892, B:2189:0x1621, B:2191:0x1629, B:2193:0x1633, B:2195:0x163f, B:2197:0x164d, B:2198:0x1651, B:2200:0x1659, B:2201:0x165d, B:2203:0x1665, B:2204:0x1669, B:2206:0x1671, B:2207:0x1675, B:2209:0x1680, B:2210:0x1684, B:2212:0x168c, B:2213:0x1690, B:2215:0x1698, B:2216:0x169c, B:2224:0x16b2, B:2226:0x16b9, B:2228:0x16c3, B:2230:0x16c9, B:2236:0x16d6, B:2238:0x16dd, B:2240:0x16e7, B:2242:0x16ed, B:2243:0x16f2, B:2245:0x16f9, B:2247:0x16ff, B:2248:0x1703, B:2250:0x1709, B:2252:0x170f, B:2253:0x1713, B:2255:0x171b, B:2261:0x172c, B:2319:0x189a, B:2320:0x18a2, B:2262:0x1747, B:2266:0x175e, B:2321:0x18aa, B:2177:0x15fc, B:1944:0x11b0, B:1946:0x11c1, B:1948:0x11ca, B:1951:0x11d5, B:1953:0x11dc, B:1954:0x11e0, B:1959:0x11f1, B:1960:0x11f5, B:1962:0x11ff, B:1963:0x1203, B:1968:0x1211, B:1969:0x1215, B:1971:0x121d, B:1972:0x1221, B:1974:0x1229, B:1978:0x1235, B:2071:0x13a4, B:2092:0x1428, B:2073:0x13aa, B:1985:0x124a, B:1987:0x1252, B:1989:0x125f, B:1990:0x1262, B:1992:0x126f, B:1993:0x1272, B:1995:0x127a, B:1996:0x127e, B:1998:0x128b, B:1999:0x128e, B:2001:0x1296, B:2007:0x12a4, B:2012:0x12ae, B:2014:0x12b4, B:2015:0x12bd, B:2017:0x12cd, B:2019:0x12d1, B:2020:0x12d3, B:2041:0x1318, B:2042:0x131c, B:2044:0x1324, B:2045:0x1328, B:2047:0x132e, B:2049:0x1335, B:2051:0x133b, B:2057:0x1347, B:2060:0x1350, B:2062:0x1356, B:2074:0x13b7, B:2076:0x13c3, B:2077:0x13c7, B:2079:0x13cf, B:2080:0x13d3, B:2082:0x13db, B:2083:0x13df, B:2085:0x1408, B:2087:0x140f, B:2088:0x1413, B:2090:0x1419, B:2091:0x141d, B:2063:0x135b, B:2065:0x1361, B:2021:0x12d8, B:2023:0x12dc, B:2024:0x12df, B:2026:0x12e3, B:2027:0x12e6, B:2029:0x12ee, B:2031:0x12f4, B:2032:0x12f8, B:2033:0x1302, B:2036:0x130a, B:2034:0x1305, B:2068:0x1369, B:2097:0x1437, B:1772:0x0e36, B:1774:0x0e47, B:1775:0x0e4a, B:1780:0x0e55, B:1782:0x0e5d, B:1784:0x0e63, B:1786:0x0e6e, B:1788:0x0e74, B:1790:0x0e7a, B:1791:0x0e7e, B:1793:0x0e89, B:1794:0x0e8d, B:1796:0x0e95, B:1797:0x0e99, B:1799:0x0ea1, B:1801:0x0eb0, B:1803:0x0ec1, B:1805:0x0ec7, B:1806:0x0ecb, B:1808:0x0ee2, B:1810:0x0ee8, B:1811:0x0eec, B:1813:0x0f08, B:1815:0x0f0e, B:1816:0x0f12, B:1818:0x0f1f, B:1820:0x0f25, B:1821:0x0f29, B:1823:0x0f35, B:1825:0x0f3b, B:1826:0x0f3f, B:1828:0x0f55, B:1830:0x0f63, B:1832:0x0f78, B:1834:0x0f7e, B:1835:0x0f82, B:1837:0x0f8e, B:1839:0x0f94, B:1840:0x0f98, B:1842:0x0fa4, B:1844:0x0faa, B:1845:0x0faf, B:1847:0x0fc9, B:1849:0x0fcf, B:1850:0x0fd3, B:1852:0x0fdf, B:1854:0x0fe5, B:1855:0x0fe9, B:1857:0x0ff5, B:1859:0x0ffb, B:1860:0x1000, B:1861:0x1039, B:1931:0x1153, B:1932:0x115c, B:1933:0x1165, B:1873:0x105e, B:1875:0x1066, B:1877:0x1071, B:1879:0x107d, B:1881:0x108b, B:1882:0x108f, B:1884:0x1098, B:1885:0x109c, B:1888:0x10a3, B:1890:0x10aa, B:1892:0x10b4, B:1894:0x10ba, B:1900:0x10c7, B:1902:0x10ce, B:1904:0x10d8, B:1906:0x10de, B:1907:0x10e3, B:1909:0x10ea, B:1911:0x10f4, B:1912:0x10f8, B:1914:0x1100, B:1915:0x1104, B:1917:0x110c, B:1918:0x1110, B:1920:0x1116, B:1924:0x1121, B:1927:0x112a, B:1934:0x116e, B:1935:0x1177, B:1936:0x1180, B:1937:0x118d, B:1938:0x1196), top: B:2335:0x0e31 }] */
    /* JADX WARN: Removed duplicated region for block: B:2094:0x1431  */
    /* JADX WARN: Removed duplicated region for block: B:2095:0x1433  */
    /* JADX WARN: Removed duplicated region for block: B:2096:0x1435  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Message A05(C5QF c5qf, GTF gtf, C32423FJq c32423FJq, EnumC27841Bf enumC27841Bf, ImmutableList.Builder builder, AnonymousClass473 anonymousClass473) throws Exception {
        MontageMetadata montageMetadata;
        MontageAttributionData montageAttributionData;
        ArrayList arrayListA0t;
        Uri uriA04;
        Uri uriA042;
        Uri uriA043;
        Uri uriA044;
        short sA0q;
        short sA0q2;
        Attachment attachment;
        short sA0q3;
        short sA0E;
        short sA0F;
        short sA0q4;
        short sA0E2;
        short sA0F2;
        short sA0q5;
        short sA0E3;
        short sA0F3;
        short sA0F4;
        short sA0E4;
        boolean z;
        short sA0q6;
        short sA0q7;
        int iA08;
        String strA0i;
        String str;
        EnumC55022cq enumC55022cq;
        Uri uriA045;
        String strA0i2;
        Uri uriA046;
        String strA0i3;
        int iA082;
        String strA0Z;
        String strA00;
        Uri uriA047;
        Uri uriA048;
        Uri uriA049;
        Uri uriA0410;
        short sA0q8;
        short sA0q9;
        short sA0q10;
        short sA0E5;
        short sA0F5;
        short sA0q11;
        short sA0E6;
        short sA0F6;
        short sA0q12;
        short sA0E7;
        short sA0F7;
        short sA0F8;
        short sA0E8;
        short sA0q13;
        short sA0q14;
        short sA0F9;
        short sA0F10;
        short sA0F11;
        short sA0q15;
        short sA0q16;
        short sA0E9;
        short sA0q17;
        short sA0E10;
        short sA0E11;
        short sA0F12;
        short sA0q18;
        short sA0E12;
        short sA0q19;
        short sA0E13;
        C30662EZx c30662EZx;
        ImmutableList immutableListBuild;
        C30661EZw c30661EZw;
        InlineActivityInfo inlineActivityInfo;
        FJ4 fj4;
        int iA083;
        PicSquare picSquare;
        short sA0F13;
        String strA0i4;
        String str2;
        String str3;
        short sA0q20;
        boolean zEquals;
        boolean zEquals2;
        int iA05;
        int iA084;
        int iA085;
        C32421FJo c32421FJoA0C;
        String strA0i5;
        short sA0q21;
        short sA0E14;
        int iA086;
        ImmutableList immutableListBuild2;
        short sA0q22;
        short sA0q23;
        C31442Emh c31442Emh;
        short sA0E15;
        short sA0q24;
        short sA0q25;
        boolean z2;
        StoryBackgroundInfo storyBackgroundInfo;
        short sA0q26;
        C56592g5 c56592g5;
        short sA0E16;
        short s;
        short sA0q27;
        short sA0q28;
        String strA0C;
        short sA0F14;
        short s2;
        FJQ fjq;
        String strA0i6;
        short s3;
        Iterable iterableBuild;
        short sA0q29;
        short sA0E17;
        short sA0E18;
        int iA02;
        short sA0E19;
        Tree treeA0C;
        Tree treeA0C2;
        Tree treeA0C3;
        Iterable iterableBuild2;
        short sA0q30;
        Tree treeA0C4;
        Tree result;
        Tree treeA0C5;
        Tree treeA0C6;
        c5qf.A15 = C1C4.A01(builder);
        boolean z3 = false;
        FJJ fjj = new FJJ();
        int iA087 = c32423FJq.A08(62);
        if (iA087 != 0) {
            AbstractC165647oU.A1G(c32423FJq, fjj, iA087);
            if (EIF.A00(AbstractC165647oU.A0Z(c32423FJq, 26))) {
                z3 = true;
            }
        }
        boolean zA1S = AnonymousClass001.A1S(c32423FJq.A0D());
        int iA088 = c32423FJq.A08(58);
        if (iA088 != 0) {
            int iA07 = AbstractC165647oU.A07(c32423FJq, iA088);
            ByteBuffer byteBuffer = c32423FJq.A01;
            G6A g6a = new G6A();
            g6a.A0B = true;
            C32409FJc c32409FJc = new C32409FJc();
            int iA09 = C18N.A09(byteBuffer, iA07);
            if (4 >= byteBuffer.getShort(iA09) || (sA0q30 = ECJ.A0q(byteBuffer, iA09)) == 0) {
                c30662EZx = null;
            } else {
                C18Q.A0U(c32409FJc, byteBuffer, sA0q30, iA07);
                Object obj = HTY.A01;
                TreeBuilderJNI treeBuilderJNIA0T = ECF.A0T(C58482jf.A00(), C64Z.class, "TextFormatMetadata", 1530798005);
                treeBuilderJNIA0T.setString("color", AbstractC165647oU.A0Z(c32409FJc, 4));
                treeBuilderJNIA0T.setString("background_color", AbstractC165647oU.A0Z(c32409FJc, 6));
                treeBuilderJNIA0T.setString(AbstractC50862Ofx.A00(71), A09(c32409FJc));
                int iA06 = c32409FJc.A06();
                treeBuilderJNIA0T.setString(AbstractC50862Ofx.A00(72), iA06 != 0 ? C18O.A0i(c32409FJc, iA06) : null);
                C32410FJd c32410FJd = new C32410FJd();
                int iA072 = c32409FJc.A07();
                if (iA072 != 0) {
                    AbstractC165647oU.A1G(c32409FJc, c32410FJd, iA072);
                    treeA0C4 = ECH.A0C(ECF.A0T(C58482jf.A00(), C64Z.class, "Image", 1953763184), TraceFieldType.Uri, AbstractC165647oU.A0Z(c32410FJd, 4), 1953763184);
                } else {
                    treeA0C4 = null;
                }
                treeBuilderJNIA0T.setTree(AbstractC56223RyW.A00(98), treeA0C4);
                treeBuilderJNIA0T.setString("background_image_name", AbstractC165647oU.A0Z(c32409FJc, 14));
                treeBuilderJNIA0T.setString(AbstractC50862Ofx.A00(84), AbstractC165647oU.A0Z(c32409FJc, 18));
                C32411FJe c32411FJe = new C32411FJe();
                int iA089 = c32409FJc.A08(20);
                if (iA089 != 0) {
                    AbstractC165647oU.A1G(c32409FJc, c32411FJe, iA089);
                    C64Z c64zA0R = ECF.A0R(C58482jf.A00(), AbstractC56223RyW.A00(67), 1696781739);
                    ECF.A1O(c64zA0R, AbstractC165647oU.A0Z(c32411FJe, 4));
                    c64zA0R.setString("font_url", AbstractC165647oU.A0Z(c32411FJe, 6));
                    c64zA0R.setString("font_name", A09(c32411FJe));
                    int iA062 = c32411FJe.A06();
                    c64zA0R.setString("font_icon_url", iA062 != 0 ? C18O.A0i(c32411FJe, iA062) : null);
                    int iA073 = c32411FJe.A07();
                    c64zA0R.setString("font_postscript_name", iA073 != 0 ? C18O.A0i(c32411FJe, iA073) : null);
                    c64zA0R.A07("maximum_font_size", AbstractC165647oU.A06(c32411FJe, c32411FJe.A08(14)));
                    c64zA0R.A07("minimum_font_size", AbstractC165647oU.A06(c32411FJe, c32411FJe.A08(16)));
                    int iA0810 = c32411FJe.A08(18);
                    if (iA0810 != 0) {
                        A0G(c32411FJe, iA0810);
                        TreeBuilderJNI treeBuilderJNIA0T2 = ECF.A0T(C58482jf.A00(), C64Z.class, "TextWithEntities", 356273527);
                        C32412FJf c32412FJf = new C32412FJf();
                        int iA0811 = c32411FJe.A08(18);
                        if (iA0811 != 0) {
                            AbstractC165647oU.A1G(c32411FJe, c32412FJf, iA0811);
                        } else {
                            c32412FJf = null;
                        }
                        C24750yX.A0F(c32412FJf);
                        c64zA0R.setTree(AbstractC50862Ofx.A00(230), ECH.A0C(treeBuilderJNIA0T2, "text", AbstractC165647oU.A0Z(c32412FJf, 4), 356273527));
                    }
                    result = c64zA0R.getResult(C58462jc.class, 1696781739);
                } else {
                    result = null;
                }
                treeBuilderJNIA0T.setTree("inspirations_custom_font_object", result);
                treeBuilderJNIA0T.setString(AbstractC50862Ofx.A00(106), AbstractC165647oU.A0Z(c32409FJc, 22));
                C32413FJg c32413FJg = new C32413FJg();
                int iA0812 = c32409FJc.A08(24);
                if (iA0812 != 0) {
                    AbstractC165647oU.A1G(c32409FJc, c32413FJg, iA0812);
                    treeA0C5 = ECH.A0C(ECF.A0T(C58482jf.A00(), C64Z.class, "Image", -758954775), TraceFieldType.Uri, AbstractC165647oU.A0Z(c32413FJg, 4), -758954775);
                } else {
                    treeA0C5 = null;
                }
                treeBuilderJNIA0T.setTree("portrait_background_image", treeA0C5);
                C32414FJh c32414FJh = new C32414FJh();
                int iA0813 = c32409FJc.A08(26);
                if (iA0813 != 0) {
                    AbstractC165647oU.A1G(c32409FJc, c32414FJh, iA0813);
                    TreeBuilderJNI treeBuilderJNIA0T3 = ECF.A0T(C58482jf.A00(), C64Z.class, AbstractC56223RyW.A00(60), -1039116531);
                    ECF.A1O(treeBuilderJNIA0T3, AbstractC165647oU.A0Z(c32414FJh, 4));
                    treeBuilderJNIA0T3.setString("name", AbstractC165647oU.A0Z(c32414FJh, 6));
                    treeA0C6 = ECH.A0C(treeBuilderJNIA0T3, "animation_uri", A09(c32414FJh), -1039116531);
                } else {
                    treeA0C6 = null;
                }
                treeBuilderJNIA0T.setTree("portrait_keyframes_animation", treeA0C6);
                treeBuilderJNIA0T.setString(AbstractC50862Ofx.A00(124), AbstractC165647oU.A0Z(c32409FJc, 28));
                c30662EZx = (C30662EZx) treeBuilderJNIA0T.getResult(C30662EZx.class, 1530798005);
            }
            g6a.A01 = c30662EZx;
            int iA092 = C18N.A09(byteBuffer, iA07);
            if (6 >= byteBuffer.getShort(iA092) || (sA0E18 = A0E(byteBuffer, iA092)) == 0 || (iA02 = A02(byteBuffer, sA0E18, iA07)) == 0) {
                immutableListBuild = null;
            } else {
                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                for (int i = 0; i < iA02; i++) {
                    FJV fjv = new FJV();
                    int iA093 = C18N.A09(byteBuffer, iA07);
                    if (6 < byteBuffer.getShort(iA093) && (sA0E19 = A0E(byteBuffer, iA093)) != 0) {
                        C18Q.A0U(fjv, byteBuffer, ECK.A0A(byteBuffer, sA0E19, iA07) + 4, i * 4);
                        Object obj2 = HTY.A01;
                        TreeBuilderJNI treeBuilderJNIA0T4 = ECF.A0T(C58482jf.A00(), C64Z.class, "StoryAttachment", -978801287);
                        C32407FJa c32407FJa = new C32407FJa();
                        int iA052 = fjv.A05();
                        if (iA052 != 0) {
                            AbstractC165647oU.A1G(fjv, c32407FJa, iA052);
                            treeA0C = ECH.A0C(ECF.A0T(C58482jf.A00(), C64Z.class, "TextWithEntities", 35134020), "text", AbstractC165647oU.A0Y(c32407FJa), 35134020);
                        } else {
                            treeA0C = null;
                        }
                        treeBuilderJNIA0T4.setTree(AbstractC56223RyW.A00(47), treeA0C);
                        FJW fjw = new FJW();
                        int iA0814 = fjv.A08(6);
                        if (iA0814 != 0) {
                            AbstractC165647oU.A1G(fjv, fjw, iA0814);
                            treeA0C2 = ECH.A0C(ECF.A0T(C58482jf.A00(), C64Z.class, "TextWithEntities", -1247889134), "text", AbstractC165647oU.A0Y(fjw), -1247889134);
                        } else {
                            treeA0C2 = null;
                        }
                        treeBuilderJNIA0T4.setTree("description", treeA0C2);
                        FJY fjy = new FJY();
                        int iA04 = fjv.A04();
                        if (iA04 != 0) {
                            AbstractC165647oU.A1G(fjv, fjy, iA04);
                            treeA0C3 = ECH.A0C(ECF.A0T(C58482jf.A00(), C64Z.class, "TextWithEntities", 620886187), "text", AbstractC165647oU.A0Y(fjy), 620886187);
                        } else {
                            treeA0C3 = null;
                        }
                        treeBuilderJNIA0T4.setTree(Property.SYMBOL_Z_ORDER_SOURCE, treeA0C3);
                        FJZ fjz = new FJZ();
                        int iA063 = fjv.A06();
                        if (iA063 != 0) {
                            AbstractC165647oU.A1G(fjv, fjz, iA063);
                        } else {
                            fjz = null;
                        }
                        treeBuilderJNIA0T4.setTree("target", A04(fjz));
                        int iA074 = fjv.A07();
                        treeBuilderJNIA0T4.setString("url", iA074 != 0 ? C18O.A0i(fjv, iA074) : null);
                        FJX fjx = new FJX();
                        int iA0815 = fjv.A08(14);
                        if (iA0815 != 0) {
                            AbstractC165647oU.A1G(fjv, fjx, iA0815);
                        } else {
                            fjx = null;
                        }
                        treeBuilderJNIA0T4.setTree("media", A03(fjx));
                        int iA0816 = fjv.A08(16);
                        if (iA0816 == 0 || fjv.A0A(iA0816) <= 0) {
                            iterableBuild2 = null;
                        } else {
                            ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
                            int iA0817 = fjv.A08(16);
                            if (iA0817 != 0) {
                                int iA0A = fjv.A0A(iA0817);
                                for (int i2 = 0; i2 < iA0A; i2++) {
                                    C32415FJi c32415FJi = new C32415FJi();
                                    int iA0818 = fjv.A08(16);
                                    if (iA0818 != 0) {
                                        int iA01 = C18P.A01(fjv, iA0818, i2);
                                        ByteBuffer byteBuffer2 = fjv.A01;
                                        c32415FJi.A00 = iA01;
                                        c32415FJi.A01 = byteBuffer2;
                                        TreeBuilderJNI treeBuilderJNIA0T5 = ECF.A0T(C58482jf.A00(), C64Z.class, "ArticleContextActionLink", 1153377331);
                                        treeBuilderJNIA0T5.setString("integrity_context_identifier", AbstractC165647oU.A0Y(c32415FJi));
                                        treeBuilderJNIA0T5.setString("integrity_context_title", AbstractC165647oU.A0Z(c32415FJi, 6));
                                        builderA0x2.add((Object) ECH.A0C(treeBuilderJNIA0T5, "integrity_context_extra_data", A09(c32415FJi), 1153377331));
                                    }
                                }
                            }
                            iterableBuild2 = builderA0x2.build();
                        }
                        C24750yX.A0F(iterableBuild2);
                        treeBuilderJNIA0T4.setTreeList("action_links", iterableBuild2);
                        builderA0x.add((Object) treeBuilderJNIA0T4.getResult(C30663EZy.class, -978801287));
                    }
                }
                immutableListBuild = builderA0x.build();
            }
            g6a.A0A = immutableListBuild;
            FJR fjr = new FJR();
            int iA094 = C18N.A09(byteBuffer, iA07);
            if (14 >= byteBuffer.getShort(iA094) || (s3 = byteBuffer.getShort(iA094 + 14)) == 0) {
                c30661EZw = null;
            } else {
                C18Q.A0U(fjr, byteBuffer, s3, iA07);
                Object obj3 = HTY.A01;
                TreeBuilderJNI treeBuilderJNIA0T6 = ECF.A0T(C58482jf.A00(), C64Z.class, "TextWithEntities", -684097254);
                treeBuilderJNIA0T6.setString("text", AbstractC165647oU.A0Z(fjr, 6));
                Iterable iterableA08 = A08(fjr);
                C24750yX.A0F(iterableA08);
                treeBuilderJNIA0T6.setTreeList("ranges", iterableA08);
                int iA064 = fjr.A06();
                if (iA064 == 0 || fjr.A0A(iA064) <= 0) {
                    iterableBuild = null;
                } else {
                    ImmutableList.Builder builderA0x3 = AbstractC93734aB.A0x();
                    int iA065 = fjr.A06();
                    if (iA065 != 0) {
                        int iA0A2 = fjr.A0A(iA065);
                        for (int i3 = 0; i3 < iA0A2; i3++) {
                            int iA066 = fjr.A06();
                            if (iA066 != 0) {
                                int iA012 = C18P.A01(fjr, iA066, i3);
                                ByteBuffer byteBuffer3 = fjr.A01;
                                C64Z c64zA0R2 = ECF.A0R(C58482jf.A00(), AbstractC56223RyW.A00(53), 197574311);
                                int iA095 = C18N.A09(byteBuffer3, iA012);
                                c64zA0R2.A07("length", (6 >= byteBuffer3.getShort(iA095) || (sA0E17 = A0E(byteBuffer3, iA095)) == 0) ? 0 : ECJ.A02(byteBuffer3, sA0E17, iA012));
                                int iA096 = C18N.A09(byteBuffer3, iA012);
                                c64zA0R2.A07("offset", (4 >= byteBuffer3.getShort(iA096) || (sA0q29 = ECJ.A0q(byteBuffer3, iA096)) == 0) ? 0 : ECJ.A02(byteBuffer3, sA0q29, iA012));
                                builderA0x3.add((Object) c64zA0R2.getResult(C58462jc.class, 197574311));
                            }
                        }
                    }
                    iterableBuild = builderA0x3.build();
                }
                C24750yX.A0F(iterableBuild);
                treeBuilderJNIA0T6.setTreeList("aggregated_ranges", iterableBuild);
                Iterable iterableA07 = A07(fjr);
                C24750yX.A0F(iterableA07);
                treeBuilderJNIA0T6.setTreeList("image_ranges", iterableA07);
                c30661EZw = (C30661EZw) treeBuilderJNIA0T6.getResult(C30661EZw.class, -684097254);
            }
            g6a.A00 = c30661EZw;
            FJE fje = new FJE();
            int iA097 = C18N.A09(byteBuffer, iA07);
            if (16 >= byteBuffer.getShort(iA097) || (s2 = byteBuffer.getShort(iA097 + 16)) == 0) {
                inlineActivityInfo = null;
                g6a.A02 = inlineActivityInfo;
                fj4 = new FJ4();
                iA083 = c32423FJq.A08(6);
                if (iA083 == 0) {
                    AbstractC165647oU.A1G(c32423FJq, fj4, iA083);
                } else {
                    fj4 = null;
                }
                String strA0i7 = null;
                if (fj4 == null) {
                    FJ5 fj5 = new FJ5();
                    int iA067 = fj4.A06();
                    if (iA067 != 0) {
                        AbstractC165647oU.A1G(fj4, fj5, iA067);
                        picSquare = new PicSquare(new PicSquareUrlWithSize(AbstractC165647oU.A06(fj5, fj5.A04()), AbstractC70563Lw.A00(AbstractC165647oU.A0Y(fj5))));
                    } else {
                        picSquare = null;
                    }
                    G3E g3e = new G3E();
                    g3e.A01 = AbstractC70563Lw.A00(fj4 != null ? AbstractC165647oU.A0Y(fj4) : null);
                    g3e.A00 = picSquare;
                    g3e.A02 = AbstractC70563Lw.A01(fj4 != null ? A09(fj4) : null);
                    if (fj4 != null) {
                        int iA075 = fj4.A07();
                        strA0i7 = iA075 != 0 ? C18O.A0i(fj4, iA075) : null;
                    }
                    g3e.A03 = AbstractC70563Lw.A01(strA0i7);
                    g6a.A04 = new MontageActorInfo(g3e);
                    int iA098 = C18N.A09(byteBuffer, iA07);
                    short s4 = 12 < byteBuffer.getShort(iA098) ? byteBuffer.getShort(iA098 + 12) : (short) 0;
                    boolean z4 = false;
                    if (s4 != 0 && byteBuffer.get(s4 + iA07) != 0) {
                        z4 = true;
                    }
                    g6a.A0R = z4;
                    g6a.A0C = Float.valueOf(AbstractC165647oU.A03(c32423FJq, c32423FJq.A08(50)));
                    int iA0819 = c32423FJq.A08(8);
                    if (iA0819 != 0) {
                        A0G(c32423FJq, iA0819);
                    }
                    int iA0820 = c32423FJq.A08(52);
                    if (iA0820 != 0 && ECQ.A02(c32423FJq, iA0820) > 0) {
                        g6a.A0F = C18N.A0l(AbstractC165647oU.A06(c32423FJq, c32423FJq.A08(52)) * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
                    }
                    C273418w c273418wA01 = AbstractC29061Hl.A01(gtf.A00.A00.A00, anonymousClass473, 100791);
                    if (AbstractC165647oU.A1P(c32423FJq, 24)) {
                        G2O g2o = (G2O) C273418w.A0D(c273418wA01);
                        String strA0E = c32423FJq.A0E();
                        C06D.A02(strA0E);
                        C24750yX.A0C(strA0E);
                        boolean z5 = g2o.A02.contains(strA0E) ? false : true;
                        g6a.A0W = z5;
                        int iA0821 = c32423FJq.A08(38);
                        if (iA0821 != 0) {
                            A0H(c32423FJq, iA0821);
                            g6a.A0N = AbstractC165647oU.A0Z(c32423FJq, 38);
                        }
                        g6a.A0O = AbstractC165647oU.A1P(c32423FJq, 40);
                        g6a.A0Q = AbstractC165647oU.A1P(c32423FJq, 42);
                        g6a.A0P = AbstractC165647oU.A1P(c32423FJq, 32);
                        int iA0822 = c32423FJq.A08(30);
                        if (iA0822 != 0) {
                            A0H(c32423FJq, iA0822);
                            g6a.A0H = AbstractC165647oU.A0Z(c32423FJq, 30);
                        }
                        int iA0823 = c32423FJq.A08(48);
                        if (iA0823 != 0) {
                            A0H(c32423FJq, iA0823);
                            g6a.A0I = AbstractC165647oU.A0Z(c32423FJq, 48);
                        }
                        int iA099 = C18N.A09(byteBuffer, iA07);
                        if (10 >= byteBuffer.getShort(iA099) || (sA0F13 = byteBuffer.getShort(iA099 + 10)) == 0) {
                            int iA0910 = C18N.A09(byteBuffer, iA07);
                            if (8 < byteBuffer.getShort(iA0910) && (sA0F13 = A0F(byteBuffer, iA0910)) != 0) {
                                byteBuffer.getInt(sA0F13 + iA07);
                                ByteBuffer byteBuffer4 = null;
                                int iA0A3 = 0;
                                int iA0911 = C18N.A09(byteBuffer, iA07);
                                if (8 >= byteBuffer.getShort(iA0911) || (sA0F14 = A0F(byteBuffer, iA0911)) == 0) {
                                    z2 = false;
                                } else {
                                    iA0A3 = ECK.A0A(byteBuffer, sA0F14, iA07);
                                    byteBuffer4 = byteBuffer;
                                    z2 = true;
                                }
                                int iA0912 = C18N.A09(byteBuffer, iA07);
                                if (10 >= byteBuffer.getShort(iA0912) || (s = byteBuffer.getShort(iA0912 + 10)) == 0) {
                                    storyBackgroundInfo = null;
                                    if (z2) {
                                        int iA0913 = C18N.A09(byteBuffer4, iA0A3);
                                        if (4 < byteBuffer4.getShort(iA0913) && (sA0q26 = ECJ.A0q(byteBuffer4, iA0913)) != 0) {
                                            String strA0D = A0D(byteBuffer4, sA0q26, iA0A3);
                                            if (strA0D.length() != 0) {
                                                ImmutableList.Builder builder2 = ImmutableList.builder();
                                                FJS fjs = new FJS();
                                                int iA0914 = C18N.A09(byteBuffer4, iA0A3);
                                                if (6 >= byteBuffer4.getShort(iA0914) || (sA0E16 = A0E(byteBuffer4, iA0914)) == 0) {
                                                    c56592g5 = new C56592g5();
                                                    c56592g5.A00(ImmutableList.m411of((Object) strA0D));
                                                    storyBackgroundInfo = new StoryBackgroundInfo(c56592g5);
                                                } else {
                                                    C18Q.A0U(fjs, byteBuffer4, sA0E16, iA0A3);
                                                    int iA0824 = fjs.A08(6);
                                                    if (iA0824 != 0 && fjs.A0A(iA0824) > 0) {
                                                        int iA0825 = fjs.A08(6);
                                                        if (iA0825 != 0) {
                                                            int iA0A4 = fjs.A0A(iA0825);
                                                            for (int i4 = 0; i4 < iA0A4; i4++) {
                                                                FJT fjt = new FJT();
                                                                int iA0826 = fjs.A08(6);
                                                                if (iA0826 != 0) {
                                                                    int iA013 = C18P.A01(fjs, iA0826, i4);
                                                                    ByteBuffer byteBuffer5 = fjs.A01;
                                                                    fjt.A00 = iA013;
                                                                    fjt.A01 = byteBuffer5;
                                                                    int iA0827 = fjt.A08(4);
                                                                    if (iA0827 != 0) {
                                                                        A0H(fjt, iA0827);
                                                                        builder2.add((Object) AbstractC165647oU.A0Z(fjt, 4));
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        c56592g5 = new C56592g5();
                                                        c56592g5.A00(builder2.build());
                                                        String strAVe = GraphQLStringDefUtil.A00().AVe(AbstractC93724aA.A00(59), AbstractC40550JIr.A00[A00(fjs, 4)]);
                                                        if (strAVe == null) {
                                                            strAVe = "";
                                                        }
                                                        c56592g5.A01(strAVe);
                                                    }
                                                    storyBackgroundInfo = new StoryBackgroundInfo(c56592g5);
                                                }
                                            }
                                        }
                                    }
                                    g6a.A03 = storyBackgroundInfo;
                                } else {
                                    int iA0A5 = ECK.A0A(byteBuffer, s, iA07);
                                    int iA0915 = C18N.A09(byteBuffer, iA0A5);
                                    if (4 < byteBuffer.getShort(iA0915) && (sA0q27 = ECJ.A0q(byteBuffer, iA0915)) != 0 && A02(byteBuffer, sA0q27, iA0A5) >= 1) {
                                        FJU fju = new FJU();
                                        int iA0916 = C18N.A09(byteBuffer, iA0A5);
                                        if (4 < byteBuffer.getShort(iA0916) && (sA0q28 = ECJ.A0q(byteBuffer, iA0916)) != 0) {
                                            int iA0A6 = ECK.A0A(byteBuffer, sA0q28, iA0A5) + 4;
                                            fju.A00 = iA0A6 + byteBuffer.getInt(iA0A6);
                                            fju.A01 = byteBuffer;
                                            String strA0Z2 = AbstractC165647oU.A0Z(fju, 4);
                                            String strA0C2 = null;
                                            if (strA0Z2 != null) {
                                                Matcher matcher = AbstractC33513Fqs.A00.matcher(strA0Z2);
                                                if (matcher.matches()) {
                                                    strA0C2 = ECL.A0C(matcher);
                                                }
                                            }
                                            String strA0Z3 = AbstractC165647oU.A0Z(fju, 6);
                                            String strA0C3 = null;
                                            if (strA0Z3 != null) {
                                                Matcher matcher2 = AbstractC33513Fqs.A00.matcher(strA0Z3);
                                                if (matcher2.matches()) {
                                                    strA0C3 = ECL.A0C(matcher2);
                                                }
                                            }
                                            if (strA0C2 != null && strA0C3 != null) {
                                                ImmutableList immutableListM412of = ImmutableList.m412of((Object) strA0C2, (Object) strA0C3);
                                                C24750yX.A0C(immutableListM412of);
                                                c56592g5 = new C56592g5();
                                                c56592g5.A00 = immutableListM412of;
                                                c56592g5.A01("TOP_BOTTOM");
                                                String strA0Z4 = AbstractC165647oU.A0Z(fju, 8);
                                                if (strA0Z4 != null) {
                                                    Matcher matcher3 = AbstractC33513Fqs.A00.matcher(strA0Z4);
                                                    if (matcher3.matches() && (strA0C = ECL.A0C(matcher3)) != null) {
                                                        c56592g5.A02 = AbstractC70563Lw.A00(strA0C);
                                                    }
                                                }
                                            }
                                            storyBackgroundInfo = new StoryBackgroundInfo(c56592g5);
                                            g6a.A03 = storyBackgroundInfo;
                                        }
                                    }
                                }
                            }
                            C32408FJb c32408FJbA0D = c32423FJq.A0D();
                            if (c32408FJbA0D != null) {
                                int iA0828 = c32408FJbA0D.A08(16);
                                if (iA0828 != 0) {
                                    int iA076 = AbstractC165647oU.A07(c32408FJbA0D, iA0828);
                                    ByteBuffer byteBuffer6 = c32408FJbA0D.A01;
                                    C32418FJl c32418FJl = new C32418FJl();
                                    int iA0917 = C18N.A09(byteBuffer6, iA076);
                                    if (6 >= byteBuffer6.getShort(iA0917) || (sA0E15 = A0E(byteBuffer6, iA0917)) == 0) {
                                        c31442Emh = null;
                                    } else {
                                        C18Q.A0U(c32418FJl, byteBuffer6, sA0E15, iA076);
                                        ImmutableList.Builder builderA0x4 = AbstractC93734aB.A0x();
                                        int iA0918 = C18N.A09(byteBuffer6, iA076);
                                        if (4 < byteBuffer6.getShort(iA0918) && (sA0q24 = ECJ.A0q(byteBuffer6, iA0918)) != 0) {
                                            int iA022 = A02(byteBuffer6, sA0q24, iA076);
                                            for (int i5 = 0; i5 < iA022; i5++) {
                                                int iA0919 = C18N.A09(byteBuffer6, iA076);
                                                builderA0x4.add((Object) EnumHelper.A00(AbstractC57794SvG.A00[(4 >= byteBuffer6.getShort(iA0919) || (sA0q25 = ECJ.A0q(byteBuffer6, iA0919)) == 0) ? (byte) 0 : byteBuffer6.get(ECK.A0A(byteBuffer6, sA0q25, iA076) + 4 + i5)], SXO.A01));
                                            }
                                        }
                                        Object obj4 = HTY.A01;
                                        TreeBuilderJNI treeBuilderJNIA0T7 = ECF.A0T(C58482jf.A00(), C64Z.class, AbstractC56223RyW.A00(86), -750386191);
                                        treeBuilderJNIA0T7.setString("blur_title", AbstractC165647oU.A0Z(c32418FJl, 4));
                                        treeBuilderJNIA0T7.setString("uncover_media_link", AbstractC165647oU.A0Z(c32418FJl, 6));
                                        C64Z c64zA0R3 = ECF.A0R(C58482jf.A00(), AbstractC56223RyW.A00(85), -1378521345);
                                        c64zA0R3.setTree(AbstractC93724aA.A00(206), treeBuilderJNIA0T7.getResult(C58462jc.class, -750386191));
                                        c64zA0R3.A05(builderA0x4.build(), AnonymousClass000.A00(215));
                                        c31442Emh = (C31442Emh) c64zA0R3.getResult(C31442Emh.class, -1378521345);
                                    }
                                    g6a.A06 = c31442Emh;
                                }
                                int iA0829 = c32408FJbA0D.A08(14);
                                if (iA0829 != 0) {
                                    int iA077 = AbstractC165647oU.A07(c32408FJbA0D, iA0829);
                                    ByteBuffer byteBuffer7 = c32408FJbA0D.A01;
                                    int iA0920 = C18N.A09(byteBuffer7, iA077);
                                    if (4 < byteBuffer7.getShort(iA0920) && (sA0q23 = ECJ.A0q(byteBuffer7, iA0920)) != 0) {
                                        g6a.A0J = A0D(byteBuffer7, sA0q23, iA077);
                                    }
                                }
                                int iA0830 = c32423FJq.A08(66);
                                if (iA0830 != 0) {
                                    int iA078 = AbstractC165647oU.A07(c32423FJq, iA0830);
                                    ByteBuffer byteBuffer8 = c32423FJq.A01;
                                    int iA0921 = C18N.A09(byteBuffer8, iA078);
                                    if (4 < byteBuffer8.getShort(iA0921) && (sA0q22 = ECJ.A0q(byteBuffer8, iA0921)) != 0) {
                                        g6a.A0L = A0D(byteBuffer8, sA0q22, iA078);
                                    }
                                }
                            }
                            String str4 = "VIDEO";
                            String str5 = "TEXT";
                            if (z3) {
                                FJJ fjj2 = new FJJ();
                                int iA0831 = c32423FJq.A08(62);
                                if (iA0831 != 0) {
                                    AbstractC165647oU.A1G(c32423FJq, fjj2, iA0831);
                                } else {
                                    fjj2 = null;
                                }
                                C06D.A02(fjj2);
                                int iA0832 = fjj2.A08(24);
                                if (iA0832 != 0) {
                                    String strA0i8 = C18O.A0i(fjj2, iA0832);
                                    int iHashCode = strA0i8.hashCode();
                                    if (iHashCode == 1538141860) {
                                        zEquals = strA0i8.equals("MontageImage");
                                        if (zEquals) {
                                            str5 = "PHOTO";
                                        }
                                    } else if (iHashCode == 1550031300) {
                                        zEquals2 = strA0i8.equals("MontageVideo");
                                        if (zEquals2) {
                                            str5 = str4;
                                        }
                                    }
                                }
                                g6a.A0K = str5;
                                iA084 = c32423FJq.A08(34);
                                if (iA084 != 0 && c32423FJq.A0A(iA084) > 0) {
                                    ImmutableList.Builder builderA0x5 = AbstractC93734aB.A0x();
                                    iA086 = c32423FJq.A08(34);
                                    if (iA086 != 0) {
                                        int iA0A7 = c32423FJq.A0A(iA086);
                                        for (int i6 = 0; i6 < iA0A7; i6++) {
                                            int iA0833 = c32423FJq.A08(34);
                                            builderA0x5.add((Object) AbstractC30330EIm.A00[iA0833 != 0 ? c32423FJq.A01.get(c32423FJq.A09(iA0833) + i6) : (byte) 0]);
                                        }
                                    }
                                    immutableListBuild2 = builderA0x5.build();
                                    g6a.A08 = immutableListBuild2;
                                    if (immutableListBuild2 == null) {
                                        C2N6.A07(immutableListBuild2, "reshareIntents");
                                        throw C0RU.createAndThrow();
                                    }
                                }
                                ImmutableList.Builder builderA0x6 = AbstractC93734aB.A0x();
                                iA085 = c32423FJq.A08(46);
                                if (iA085 != 0) {
                                    int iA0A8 = c32423FJq.A0A(iA085);
                                    for (int i7 = 0; i7 < iA0A8; i7++) {
                                        int iA0834 = c32423FJq.A08(46);
                                        if (iA0834 != 0) {
                                            int iA014 = C18P.A01(c32423FJq, iA0834, i7);
                                            ByteBuffer byteBuffer9 = c32423FJq.A01;
                                            int iA0922 = C18N.A09(byteBuffer9, iA014);
                                            if (4 < byteBuffer9.getShort(iA0922) && (sA0q21 = ECJ.A0q(byteBuffer9, iA0922)) != 0) {
                                                String strA0D2 = A0D(byteBuffer9, sA0q21, iA014);
                                                int iA0923 = C18N.A09(byteBuffer9, iA014);
                                                float f = (6 >= byteBuffer9.getShort(iA0923) || (sA0E14 = A0E(byteBuffer9, iA0923)) == 0) ? 0.0f : byteBuffer9.getFloat(sA0E14 + iA014);
                                                MontageXRaySmartFeature montageXRaySmartFeature = new MontageXRaySmartFeature();
                                                C2N6.A07(strA0D2, "name");
                                                montageXRaySmartFeature.A01 = strA0D2;
                                                montageXRaySmartFeature.A00 = f;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                builderA0x6.add((Object) montageXRaySmartFeature);
                                            }
                                        }
                                    }
                                }
                                ImmutableList immutableListA01 = C1C4.A01(builderA0x6);
                                g6a.A07 = immutableListA01;
                                C2N6.A07(immutableListA01, C18M.A00(492));
                                c32421FJoA0C = c32423FJq.A0C();
                                if (c32421FJoA0C == null) {
                                    int iA0835 = c32421FJoA0C.A08(6);
                                    if (iA0835 != 0 && (strA0i5 = C18O.A0i(c32421FJoA0C, iA0835)) != null) {
                                        g6a.A0E = C18O.A0c(strA0i5);
                                    }
                                    g6a.A0V = c32421FJoA0C.A0D();
                                    g6a.A0D = Float.valueOf(AbstractC165647oU.A03(c32421FJoA0C, c32421FJoA0C.A08(18)));
                                    g6a.A0U = AbstractC165647oU.A1P(c32421FJoA0C, 20);
                                    g6a.A0X = AbstractC165647oU.A1P(c32421FJoA0C, 22);
                                } else {
                                    g6a.A0D = Float.valueOf(0.0f);
                                    g6a.A0X = true;
                                }
                                montageMetadata = new MontageMetadata(g6a);
                            } else if (zA1S) {
                                C32408FJb c32408FJbA0D2 = c32423FJq.A0D();
                                if (c32408FJbA0D2 != null && (iA05 = c32408FJbA0D2.A05()) != 0) {
                                    strA0i4 = C18O.A0i(c32408FJbA0D2, iA05);
                                    int iHashCode2 = strA0i4.hashCode();
                                    if (iHashCode2 == 77090322) {
                                        str3 = "Photo";
                                        zEquals = strA0i4.equals(str3);
                                        if (zEquals) {
                                        }
                                    } else if (iHashCode2 == 82650203) {
                                        str2 = "Video";
                                        zEquals2 = strA0i4.equals(str2);
                                        if (zEquals2) {
                                        }
                                    }
                                }
                                g6a.A0K = str5;
                                iA084 = c32423FJq.A08(34);
                                if (iA084 != 0) {
                                    ImmutableList.Builder builderA0x52 = AbstractC93734aB.A0x();
                                    iA086 = c32423FJq.A08(34);
                                    if (iA086 != 0) {
                                    }
                                    immutableListBuild2 = builderA0x52.build();
                                    g6a.A08 = immutableListBuild2;
                                    if (immutableListBuild2 == null) {
                                    }
                                }
                                ImmutableList.Builder builderA0x62 = AbstractC93734aB.A0x();
                                iA085 = c32423FJq.A08(46);
                                if (iA085 != 0) {
                                }
                                ImmutableList immutableListA012 = C1C4.A01(builderA0x62);
                                g6a.A07 = immutableListA012;
                                C2N6.A07(immutableListA012, C18M.A00(492));
                                c32421FJoA0C = c32423FJq.A0C();
                                if (c32421FJoA0C == null) {
                                }
                                montageMetadata = new MontageMetadata(g6a);
                            } else {
                                int iA0836 = c32423FJq.A08(22);
                                if (iA0836 != 0) {
                                    int iA079 = AbstractC165647oU.A07(c32423FJq, iA0836);
                                    ByteBuffer byteBuffer10 = c32423FJq.A01;
                                    int iA0924 = C18N.A09(byteBuffer10, iA079);
                                    if (4 < byteBuffer10.getShort(iA0924) && (sA0q20 = ECJ.A0q(byteBuffer10, iA0924)) != 0) {
                                        ECQ.A03(byteBuffer10, sA0q20 + iA079);
                                        str4 = "STICKER";
                                        str5 = str4;
                                        g6a.A0K = str5;
                                        iA084 = c32423FJq.A08(34);
                                        if (iA084 != 0) {
                                        }
                                        ImmutableList.Builder builderA0x622 = AbstractC93734aB.A0x();
                                        iA085 = c32423FJq.A08(46);
                                        if (iA085 != 0) {
                                        }
                                        ImmutableList immutableListA0122 = C1C4.A01(builderA0x622);
                                        g6a.A07 = immutableListA0122;
                                        C2N6.A07(immutableListA0122, C18M.A00(492));
                                        c32421FJoA0C = c32423FJq.A0C();
                                        if (c32421FJoA0C == null) {
                                        }
                                        montageMetadata = new MontageMetadata(g6a);
                                    }
                                }
                                FJC fjc = new FJC();
                                int iA0837 = c32423FJq.A08(56);
                                if (iA0837 != 0) {
                                    AbstractC165647oU.A1G(c32423FJq, fjc, iA0837);
                                    int iA053 = fjc.A05();
                                    if (iA053 != 0) {
                                        strA0i4 = C18O.A0i(fjc, iA053);
                                        int iHashCode3 = strA0i4.hashCode();
                                        if (iHashCode3 != -1142294092) {
                                            if (iHashCode3 == -1130404652) {
                                                str2 = "MessageVideo";
                                                zEquals2 = strA0i4.equals(str2);
                                                if (zEquals2) {
                                                }
                                            } else if (iHashCode3 == -702610223) {
                                                str3 = "MessageAnimatedImage";
                                                zEquals = strA0i4.equals(str3);
                                                if (zEquals) {
                                                }
                                            }
                                        } else if (strA0i4.equals("MessageImage")) {
                                        }
                                    }
                                }
                                g6a.A0K = str5;
                                iA084 = c32423FJq.A08(34);
                                if (iA084 != 0) {
                                }
                                ImmutableList.Builder builderA0x6222 = AbstractC93734aB.A0x();
                                iA085 = c32423FJq.A08(46);
                                if (iA085 != 0) {
                                }
                                ImmutableList immutableListA01222 = C1C4.A01(builderA0x6222);
                                g6a.A07 = immutableListA01222;
                                C2N6.A07(immutableListA01222, C18M.A00(492));
                                c32421FJoA0C = c32423FJq.A0C();
                                if (c32421FJoA0C == null) {
                                }
                                montageMetadata = new MontageMetadata(g6a);
                            }
                        }
                    }
                }
            } else {
                C18Q.A0U(fje, byteBuffer, s2, iA07);
                FJP fjp = null;
                String strA0Y = null;
                int iA054 = fje.A05();
                if (iA054 != 0 && fje.A0A(iA054) > 0) {
                    FJK fjk = new FJK();
                    int iA055 = fje.A05();
                    if (iA055 != 0) {
                        int iA0925 = fje.A09(iA055);
                        int i8 = iA0925 + fje.A01.getInt(iA0925);
                        ByteBuffer byteBuffer11 = fje.A01;
                        fjk.A00 = i8;
                        fjk.A01 = byteBuffer11;
                        FJN fjn = new FJN();
                        int iA042 = fjk.A04();
                        if (iA042 != 0) {
                            AbstractC165647oU.A1G(fjk, fjn, iA042);
                            int iA0838 = fjn.A08(6);
                            if (iA0838 != 0) {
                                A0H(fjn, iA0838);
                                G3D g3d = new G3D();
                                FJL fjl = new FJL();
                                int iA0839 = fjk.A08(6);
                                if (iA0839 != 0) {
                                    AbstractC165647oU.A1G(fjk, fjl, iA0839);
                                    int iA056 = fjl.A05();
                                    if (iA056 != 0) {
                                        A0H(fjl, iA056);
                                        g3d.A01 = AbstractC165647oU.A0Z(fjl, 6);
                                        g3d.A02 = A09(fjl);
                                        FJM fjm = new FJM();
                                        int iA068 = fjl.A06();
                                        if (iA068 != 0) {
                                            AbstractC165647oU.A1G(fjl, fjm, iA068);
                                            strA0Y = AbstractC165647oU.A0Y(fjm);
                                        }
                                        g3d.A03 = strA0Y;
                                        FJO fjo = new FJO();
                                        int iA069 = fjk.A06();
                                        if (iA069 != 0) {
                                            AbstractC165647oU.A1G(fjk, fjo, iA069);
                                            FJP fjp2 = new FJP();
                                            int iA057 = fjo.A05();
                                            if (iA057 != 0) {
                                                AbstractC165647oU.A1G(fjo, fjp2, iA057);
                                                g3d.A00 = AbstractC165647oU.A0Y(fjp2);
                                            }
                                        }
                                    } else {
                                        FJO fjo2 = new FJO();
                                        int iA0610 = fjk.A06();
                                        if (iA0610 != 0) {
                                            AbstractC165647oU.A1G(fjk, fjo2, iA0610);
                                            fjq = new FJQ();
                                            int iA0840 = fjo2.A08(6);
                                            if (iA0840 != 0) {
                                                AbstractC165647oU.A1G(fjo2, fjq, iA0840);
                                            } else {
                                                fjq = null;
                                            }
                                        } else {
                                            fjq = null;
                                        }
                                        FJO fjo3 = new FJO();
                                        int iA0611 = fjk.A06();
                                        if (iA0611 != 0) {
                                            AbstractC165647oU.A1G(fjk, fjo3, iA0611);
                                            fjp = new FJP();
                                            int iA058 = fjo3.A05();
                                            if (iA058 != 0) {
                                                AbstractC165647oU.A1G(fjo3, fjp, iA058);
                                            } else {
                                                fjp = null;
                                            }
                                        }
                                        if (fjq != null) {
                                            int iA059 = fjq.A05();
                                            strA0i6 = iA059 != 0 ? C18O.A0i(fjq, iA059) : null;
                                            g3d.A03 = strA0i6;
                                        } else if (fjp != null) {
                                            int iA0510 = fjp.A05();
                                            if (iA0510 != 0) {
                                                strA0i6 = C18O.A0i(fjp, iA0510);
                                            }
                                            g3d.A03 = strA0i6;
                                        }
                                    }
                                    inlineActivityInfo = new InlineActivityInfo();
                                    inlineActivityInfo.A00 = g3d.A00;
                                    inlineActivityInfo.A01 = g3d.A01;
                                    inlineActivityInfo.A02 = g3d.A02;
                                    inlineActivityInfo.A03 = g3d.A03;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                }
                            }
                            g6a.A02 = inlineActivityInfo;
                            fj4 = new FJ4();
                            iA083 = c32423FJq.A08(6);
                            if (iA083 == 0) {
                            }
                            String strA0i72 = null;
                            if (fj4 == null) {
                            }
                        }
                    }
                }
            }
        } else {
            montageMetadata = null;
        }
        c5qf.A0X = montageMetadata;
        int iA0841 = c32423FJq.A08(28);
        if (iA0841 != 0) {
            int iA0710 = AbstractC165647oU.A07(c32423FJq, iA0841);
            ByteBuffer byteBuffer12 = c32423FJq.A01;
            ImmutableList.Builder builderA0x7 = AbstractC93734aB.A0x();
            int iA0926 = C18N.A09(byteBuffer12, iA0710);
            if (6 < byteBuffer12.getShort(iA0926) && (sA0E10 = A0E(byteBuffer12, iA0926)) != 0) {
                int iA023 = A02(byteBuffer12, sA0E10, iA0710);
                for (int i9 = 0; i9 < iA023; i9++) {
                    int iA0927 = C18N.A09(byteBuffer12, iA0710);
                    if (6 >= byteBuffer12.getShort(iA0927) || (sA0E11 = A0E(byteBuffer12, iA0927)) == 0) {
                        throw new NullPointerException();
                    }
                    int iA015 = A01(sA0E11, byteBuffer12, iA0710, i9);
                    int iA0928 = C18N.A09(byteBuffer12, iA015);
                    if (8 < byteBuffer12.getShort(iA0928) && (sA0F12 = A0F(byteBuffer12, iA0928)) != 0) {
                        int iA0A9 = ECK.A0A(byteBuffer12, sA0F12, iA015);
                        int iA0929 = C18N.A09(byteBuffer12, iA0A9);
                        String strA0D3 = (6 >= byteBuffer12.getShort(iA0929) || (sA0E13 = A0E(byteBuffer12, iA0929)) == 0) ? null : A0D(byteBuffer12, sA0E13, iA0A9);
                        int iA0930 = C18N.A09(byteBuffer12, iA0A9);
                        Entity entity = new Entity(AbstractC70563Lw.A00((4 >= byteBuffer12.getShort(iA0930) || (sA0q19 = ECJ.A0q(byteBuffer12, iA0930)) == 0) ? null : A0D(byteBuffer12, sA0q19, iA0A9)), strA0D3);
                        int iA0931 = C18N.A09(byteBuffer12, iA015);
                        int iA024 = (6 >= byteBuffer12.getShort(iA0931) || (sA0E12 = A0E(byteBuffer12, iA0931)) == 0) ? 0 : ECJ.A02(byteBuffer12, sA0E12, iA015);
                        int iA0932 = C18N.A09(byteBuffer12, iA015);
                        builderA0x7.add((Object) new EntityAtRange(entity, iA024, (4 >= byteBuffer12.getShort(iA0932) || (sA0q18 = ECJ.A0q(byteBuffer12, iA0932)) == 0) ? 0 : ECJ.A02(byteBuffer12, sA0q18, iA015)));
                    }
                }
            }
            ImmutableList immutableListBuild3 = builderA0x7.build();
            ImmutableList.Builder builderA0x8 = AbstractC93734aB.A0x();
            int iA0933 = C18N.A09(byteBuffer12, iA0710);
            if (8 < byteBuffer12.getShort(iA0933) && (sA0F9 = A0F(byteBuffer12, iA0933)) != 0) {
                int iA025 = A02(byteBuffer12, sA0F9, iA0710);
                for (int i10 = 0; i10 < iA025; i10++) {
                    int iA0934 = C18N.A09(byteBuffer12, iA0710);
                    if (8 >= byteBuffer12.getShort(iA0934) || (sA0F10 = A0F(byteBuffer12, iA0934)) == 0) {
                        throw new NullPointerException();
                    }
                    int iA016 = A01(sA0F10, byteBuffer12, iA0710, i10);
                    int iA0935 = C18N.A09(byteBuffer12, iA016);
                    if (8 < byteBuffer12.getShort(iA0935) && (sA0F11 = A0F(byteBuffer12, iA0935)) != 0) {
                        int iA0A10 = ECK.A0A(byteBuffer12, sA0F11, iA016);
                        int iA0936 = C18N.A09(byteBuffer12, iA0A10);
                        if (4 < byteBuffer12.getShort(iA0936) && (sA0q15 = ECJ.A0q(byteBuffer12, iA0936)) != 0) {
                            int iA0A11 = ECK.A0A(byteBuffer12, sA0q15, iA0A10);
                            int iA0937 = C18N.A09(byteBuffer12, iA0A11);
                            EntityWithImage entityWithImage = new EntityWithImage(new Image((4 >= byteBuffer12.getShort(iA0937) || (sA0q17 = ECJ.A0q(byteBuffer12, iA0937)) == 0) ? null : A0D(byteBuffer12, sA0q17, iA0A11)));
                            int iA0938 = C18N.A09(byteBuffer12, iA016);
                            int iA026 = (6 >= byteBuffer12.getShort(iA0938) || (sA0E9 = A0E(byteBuffer12, iA0938)) == 0) ? 0 : ECJ.A02(byteBuffer12, sA0E9, iA016);
                            int iA0939 = C18N.A09(byteBuffer12, iA016);
                            builderA0x8.add((Object) new ImageAtRange(entityWithImage, iA026, (4 >= byteBuffer12.getShort(iA0939) || (sA0q16 = ECJ.A0q(byteBuffer12, iA0939)) == 0) ? 0 : ECJ.A02(byteBuffer12, sA0q16, iA016)));
                        }
                    }
                }
            }
            ImmutableList immutableListBuild4 = builderA0x8.build();
            int iA0940 = C18N.A09(byteBuffer12, iA0710);
            montageAttributionData = new MontageAttributionData(immutableListBuild4, immutableListBuild3, (4 >= byteBuffer12.getShort(iA0940) || (sA0q14 = ECJ.A0q(byteBuffer12, iA0940)) == 0) ? null : A0D(byteBuffer12, sA0q14, iA0710));
        } else {
            montageAttributionData = null;
        }
        c5qf.A0W = montageAttributionData;
        int iA0842 = c32423FJq.A08(22);
        if (iA0842 != 0) {
            int iA0711 = AbstractC165647oU.A07(c32423FJq, iA0842);
            ByteBuffer byteBuffer13 = c32423FJq.A01;
            int iA0941 = C18N.A09(byteBuffer13, iA0711);
            c5qf.A1w = (4 >= byteBuffer13.getShort(iA0941) || (sA0q13 = ECJ.A0q(byteBuffer13, iA0941)) == 0) ? null : ECQ.A03(byteBuffer13, sA0q13 + iA0711);
        }
        try {
            if (z3) {
                arrayListA0t = AnonymousClass001.A0t();
                FJJ fjj3 = new FJJ();
                int iA0843 = c32423FJq.A08(62);
                if (iA0843 != 0) {
                    AbstractC165647oU.A1G(c32423FJq, fjj3, iA0843);
                } else {
                    fjj3 = null;
                }
                if (c32423FJq.A0E() != null && fjj3 != null) {
                    int iA0844 = fjj3.A08(24);
                    if (iA0844 == 0 || C18O.A0i(fjj3, iA0844) == null) {
                        throw AnonymousClass001.A0O();
                    }
                    String strA0E2 = c32423FJq.A0E();
                    int iA0845 = fjj3.A08(4);
                    if (iA0845 == 0 || C18O.A0i(fjj3, iA0845) == null) {
                        C18960nH.A0E(A05, "GraphQL montage story media id is null.");
                    } else {
                        int iA0846 = fjj3.A08(4);
                        C54982cl c54982cl = new C54982cl(iA0846 != 0 ? C18O.A0i(fjj3, iA0846) : null, strA0E2);
                        int iA0847 = fjj3.A08(4);
                        c54982cl.A0G = iA0847 != 0 ? C18O.A0i(fjj3, iA0847) : null;
                        int iA0848 = fjj3.A08(24);
                        String strA0i9 = iA0848 != 0 ? C18O.A0i(fjj3, iA0848) : "";
                        if (strA0i9.equals("MontageImage")) {
                            c54982cl.A0K = "image/jpeg";
                            G0S g0s = new G0S();
                            int iA0612 = fjj3.A06();
                            if (iA0612 == 0) {
                                throw new C36179HHs("null_data");
                            }
                            int iA0712 = AbstractC165647oU.A07(fjj3, iA0612);
                            ByteBuffer byteBuffer14 = fjj3.A01;
                            int iA0942 = C18N.A09(byteBuffer14, iA0712);
                            Integer numValueOf = Integer.valueOf((6 >= byteBuffer14.getShort(iA0942) || (sA0E4 = A0E(byteBuffer14, iA0942)) == 0) ? 0 : ECJ.A02(byteBuffer14, sA0E4, iA0712));
                            FhO.A00(numValueOf);
                            int iIntValue = numValueOf.intValue();
                            int iA0943 = C18N.A09(byteBuffer14, iA0712);
                            Integer numValueOf2 = Integer.valueOf((8 >= byteBuffer14.getShort(iA0943) || (sA0F4 = A0F(byteBuffer14, iA0943)) == 0) ? 0 : ECJ.A02(byteBuffer14, sA0F4, iA0712));
                            FhO.A00(numValueOf2);
                            int iIntValue2 = numValueOf2.intValue();
                            C2d6 c2d6 = C2d6.A02;
                            G2J g2j = new G2J();
                            int iA0944 = C18N.A09(byteBuffer14, iA0712);
                            g2j.A00 = (8 >= byteBuffer14.getShort(iA0944) || (sA0F3 = A0F(byteBuffer14, iA0944)) == 0) ? 0 : ECJ.A02(byteBuffer14, sA0F3, iA0712);
                            int iA0945 = C18N.A09(byteBuffer14, iA0712);
                            g2j.A01 = (6 >= byteBuffer14.getShort(iA0945) || (sA0E3 = A0E(byteBuffer14, iA0945)) == 0) ? 0 : ECJ.A02(byteBuffer14, sA0E3, iA0712);
                            int iA0946 = C18N.A09(byteBuffer14, iA0712);
                            g2j.A02 = AbstractC70563Lw.A00((4 >= byteBuffer14.getShort(iA0946) || (sA0q5 = ECJ.A0q(byteBuffer14, iA0946)) == 0) ? null : A0D(byteBuffer14, sA0q5, iA0712));
                            ImageUrl imageUrl = new ImageUrl(g2j);
                            Map map = g0s.A01;
                            map.put(c2d6, imageUrl);
                            int iA0849 = fjj3.A08(6);
                            if (iA0849 == 0) {
                                throw new C36179HHs("null_data");
                            }
                            int iA0713 = AbstractC165647oU.A07(fjj3, iA0849);
                            ByteBuffer byteBuffer15 = fjj3.A01;
                            int iA0850 = fjj3.A08(8);
                            if (iA0850 == 0) {
                                throw new C36179HHs("null_data");
                            }
                            int iA0714 = AbstractC165647oU.A07(fjj3, iA0850);
                            ByteBuffer byteBuffer16 = fjj3.A01;
                            G2J g2j2 = new G2J();
                            int iA0947 = C18N.A09(byteBuffer15, iA0713);
                            g2j2.A00 = (8 >= byteBuffer15.getShort(iA0947) || (sA0F2 = A0F(byteBuffer15, iA0947)) == 0) ? 0 : ECJ.A02(byteBuffer15, sA0F2, iA0713);
                            int iA0948 = C18N.A09(byteBuffer15, iA0713);
                            g2j2.A01 = (6 >= byteBuffer15.getShort(iA0948) || (sA0E2 = A0E(byteBuffer15, iA0948)) == 0) ? 0 : ECJ.A02(byteBuffer15, sA0E2, iA0713);
                            int iA0949 = C18N.A09(byteBuffer15, iA0713);
                            g2j2.A02 = AbstractC70563Lw.A00((4 >= byteBuffer15.getShort(iA0949) || (sA0q4 = ECJ.A0q(byteBuffer15, iA0949)) == 0) ? null : ECQ.A03(byteBuffer15, sA0q4 + iA0713));
                            ImageUrl imageUrl2 = new ImageUrl(g2j2);
                            G2J g2j3 = new G2J();
                            int iA0950 = C18N.A09(byteBuffer16, iA0714);
                            g2j3.A00 = (8 >= byteBuffer16.getShort(iA0950) || (sA0F = A0F(byteBuffer16, iA0950)) == 0) ? 0 : ECJ.A02(byteBuffer16, sA0F, iA0714);
                            int iA0951 = C18N.A09(byteBuffer16, iA0714);
                            g2j3.A01 = (6 >= byteBuffer16.getShort(iA0951) || (sA0E = A0E(byteBuffer16, iA0951)) == 0) ? 0 : ECJ.A02(byteBuffer16, sA0E, iA0714);
                            int iA0952 = C18N.A09(byteBuffer16, iA0714);
                            g2j3.A02 = AbstractC70563Lw.A00((4 >= byteBuffer16.getShort(iA0952) || (sA0q3 = ECJ.A0q(byteBuffer16, iA0952)) == 0) ? null : ECQ.A03(byteBuffer16, sA0q3 + iA0714));
                            ImageUrl imageUrl3 = new ImageUrl(g2j3);
                            map.put(C2d6.A05, imageUrl2);
                            map.put(C2d6.A04, imageUrl2);
                            map.put(C2d6.A03, imageUrl3);
                            map.put(C2d6.A01, imageUrl2);
                            c54982cl.A07 = new ImageData(new AttachmentImageMap(g0s), null, C2d9.NONQUICKCAM, null, null, iIntValue, iIntValue2, false);
                        } else if (strA0i9.equals("MontageVideo")) {
                            c54982cl.A0K = "video/mp4";
                            int iA0851 = fjj3.A08(6);
                            if (iA0851 == 0) {
                                throw new C36179HHs("null_data");
                            }
                            int iA0715 = AbstractC165647oU.A07(fjj3, iA0851);
                            ByteBuffer byteBuffer17 = fjj3.A01;
                            int iA043 = fjj3.A04();
                            if (iA043 == 0) {
                                throw new C36179HHs("null_data");
                            }
                            int iA0716 = AbstractC165647oU.A07(fjj3, iA043);
                            ByteBuffer byteBuffer18 = fjj3.A01;
                            int iA0852 = fjj3.A08(14);
                            String strA0i10 = iA0852 != 0 ? C18O.A0i(fjj3, iA0852) : null;
                            FhO.A00(strA0i10);
                            int iA0717 = fjj3.A07();
                            int iA027 = (iA0717 != 0 ? ECQ.A02(fjj3, iA0717) : 0) / SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                            try {
                                uriA04 = C0C4.A04(strA0i10);
                            } catch (SecurityException | UnsupportedOperationException unused) {
                                uriA04 = null;
                            }
                            int iA0953 = C18N.A09(byteBuffer17, iA0715);
                            String strA03 = (4 >= byteBuffer17.getShort(iA0953) || (sA0q2 = ECJ.A0q(byteBuffer17, iA0953)) == 0) ? null : ECQ.A03(byteBuffer17, sA0q2 + iA0715);
                            String strA032 = "";
                            if (strA03 == null) {
                                strA03 = "";
                            }
                            try {
                                uriA042 = C0C4.A04(strA03);
                            } catch (SecurityException | UnsupportedOperationException unused2) {
                                uriA042 = null;
                            }
                            int iA0954 = C18N.A09(byteBuffer18, iA0716);
                            if (4 < byteBuffer18.getShort(iA0954) && (sA0q = ECJ.A0q(byteBuffer18, iA0954)) != 0) {
                                strA032 = ECQ.A03(byteBuffer18, sA0q + iA0716);
                            }
                            try {
                                uriA043 = C0C4.A04(strA032);
                            } catch (SecurityException | UnsupportedOperationException unused3) {
                                uriA043 = null;
                            }
                            EnumC55022cq enumC55022cq2 = EnumC55022cq.VIDEO_ATTACHMENT;
                            int iA0853 = fjj3.A08(16);
                            int iA028 = iA0853 != 0 ? ECQ.A02(fjj3, iA0853) : 0;
                            int iA0854 = fjj3.A08(18);
                            int iA029 = iA0854 != 0 ? ECQ.A02(fjj3, iA0854) : 0;
                            int iA0855 = fjj3.A08(20);
                            int iA0210 = iA0855 != 0 ? ECQ.A02(fjj3, iA0855) : 0;
                            int iA0856 = fjj3.A08(22);
                            if (iA0856 != 0) {
                                try {
                                    uriA044 = C0C4.A04(C18O.A0i(fjj3, iA0856));
                                } catch (SecurityException | UnsupportedOperationException unused4) {
                                    uriA044 = null;
                                }
                            } else {
                                uriA044 = null;
                            }
                            VideoData videoData = new VideoData(uriA04, uriA042, enumC55022cq2, null, 720, 1280, 0, iA027, 0);
                            videoData.A0A = uriA043;
                            videoData.A01 = iA028;
                            videoData.A04 = iA029;
                            videoData.A00 = iA0210;
                            videoData.A09 = uriA044;
                            c54982cl.A08 = videoData;
                        } else {
                            C18960nH.A0N(A05, "Failed to support montage story media of type %s", strA0i9);
                        }
                        attachment = new Attachment(c54982cl);
                        arrayListA0t.add(attachment);
                    }
                }
            } else if (zA1S) {
                arrayListA0t = AnonymousClass001.A0t();
                C32408FJb c32408FJbA0D3 = c32423FJq.A0D();
                if (c32423FJq.A0E() != null && c32408FJbA0D3 != null) {
                    int iA0857 = c32408FJbA0D3.A08(4);
                    if (iA0857 == 0) {
                        throw AnonymousClass001.A0O();
                    }
                    A0H(c32408FJbA0D3, iA0857);
                    String strA0E3 = c32423FJq.A0E();
                    int iA0858 = c32408FJbA0D3.A08(6);
                    if (iA0858 != 0) {
                        A0H(c32408FJbA0D3, iA0858);
                        int iA0859 = c32408FJbA0D3.A08(6);
                        C54982cl c54982cl2 = new C54982cl(iA0859 != 0 ? C18O.A0i(c32408FJbA0D3, iA0859) : null, strA0E3);
                        int iA0860 = c32408FJbA0D3.A08(6);
                        c54982cl2.A0G = iA0860 != 0 ? C18O.A0i(c32408FJbA0D3, iA0860) : null;
                        int iA0861 = c32408FJbA0D3.A08(4);
                        String strA0i11 = iA0861 != 0 ? C18O.A0i(c32408FJbA0D3, iA0861) : "";
                        if (strA0i11.equals("Photo")) {
                            c54982cl2.A0K = "image/jpeg";
                            HashMap mapA0w = AnonymousClass001.A0w();
                            int iA0718 = c32408FJbA0D3.A07();
                            if (iA0718 == 0) {
                                throw new C36179HHs("null_data");
                            }
                            int iA0719 = AbstractC165647oU.A07(c32408FJbA0D3, iA0718);
                            ByteBuffer byteBuffer19 = c32408FJbA0D3.A01;
                            int iA0955 = C18N.A09(byteBuffer19, iA0719);
                            Integer numValueOf3 = Integer.valueOf((6 >= byteBuffer19.getShort(iA0955) || (sA0E8 = A0E(byteBuffer19, iA0955)) == 0) ? 0 : ECJ.A02(byteBuffer19, sA0E8, iA0719));
                            FhO.A00(numValueOf3);
                            int iIntValue3 = numValueOf3.intValue();
                            int iA0956 = C18N.A09(byteBuffer19, iA0719);
                            Integer numValueOf4 = Integer.valueOf((8 >= byteBuffer19.getShort(iA0956) || (sA0F8 = A0F(byteBuffer19, iA0956)) == 0) ? 0 : ECJ.A02(byteBuffer19, sA0F8, iA0719));
                            FhO.A00(numValueOf4);
                            int iIntValue4 = numValueOf4.intValue();
                            C2d6 c2d62 = C2d6.A02;
                            int iA0957 = C18N.A09(byteBuffer19, iA0719);
                            int iA0211 = (8 >= byteBuffer19.getShort(iA0957) || (sA0F7 = A0F(byteBuffer19, iA0957)) == 0) ? 0 : ECJ.A02(byteBuffer19, sA0F7, iA0719);
                            int iA0958 = C18N.A09(byteBuffer19, iA0719);
                            int iA0212 = (6 >= byteBuffer19.getShort(iA0958) || (sA0E7 = A0E(byteBuffer19, iA0958)) == 0) ? 0 : ECJ.A02(byteBuffer19, sA0E7, iA0719);
                            int iA0959 = C18N.A09(byteBuffer19, iA0719);
                            mapA0w.put(c2d62, new ImageUrl(iA0211, AbstractC70563Lw.A00((4 >= byteBuffer19.getShort(iA0959) || (sA0q12 = ECJ.A0q(byteBuffer19, iA0959)) == 0) ? null : A0D(byteBuffer19, sA0q12, iA0719)), iA0212));
                            int iA044 = c32408FJbA0D3.A04();
                            if (iA044 == 0) {
                                throw new C36179HHs("null_data");
                            }
                            int iA0720 = AbstractC165647oU.A07(c32408FJbA0D3, iA044);
                            ByteBuffer byteBuffer20 = c32408FJbA0D3.A01;
                            int iA0613 = c32408FJbA0D3.A06();
                            if (iA0613 == 0) {
                                throw new C36179HHs("null_data");
                            }
                            int iA0721 = AbstractC165647oU.A07(c32408FJbA0D3, iA0613);
                            ByteBuffer byteBuffer21 = c32408FJbA0D3.A01;
                            int iA0960 = C18N.A09(byteBuffer20, iA0720);
                            int iA0213 = (8 >= byteBuffer20.getShort(iA0960) || (sA0F6 = A0F(byteBuffer20, iA0960)) == 0) ? 0 : ECJ.A02(byteBuffer20, sA0F6, iA0720);
                            int iA0961 = C18N.A09(byteBuffer20, iA0720);
                            int iA0214 = (6 >= byteBuffer20.getShort(iA0961) || (sA0E6 = A0E(byteBuffer20, iA0961)) == 0) ? 0 : ECJ.A02(byteBuffer20, sA0E6, iA0720);
                            int iA0962 = C18N.A09(byteBuffer20, iA0720);
                            ImageUrl imageUrl4 = new ImageUrl(iA0213, AbstractC70563Lw.A00((4 >= byteBuffer20.getShort(iA0962) || (sA0q11 = ECJ.A0q(byteBuffer20, iA0962)) == 0) ? null : ECQ.A03(byteBuffer20, sA0q11 + iA0720)), iA0214);
                            int iA0963 = C18N.A09(byteBuffer21, iA0721);
                            int iA0215 = (8 >= byteBuffer21.getShort(iA0963) || (sA0F5 = A0F(byteBuffer21, iA0963)) == 0) ? 0 : ECJ.A02(byteBuffer21, sA0F5, iA0721);
                            int iA0964 = C18N.A09(byteBuffer21, iA0721);
                            int iA0216 = (6 >= byteBuffer21.getShort(iA0964) || (sA0E5 = A0E(byteBuffer21, iA0964)) == 0) ? 0 : ECJ.A02(byteBuffer21, sA0E5, iA0721);
                            int iA0965 = C18N.A09(byteBuffer21, iA0721);
                            ImageUrl imageUrl5 = new ImageUrl(iA0215, AbstractC70563Lw.A00((4 >= byteBuffer21.getShort(iA0965) || (sA0q10 = ECJ.A0q(byteBuffer21, iA0965)) == 0) ? null : ECQ.A03(byteBuffer21, sA0q10 + iA0721)), iA0216);
                            mapA0w.put(C2d6.A05, imageUrl4);
                            mapA0w.put(C2d6.A04, imageUrl4);
                            mapA0w.put(C2d6.A03, imageUrl5);
                            mapA0w.put(C2d6.A01, imageUrl4);
                            c54982cl2.A07 = new ImageData(new AttachmentImageMap(null, mapA0w), null, C2d9.NONQUICKCAM, null, null, iIntValue3, iIntValue4, false);
                        } else if (strA0i11.equals("Video")) {
                            c54982cl2.A0K = "video/mp4";
                            int iA045 = c32408FJbA0D3.A04();
                            if (iA045 == 0) {
                                throw new C36179HHs("null_data");
                            }
                            int iA0722 = AbstractC165647oU.A07(c32408FJbA0D3, iA045);
                            ByteBuffer byteBuffer22 = c32408FJbA0D3.A01;
                            int iA0614 = c32408FJbA0D3.A06();
                            if (iA0614 == 0) {
                                throw new C36179HHs("null_data");
                            }
                            int iA0723 = AbstractC165647oU.A07(c32408FJbA0D3, iA0614);
                            ByteBuffer byteBuffer23 = c32408FJbA0D3.A01;
                            int iA0862 = c32408FJbA0D3.A08(34);
                            int iA0217 = iA0862 != 0 ? ECQ.A02(c32408FJbA0D3, iA0862) : 0;
                            int iA0863 = c32408FJbA0D3.A08(36);
                            int iA0218 = iA0863 != 0 ? ECQ.A02(c32408FJbA0D3, iA0863) : 0;
                            int iA0864 = c32408FJbA0D3.A08(38);
                            int iA0219 = iA0864 != 0 ? ECQ.A02(c32408FJbA0D3, iA0864) : 0;
                            int iA0865 = c32408FJbA0D3.A08(20);
                            String strA0i12 = iA0865 != 0 ? C18O.A0i(c32408FJbA0D3, iA0865) : null;
                            FhO.A00(strA0i12);
                            int iA0866 = c32408FJbA0D3.A08(18);
                            int iA0220 = iA0866 != 0 ? ECQ.A02(c32408FJbA0D3, iA0866) : 0;
                            int iA0867 = c32408FJbA0D3.A08(24);
                            int iA0221 = iA0867 != 0 ? ECQ.A02(c32408FJbA0D3, iA0867) : 0;
                            int iA0868 = c32408FJbA0D3.A08(26);
                            int iA0222 = iA0868 != 0 ? ECQ.A02(c32408FJbA0D3, iA0868) : 0;
                            int i11 = iA0220 / SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                            try {
                                uriA047 = C0C4.A04(strA0i12);
                            } catch (SecurityException | UnsupportedOperationException unused5) {
                                uriA047 = null;
                            }
                            int iA0966 = C18N.A09(byteBuffer22, iA0722);
                            String strA033 = (4 >= byteBuffer22.getShort(iA0966) || (sA0q9 = ECJ.A0q(byteBuffer22, iA0966)) == 0) ? null : ECQ.A03(byteBuffer22, sA0q9 + iA0722);
                            String strA034 = "";
                            if (strA033 == null) {
                                strA033 = "";
                            }
                            try {
                                uriA048 = C0C4.A04(strA033);
                            } catch (SecurityException | UnsupportedOperationException unused6) {
                                uriA048 = null;
                            }
                            int iA0967 = C18N.A09(byteBuffer23, iA0723);
                            if (4 < byteBuffer23.getShort(iA0967) && (sA0q8 = ECJ.A0q(byteBuffer23, iA0967)) != 0) {
                                strA034 = ECQ.A03(byteBuffer23, sA0q8 + iA0723);
                            }
                            try {
                                uriA049 = C0C4.A04(strA034);
                            } catch (SecurityException | UnsupportedOperationException unused7) {
                                uriA049 = null;
                            }
                            int iA0869 = c32408FJbA0D3.A08(22);
                            if (iA0869 != 0) {
                                try {
                                    uriA0410 = C0C4.A04(C18O.A0i(c32408FJbA0D3, iA0869));
                                    if (uriA0410 != null) {
                                        int iA0870 = c32408FJbA0D3.A08(28);
                                        iA0221 = iA0870 != 0 ? ECQ.A02(c32408FJbA0D3, iA0870) : 0;
                                        int iA0871 = c32408FJbA0D3.A08(30);
                                        iA0222 = iA0871 != 0 ? ECQ.A02(c32408FJbA0D3, iA0871) : 0;
                                        uriA047 = uriA0410;
                                    }
                                } catch (SecurityException | UnsupportedOperationException unused8) {
                                    uriA0410 = null;
                                }
                            } else {
                                uriA0410 = null;
                            }
                            VideoData videoData2 = new VideoData(uriA047, uriA048, EnumC55022cq.VIDEO_ATTACHMENT, null, iA0221, iA0222, 0, i11, 0);
                            videoData2.A0A = uriA049;
                            videoData2.A01 = iA0217;
                            videoData2.A04 = iA0218;
                            videoData2.A00 = iA0219;
                            videoData2.A09 = uriA0410;
                            c54982cl2.A08 = videoData2;
                        } else {
                            C18960nH.A0N(A05, "Failed to support EntMedia of type %s", strA0i11);
                        }
                        attachment = new Attachment(c54982cl2);
                        arrayListA0t.add(attachment);
                    } else {
                        C18960nH.A0E(A05, "GraphQL ent media id is null.");
                    }
                }
            } else {
                arrayListA0t = AnonymousClass001.A0t();
                FJC fjc2 = new FJC();
                int iA0872 = c32423FJq.A08(56);
                if (iA0872 != 0) {
                    AbstractC165647oU.A1G(c32423FJq, fjc2, iA0872);
                    int iA0511 = fjc2.A05();
                    if (iA0511 == 0) {
                        throw AnonymousClass001.A0O();
                    }
                    A0H(fjc2, iA0511);
                    String strA0E4 = c32423FJq.A0E();
                    if (strA0E4 == null) {
                        strA0E4 = "";
                    }
                    int iA0873 = fjc2.A08(6);
                    C54982cl c54982cl3 = new C54982cl(iA0873 != 0 ? C18O.A0i(fjc2, iA0873) : null, strA0E4);
                    int iA046 = fjc2.A04();
                    c54982cl3.A0G = iA046 != 0 ? C18O.A0i(fjc2, iA046) : null;
                    int iA0874 = fjc2.A08(14);
                    c54982cl3.A0K = iA0874 != 0 ? C18O.A0i(fjc2, iA0874) : null;
                    int iA0615 = fjc2.A06();
                    c54982cl3.A0H = iA0615 != 0 ? C18O.A0i(fjc2, iA0615) : null;
                    int iA0724 = fjc2.A07();
                    c54982cl3.A00 = iA0724 != 0 ? ECQ.A02(fjc2, iA0724) : 0;
                    int iA0512 = fjc2.A05();
                    if (iA0512 != 0) {
                        strA0i = C18O.A0i(fjc2, iA0512);
                        str = strA0i;
                    } else {
                        strA0i = null;
                        str = "";
                    }
                    int iHashCode4 = str.hashCode();
                    if (iHashCode4 != -1149440977) {
                        if (iHashCode4 != -1130404652) {
                            String str6 = iHashCode4 == 794342915 ? "MessageFile" : "MessageAudio";
                        } else if (str.equals("MessageVideo")) {
                            FJ5 fj52 = new FJ5();
                            int iA0875 = fjc2.A08(40);
                            if (iA0875 != 0) {
                                AbstractC165647oU.A1G(fjc2, fj52, iA0875);
                            } else {
                                fj52 = null;
                            }
                            FJ5 fj53 = new FJ5();
                            int iA0876 = fjc2.A08(42);
                            if (iA0876 != 0) {
                                AbstractC165647oU.A1G(fjc2, fj53, iA0876);
                            } else {
                                fj53 = null;
                            }
                            int iA0877 = fjc2.A08(24);
                            String strA0i13 = iA0877 != 0 ? C18O.A0i(fjc2, iA0877) : null;
                            FJD fjd = new FJD();
                            int iA0878 = fjc2.A08(16);
                            if (iA0878 != 0) {
                                AbstractC165647oU.A1G(fjc2, fjd, iA0878);
                            } else {
                                fjd = null;
                            }
                            int iA0879 = fjc2.A08(38);
                            int iA0223 = (iA0879 != 0 ? ECQ.A02(fjc2, iA0879) : 0) * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                            if (fj52 == null || strA0i13 == null || fjd == null || iA0223 <= 0) {
                                C0NH c0nhA06 = C273418w.A06(gtf.A01);
                                StringBuilder sbA0k = AnonymousClass001.A0k();
                                sbA0k.append("Got an incomplete video attachment model. streamingImageThumbnail=");
                                sbA0k.append(fj52);
                                sbA0k.append(", attachmentVideoUrl=");
                                sbA0k.append(strA0i13);
                                sbA0k.append(", originalDimensions=");
                                sbA0k.append(fjd);
                                sbA0k.append(", playableDurationInMs=");
                                c0nhA06.DBJ("graphql_video_incomplete_model", AbstractC93734aB.A1A(sbA0k, iA0223), 20000);
                            } else {
                                int iA0880 = fjc2.A08(28);
                                EnumC32495FMn enumC32495FMn = (EnumC32495FMn) EnumHelper.A00(AbstractC33517Fqw.A00[iA0880 != 0 ? fjc2.A01.get(iA0880 + fjc2.A00) : (byte) 0], EnumC32495FMn.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                                if (enumC32495FMn == EnumC32495FMn.FILE_ATTACHMENT) {
                                    enumC55022cq = EnumC55022cq.VIDEO_ATTACHMENT;
                                    int iA0513 = fjd.A05();
                                    int iA017 = (int) (iA0513 == 0 ? ECQ.A01(fjd, iA0513) : 0.0f);
                                    int iA0881 = fjd.A08(6);
                                    int iA018 = (int) (iA0881 == 0 ? ECQ.A01(fjd, iA0881) : 0.0f);
                                    int i12 = iA0223 / SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                                    try {
                                        uriA045 = C0C4.A04(strA0i13);
                                    } catch (SecurityException | UnsupportedOperationException unused9) {
                                        uriA045 = null;
                                    }
                                    int iA0514 = fj52.A05();
                                    strA0i2 = iA0514 == 0 ? C18O.A0i(fj52, iA0514) : null;
                                    String str7 = "";
                                    if (strA0i2 == null) {
                                        strA0i2 = "";
                                    }
                                    try {
                                        uriA046 = C0C4.A04(strA0i2);
                                    } catch (SecurityException | UnsupportedOperationException unused10) {
                                        uriA046 = null;
                                    }
                                    if (fj53 == null) {
                                        int iA0515 = fj53.A05();
                                        if (iA0515 != 0) {
                                            strA0i3 = C18O.A0i(fj53, iA0515);
                                            if (strA0i3 != null) {
                                                str7 = strA0i3;
                                            }
                                        }
                                        Uri uriA0F = AbstractC93734aB.A0F(str7);
                                        int iA0882 = fjc2.A08(32);
                                        int iA0224 = iA0882 == 0 ? ECQ.A02(fjc2, iA0882) : 0;
                                        int iA0883 = fjc2.A08(34);
                                        int iA0225 = iA0883 == 0 ? ECQ.A02(fjc2, iA0883) : 0;
                                        int iA0884 = fjc2.A08(36);
                                        int iA0226 = iA0884 == 0 ? ECQ.A02(fjc2, iA0884) : 0;
                                        VideoData videoData3 = new VideoData(uriA045, uriA046, enumC55022cq, null, iA017, iA018, 0, i12, 0);
                                        videoData3.A0A = uriA0F;
                                        videoData3.A01 = iA0224;
                                        videoData3.A04 = iA0225;
                                        videoData3.A00 = iA0226;
                                        videoData3.A09 = null;
                                        c54982cl3.A08 = videoData3;
                                        iA082 = fjc2.A08(26);
                                        if (iA082 != 0) {
                                            A0H(fjc2, iA082);
                                            Map mapA0w2 = c54982cl3.A0N;
                                            if (mapA0w2 == null) {
                                                mapA0w2 = AnonymousClass001.A0w();
                                            }
                                            int iA0885 = fjc2.A08(26);
                                            mapA0w2.put("dash_manifest", AbstractC70563Lw.A00(iA0885 != 0 ? C18O.A0i(fjc2, iA0885) : null));
                                            c54982cl3.A0N = mapA0w2;
                                        }
                                    } else {
                                        int iA0516 = fj52.A05();
                                        if (iA0516 != 0) {
                                            strA0i3 = C18O.A0i(fj52, iA0516);
                                            if (strA0i3 != null) {
                                            }
                                        }
                                        Uri uriA0F2 = AbstractC93734aB.A0F(str7);
                                        int iA08822 = fjc2.A08(32);
                                        if (iA08822 == 0) {
                                        }
                                        int iA08832 = fjc2.A08(34);
                                        if (iA08832 == 0) {
                                        }
                                        int iA08842 = fjc2.A08(36);
                                        if (iA08842 == 0) {
                                        }
                                        VideoData videoData32 = new VideoData(uriA045, uriA046, enumC55022cq, null, iA017, iA018, 0, i12, 0);
                                        videoData32.A0A = uriA0F2;
                                        videoData32.A01 = iA0224;
                                        videoData32.A04 = iA0225;
                                        videoData32.A00 = iA0226;
                                        videoData32.A09 = null;
                                        c54982cl3.A08 = videoData32;
                                        iA082 = fjc2.A08(26);
                                        if (iA082 != 0) {
                                        }
                                    }
                                } else {
                                    if (enumC32495FMn == EnumC32495FMn.RECORDED_VIDEO) {
                                        enumC55022cq = EnumC55022cq.QUICKCAM;
                                    } else if (enumC32495FMn == EnumC32495FMn.RECORDED_STICKER) {
                                        enumC55022cq = EnumC55022cq.VIDEO_STICKER;
                                    } else if (enumC32495FMn == EnumC32495FMn.VIDEO_MAIL) {
                                        enumC55022cq = EnumC55022cq.VIDEO_MAIL;
                                    } else {
                                        StringBuilder sbA0k2 = AnonymousClass001.A0k();
                                        if (enumC32495FMn == null) {
                                            int iA047 = fjc2.A04();
                                            strA0Z = AbstractC10760Rg.A0Z("Graphql type of video attachment is null: ", iA047 != 0 ? C18O.A0i(fjc2, iA047) : null);
                                            strA00 = C18M.A00(1368);
                                        } else {
                                            strA0Z = AnonymousClass001.A0Z(enumC32495FMn, "Graphql type of video attachment is null: ", sbA0k2);
                                            strA00 = "graphql_video_type_null";
                                        }
                                        C18960nH.A0G(strA00, strA0Z);
                                        enumC55022cq = EnumC55022cq.VIDEO_ATTACHMENT;
                                    }
                                    int iA05132 = fjd.A05();
                                    int iA0172 = (int) (iA05132 == 0 ? ECQ.A01(fjd, iA05132) : 0.0f);
                                    int iA08812 = fjd.A08(6);
                                    int iA0182 = (int) (iA08812 == 0 ? ECQ.A01(fjd, iA08812) : 0.0f);
                                    int i122 = iA0223 / SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                                    uriA045 = C0C4.A04(strA0i13);
                                    int iA05142 = fj52.A05();
                                    if (iA05142 == 0) {
                                    }
                                    String str72 = "";
                                    if (strA0i2 == null) {
                                    }
                                    uriA046 = C0C4.A04(strA0i2);
                                    if (fj53 == null) {
                                    }
                                }
                            }
                            attachment = new Attachment(c54982cl3);
                            arrayListA0t.add(attachment);
                        }
                        C18960nH.A0G("graphql_type_unsupported", AbstractC10760Rg.A0Z("Failed to support graphql attachment of type ", strA0i));
                    }
                }
            }
            c5qf.A0F(arrayListA0t);
            ByteBuffer byteBuffer24 = null;
            int iA0725 = 0;
            int iA0886 = c32423FJq.A08(54);
            if (iA0886 != 0) {
                iA0725 = AbstractC165647oU.A07(c32423FJq, iA0886);
                byteBuffer24 = c32423FJq.A01;
                z = true;
            } else {
                z = false;
            }
            C4G6 hashMultimap = new HashMultimap();
            if (z) {
                int iA0968 = C18N.A09(byteBuffer24, iA0725);
                if (4 < byteBuffer24.getShort(iA0968) && (sA0q6 = ECJ.A0q(byteBuffer24, iA0968)) != 0) {
                    int iA0227 = A02(byteBuffer24, sA0q6, iA0725);
                    for (int i13 = 0; i13 < iA0227; i13++) {
                        FJ6 fj6 = new FJ6();
                        int iA0969 = C18N.A09(byteBuffer24, iA0725);
                        if (4 < byteBuffer24.getShort(iA0969) && (sA0q7 = ECJ.A0q(byteBuffer24, iA0969)) != 0) {
                            C18Q.A0U(fj6, byteBuffer24, ECK.A0A(byteBuffer24, sA0q7, iA0725) + 4, i13 * 4);
                            FJ7 fj7 = new FJ7();
                            int iA0887 = fj6.A08(4);
                            if (iA0887 != 0) {
                                AbstractC165647oU.A1G(fj6, fj7, iA0887);
                                FJB fjb = new FJB();
                                int iA0888 = fj7.A08(4);
                                if (iA0888 != 0) {
                                    AbstractC165647oU.A1G(fj7, fjb, iA0888);
                                } else {
                                    fjb = null;
                                }
                                FJ8 fj8 = new FJ8();
                                int iA0889 = fj7.A08(6);
                                if (iA0889 != 0) {
                                    AbstractC165647oU.A1G(fj7, fj8, iA0889);
                                } else {
                                    fj8 = null;
                                }
                                if (fjb != null && fj8 != null && (iA08 = fj8.A08(4)) != 0 && fj8.A0A(iA08) > 0) {
                                    Object userKey = new UserKey(enumC27841Bf, AbstractC165647oU.A0Z(fjb, 4));
                                    int iA0890 = fj8.A08(4);
                                    if (iA0890 != 0) {
                                        int iA0A12 = fj8.A0A(iA0890);
                                        for (int i14 = 0; i14 < iA0A12; i14++) {
                                            FJ9 fj9 = new FJ9();
                                            int iA0891 = fj8.A08(4);
                                            if (iA0891 != 0) {
                                                int iA019 = C18P.A01(fj8, iA0891, i14);
                                                ByteBuffer byteBuffer25 = fj8.A01;
                                                fj9.A00 = iA019;
                                                fj9.A01 = byteBuffer25;
                                                FJA fja = new FJA();
                                                int iA0892 = fj9.A08(4);
                                                if (iA0892 != 0) {
                                                    AbstractC165647oU.A1G(fj9, fja, iA0892);
                                                    String strA0Z5 = AbstractC165647oU.A0Z(fja, 4);
                                                    C06D.A02(strA0Z5);
                                                    C24750yX.A0C(strA0Z5);
                                                    long jA06 = AbstractC165647oU.A06(fja, fja.A08(6));
                                                    int iA048 = fja.A04();
                                                    hashMultimap.Cjv(userKey, new MontageMessageReaction(strA0Z5, jA06, 1000 * (iA048 != 0 ? fja.A01.getLong(iA048 + fja.A00) : 0L)));
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            c5qf.A0B(hashMultimap);
            c5qf.A1n = AbstractC70563Lw.A00(AbstractC165647oU.A0Z(c32423FJq, 26));
            return AbstractC93734aB.A0g(c5qf);
        } catch (Exception e) {
            C18960nH.A0J(A05, "Failed to convert attachment", e);
            throw e;
        }
    }

    public static MontageStickerOverlayBounds A06(C32422FJp c32422FJp) {
        MontageStickerOverlayBounds.MontageStickerOverlayBoundsBuilder montageStickerOverlayBoundsBuilder = new MontageStickerOverlayBounds.MontageStickerOverlayBoundsBuilder();
        montageStickerOverlayBoundsBuilder.A00 = c32422FJp.A0F();
        montageStickerOverlayBoundsBuilder.A01 = c32422FJp.A0G();
        montageStickerOverlayBoundsBuilder.A04 = c32422FJp.A0E();
        montageStickerOverlayBoundsBuilder.A02 = c32422FJp.A0C();
        montageStickerOverlayBoundsBuilder.A03 = c32422FJp.A0D();
        return montageStickerOverlayBoundsBuilder.A00();
    }

    public static final ImmutableList A07(FJR fjr) {
        short sA0F;
        short sA0q;
        short s;
        short sA0F2;
        short sA0E;
        short sA0q2;
        short sA0E2;
        short sA0E3;
        short sA0q3;
        int iA07 = fjr.A07();
        if (iA07 == 0 || fjr.A0A(iA07) <= 0) {
            return null;
        }
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        int iA072 = fjr.A07();
        if (iA072 != 0) {
            int iA0A = fjr.A0A(iA072);
            for (int i = 0; i < iA0A; i++) {
                int iA073 = fjr.A07();
                if (iA073 != 0) {
                    int iA01 = C18P.A01(fjr, iA073, i);
                    ByteBuffer byteBuffer = fjr.A01;
                    Object obj = HTY.A01;
                    C64Z c64zA0R = ECF.A0R(C58482jf.A00(), AbstractC56223RyW.A00(66), -1027164784);
                    int iA09 = C18N.A09(byteBuffer, iA01);
                    c64zA0R.A07("offset", (4 >= byteBuffer.getShort(iA09) || (sA0q3 = ECJ.A0q(byteBuffer, iA09)) == 0) ? 0 : ECJ.A02(byteBuffer, sA0q3, iA01));
                    int iA092 = C18N.A09(byteBuffer, iA01);
                    c64zA0R.A07("length", (6 >= byteBuffer.getShort(iA092) || (sA0E3 = A0E(byteBuffer, iA092)) == 0) ? 0 : ECJ.A02(byteBuffer, sA0E3, iA01));
                    int iA093 = C18N.A09(byteBuffer, iA01);
                    if (8 < byteBuffer.getShort(iA093) && (sA0F = A0F(byteBuffer, iA093)) != 0) {
                        int iA0A2 = ECK.A0A(byteBuffer, sA0F, iA01);
                        int iA094 = C18N.A09(byteBuffer, iA0A2);
                        TreeBuilderJNI treeBuilderJNIA0T = ECF.A0T(C58482jf.A00(), C64Z.class, (6 >= byteBuffer.getShort(iA094) || (sA0E2 = A0E(byteBuffer, iA094)) == 0) ? null : A0C(byteBuffer, sA0E2, iA0A2), -580851045);
                        int iA095 = C18N.A09(byteBuffer, iA0A2);
                        if (4 < byteBuffer.getShort(iA095) && (sA0q = ECJ.A0q(byteBuffer, iA095)) != 0) {
                            int iA0A3 = ECK.A0A(byteBuffer, sA0q, iA0A2);
                            C64Z c64zA0R2 = ECF.A0R(C58482jf.A00(), "Image", -1725656266);
                            int iA096 = C18N.A09(byteBuffer, iA0A3);
                            c64zA0R2.setString(TraceFieldType.Uri, (4 >= byteBuffer.getShort(iA096) || (sA0q2 = ECJ.A0q(byteBuffer, iA096)) == 0) ? null : A0C(byteBuffer, sA0q2, iA0A3));
                            int iA097 = C18N.A09(byteBuffer, iA0A3);
                            c64zA0R2.A07(Property.ICON_TEXT_FIT_WIDTH, (6 >= byteBuffer.getShort(iA097) || (sA0E = A0E(byteBuffer, iA097)) == 0) ? 0 : ECJ.A02(byteBuffer, sA0E, iA0A3));
                            int iA098 = C18N.A09(byteBuffer, iA0A3);
                            c64zA0R2.A07(Property.ICON_TEXT_FIT_HEIGHT, (8 >= byteBuffer.getShort(iA098) || (sA0F2 = A0F(byteBuffer, iA098)) == 0) ? 0 : ECJ.A02(byteBuffer, sA0F2, iA0A3));
                            int iA099 = C18N.A09(byteBuffer, iA0A3);
                            treeBuilderJNIA0T.setTree("image", ECH.A0C(c64zA0R2, "name", (10 >= byteBuffer.getShort(iA099) || (s = byteBuffer.getShort(iA099 + 10)) == 0) ? null : A0C(byteBuffer, s, iA0A3), -1725656266));
                        }
                        c64zA0R.setTree("entity_with_image", treeBuilderJNIA0T.getResult(C58462jc.class, -580851045));
                    }
                    builderA0x.add((Object) c64zA0R.getResult(C58462jc.class, -1027164784));
                }
            }
        }
        return builderA0x.build();
    }

    public static final ImmutableList A08(FJR fjr) {
        short sA0F;
        short sA0F2;
        short sA0E;
        short sA0q;
        short sA0q2;
        short sA0E2;
        int iA04 = fjr.A04();
        if (iA04 == 0 || fjr.A0A(iA04) <= 0) {
            return null;
        }
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        int iA042 = fjr.A04();
        if (iA042 != 0) {
            int iA0A = fjr.A0A(iA042);
            for (int i = 0; i < iA0A; i++) {
                int iA08 = fjr.A08(8);
                if (iA08 != 0) {
                    int iA01 = C18P.A01(fjr, iA08, i);
                    ByteBuffer byteBuffer = fjr.A01;
                    Object obj = HTY.A01;
                    C64Z c64zA0R = ECF.A0R(C58482jf.A00(), AbstractC56223RyW.A00(5), 1207192005);
                    int iA09 = C18N.A09(byteBuffer, iA01);
                    c64zA0R.A07("offset", (6 >= byteBuffer.getShort(iA09) || (sA0E2 = A0E(byteBuffer, iA09)) == 0) ? 0 : ECJ.A02(byteBuffer, sA0E2, iA01));
                    int iA092 = C18N.A09(byteBuffer, iA01);
                    c64zA0R.A07("length", (4 >= byteBuffer.getShort(iA092) || (sA0q2 = ECJ.A0q(byteBuffer, iA092)) == 0) ? 0 : ECJ.A02(byteBuffer, sA0q2, iA01));
                    int iA093 = C18N.A09(byteBuffer, iA01);
                    if (8 < byteBuffer.getShort(iA093) && (sA0F = A0F(byteBuffer, iA093)) != 0) {
                        int iA0A2 = ECK.A0A(byteBuffer, sA0F, iA01);
                        int iA094 = C18N.A09(byteBuffer, iA0A2);
                        TreeBuilderJNI treeBuilderJNIA0T = ECF.A0T(C58482jf.A00(), C64Z.class, (4 >= byteBuffer.getShort(iA094) || (sA0q = ECJ.A0q(byteBuffer, iA094)) == 0) ? null : A0C(byteBuffer, sA0q, iA0A2), -1116323448);
                        int iA095 = C18N.A09(byteBuffer, iA0A2);
                        ECF.A1O(treeBuilderJNIA0T, (6 >= byteBuffer.getShort(iA095) || (sA0E = A0E(byteBuffer, iA095)) == 0) ? null : A0C(byteBuffer, sA0E, iA0A2));
                        int iA096 = C18N.A09(byteBuffer, iA0A2);
                        c64zA0R.setTree("entity", ECH.A0C(treeBuilderJNIA0T, "url", (8 >= byteBuffer.getShort(iA096) || (sA0F2 = A0F(byteBuffer, iA096)) == 0) ? null : A0C(byteBuffer, sA0F2, iA0A2), -1116323448));
                    }
                    builderA0x.add((Object) c64zA0R.getResult(C58462jc.class, 1207192005));
                }
            }
        }
        return builderA0x.build();
    }

    public static String A09(ECQ ecq) {
        int iA04 = ecq.A04();
        if (iA04 != 0) {
            return ecq.A0B(iA04 + ecq.A00);
        }
        return null;
    }

    public static String A0A(ByteBuffer byteBuffer, int i) {
        ByteBuffer byteBufferOrder = byteBuffer.duplicate().order(ByteOrder.LITTLE_ENDIAN);
        int i2 = byteBufferOrder.getInt(i);
        byte[] bArr = new byte[i2];
        byteBufferOrder.position(i + 4);
        byteBufferOrder.get(bArr);
        return new String(bArr, 0, i2, C1EN.A0A);
    }

    public static String A0B(ByteBuffer byteBuffer, int i) {
        return new String(byteBuffer.array(), byteBuffer.arrayOffset() + i + 4, byteBuffer.getInt(i), C1EN.A0A);
    }

    public static String A0C(ByteBuffer byteBuffer, int i, int i2) {
        int i3 = i + i2;
        int i4 = i3 + byteBuffer.getInt(i3);
        if (byteBuffer.hasArray()) {
            return new String(byteBuffer.array(), byteBuffer.arrayOffset() + i4 + 4, byteBuffer.getInt(i4), C1EN.A0A);
        }
        ByteBuffer byteBufferOrder = byteBuffer.duplicate().order(ByteOrder.LITTLE_ENDIAN);
        int i5 = byteBufferOrder.getInt(i4);
        byte[] bArr = new byte[i5];
        byteBufferOrder.position(i4 + 4);
        byteBufferOrder.get(bArr);
        return new String(bArr, 0, i5, C1EN.A0A);
    }

    public static String A0D(ByteBuffer byteBuffer, int i, int i2) {
        int i3 = i + i2;
        int i4 = i3 + byteBuffer.getInt(i3);
        if (byteBuffer.hasArray()) {
            return new String(byteBuffer.array(), byteBuffer.arrayOffset() + i4 + 4, byteBuffer.getInt(i4), C1EN.A0A);
        }
        ByteBuffer byteBufferOrder = byteBuffer.duplicate().order(ByteOrder.LITTLE_ENDIAN);
        int i5 = byteBufferOrder.getInt(i4);
        byte[] bArr = new byte[i5];
        byteBufferOrder.position(i4 + 4);
        byteBufferOrder.get(bArr);
        return new String(bArr, 0, i5, C1EN.A0A);
    }

    public static short A0E(ByteBuffer byteBuffer, int i) {
        return byteBuffer.getShort(i + 6);
    }

    public static short A0F(ByteBuffer byteBuffer, int i) {
        return byteBuffer.getShort(i + 8);
    }

    public static void A0G(ECQ ecq, int i) {
        ecq.A01.getInt(i + ecq.A00);
    }

    public static void A0H(ECQ ecq, int i) {
        ecq.A0B(i + ecq.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:657:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:993:0x0baa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Message A0I(FbUserSession fbUserSession, ThreadKey threadKey, C32423FJq c32423FJq) throws UnsupportedEncodingException {
        String strA00;
        String strA01;
        String strA0i;
        String strA0B;
        MontageFeedbackOverlay montageFeedbackOverlay;
        int iA08;
        short sA0E;
        GL9 gl9;
        FKS fks;
        short sA0E2;
        short sA0q;
        short sA0q2;
        short sA0q3;
        short sA0E3;
        short sA0F;
        Class<C64Z> cls;
        int i;
        TreeBuilderJNI treeBuilderJNI;
        short sA0q4;
        short sA0q5;
        short sA0q6;
        short sA0E4;
        short sA0E5;
        short sA0F2;
        short sA0E6;
        boolean z;
        String strA0B2;
        short sA0F3;
        short sA0F4;
        short sA0E7;
        String strA0B3;
        String strA0B4;
        short sA0F5;
        short sA0q7;
        short sA0q8;
        short sA0E8;
        short sA0E9;
        short sA0q9;
        short sA0q10;
        short sA0F6;
        short s;
        short s2;
        short sA0F7;
        short s3;
        short sA0q11;
        short sA0E10;
        short s4;
        short sA0q12;
        short sA0q13;
        short sA0q14;
        short sA0F8;
        short s5;
        short sA0q15;
        short sA0q16;
        short sA0q17;
        C18P.A1I(c32423FJq, fbUserSession);
        C5QF c5qf = new C5QF();
        C1CR c1crA00 = C1CR.A03;
        FJ4 fj4 = new FJ4();
        int iA082 = c32423FJq.A08(6);
        if (iA082 != 0) {
            AbstractC165647oU.A1G(c32423FJq, fj4, iA082);
            c1crA00 = AbstractC65172xI.A00(AbstractC70563Lw.A01(AbstractC165647oU.A0Y(fj4)));
            strA00 = AbstractC70563Lw.A00(AbstractC165647oU.A0Z(fj4, 6));
            strA01 = AbstractC70563Lw.A01(A09(fj4));
        } else {
            strA00 = "";
            strA01 = "";
        }
        C79113lz c79113lzA0l = ECF.A0l();
        EnumC27841Bf enumC27841Bf = EnumC27841Bf.FACEBOOK;
        ECF.A1T(c79113lzA0l, enumC27841Bf, strA00);
        c79113lzA0l.A0E = strA01;
        c79113lzA0l.A0D = null;
        c79113lzA0l.A0F = null;
        c79113lzA0l.A0H = null;
        c79113lzA0l.A0M = false;
        c79113lzA0l.A08 = c1crA00;
        c5qf.A0L = c79113lzA0l.A00();
        c5qf.A05(C2A9.A0N);
        C5QF.A00(c5qf, AbstractC165647oU.A0Z(c32423FJq, 20));
        c5qf.A0V = threadKey;
        c5qf.A0D(c32423FJq.A0E());
        int iA083 = c32423FJq.A08(14);
        if (iA083 == 0 || (strA0i = C18O.A0i(c32423FJq, iA083)) == null) {
            throw AnonymousClass001.A0O();
        }
        c5qf.A05 = Long.parseLong(strA0i);
        int iA07 = c32423FJq.A07();
        c5qf.A1q = iA07 != 0 ? C18O.A0i(c32423FJq, iA07) : null;
        c5qf.A1v = AbstractC70563Lw.A00(AbstractC165647oU.A0Z(c32423FJq, 18));
        c5qf.A1V = C18N.A0l(AbstractC165647oU.A06(c32423FJq, c32423FJq.A08(16)));
        c5qf.A2G = false;
        int iA084 = c32423FJq.A08(44);
        if (iA084 != 0) {
            int iA072 = AbstractC165647oU.A07(c32423FJq, iA084);
            ByteBuffer byteBuffer = c32423FJq.A01;
            int iA09 = C18N.A09(byteBuffer, iA072);
            if (4 >= byteBuffer.getShort(iA09) || (sA0q17 = ECJ.A0q(byteBuffer, iA09)) == 0) {
                strA0B = null;
            } else {
                int iA0A = ECK.A0A(byteBuffer, sA0q17, iA072);
                strA0B = byteBuffer.hasArray() ? A0B(byteBuffer, iA0A) : A0A(byteBuffer, iA0A);
            }
        } else {
            strA0B = null;
        }
        c5qf.A1i = strA0B;
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        int iA085 = c32423FJq.A08(60);
        if (iA085 != 0) {
            int iA0A2 = c32423FJq.A0A(iA085);
            for (int i2 = 0; i2 < iA0A2; i2++) {
                C32420FJn c32420FJn = new C32420FJn();
                int iA086 = c32423FJq.A08(60);
                if (iA086 != 0) {
                    int iA01 = C18P.A01(c32423FJq, iA086, i2);
                    ByteBuffer byteBuffer2 = c32423FJq.A01;
                    c32420FJn.A00 = iA01;
                    c32420FJn.A01 = byteBuffer2;
                } else {
                    c32420FJn = null;
                }
                C06D.A02(c32420FJn);
                C24750yX.A0C(c32420FJn);
                int iA087 = c32420FJn.A08(24);
                if (iA087 != 0) {
                    A0G(c32420FJn, iA087);
                    int iA088 = c32420FJn.A08(24);
                    if (iA088 == 0) {
                        throw AnonymousClass001.A0O();
                    }
                    int iA073 = AbstractC165647oU.A07(c32420FJn, iA088);
                    ByteBuffer byteBuffer3 = c32420FJn.A01;
                    GBO gbo = new GBO();
                    C32422FJp c32422FJp = new C32422FJp();
                    int iA089 = c32420FJn.A08(26);
                    if (iA089 != 0) {
                        AbstractC165647oU.A1G(c32420FJn, c32422FJp, iA089);
                    } else {
                        c32422FJp = null;
                    }
                    int iA092 = C18N.A09(byteBuffer3, iA073);
                    gbo.A02 = (4 >= byteBuffer3.getShort(iA092) || (sA0q16 = ECJ.A0q(byteBuffer3, iA092)) == 0) ? null : ECQ.A03(byteBuffer3, sA0q16 + iA073);
                    gbo.A04 = AbstractC33522Fr1.A00[A00(c32420FJn, 20)];
                    int iA0810 = c32420FJn.A08(18);
                    if (iA0810 != 0) {
                        int iA074 = AbstractC165647oU.A07(c32420FJn, iA0810);
                        ByteBuffer byteBuffer4 = c32420FJn.A01;
                        int iA093 = C18N.A09(byteBuffer4, iA074);
                        String strA03 = (4 >= byteBuffer4.getShort(iA093) || (sA0q15 = ECJ.A0q(byteBuffer4, iA093)) == 0) ? "" : ECQ.A03(byteBuffer4, sA0q15 + iA074);
                        gbo.A03 = strA03;
                        int iA094 = C18N.A09(byteBuffer3, iA073);
                        gbo.A05 = (10 >= byteBuffer3.getShort(iA094) || (s5 = byteBuffer3.getShort(iA094 + 10)) == 0) ? null : ECQ.A03(byteBuffer3, s5 + iA073);
                        int iA095 = C18N.A09(byteBuffer3, iA073);
                        short sA0E11 = 6 < byteBuffer3.getShort(iA095) ? A0E(byteBuffer3, iA095) : (short) 0;
                        boolean z2 = false;
                        if (sA0E11 != 0 && byteBuffer3.get(sA0E11 + iA073) != 0) {
                            z2 = true;
                        }
                        gbo.A07 = z2;
                        gbo.A08 = AbstractC165647oU.A1P(c32420FJn, 22);
                        int iA096 = C18N.A09(byteBuffer3, iA073);
                        gbo.A00 = (8 >= byteBuffer3.getShort(iA096) || (sA0F8 = A0F(byteBuffer3, iA096)) == 0) ? 0 : ECJ.A02(byteBuffer3, sA0F8, iA073);
                        gbo.A01 = GFC.A00(c32422FJp);
                        ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
                        int iA097 = C18N.A09(byteBuffer3, iA073);
                        if (12 < byteBuffer3.getShort(iA097) && (s = byteBuffer3.getShort(iA097 + 12)) != 0) {
                            int iA02 = A02(byteBuffer3, s, iA073);
                            for (int i3 = 0; i3 < iA02; i3++) {
                                int iA098 = C18N.A09(byteBuffer3, iA073);
                                if (12 < byteBuffer3.getShort(iA098) && (s2 = byteBuffer3.getShort(iA098 + 12)) != 0) {
                                    int iA012 = A01(s2, byteBuffer3, iA073, i3);
                                    C1F6 c1f6A17 = ECF.A17();
                                    int iA099 = C18N.A09(byteBuffer3, iA012);
                                    if (12 < byteBuffer3.getShort(iA099) && (s4 = byteBuffer3.getShort(iA099 + 12)) != 0) {
                                        int iA0A3 = ECK.A0A(byteBuffer3, s4, iA012);
                                        int iA0910 = C18N.A09(byteBuffer3, iA0A3);
                                        if (4 < byteBuffer3.getShort(iA0910) && (sA0q12 = ECJ.A0q(byteBuffer3, iA0910)) != 0) {
                                            int iA022 = A02(byteBuffer3, sA0q12, iA0A3);
                                            for (int i4 = 0; i4 < iA022; i4++) {
                                                int iA0911 = C18N.A09(byteBuffer3, iA0A3);
                                                if (4 < byteBuffer3.getShort(iA0911) && (sA0q13 = ECJ.A0q(byteBuffer3, iA0911)) != 0) {
                                                    int iA013 = A01(sA0q13, byteBuffer3, iA0A3, i4);
                                                    int iA0912 = C18N.A09(byteBuffer3, iA013);
                                                    if (4 < byteBuffer3.getShort(iA0912) && (sA0q14 = ECJ.A0q(byteBuffer3, iA0912)) != 0) {
                                                        c1f6A17.A08(A0D(byteBuffer3, sA0q14, iA013));
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    int iA0913 = C18N.A09(byteBuffer3, iA012);
                                    String strA0D = (6 >= byteBuffer3.getShort(iA0913) || (sA0E10 = A0E(byteBuffer3, iA0913)) == 0) ? null : A0D(byteBuffer3, sA0E10, iA012);
                                    int iA0914 = C18N.A09(byteBuffer3, iA012);
                                    int iA023 = (4 >= byteBuffer3.getShort(iA0914) || (sA0q11 = ECJ.A0q(byteBuffer3, iA0914)) == 0) ? 0 : ECJ.A02(byteBuffer3, sA0q11, iA012);
                                    int iA0915 = C18N.A09(byteBuffer3, iA012);
                                    int iA024 = (10 >= byteBuffer3.getShort(iA0915) || (s3 = byteBuffer3.getShort(iA0915 + 10)) == 0) ? 0 : ECJ.A02(byteBuffer3, s3, iA012);
                                    int iA0916 = C18N.A09(byteBuffer3, iA012);
                                    builderA0x2.add((Object) new MontageFeedbackPollOption(c1f6A17.build(), strA0D, iA023, (8 >= byteBuffer3.getShort(iA0916) || (sA0F7 = A0F(byteBuffer3, iA0916)) == 0) ? 0 : ECJ.A02(byteBuffer3, sA0F7, iA012), iA024));
                                }
                            }
                        }
                        gbo.A06 = AnonymousClass001.A0v(C1C4.A01(builderA0x2));
                        montageFeedbackOverlay = new MontageFeedbackOverlay(gbo.A00());
                    }
                } else {
                    int iA0811 = c32420FJn.A08(28);
                    if (iA0811 != 0) {
                        A0G(c32420FJn, iA0811);
                        int iA0812 = c32420FJn.A08(28);
                        if (iA0812 == 0) {
                            throw AnonymousClass001.A0O();
                        }
                        int iA075 = AbstractC165647oU.A07(c32420FJn, iA0812);
                        ByteBuffer byteBuffer5 = c32420FJn.A01;
                        C32422FJp c32422FJpA0C = c32420FJn.A0C();
                        ByteBuffer byteBuffer6 = null;
                        int iA0A4 = 0;
                        int iA0917 = C18N.A09(byteBuffer5, iA075);
                        if (8 >= byteBuffer5.getShort(iA0917) || (sA0F6 = A0F(byteBuffer5, iA0917)) == 0) {
                            z = false;
                        } else {
                            iA0A4 = ECK.A0A(byteBuffer5, sA0F6, iA075);
                            byteBuffer6 = byteBuffer5;
                            z = true;
                        }
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        int iA0918 = C18N.A09(byteBuffer5, iA075);
                        String strA032 = (4 >= byteBuffer5.getShort(iA0918) || (sA0q10 = ECJ.A0q(byteBuffer5, iA0918)) == 0) ? null : ECQ.A03(byteBuffer5, sA0q10 + iA075);
                        if (z) {
                            int iA0919 = C18N.A09(byteBuffer6, iA0A4);
                            if (4 >= byteBuffer6.getShort(iA0919) || (sA0q9 = ECJ.A0q(byteBuffer6, iA0919)) == 0) {
                                strA0B2 = null;
                            } else {
                                int iA0A5 = ECK.A0A(byteBuffer6, sA0q9, iA0A4);
                                strA0B2 = byteBuffer6.hasArray() ? A0B(byteBuffer6, iA0A5) : A0A(byteBuffer6, iA0A5);
                            }
                        } else {
                            strA0B2 = null;
                        }
                        String strA0B5 = "";
                        if (strA0B2 == null) {
                            strA0B2 = "";
                        }
                        if (z) {
                            int iA0920 = C18N.A09(byteBuffer6, iA0A4);
                            if (6 < byteBuffer6.getShort(iA0920) && (sA0E9 = A0E(byteBuffer6, iA0920)) != 0) {
                                int iA0A6 = ECK.A0A(byteBuffer6, sA0E9, iA0A4);
                                strA0B5 = byteBuffer6.hasArray() ? A0B(byteBuffer6, iA0A6) : A0A(byteBuffer6, iA0A6);
                            }
                        }
                        MontageStickerOverlayBounds montageStickerOverlayBoundsA00 = GFC.A00(c32422FJpA0C);
                        if (z) {
                            int iA0921 = C18N.A09(byteBuffer6, iA0A4);
                            if (8 < byteBuffer6.getShort(iA0921) && (sA0F3 = A0F(byteBuffer6, iA0921)) != 0) {
                                int iA025 = A02(byteBuffer6, sA0F3, iA0A4);
                                for (int i5 = 0; i5 < iA025; i5++) {
                                    int iA0922 = C18N.A09(byteBuffer6, iA0A4);
                                    if (8 < byteBuffer6.getShort(iA0922) && (sA0F4 = A0F(byteBuffer6, iA0922)) != 0) {
                                        int iA014 = A01(sA0F4, byteBuffer6, iA0A4, i5);
                                        int iA0923 = C18N.A09(byteBuffer6, iA014);
                                        if (6 < byteBuffer6.getShort(iA0923) && (sA0E7 = A0E(byteBuffer6, iA0923)) != 0) {
                                            int iA0A7 = ECK.A0A(byteBuffer6, sA0E7, iA014);
                                            C32422FJp c32422FJp2 = new C32422FJp();
                                            int iA0924 = C18N.A09(byteBuffer6, iA0A7);
                                            if (6 >= byteBuffer6.getShort(iA0924) || (sA0E8 = A0E(byteBuffer6, iA0924)) == 0) {
                                                c32422FJp2 = null;
                                            } else {
                                                C18Q.A0U(c32422FJp2, byteBuffer6, sA0E8, iA0A7);
                                            }
                                            int iA0925 = C18N.A09(byteBuffer6, iA0A7);
                                            if (4 >= byteBuffer6.getShort(iA0925) || (sA0q8 = ECJ.A0q(byteBuffer6, iA0925)) == 0) {
                                                strA0B3 = null;
                                            } else {
                                                int iA0A8 = ECK.A0A(byteBuffer6, sA0q8, iA0A7);
                                                strA0B3 = byteBuffer6.hasArray() ? A0B(byteBuffer6, iA0A8) : A0A(byteBuffer6, iA0A8);
                                            }
                                            int iA0926 = C18N.A09(byteBuffer6, iA014);
                                            String str = AbstractC33516Fqv.A00[(4 >= byteBuffer6.getShort(iA0926) || (sA0q7 = ECJ.A0q(byteBuffer6, iA0926)) == 0) ? (byte) 0 : byteBuffer6.get(sA0q7 + iA014)];
                                            int iA0927 = C18N.A09(byteBuffer6, iA0A7);
                                            if (8 >= byteBuffer6.getShort(iA0927) || (sA0F5 = A0F(byteBuffer6, iA0927)) == 0) {
                                                strA0B4 = null;
                                            } else {
                                                int iA0A9 = ECK.A0A(byteBuffer6, sA0F5, iA0A7);
                                                strA0B4 = byteBuffer6.hasArray() ? A0B(byteBuffer6, iA0A9) : A0A(byteBuffer6, iA0A9);
                                            }
                                            MontageStickerOverlayBounds montageStickerOverlayBoundsA002 = GFC.A00(c32422FJp2);
                                            C24750yX.A0F(str);
                                            C24750yX.A0F(strA0B3);
                                            C24750yX.A0F(strA0B4);
                                            C24750yX.A0F(montageStickerOverlayBoundsA002);
                                            arrayListA0t.add(new MontageStickerAnimationAsset(montageStickerOverlayBoundsA002, str, strA0B3, strA0B4));
                                        }
                                    }
                                }
                            }
                        }
                        montageFeedbackOverlay = new MontageFeedbackOverlay(new MontageReactionSticker(montageStickerOverlayBoundsA00, C18N.A0d(arrayListA0t), null, strA032, strA0B2, strA0B5));
                    } else {
                        int iA0813 = c32420FJn.A08(14);
                        if (iA0813 != 0) {
                            A0H(c32420FJn, iA0813);
                            int iA0814 = c32420FJn.A08(14);
                            String strA0i2 = iA0814 != 0 ? C18O.A0i(c32420FJn, iA0814) : "";
                            String str2 = AbstractC33521Fr0.A00[A00(c32420FJn, 16)];
                            MontageStickerOverlayBounds montageStickerOverlayBoundsA0Z = ECK.A0Z();
                            C32422FJp c32422FJpA0C2 = c32420FJn.A0C();
                            if (c32422FJpA0C2 != null) {
                                montageStickerOverlayBoundsA0Z = A06(c32422FJpA0C2);
                            }
                            GB1 gb1 = new GB1();
                            gb1.A00(montageStickerOverlayBoundsA0Z);
                            gb1.A03 = str2;
                            C2N6.A07(str2, "style");
                            gb1.A04 = strA0i2;
                            C2N6.A07(strA0i2, "url");
                            int iA076 = c32420FJn.A07();
                            if (iA076 != 0) {
                                int iA077 = AbstractC165647oU.A07(c32420FJn, iA076);
                                ByteBuffer byteBuffer7 = c32420FJn.A01;
                                int iA0928 = C18N.A09(byteBuffer7, iA077);
                                if (4 < byteBuffer7.getShort(iA0928) && (sA0q6 = ECJ.A0q(byteBuffer7, iA0928)) != 0) {
                                    int iA0A10 = ECK.A0A(byteBuffer7, sA0q6, iA077);
                                    int iA0929 = C18N.A09(byteBuffer7, iA0A10);
                                    if (6 < byteBuffer7.getShort(iA0929) && (sA0E4 = A0E(byteBuffer7, iA0929)) != 0 && A02(byteBuffer7, sA0E4, iA0A10) != 0) {
                                        int iA0930 = C18N.A09(byteBuffer7, iA0A10);
                                        if (6 < byteBuffer7.getShort(iA0930) && (sA0E5 = A0E(byteBuffer7, iA0930)) != 0) {
                                            int iA0A11 = ECK.A0A(byteBuffer7, sA0E5, iA0A10) + 4;
                                            int i6 = iA0A11 + byteBuffer7.getInt(iA0A11);
                                            int iA0931 = C18N.A09(byteBuffer7, i6);
                                            gb1.A02 = (6 >= byteBuffer7.getShort(iA0931) || (sA0E6 = A0E(byteBuffer7, iA0931)) == 0) ? null : A0D(byteBuffer7, sA0E6, i6);
                                            int iA0932 = C18N.A09(byteBuffer7, i6);
                                            gb1.A01 = (8 >= byteBuffer7.getShort(iA0932) || (sA0F2 = A0F(byteBuffer7, iA0932)) == 0) ? null : A0D(byteBuffer7, sA0F2, i6);
                                        }
                                    }
                                }
                            }
                            montageFeedbackOverlay = new MontageFeedbackOverlay(new MontageLinkSticker(gb1));
                        } else {
                            int iA0815 = c32420FJn.A08(66);
                            if (iA0815 != 0) {
                                A0G(c32420FJn, iA0815);
                                if (AbstractC165647oU.A0Z(c32420FJn, 58) == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                String str3 = AbstractC33520Fqz.A00[A00(c32420FJn, 62)];
                                MontageStickerOverlayBounds montageStickerOverlayBoundsA0Z2 = ECK.A0Z();
                                C32422FJp c32422FJpA0C3 = c32420FJn.A0C();
                                if (c32422FJpA0C3 != null) {
                                    montageStickerOverlayBoundsA0Z2 = A06(c32422FJpA0C3);
                                }
                                GBY gby = new GBY();
                                int iA0816 = c32420FJn.A08(58);
                                if (iA0816 == 0) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                String strA0i3 = C18O.A0i(c32420FJn, iA0816);
                                gby.A08 = strA0i3;
                                ECF.A1W(strA0i3);
                                GBY gbyA00 = gby.A00(montageStickerOverlayBoundsA0Z2);
                                gbyA00.A0A = str3;
                                gbyA00.A06 = AbstractC165647oU.A0Z(c32420FJn, 56);
                                C32416FJj c32416FJj = new C32416FJj();
                                int iA0817 = c32420FJn.A08(66);
                                if (iA0817 != 0) {
                                    AbstractC165647oU.A1G(c32420FJn, c32416FJj, iA0817);
                                    gbyA00.A04 = AbstractC165647oU.A0Y(c32416FJj);
                                    gbyA00.A00 = AbstractC165647oU.A03(c32416FJj, c32416FJj.A04());
                                    int iA078 = c32416FJj.A07();
                                    gbyA00.A07 = iA078 != 0 ? C18O.A0i(c32416FJj, iA078) : null;
                                    int iA06 = c32416FJj.A06();
                                    if (iA06 != 0) {
                                        int iA079 = AbstractC165647oU.A07(c32416FJj, iA06);
                                        ByteBuffer byteBuffer8 = c32416FJj.A01;
                                        int iA0933 = C18N.A09(byteBuffer8, iA079);
                                        gbyA00.A05 = (4 >= byteBuffer8.getShort(iA0933) || (sA0q5 = ECJ.A0q(byteBuffer8, iA0933)) == 0) ? null : A0D(byteBuffer8, sA0q5, iA079);
                                    }
                                    C32417FJk c32417FJk = new C32417FJk();
                                    int iA0818 = c32416FJj.A08(6);
                                    if (iA0818 != 0) {
                                        AbstractC165647oU.A1G(c32416FJj, c32417FJk, iA0818);
                                        gbyA00.A03 = AbstractC165647oU.A0Z(c32417FJk, 6);
                                        int iA0819 = c32417FJk.A08(4);
                                        if (iA0819 != 0) {
                                            int iA0710 = AbstractC165647oU.A07(c32417FJk, iA0819);
                                            ByteBuffer byteBuffer9 = c32417FJk.A01;
                                            int iA0934 = C18N.A09(byteBuffer9, iA0710);
                                            gbyA00.A02 = (4 >= byteBuffer9.getShort(iA0934) || (sA0q4 = ECJ.A0q(byteBuffer9, iA0934)) == 0) ? null : A0D(byteBuffer9, sA0q4, iA0710);
                                        }
                                    }
                                }
                                montageFeedbackOverlay = new MontageFeedbackOverlay(null, null, null, null, null, null, new MontageFundraiserSticker(gbyA00), null, null, null, null, null, null, null);
                            } else {
                                int iA0820 = c32420FJn.A08(76);
                                if (iA0820 != 0) {
                                    A0G(c32420FJn, iA0820);
                                    C64Z c64zA00 = EJK.A00("StoryOverlaySliderPollSticker");
                                    c64zA00.setString("background_color", AbstractC165647oU.A0Z(c32420FJn, 70));
                                    c64zA00.setString("emoji", AbstractC165647oU.A0Z(c32420FJn, 72));
                                    c64zA00.setString("question_text_color", AbstractC165647oU.A0Z(c32420FJn, 74));
                                    C32419FJm c32419FJm = new C32419FJm();
                                    int iA0821 = c32420FJn.A08(76);
                                    if (iA0821 != 0) {
                                        AbstractC165647oU.A1G(c32420FJn, c32419FJm, iA0821);
                                        cls = C64Z.class;
                                        i = 864418276;
                                        C64Z c64zA0R = ECF.A0R(C58482jf.A00(), "StoryCardSliderPoll", 864418276);
                                        ECF.A1O(c64zA0R, AbstractC165647oU.A0Y(c32419FJm));
                                        c64zA0R.A0A("can_viewer_vote", AbstractC165647oU.A1P(c32419FJm, 6));
                                        c64zA0R.A06("slider_vote_average", AbstractC165647oU.A03(c32419FJm, c32419FJm.A07()));
                                        c64zA0R.A06("viewer_vote", AbstractC165647oU.A03(c32419FJm, c32419FJm.A04()));
                                        c64zA0R.A07("slider_vote_count", AbstractC165647oU.A06(c32419FJm, c32419FJm.A06()));
                                        treeBuilderJNI = c64zA0R;
                                    } else {
                                        cls = C64Z.class;
                                        i = 864418276;
                                        TreeBuilderJNI treeBuilderJNIA0T = ECF.A0T(C58482jf.A00(), cls, "StoryCardSliderPoll", 864418276);
                                        ECF.A1O(treeBuilderJNIA0T, "dummy_id");
                                        treeBuilderJNI = treeBuilderJNIA0T;
                                    }
                                    c64zA00.setTree("slider_poll", treeBuilderJNI.getResult(C58462jc.class, i));
                                    c64zA00.A09(GraphQLStringDefUtil.A00().AVe("GraphQLStoryOverlaySliderStyle", AbstractC33523Fr2.A00[A00(c32420FJn, 78)]), "slider_style");
                                    C32422FJp c32422FJp3 = new C32422FJp();
                                    int iA0822 = c32420FJn.A08(26);
                                    if (iA0822 != 0) {
                                        AbstractC165647oU.A1G(c32420FJn, c32422FJp3, iA0822);
                                    } else {
                                        c32422FJp3 = null;
                                    }
                                    C06D.A02(c32422FJp3);
                                    C24750yX.A0C(c32422FJp3);
                                    C64Z c64zA002 = C58462jc.A00();
                                    c64zA002.A06(Property.ICON_TEXT_FIT_HEIGHT, c32422FJp3.A0C());
                                    c64zA002.A06(Property.ICON_TEXT_FIT_WIDTH, c32422FJp3.A0E());
                                    c64zA002.A06("rotation", c32422FJp3.A0D());
                                    c64zA002.A06("x", c32422FJp3.A0F());
                                    c64zA002.A06("y", c32422FJp3.A0G());
                                    C58462jc c58462jcA01 = c64zA002.A01();
                                    C24750yX.A0C(c58462jcA01);
                                    c64zA00.setTree("voting_control_bounds", (Tree) c58462jcA01);
                                    TreeBuilderJNI treeBuilderJNIA0T2 = ECF.A0T(C58482jf.A00(), cls, "TextWithEntities", -1672642741);
                                    FJF fjf = new FJF();
                                    int iA0823 = c32420FJn.A08(18);
                                    if (iA0823 != 0) {
                                        AbstractC165647oU.A1G(c32420FJn, fjf, iA0823);
                                    } else {
                                        fjf = null;
                                    }
                                    String strA0Y = null;
                                    treeBuilderJNIA0T2.setString("text", fjf != null ? AbstractC165647oU.A0Y(fjf) : null);
                                    c64zA00.setTree("question_text", treeBuilderJNIA0T2.getResult(C58462jc.class, -1672642741));
                                    EJK ejk = (EJK) c64zA00.getResult(EJK.class, 431007235);
                                    MontageStickerOverlayBounds montageStickerOverlayBoundsA0Z3 = ECK.A0Z();
                                    C32422FJp c32422FJpA0C4 = c32420FJn.A0C();
                                    if (c32422FJpA0C4 != null) {
                                        montageStickerOverlayBoundsA0Z3 = A06(c32422FJpA0C4);
                                    }
                                    FJF fjf2 = new FJF();
                                    int iA0824 = c32420FJn.A08(18);
                                    if (iA0824 != 0) {
                                        AbstractC165647oU.A1G(c32420FJn, fjf2, iA0824);
                                        strA0Y = AbstractC165647oU.A0Y(fjf2);
                                    }
                                    String strA0Z = AbstractC165647oU.A0Z(c32420FJn, 72);
                                    String strA0Z2 = AbstractC165647oU.A0Z(c32420FJn, 74);
                                    String strA0Z3 = AbstractC165647oU.A0Z(c32420FJn, 70);
                                    G5H g5h = new G5H();
                                    g5h.A02 = strA0Z3;
                                    g5h.A03 = strA0Z;
                                    g5h.A04 = strA0Y;
                                    g5h.A01 = montageStickerOverlayBoundsA0Z3;
                                    if (!g5h.A07.contains("stickerBounds")) {
                                        HashSet hashSetA0y = C18N.A0y(g5h.A07);
                                        g5h.A07 = hashSetA0y;
                                        hashSetA0y.add("stickerBounds");
                                    }
                                    g5h.A05 = "ig_slider";
                                    g5h.A06 = strA0Z2;
                                    g5h.A00 = ejk;
                                    MontageSliderSticker montageSliderSticker = new MontageSliderSticker();
                                    montageSliderSticker.A03 = g5h.A02;
                                    montageSliderSticker.A04 = g5h.A03;
                                    montageSliderSticker.A05 = g5h.A04;
                                    montageSliderSticker.A00 = ejk;
                                    montageSliderSticker.A02 = g5h.A01;
                                    montageSliderSticker.A06 = "ig_slider";
                                    montageSliderSticker.A07 = strA0Z2;
                                    montageSliderSticker.A01 = null;
                                    montageSliderSticker.A08 = Collections.unmodifiableSet(g5h.A07);
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    montageFeedbackOverlay = new MontageFeedbackOverlay(montageSliderSticker);
                                } else {
                                    int iA0825 = c32420FJn.A08(52);
                                    if (iA0825 != 0) {
                                        A0G(c32420FJn, iA0825);
                                        G5y g5y = new G5y();
                                        C32422FJp c32422FJp4 = new C32422FJp();
                                        int iA0826 = c32420FJn.A08(46);
                                        if (iA0826 != 0) {
                                            AbstractC165647oU.A1G(c32420FJn, c32422FJp4, iA0826);
                                        } else {
                                            c32422FJp4 = null;
                                        }
                                        g5y.A00 = GFC.A00(c32422FJp4);
                                        String str4 = AbstractC33519Fqy.A00[A00(c32420FJn, 48)];
                                        if (str4 != null) {
                                            g5y.A0A = str4;
                                        }
                                        int iA0827 = c32420FJn.A08(50);
                                        if (iA0827 != 0) {
                                            A0H(c32420FJn, iA0827);
                                            g5y.A09 = AbstractC165647oU.A0Z(c32420FJn, 50);
                                        }
                                        String str5 = AbstractC33518Fqx.A00[A00(c32420FJn, 42)];
                                        if (str5 != null) {
                                            g5y.A05 = str5;
                                        }
                                        FJ3 fj3 = new FJ3();
                                        int iA0828 = c32420FJn.A08(44);
                                        if (iA0828 != 0) {
                                            AbstractC165647oU.A1G(c32420FJn, fj3, iA0828);
                                            g5y.A06 = AbstractC165647oU.A0Z(fj3, 6);
                                            g5y.A04 = AbstractC165647oU.A0Y(fj3);
                                            g5y.A03 = A09(fj3);
                                            g5y.A0E = AbstractC165647oU.A1P(fj3, 16);
                                            g5y.A0D = AbstractC165647oU.A1P(fj3, 18);
                                            String str6 = AbstractC33514Fqt.A00[A00(fj3, 14)];
                                            if (str6 != null) {
                                                g5y.A01 = str6;
                                            }
                                            int iA0711 = fj3.A07();
                                            if (iA0711 != 0) {
                                                int iA0712 = AbstractC165647oU.A07(fj3, iA0711);
                                                ByteBuffer byteBuffer10 = fj3.A01;
                                                int iA0935 = C18N.A09(byteBuffer10, iA0712);
                                                g5y.A08 = (8 >= byteBuffer10.getShort(iA0935) || (sA0F = A0F(byteBuffer10, iA0935)) == 0) ? null : A0D(byteBuffer10, sA0F, iA0712);
                                                int iA0936 = C18N.A09(byteBuffer10, iA0712);
                                                g5y.A07 = (6 >= byteBuffer10.getShort(iA0936) || (sA0E3 = A0E(byteBuffer10, iA0936)) == 0) ? null : A0D(byteBuffer10, sA0E3, iA0712);
                                            }
                                            String str7 = AbstractC33515Fqu.A00[A00(fj3, 20)];
                                            if (str7 != null) {
                                                g5y.A0C = str7;
                                            }
                                            String str8 = QBZ.A00[A00(fj3, 22)];
                                            if (str8 != null) {
                                                g5y.A0B = str8;
                                            }
                                            int iA062 = fj3.A06();
                                            if (iA062 != 0) {
                                                int iA0713 = AbstractC165647oU.A07(fj3, iA062);
                                                ByteBuffer byteBuffer11 = fj3.A01;
                                                int iA0937 = C18N.A09(byteBuffer11, iA0713);
                                                if (4 < byteBuffer11.getShort(iA0937) && (sA0q = ECJ.A0q(byteBuffer11, iA0937)) != 0) {
                                                    int iA0A12 = ECK.A0A(byteBuffer11, sA0q, iA0713);
                                                    int iA0938 = C18N.A09(byteBuffer11, iA0A12);
                                                    if (4 < byteBuffer11.getShort(iA0938) && (sA0q2 = ECJ.A0q(byteBuffer11, iA0938)) != 0) {
                                                        int iA0A13 = ECK.A0A(byteBuffer11, sA0q2, iA0A12);
                                                        int iA0939 = C18N.A09(byteBuffer11, iA0A13);
                                                        if (4 < byteBuffer11.getShort(iA0939) && (sA0q3 = ECJ.A0q(byteBuffer11, iA0939)) != 0) {
                                                            String strA0D2 = A0D(byteBuffer11, sA0q3, iA0A13);
                                                            if (strA0D2.length() != 0) {
                                                                g5y.A02 = strA0D2;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            C18960nH.A0E(A05, "event info bar event is null");
                                        }
                                        montageFeedbackOverlay = new MontageFeedbackOverlay(new MontageEventsSticker(g5y));
                                    } else {
                                        int iA0829 = c32420FJn.A08(40);
                                        if (iA0829 != 0) {
                                            A0G(c32420FJn, iA0829);
                                            FJI fji = new FJI();
                                            int iA0830 = c32420FJn.A08(40);
                                            if (iA0830 == 0) {
                                                throw AnonymousClass001.A0O();
                                            }
                                            AbstractC165647oU.A1G(c32420FJn, fji, iA0830);
                                            gl9 = new GL9();
                                            C32422FJp c32422FJpA0C5 = c32420FJn.A0C();
                                            if (c32422FJpA0C5 != null) {
                                                gl9.A02 = A06(c32422FJpA0C5);
                                            }
                                            int iA0831 = c32420FJn.A08(38);
                                            if (iA0831 != 0) {
                                                gl9.A08 = C18O.A0i(c32420FJn, iA0831);
                                            }
                                            int iA0832 = fji.A08(6);
                                            if (iA0832 != 0) {
                                                A0H(fji, iA0832);
                                                gl9.A06 = AbstractC165647oU.A0Z(fji, 6);
                                            }
                                            int iA04 = fji.A04();
                                            if (iA04 != 0) {
                                                A0H(fji, iA04);
                                                gl9.A07 = A09(fji);
                                            }
                                            fks = FKS.A02;
                                        } else {
                                            int iA063 = c32420FJn.A06();
                                            if (iA063 != 0 && C18O.A0i(c32420FJn, iA063) != null) {
                                                int iA064 = c32420FJn.A06();
                                                if (C24750yX.areEqual(iA064 != 0 ? C18O.A0i(c32420FJn, iA064) : null, "StoryOverlayResharedContent")) {
                                                    FJG fjg = new FJG();
                                                    int iA0833 = c32420FJn.A08(36);
                                                    if (iA0833 != 0) {
                                                        AbstractC165647oU.A1G(c32420FJn, fjg, iA0833);
                                                    } else {
                                                        fjg = null;
                                                    }
                                                    gl9 = new GL9();
                                                    C32422FJp c32422FJpA0C6 = c32420FJn.A0C();
                                                    if (c32422FJpA0C6 != null) {
                                                        gl9.A02 = A06(c32422FJpA0C6);
                                                    }
                                                    if (fjg != null) {
                                                        int iA0834 = fjg.A08(6);
                                                        if (iA0834 != 0) {
                                                            int iA0714 = AbstractC165647oU.A07(fjg, iA0834);
                                                            ByteBuffer byteBuffer12 = fjg.A01;
                                                            int iA0940 = C18N.A09(byteBuffer12, iA0714);
                                                            gl9.A01((SXW) EnumHelper.A00(AbstractC57795SvH.A00[(6 >= byteBuffer12.getShort(iA0940) || (sA0E2 = A0E(byteBuffer12, iA0940)) == 0) ? (byte) 0 : byteBuffer12.get(sA0E2 + iA0714)], SXW.A03));
                                                        }
                                                        int iA042 = fjg.A04();
                                                        if (iA042 != 0 && fjg.A0A(iA042) > 0) {
                                                            FJH fjh = new FJH();
                                                            int iA043 = fjg.A04();
                                                            if (iA043 != 0) {
                                                                int iA0941 = fjg.A09(iA043);
                                                                int i7 = iA0941 + fjg.A01.getInt(iA0941);
                                                                ByteBuffer byteBuffer13 = fjg.A01;
                                                                fjh.A00 = i7;
                                                                fjh.A01 = byteBuffer13;
                                                                gl9.A05 = AbstractC165647oU.A0Y(fjh);
                                                                gl9.A03 = AbstractC165647oU.A0Z(fjh, 6);
                                                                gl9.A04 = A09(fjh);
                                                            }
                                                        }
                                                    }
                                                    gl9.A08 = AbstractC165647oU.A0Z(c32420FJn, 32);
                                                    gl9.A06 = AbstractC165647oU.A0Z(c32420FJn, 34);
                                                    int iA0835 = c32420FJn.A08(30);
                                                    if (iA0835 != 0) {
                                                        A0H(c32420FJn, iA0835);
                                                        String strA0Z4 = AbstractC165647oU.A0Z(c32420FJn, 30);
                                                        try {
                                                            strA0Z4 = URLDecoder.decode(strA0Z4, "UTF-8");
                                                        } catch (UnsupportedEncodingException unused) {
                                                        }
                                                        gl9.A07 = strA0Z4;
                                                    }
                                                    fks = FKS.A03;
                                                }
                                            }
                                            int iA065 = c32420FJn.A06();
                                            if (iA065 == 0 || C18O.A0i(c32420FJn, iA065) == null) {
                                                int iA066 = c32420FJn.A06();
                                                if (iA066 != 0 && C18O.A0i(c32420FJn, iA066) != null) {
                                                    int iA067 = c32420FJn.A06();
                                                    if (C24750yX.areEqual(iA067 != 0 ? C18O.A0i(c32420FJn, iA067) : null, "StoryOverlayBloksSticker")) {
                                                        MontageStickerOverlayBounds montageStickerOverlayBoundsA0Z4 = ECK.A0Z();
                                                        C32422FJp c32422FJpA0C7 = c32420FJn.A0C();
                                                        if (c32422FJpA0C7 != null) {
                                                            montageStickerOverlayBoundsA0Z4 = A06(c32422FJpA0C7);
                                                        }
                                                        C34165GAg c34165GAg = new C34165GAg();
                                                        c34165GAg.A00(montageStickerOverlayBoundsA0Z4);
                                                        c34165GAg.A02 = AbstractC57796SvI.A00[A00(c32420FJn, 6)];
                                                        c34165GAg.A01 = A09(c32420FJn);
                                                        montageFeedbackOverlay = new MontageFeedbackOverlay(null, new MontageBloksSticker(c34165GAg), null, null, null, null, null, null, null, null, null, null, null, null);
                                                    }
                                                }
                                            } else {
                                                int iA068 = c32420FJn.A06();
                                                if (C24750yX.areEqual(iA068 != 0 ? C18O.A0i(c32420FJn, iA068) : null, "StoryOverlayTagSticker") && (iA08 = c32420FJn.A08(84)) != 0) {
                                                    A0H(c32420FJn, iA08);
                                                    C32422FJp c32422FJpA0C8 = c32420FJn.A0C();
                                                    if (c32422FJpA0C8 != null) {
                                                        MontageStickerOverlayBounds montageStickerOverlayBoundsA06 = A06(c32422FJpA0C8);
                                                        int iA0836 = c32420FJn.A08(82);
                                                        if (iA0836 != 0) {
                                                            int iA0715 = AbstractC165647oU.A07(c32420FJn, iA0836);
                                                            ByteBuffer byteBuffer14 = c32420FJn.A01;
                                                            int iA0837 = c32420FJn.A08(84);
                                                            if (iA0837 != 0) {
                                                                String strA0i4 = C18O.A0i(c32420FJn, iA0837);
                                                                GAt gAt = new GAt();
                                                                gAt.A00(montageStickerOverlayBoundsA06);
                                                                gAt.A02 = strA0i4;
                                                                C2N6.A07(strA0i4, "tagId");
                                                                String str9 = AbstractC33524Fr3.A00[A00(c32420FJn, 86)];
                                                                gAt.A03 = str9;
                                                                C2N6.A07(str9, "type");
                                                                int iA0942 = C18N.A09(byteBuffer14, iA0715);
                                                                gAt.A01 = (6 >= byteBuffer14.getShort(iA0942) || (sA0E = A0E(byteBuffer14, iA0942)) == 0) ? null : A0D(byteBuffer14, sA0E, iA0715);
                                                                montageFeedbackOverlay = new MontageFeedbackOverlay(new MontageTagSticker(gAt));
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        montageFeedbackOverlay = GL9.A00(gl9, fks);
                                    }
                                }
                            }
                        }
                    }
                }
                builderA0x.add((Object) montageFeedbackOverlay);
            }
        }
        return A05(c5qf, this, c32423FJq, enumC27841Bf, builderA0x, fbUserSession);
    }
}
