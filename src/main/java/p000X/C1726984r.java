package p000X;

import android.net.Uri;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.messaging.model.attribution.AttributionVisibility;
import com.facebook.messaging.model.attribution.ContentAppAttribution;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;
import com.facebook.stickers.model.Sticker;
import com.facebook.stickers.model.StickerCapabilities;
import com.facebook.xapp.messaging.contentsearch.messengerexternalmedia.model.MessengerExternalMediaResource;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* renamed from: X.84r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1726984r implements Function {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0283 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0125 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:211:0x00da A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0323 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0197  */
    @Override // com.google.common.base.Function
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        Object obj2;
        HT4 ht4A0J;
        ImmutableList immutableListA0c;
        String strA0l;
        Uri uriA04;
        ContentAppAttribution contentAppAttribution;
        Enum enumA0h;
        HT4 ht4A0G;
        MessengerExternalMediaResource messengerExternalMediaResource;
        Uri uriA042;
        String strA0v;
        C5VO c5vo;
        String str;
        EnumC118355hZ enumC118355hZ;
        String strA0o;
        Uri uriA043;
        String str2;
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
        if (abstractC1519679d == null || (obj2 = abstractC1519679d.A03) == null || (ht4A0J = C18N.A0J((HT4) obj2, C58462jc.class, 413908252, 1958658617)) == null || (immutableListA0c = ht4A0J.A0c(518641629, C58462jc.class, -1460607292)) == null || immutableListA0c.isEmpty()) {
            ImmutableList immutableListM410of = ImmutableList.m410of();
            C24750yX.A0G(immutableListM410of, 1);
            return new C27201CqW(immutableListM410of, null);
        }
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        ImmutableMap.Builder builderA0O = C18O.A0O();
        C4GG it = ht4A0J.A0c(1167511564, C58462jc.class, -21101368).iterator();
        while (it.hasNext()) {
            HT4 ht4A0V = AbstractC93734aB.A0V(it);
            String strA0t = ht4A0V.A0t(1167410741);
            if (strA0t != null) {
                builderA0O.put(strA0t, ht4A0V);
            }
        }
        ImmutableMap immutableMapBuild = builderA0O.build();
        C4GG it2 = immutableListA0c.iterator();
        while (it2.hasNext()) {
            HT4 ht4A0V2 = AbstractC93734aB.A0V(it2);
            if (ht4A0V2 != null) {
                C4GG it3 = ht4A0V2.A0c(1097546742, C58462jc.class, -1520749572).iterator();
                while (it3.hasNext()) {
                    C58462jc c58462jc = (C58462jc) it3.next();
                    if (c58462jc != null) {
                        String strA0v2 = c58462jc.A0v(GraphQLStringDefUtil.A00(), AbstractC93724aA.A00(21), -537064932);
                        ImmutableList.Builder builder = ImmutableList.builder();
                        Uri uri = Uri.EMPTY;
                        ImmutableList immutableListA1K = c58462jc.A1K(103772132, 134638159);
                        int size = immutableListA1K != null ? immutableListA1K.size() : 0;
                        String str3 = null;
                        for (int i = 0; i < Math.min(size, 2); i++) {
                            HT4 ht4A0G2 = AbstractC165607oQ.A0G(immutableListA1K, i);
                            if (ht4A0G2 != null && strA0v2 != null && (strA0v = ht4A0G2.A0v(GraphQLStringDefUtil.A00(), "GraphQLMessengerPlatformMediaType", -1268779017)) != null) {
                                switch (strA0v2.hashCode()) {
                                    case -1172269795:
                                        str = "STICKER";
                                        if (strA0v2.equals(str)) {
                                            throw AbstractC10760Rg.A04("Unknown result type: ", strA0v2);
                                        }
                                        c5vo = C5VO.A0G;
                                        enumC118355hZ = (EnumC118355hZ) AbstractC205119oD.A02.get(strA0v);
                                        strA0o = ht4A0G2.A0o();
                                        if (strA0o != null) {
                                            try {
                                                uriA043 = C0C4.A04(strA0o);
                                            } catch (SecurityException | UnsupportedOperationException unused) {
                                                uriA043 = null;
                                            }
                                        } else {
                                            uriA043 = Uri.EMPTY;
                                        }
                                        C5VS c5vsA00 = C5VS.A00();
                                        c5vsA00.A03(uriA043 == null ? Uri.EMPTY : uriA043);
                                        c5vsA00.A0D = uriA043;
                                        AbstractC165647oU.A14(ht4A0G2, c5vsA00);
                                        c5vsA00.A0R = c5vo;
                                        c5vsA00.A07 = ht4A0G2.getIntValue(-1796325715);
                                        c5vsA00.A0Z = new MediaResourceSendSource(C5VY.A05, C5VZ.A07);
                                        if (enumC118355hZ == null) {
                                            enumC118355hZ = EnumC118355hZ.A06;
                                        }
                                        c5vsA00.A0x = enumC118355hZ.value;
                                        c5vsA00.A0h = ht4A0G2.A0s();
                                        MediaResource mediaResourceA0p = AbstractC93734aB.A0p(c5vsA00);
                                        str2 = mediaResourceA0p.A0i;
                                        if (str2 != null) {
                                            str3 = str2;
                                        }
                                        if (i == 0) {
                                            builder.add((Object) mediaResourceA0p);
                                            break;
                                        } else if (i == 1) {
                                            uri = mediaResourceA0p.A0G;
                                            break;
                                        } else {
                                            break;
                                        }
                                    case -389862556:
                                        if (!strA0v2.equals("ANIMATION")) {
                                            throw AbstractC10760Rg.A04("Unknown result type: ", strA0v2);
                                        }
                                        c5vo = (strA0v.equals("MP4") || strA0v.equals("WEBM")) ? C5VO.A0I : C5VO.A0G;
                                        enumC118355hZ = (EnumC118355hZ) AbstractC205119oD.A02.get(strA0v);
                                        strA0o = ht4A0G2.A0o();
                                        if (strA0o != null) {
                                        }
                                        C5VS c5vsA002 = C5VS.A00();
                                        c5vsA002.A03(uriA043 == null ? Uri.EMPTY : uriA043);
                                        c5vsA002.A0D = uriA043;
                                        AbstractC165647oU.A14(ht4A0G2, c5vsA002);
                                        c5vsA002.A0R = c5vo;
                                        c5vsA002.A07 = ht4A0G2.getIntValue(-1796325715);
                                        c5vsA002.A0Z = new MediaResourceSendSource(C5VY.A05, C5VZ.A07);
                                        if (enumC118355hZ == null) {
                                        }
                                        c5vsA002.A0x = enumC118355hZ.value;
                                        c5vsA002.A0h = ht4A0G2.A0s();
                                        MediaResource mediaResourceA0p2 = AbstractC93734aB.A0p(c5vsA002);
                                        str2 = mediaResourceA0p2.A0i;
                                        if (str2 != null) {
                                        }
                                        if (i == 0) {
                                        }
                                        break;
                                    case 76105234:
                                        str = "PHOTO";
                                        if (strA0v2.equals(str)) {
                                        }
                                        break;
                                    case 81665115:
                                        if (!strA0v2.equals("VIDEO")) {
                                            throw AbstractC10760Rg.A04("Unknown result type: ", strA0v2);
                                        }
                                        c5vo = C5VO.A0I;
                                        enumC118355hZ = (EnumC118355hZ) AbstractC205119oD.A02.get(strA0v);
                                        strA0o = ht4A0G2.A0o();
                                        if (strA0o != null) {
                                        }
                                        C5VS c5vsA0022 = C5VS.A00();
                                        c5vsA0022.A03(uriA043 == null ? Uri.EMPTY : uriA043);
                                        c5vsA0022.A0D = uriA043;
                                        AbstractC165647oU.A14(ht4A0G2, c5vsA0022);
                                        c5vsA0022.A0R = c5vo;
                                        c5vsA0022.A07 = ht4A0G2.getIntValue(-1796325715);
                                        c5vsA0022.A0Z = new MediaResourceSendSource(C5VY.A05, C5VZ.A07);
                                        if (enumC118355hZ == null) {
                                        }
                                        c5vsA0022.A0x = enumC118355hZ.value;
                                        c5vsA0022.A0h = ht4A0G2.A0s();
                                        MediaResource mediaResourceA0p22 = AbstractC93734aB.A0p(c5vsA0022);
                                        str2 = mediaResourceA0p22.A0i;
                                        if (str2 != null) {
                                        }
                                        if (i == 0) {
                                        }
                                        break;
                                    default:
                                        throw AbstractC10760Rg.A04("Unknown result type: ", strA0v2);
                                }
                            }
                        }
                        String str4 = "STICKER";
                        boolean zEquals = "STICKER".equals(strA0v2);
                        if (zEquals) {
                            boolean z = "237759909591655".equals(c58462jc.A0t(1167410741)) ? false : true;
                            String strA0t2 = c58462jc.A0t(1167410741);
                            C58462jc c58462jc2 = strA0t2 != null ? (C58462jc) immutableMapBuild.get(strA0t2) : null;
                            MediaResource mediaResourceA0p3 = null;
                            Uri uriA044 = null;
                            mediaResourceA0p3 = null;
                            mediaResourceA0p3 = null;
                            String strA0o2 = "";
                            ImmutableList.m410of();
                            ImmutableList immutableListBuild = builder.build();
                            C2N6.A07(immutableListBuild, "mediaItems");
                            String str5 = strA0t2;
                            if (strA0t2 == null) {
                                str5 = "";
                            }
                            C2N6.A07(str5, "appId");
                            if (c58462jc2 == null || (strA0l = c58462jc2.A0l()) == null) {
                                strA0l = "";
                            }
                            String strA0t3 = c58462jc.A0t(-1819551619);
                            if (strA0t3 == null) {
                                strA0t3 = "";
                            }
                            if (!zEquals || z) {
                                HT4 ht4A0J2 = C18N.A0J(c58462jc, C58462jc.class, -896505829, 1135133710);
                                if (z) {
                                    strA0v2 = "ANIMATION";
                                }
                                String string = null;
                                if (ht4A0J2 != null && strA0v2 != null) {
                                    String strA0o3 = ht4A0J2.A0o();
                                    if (strA0o3 != null) {
                                        try {
                                            uriA04 = C0C4.A04(strA0o3);
                                        } catch (SecurityException | UnsupportedOperationException unused2) {
                                            uriA04 = null;
                                        }
                                    } else {
                                        uriA04 = Uri.EMPTY;
                                    }
                                    if (c58462jc2 != null) {
                                        ImmutableList immutableListA1K2 = c58462jc2.A1K(3226745, 346863255);
                                        if (immutableListA1K2 != null && !immutableListA1K2.isEmpty() && (ht4A0G = AbstractC165607oQ.A0G(immutableListA1K2, 0)) != null) {
                                            strA0o2 = ht4A0G.A0o();
                                        }
                                        GBV gbv = new GBV();
                                        if (strA0t2 == null) {
                                            strA0t2 = "";
                                        }
                                        gbv.A04 = strA0t2;
                                        String strA0l2 = c58462jc2.A0l();
                                        if (strA0l2 == null) {
                                            strA0l2 = "";
                                        }
                                        gbv.A06 = strA0l2;
                                        String strA0t4 = c58462jc2.A0t(-1171049866);
                                        if (strA0t4 == null) {
                                            strA0t4 = "";
                                        }
                                        gbv.A07 = strA0t4;
                                        gbv.A09 = strA0o2 != null ? strA0o2 : "";
                                        gbv.A01 = AttributionVisibility.A06;
                                        contentAppAttribution = new ContentAppAttribution(gbv);
                                    } else {
                                        contentAppAttribution = null;
                                    }
                                    String strA0t5 = ht4A0J2.A0t(-196041627);
                                    if (strA0t5 != null) {
                                        switch (strA0v2.hashCode()) {
                                            case -1172269795:
                                                if (!strA0v2.equals(str4)) {
                                                    throw AbstractC10760Rg.A04("Unknown result type: ", strA0v2);
                                                }
                                                EnumC198239Yd enumC198239Yd = EnumC198239Yd.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                                                enumA0h = ht4A0J2.A0h(enumC198239Yd, -380219146);
                                                C5VS c5vsA003 = C5VS.A00();
                                                c5vsA003.A03(uriA04 != null ? Uri.EMPTY : uriA04);
                                                c5vsA003.A0D = uriA04;
                                                c5vsA003.A1A = true;
                                                AbstractC165647oU.A14(ht4A0J2, c5vsA003);
                                                c5vsA003.A0R = c5vo;
                                                c5vsA003.A0x = strA0t5;
                                                if (enumA0h != null && enumA0h != enumC198239Yd) {
                                                    string = enumA0h.toString();
                                                }
                                                c5vsA003.A0s = string;
                                                c5vsA003.A0J = contentAppAttribution;
                                                c5vsA003.A18 = z;
                                                c5vsA003.A07 = ht4A0J2.getIntValue(-1796325715);
                                                c5vsA003.A0Z = new MediaResourceSendSource(C5VY.A05, C5VZ.A07);
                                                c5vsA003.A0h = str3;
                                                mediaResourceA0p3 = AbstractC93734aB.A0p(c5vsA003);
                                                break;
                                            case -389862556:
                                                if (!strA0v2.equals("ANIMATION")) {
                                                    throw AbstractC10760Rg.A04("Unknown result type: ", strA0v2);
                                                }
                                                C5VO c5vo2 = strA0t5.toLowerCase(Locale.US).startsWith("video") ? C5VO.A0I : C5VO.A0G;
                                                EnumC198239Yd enumC198239Yd2 = EnumC198239Yd.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                                                enumA0h = ht4A0J2.A0h(enumC198239Yd2, -380219146);
                                                C5VS c5vsA0032 = C5VS.A00();
                                                c5vsA0032.A03(uriA04 != null ? Uri.EMPTY : uriA04);
                                                c5vsA0032.A0D = uriA04;
                                                c5vsA0032.A1A = true;
                                                AbstractC165647oU.A14(ht4A0J2, c5vsA0032);
                                                c5vsA0032.A0R = c5vo2;
                                                c5vsA0032.A0x = strA0t5;
                                                if (enumA0h != null) {
                                                    string = enumA0h.toString();
                                                }
                                                c5vsA0032.A0s = string;
                                                c5vsA0032.A0J = contentAppAttribution;
                                                c5vsA0032.A18 = z;
                                                c5vsA0032.A07 = ht4A0J2.getIntValue(-1796325715);
                                                c5vsA0032.A0Z = new MediaResourceSendSource(C5VY.A05, C5VZ.A07);
                                                c5vsA0032.A0h = str3;
                                                mediaResourceA0p3 = AbstractC93734aB.A0p(c5vsA0032);
                                                break;
                                                break;
                                            case 76105234:
                                                str4 = "PHOTO";
                                                if (!strA0v2.equals(str4)) {
                                                }
                                                EnumC198239Yd enumC198239Yd22 = EnumC198239Yd.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                                                enumA0h = ht4A0J2.A0h(enumC198239Yd22, -380219146);
                                                C5VS c5vsA00322 = C5VS.A00();
                                                c5vsA00322.A03(uriA04 != null ? Uri.EMPTY : uriA04);
                                                c5vsA00322.A0D = uriA04;
                                                c5vsA00322.A1A = true;
                                                AbstractC165647oU.A14(ht4A0J2, c5vsA00322);
                                                c5vsA00322.A0R = c5vo2;
                                                c5vsA00322.A0x = strA0t5;
                                                if (enumA0h != null) {
                                                }
                                                c5vsA00322.A0s = string;
                                                c5vsA00322.A0J = contentAppAttribution;
                                                c5vsA00322.A18 = z;
                                                c5vsA00322.A07 = ht4A0J2.getIntValue(-1796325715);
                                                c5vsA00322.A0Z = new MediaResourceSendSource(C5VY.A05, C5VZ.A07);
                                                c5vsA00322.A0h = str3;
                                                mediaResourceA0p3 = AbstractC93734aB.A0p(c5vsA00322);
                                                break;
                                            case 81665115:
                                                if (!strA0v2.equals("VIDEO")) {
                                                    throw AbstractC10760Rg.A04("Unknown result type: ", strA0v2);
                                                }
                                                EnumC198239Yd enumC198239Yd222 = EnumC198239Yd.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                                                enumA0h = ht4A0J2.A0h(enumC198239Yd222, -380219146);
                                                C5VS c5vsA003222 = C5VS.A00();
                                                c5vsA003222.A03(uriA04 != null ? Uri.EMPTY : uriA04);
                                                c5vsA003222.A0D = uriA04;
                                                c5vsA003222.A1A = true;
                                                AbstractC165647oU.A14(ht4A0J2, c5vsA003222);
                                                c5vsA003222.A0R = c5vo2;
                                                c5vsA003222.A0x = strA0t5;
                                                if (enumA0h != null) {
                                                }
                                                c5vsA003222.A0s = string;
                                                c5vsA003222.A0J = contentAppAttribution;
                                                c5vsA003222.A18 = z;
                                                c5vsA003222.A07 = ht4A0J2.getIntValue(-1796325715);
                                                c5vsA003222.A0Z = new MediaResourceSendSource(C5VY.A05, C5VZ.A07);
                                                c5vsA003222.A0h = str3;
                                                mediaResourceA0p3 = AbstractC93734aB.A0p(c5vsA003222);
                                                break;
                                            default:
                                                throw AbstractC10760Rg.A04("Unknown result type: ", strA0v2);
                                        }
                                    }
                                }
                                messengerExternalMediaResource = new MessengerExternalMediaResource(uri, mediaResourceA0p3, immutableListBuild, str5, strA0l, strA0t3);
                            } else {
                                MessengerExternalMediaResource messengerExternalMediaResource2 = new MessengerExternalMediaResource(uri, null, immutableListBuild, str5, strA0l, strA0t3);
                                if (AbstractC165607oQ.A0G(immutableListA1K, 0).A0o() != null) {
                                    try {
                                        uriA042 = C0C4.A04(AbstractC165607oQ.A0G(immutableListA1K, 0).A0o());
                                    } catch (SecurityException | UnsupportedOperationException unused3) {
                                        uriA042 = null;
                                    }
                                } else {
                                    uriA042 = Uri.EMPTY;
                                }
                                if (immutableListA1K.size() <= 1) {
                                    uriA044 = uriA042;
                                } else if (AbstractC165607oQ.A0G(immutableListA1K, 1).A0o() != null) {
                                    try {
                                        uriA044 = C0C4.A04(AbstractC165607oQ.A0G(immutableListA1K, 1).A0o());
                                    } catch (SecurityException | UnsupportedOperationException unused4) {
                                    }
                                } else {
                                    uriA044 = Uri.EMPTY;
                                }
                                StickerCapabilities stickerCapabilitiesA00 = AbstractC1718680i.A00();
                                C143476nB c143476nB = new C143476nB();
                                c143476nB.A01 = uriA044;
                                if (uriA042 == null) {
                                    uriA042 = Uri.EMPTY;
                                }
                                c143476nB.A08 = uriA042;
                                String strA0t6 = c58462jc.A0t(-1819551619);
                                if (strA0t6 == null) {
                                    strA0t6 = "";
                                }
                                c143476nB.A0D = strA0t6;
                                c143476nB.A0F = "2191329907595522";
                                c143476nB.A03(stickerCapabilitiesA00);
                                String strA0s = AbstractC165607oQ.A0G(immutableListA1K, 0).A0s();
                                if (strA0s == null) {
                                    strA0s = "";
                                }
                                c143476nB.A0E = strA0s;
                                Sticker stickerA00 = c143476nB.A00();
                                C2N6.A07(stickerA00, "sticker");
                                C42700KHs c42700KHs = new C42700KHs();
                                c42700KHs.A01 = messengerExternalMediaResource2;
                                C2N6.A07(stickerA00, "sticker");
                                c42700KHs.A00 = stickerA00;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                messengerExternalMediaResource = c42700KHs;
                            }
                            builderA0x.add((Object) messengerExternalMediaResource);
                        }
                    }
                }
            }
        }
        return new C27201CqW(builderA0x.build(), ht4A0J.A0t(1862906308));
    }

    @Override // com.google.common.base.Function
    public boolean equals(Object obj) {
        return false;
    }
}
