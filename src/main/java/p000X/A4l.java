package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.messaging.model.attribution.AttributionVisibility;
import com.facebook.messaging.model.attribution.ContentAppAttribution;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;
import com.facebook.p116ui.media.externalmedia.ExternalMediaGraphQLResult;
import com.facebook.stickers.model.StickerCapabilities;
import com.google.common.collect.ImmutableList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes5.dex */
public final class A4l {
    public static final C64352vo A00(FbUserSession fbUserSession, C208119uL c208119uL) {
        String str;
        String str2;
        C24750yX.A0G(fbUserSession, 0);
        C64352vo c64352vo = new C64352vo(129);
        C38941mF c38941mF = C38941mF.A00;
        C2L6 c2l6 = new C2L6(c38941mF);
        c2l6.A0r("query", c208119uL.A07);
        switch (c208119uL.A06.intValue()) {
            case 1:
                str = "MEDIAFY";
                break;
            case 2:
                str = "TRENDING";
                break;
            case 3:
                str = "SAMPLE";
                break;
            default:
                str = "SEARCH";
                break;
        }
        c2l6.A0r("query_type", str);
        ImmutableList immutableList = c208119uL.A04;
        C77173i9 c77173i9 = new C77173i9(c38941mF);
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            c77173i9.A0i(((EnumC39892Iwb) c4ggA0e.next()).jsonValue);
        }
        c2l6.A0i(c77173i9, "result_types");
        switch (c208119uL.A05.intValue()) {
            case 1:
                str2 = "RESULT_TYPE";
                break;
            case 2:
                str2 = "PLATFORM_FBID";
                break;
            default:
                str2 = "UNGROUPED";
                break;
        }
        c2l6.A0r("group_by", str2);
        c2l6.A0n("num", c208119uL.A00);
        C208429vK c208429vK = C21067A0y.A04;
        c2l6.A0i(c208429vK.A00(c208119uL.A03), "media_params");
        c2l6.A0i(c208429vK.A00(c208119uL.A02), "app_icon_params");
        ImmutableList immutableList2 = c208119uL.A01;
        if (immutableList2 != null) {
            C77173i9 c77173i92 = new C77173i9(c38941mF);
            Iterator<E> it = immutableList2.iterator();
            while (it.hasNext()) {
                c77173i92.A0i(((C9YS) it.next()).value);
            }
            c2l6.A0i(c77173i92, "app_fbid_filter");
        }
        if ("FB_INTERFACE".length() != 0) {
            c2l6.A0r("search_interface", "FB_INTERFACE");
        }
        c2l6.A0r("group_id", null);
        c2l6.A0r("result_cursor", null);
        c2l6.A0r("feedback_id", null);
        if ("FB_CAMERA_PLATFORM".length() != 0) {
            c2l6.A0r("filter_type", "FB_CAMERA_PLATFORM");
        }
        c64352vo.A05(c2l6.toString(), "request");
        c64352vo.A05(C18P.A0b(C1CO.A03(), 72343097694692901L), "is_pagination_enabled");
        return c64352vo;
    }

    public static C64352vo A01(ImmutableList immutableList, ImmutableList immutableList2, ImmutableList immutableList3, ImmutableList immutableList4, Integer num, String str, String str2, String str3, String str4, int i) {
        C64352vo c64352vo = new C64352vo(129);
        C38941mF c38941mF = C38941mF.A00;
        C2L6 c2l6 = new C2L6(c38941mF);
        c2l6.A0r("query", str2);
        c2l6.A0r("query_type", num.intValue() != 0 ? "TRENDING" : "SEARCH");
        C77173i9 c77173i9 = new C77173i9(c38941mF);
        C4GG c4ggA0e = C18N.A0e(immutableList4);
        while (c4ggA0e.hasNext()) {
            c77173i9.A0i(((EnumC39892Iwb) c4ggA0e.next()).jsonValue);
        }
        c2l6.A0i(c77173i9, "result_types");
        c2l6.A0r("group_by", "UNGROUPED");
        c2l6.A0n("num", i);
        C208429vK c208429vK = C21067A0y.A04;
        c2l6.A0i(c208429vK.A00(immutableList3), "media_params");
        c2l6.A0i(c208429vK.A00(immutableList2), "app_icon_params");
        if (immutableList != null) {
            C77173i9 c77173i92 = new C77173i9(c38941mF);
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                c77173i92.A0i(((C9YS) it.next()).value);
            }
            c2l6.A0i(c77173i92, "app_fbid_filter");
        }
        if (str4 != null && str4.length() != 0) {
            c2l6.A0r("search_interface", str4);
        }
        c2l6.A0r("group_id", null);
        c2l6.A0r("result_cursor", str3);
        c2l6.A0r("feedback_id", null);
        if (str != null && str.length() != 0) {
            c2l6.A0r("filter_type", str);
        }
        c64352vo.A05(c2l6.toString(), "request");
        c64352vo.A05(C18P.A0b(C1CO.A03(), 72343097694692901L), "is_pagination_enabled");
        return c64352vo;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0101 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x037c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0327 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final JS7 A02(C58462jc c58462jc) {
        ExternalMediaGraphQLResult externalMediaGraphQLResult;
        Uri uriA04;
        Uri uriA042;
        Uri uriA043;
        String str;
        String strA00;
        C24750yX.A0G(c58462jc, 0);
        HashMap mapA0w = AnonymousClass001.A0w();
        C58462jc c58462jcA0K = C18N.A0K(c58462jc, 413908252, 1243559959);
        if (c58462jcA0K == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ImmutableList immutableListA0c = c58462jcA0K.A0c(1167511564, C58462jc.class, -1798699846);
        C4GG c4ggA0e = C18N.A0e(immutableListA0c);
        while (c4ggA0e.hasNext()) {
            HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0e);
            String strA0t = ht4A0V.A0t(1167410741);
            if (strA0t == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            mapA0w.put(strA0t, ht4A0V);
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG c4ggA0e2 = C18N.A0e(c58462jcA0K.A1K(518641629, 299748630));
        while (c4ggA0e2.hasNext()) {
            C4GG c4ggA0e3 = C18N.A0e(((C58462jc) c4ggA0e2.next()).A1K(1097546742, 1145238167));
            while (c4ggA0e3.hasNext()) {
                C58462jc c58462jc2 = (C58462jc) c4ggA0e3.next();
                C24750yX.A0F(c58462jc2);
                String strA0v = c58462jc2.A0v(GraphQLStringDefUtil.A00(), AbstractC93724aA.A00(21), -537064932);
                String str2 = "STICKER";
                if ("STICKER".equals(strA0v) && !C24750yX.areEqual(C9YS.A03.value, c58462jc2.A0t(1167410741))) {
                    strA0v = "ANIMATION";
                }
                ImmutableList.Builder builder2 = ImmutableList.builder();
                ImmutableList immutableListA1K = c58462jc2.A1K(103772132, 774208586);
                C4GG c4ggA0e4 = C18N.A0e(immutableListA1K);
                while (c4ggA0e4.hasNext()) {
                    HT4 ht4A0V2 = AbstractC93734aB.A0V(c4ggA0e4);
                    C24750yX.A0F(ht4A0V2);
                    if (strA0v == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    String strA0o = ht4A0V2.A0o();
                    if (strA0o == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    Uri uriA0F = AbstractC93734aB.A0F(strA0o);
                    C5VS c5vsA00 = C5VS.A00();
                    c5vsA00.A0G = uriA0F;
                    c5vsA00.A0D = uriA0F;
                    c5vsA00.A0Z = new MediaResourceSendSource(C5VY.A05, C5VZ.A07);
                    AbstractC165647oU.A14(ht4A0V2, c5vsA00);
                    String strA0v2 = ht4A0V2.A0v(GraphQLStringDefUtil.A00(), "GraphQLMessengerPlatformMediaType", -1268779017);
                    switch (strA0v.hashCode()) {
                        case -1172269795:
                            str = "STICKER";
                            if (!strA0v.equals(str)) {
                                throw AbstractC10760Rg.A04("Unknown result type: ", strA0v);
                            }
                            c5vsA00.A0R = c5vo;
                            if (strA0v2 != null) {
                                throw AnonymousClass001.A0L("Required value was null.");
                            }
                            switch (strA0v2.hashCode()) {
                                case -2043608161:
                                    if (!strA0v2.equals("LOTTIE")) {
                                        throw AbstractC10760Rg.A04("Unknown result format: ", strA0v2);
                                    }
                                    strA00 = "image/lottie";
                                    c5vsA00.A0x = strA00;
                                    c5vsA00.A0h = ht4A0V2.A0s();
                                    builder2.add((Object) AbstractC93734aB.A0p(c5vsA00));
                                case -1411889875:
                                    if (!strA0v2.equals("KEYFRAMES2")) {
                                        throw AbstractC10760Rg.A04("Unknown result format: ", strA0v2);
                                    }
                                    strA00 = "image/x.fb.keyframes";
                                    c5vsA00.A0x = strA00;
                                    c5vsA00.A0h = ht4A0V2.A0s();
                                    builder2.add((Object) AbstractC93734aB.A0p(c5vsA00));
                                case 70564:
                                    if (!strA0v2.equals("GIF")) {
                                        throw AbstractC10760Rg.A04("Unknown result format: ", strA0v2);
                                    }
                                    strA00 = "image/gif";
                                    c5vsA00.A0x = strA00;
                                    c5vsA00.A0h = ht4A0V2.A0s();
                                    builder2.add((Object) AbstractC93734aB.A0p(c5vsA00));
                                case 73665:
                                    if (!strA0v2.equals("JPG")) {
                                        throw AbstractC10760Rg.A04("Unknown result format: ", strA0v2);
                                    }
                                    strA00 = "image/jpeg";
                                    c5vsA00.A0x = strA00;
                                    c5vsA00.A0h = ht4A0V2.A0s();
                                    builder2.add((Object) AbstractC93734aB.A0p(c5vsA00));
                                case 76529:
                                    if (!strA0v2.equals("MP4")) {
                                        throw AbstractC10760Rg.A04("Unknown result format: ", strA0v2);
                                    }
                                    strA00 = "video/mp4";
                                    c5vsA00.A0x = strA00;
                                    c5vsA00.A0h = ht4A0V2.A0s();
                                    builder2.add((Object) AbstractC93734aB.A0p(c5vsA00));
                                case 79369:
                                    if (!strA0v2.equals("PNG")) {
                                        throw AbstractC10760Rg.A04("Unknown result format: ", strA0v2);
                                    }
                                    strA00 = "image/png";
                                    c5vsA00.A0x = strA00;
                                    c5vsA00.A0h = ht4A0V2.A0s();
                                    builder2.add((Object) AbstractC93734aB.A0p(c5vsA00));
                                case 2660249:
                                    if (!strA0v2.equals("WEBM")) {
                                        throw AbstractC10760Rg.A04("Unknown result format: ", strA0v2);
                                    }
                                    strA00 = AbstractC93724aA.A00(493);
                                    c5vsA00.A0x = strA00;
                                    c5vsA00.A0h = ht4A0V2.A0s();
                                    builder2.add((Object) AbstractC93734aB.A0p(c5vsA00));
                                case 2660252:
                                    if (!strA0v2.equals("WEBP")) {
                                        throw AbstractC10760Rg.A04("Unknown result format: ", strA0v2);
                                    }
                                    strA00 = "image/webp";
                                    c5vsA00.A0x = strA00;
                                    c5vsA00.A0h = ht4A0V2.A0s();
                                    builder2.add((Object) AbstractC93734aB.A0p(c5vsA00));
                                default:
                                    throw AbstractC10760Rg.A04("Unknown result format: ", strA0v2);
                            }
                        case -389862556:
                            if (!strA0v.equals("ANIMATION")) {
                                throw AbstractC10760Rg.A04("Unknown result type: ", strA0v);
                            }
                            C5VO c5vo = (strA0v2 == null || !(strA0v2.equals("WEBM") || strA0v2.equals("MP4"))) ? C5VO.A0G : C5VO.A0I;
                            c5vsA00.A0R = c5vo;
                            if (strA0v2 != null) {
                            }
                            break;
                        case 76105234:
                            str = "PHOTO";
                            if (!strA0v.equals(str)) {
                            }
                            c5vsA00.A0R = c5vo;
                            if (strA0v2 != null) {
                            }
                            break;
                        case 81665115:
                            if (!strA0v.equals("VIDEO")) {
                                throw AbstractC10760Rg.A04("Unknown result type: ", strA0v);
                            }
                            c5vsA00.A0R = c5vo;
                            if (strA0v2 != null) {
                            }
                            break;
                        default:
                            throw AbstractC10760Rg.A04("Unknown result type: ", strA0v);
                    }
                }
                if ("STICKER".equals(strA0v)) {
                    EnumC39774Iuh enumC39774Iuh = EnumC39774Iuh.A04;
                    String strA0t2 = c58462jc2.A0t(1167410741);
                    String strA0t3 = c58462jc2.A0t(-1819551619);
                    String strA0o2 = AbstractC165607oQ.A0G(immutableListA1K, 0).A0o();
                    Uri uriA044 = strA0o2 != null ? C0C4.A04(strA0o2) : null;
                    if (immutableListA1K.size() > 1) {
                        String strA0o3 = AbstractC165607oQ.A0G(immutableListA1K, 1).A0o();
                        uriA04 = strA0o3 != null ? C0C4.A04(strA0o3) : null;
                    } else {
                        uriA04 = uriA044;
                    }
                    C4GG c4ggA0e5 = C18N.A0e(immutableListA1K);
                    while (true) {
                        uriA042 = null;
                        if (c4ggA0e5.hasNext()) {
                            HT4 ht4A0V3 = AbstractC93734aB.A0V(c4ggA0e5);
                            if ("LOTTIE".equals(ht4A0V3.A0v(GraphQLStringDefUtil.A00(), "GraphQLMessengerPlatformMediaType", -1268779017))) {
                                String strA0o4 = ht4A0V3.A0o();
                                uriA043 = strA0o4 != null ? C0C4.A04(strA0o4) : null;
                                uriA04 = uriA044;
                            }
                        } else {
                            uriA043 = null;
                        }
                    }
                    C4GG c4ggA0e6 = C18N.A0e(immutableListA1K);
                    while (true) {
                        if (c4ggA0e6.hasNext()) {
                            HT4 ht4A0V4 = AbstractC93734aB.A0V(c4ggA0e6);
                            if ("KEYFRAMES2".equals(ht4A0V4.A0v(GraphQLStringDefUtil.A00(), "GraphQLMessengerPlatformMediaType", -1268779017))) {
                                String strA0o5 = ht4A0V4.A0o();
                                uriA042 = strA0o5 != null ? C0C4.A04(strA0o5) : null;
                            }
                        }
                    }
                    StickerCapabilities stickerCapabilitiesA00 = AbstractC1718680i.A00();
                    C143476nB c143476nB = new C143476nB();
                    c143476nB.A01 = uriA04;
                    c143476nB.A04 = uriA043;
                    if (uriA044 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    c143476nB.A08 = uriA044;
                    c143476nB.A02 = uriA042;
                    String strA0t4 = c58462jc2.A0t(-1819551619);
                    if (strA0t4 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    c143476nB.A0D = strA0t4;
                    c143476nB.A0F = "2191329907595522";
                    c143476nB.A0A = EnumC143496nE.REGULAR;
                    c143476nB.A03(stickerCapabilitiesA00);
                    c143476nB.A0E = AbstractC165607oQ.A0G(immutableListA1K, 0).A0s();
                    externalMediaGraphQLResult = new ExternalMediaGraphQLResult(c143476nB.A00(), null, enumC39774Iuh, builder2.build(), strA0t2, strA0t3);
                } else {
                    String strA0t5 = c58462jc2.A0t(1167410741);
                    if (strA0t5 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    HT4 ht4A0J = C18N.A0J(c58462jc2, C58462jc.class, -896505829, 1370779737);
                    if (ht4A0J == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    if (strA0v == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    HT4 ht4 = (HT4) mapA0w.get(strA0t5);
                    String strA0o6 = ht4A0J.A0o();
                    if (strA0o6 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    ContentAppAttribution contentAppAttribution = null;
                    Uri uriA0F2 = AbstractC93734aB.A0F(strA0o6);
                    Enum enumA0h = ht4A0J.A0h(EnumC198239Yd.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -380219146);
                    String string = enumA0h != null ? enumA0h.toString() : null;
                    if (ht4 != null) {
                        GBV gbv = new GBV();
                        gbv.A04 = strA0t5;
                        gbv.A06 = ht4.A0l();
                        gbv.A07 = ht4.A0t(-1171049866);
                        gbv.A01 = AttributionVisibility.A06;
                        contentAppAttribution = new ContentAppAttribution(gbv);
                    }
                    C5VS c5vsA002 = C5VS.A00();
                    c5vsA002.A0G = uriA0F2;
                    c5vsA002.A0D = uriA0F2;
                    c5vsA002.A0Z = new MediaResourceSendSource(C5VY.A05, C5VZ.A07);
                    c5vsA002.A1A = true;
                    AbstractC165647oU.A14(ht4A0J, c5vsA002);
                    String strA0t6 = ht4A0J.A0t(-196041627);
                    if (strA0t6 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    switch (strA0v.hashCode()) {
                        case -1172269795:
                            if (!strA0v.equals(str2)) {
                                throw AbstractC10760Rg.A04("Unknown result type: ", strA0v);
                            }
                            c5vsA002.A0R = c5vo;
                            c5vsA002.A0x = strA0t6;
                            c5vsA002.A0J = contentAppAttribution;
                            c5vsA002.A0s = string;
                            externalMediaGraphQLResult = new ExternalMediaGraphQLResult(null, AbstractC93734aB.A0p(c5vsA002), EnumC39774Iuh.A03, builder2.build(), strA0t5, c58462jc2.A0t(-1819551619));
                            break;
                        case -389862556:
                            if (!strA0v.equals("ANIMATION")) {
                                throw AbstractC10760Rg.A04("Unknown result type: ", strA0v);
                            }
                            C5VO c5vo2 = C24750yX.A0W("video", 1, C24750yX.A04(strA0t6)) ? C5VO.A0I : C5VO.A0G;
                            c5vsA002.A0R = c5vo2;
                            c5vsA002.A0x = strA0t6;
                            c5vsA002.A0J = contentAppAttribution;
                            c5vsA002.A0s = string;
                            externalMediaGraphQLResult = new ExternalMediaGraphQLResult(null, AbstractC93734aB.A0p(c5vsA002), EnumC39774Iuh.A03, builder2.build(), strA0t5, c58462jc2.A0t(-1819551619));
                            break;
                        case 76105234:
                            str2 = "PHOTO";
                            if (!strA0v.equals(str2)) {
                            }
                            c5vsA002.A0R = c5vo2;
                            c5vsA002.A0x = strA0t6;
                            c5vsA002.A0J = contentAppAttribution;
                            c5vsA002.A0s = string;
                            externalMediaGraphQLResult = new ExternalMediaGraphQLResult(null, AbstractC93734aB.A0p(c5vsA002), EnumC39774Iuh.A03, builder2.build(), strA0t5, c58462jc2.A0t(-1819551619));
                            break;
                        case 81665115:
                            if (!strA0v.equals("VIDEO")) {
                                throw AbstractC10760Rg.A04("Unknown result type: ", strA0v);
                            }
                            c5vsA002.A0R = c5vo2;
                            c5vsA002.A0x = strA0t6;
                            c5vsA002.A0J = contentAppAttribution;
                            c5vsA002.A0s = string;
                            externalMediaGraphQLResult = new ExternalMediaGraphQLResult(null, AbstractC93734aB.A0p(c5vsA002), EnumC39774Iuh.A03, builder2.build(), strA0t5, c58462jc2.A0t(-1819551619));
                            break;
                        default:
                            throw AbstractC10760Rg.A04("Unknown result type: ", strA0v);
                    }
                }
                builder.add((Object) externalMediaGraphQLResult);
            }
        }
        return new JS7(C1C4.A01(builder), immutableListA0c, c58462jcA0K.A0t(939966720));
    }
}
