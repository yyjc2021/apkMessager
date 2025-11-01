package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.attachment.AttachmentImageMap;
import com.facebook.messaging.model.attachment.ImageData;
import com.facebook.messaging.model.attachment.ImageUrl;
import com.facebook.messaging.model.attachment.VideoData;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.MontageUser;
import com.facebook.messaging.montage.model.cards.MontageFeedbackOverlay;
import com.facebook.messaging.montage.model.cards.MontageMessageReaction;
import com.facebook.messaging.montage.model.cards.MontageStickerOverlayBounds;
import com.facebook.messaging.montage.model.cards.MontageTagSticker;
import com.facebook.messaging.montage.model.montageattribution.Entity;
import com.facebook.messaging.montage.model.montageattribution.EntityAtRange;
import com.facebook.messaging.montage.model.montageattribution.EntityWithImage;
import com.facebook.messaging.montage.model.montageattribution.Image;
import com.facebook.messaging.montage.model.montageattribution.ImageAtRange;
import com.facebook.messaging.montage.model.montageattribution.MontageAttributionData;
import com.facebook.messaging.montage.model.montagemetadata.MontageMetadata;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMultimap;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GSB {
    public static final EnumC54942ce A00(Pi1 pi1) {
        if (pi1 != null) {
            int iOrdinal = pi1.ordinal();
            if (iOrdinal == 5) {
                return EnumC54942ce.A02;
            }
            if (iOrdinal == 6) {
                return EnumC54942ce.A03;
            }
            if (iOrdinal == 32) {
                return EnumC54942ce.A0B;
            }
            if (iOrdinal == 20) {
                return EnumC54942ce.A08;
            }
        }
        return EnumC54942ce.A0C;
    }

    public static final MontageMetadata A01(String str, boolean z, boolean z2) {
        boolean z3 = !z2;
        return new MontageMetadata(null, null, null, null, null, null, null, ImmutableList.m410of(), ImmutableList.m410of(), null, null, null, null, null, null, null, null, null, str, null, null, null, null, null, z3, z3, z3, false, false, false, false, z2, !z, true);
    }

    public static final ImmutableList A02(ImmutableList immutableList) {
        String strA0l;
        if (immutableList == null || immutableList.isEmpty()) {
            return null;
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0e);
            HT4 ht4A0N = AbstractC22353AkE.A0N(ht4A0V, C31188EiW.class, -818899533);
            if (ht4A0N != null && (strA0l = ht4A0N.A0l()) != null) {
                builder.add((Object) new MontageUser(C18N.A0a(ht4A0N.A0m()), strA0l, ht4A0V.getTimeValue(915411473)));
            }
        }
        return builder.build();
    }

    public static final ImmutableMultimap A03(ImmutableList immutableList) {
        HT4 ht4A0J;
        String strA0t;
        if (immutableList == null || immutableList.isEmpty()) {
            return null;
        }
        C131236Fl c131236Fl = new C131236Fl();
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0e);
            HT4 ht4A0N = AbstractC22353AkE.A0N(ht4A0V, C31188EiW.class, -818899533);
            if (ht4A0N != null && (ht4A0J = C18N.A0J(ht4A0V, C31187EiV.class, -191501435, -490593070)) != null) {
                Iterator<E> it = AbstractC165607oQ.A0x(ht4A0J, C31186EiU.class, 1591622521, 932180503).iterator();
                while (it.hasNext()) {
                    HT4 ht4A0J2 = C18N.A0J(AbstractC93734aB.A0V(it), C31185EiT.class, -1687821630, 1173151619);
                    if (ht4A0J2 != null) {
                        Iterator<E> it2 = AbstractC22354AkF.A0q(ht4A0J2, C31184EiS.class, -1790128610).iterator();
                        while (it2.hasNext()) {
                            HT4 ht4A0N2 = AbstractC22353AkE.A0N(AbstractC93734aB.A0V(it2), C31183EiR.class, 743305637);
                            if (ht4A0N2 != null && (strA0t = ht4A0N2.A0t(-867509719)) != null) {
                                c131236Fl.A02(C18N.A0a(ht4A0N.A0m()), new MontageMessageReaction(strA0t, ECG.A02(ht4A0N2), ht4A0N2.getTimeValue(55126294)));
                            }
                        }
                    }
                }
            }
        }
        return c131236Fl.A00();
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0507  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final MontageCard A04(SXY sxy, Pi1 pi1, FbUserSession fbUserSession, C23659BGu c23659BGu, String str, String str2, String str3, String str4) throws IOException {
        HT4 ht4A0J;
        String strA0t;
        HT4 ht4A0Q;
        String strA0m;
        String strA0n;
        C56582g3 c56582g3;
        String strA0t2;
        String strA0m2;
        String strA0n2;
        C6NL c6nlCgQ;
        ByteArrayInputStream byteArrayInputStream;
        Uri uriA04;
        HT4 ht4A0Q2;
        MontageFeedbackOverlay montageFeedbackOverlayA08;
        double dA02;
        double dA03;
        double dA04;
        double dA00;
        HT4 ht4A0J2;
        HT4 ht4A0K;
        C24750yX.A0G(str3, 4);
        if (!AbstractC165607oQ.A0x(c23659BGu, C31168EiC.class, -738997328, 589440789).isEmpty()) {
            boolean z = false;
            HT4 ht4A0G = AbstractC165607oQ.A0G(AbstractC165607oQ.A0x(c23659BGu, C31168EiC.class, -738997328, 589440789), 0);
            if (ht4A0G != null && (ht4A0J = C18N.A0J(ht4A0G, C31167EiB.class, 103772132, -534620503)) != null) {
                TreeJNI treeJNIA0L = c23659BGu.A0L(-1841954030, C31177EiL.class, -18264891);
                if (treeJNIA0L != null && treeJNIA0L.getBooleanValue(1240610283)) {
                    z = true;
                }
                long millis = TimeUnit.SECONDS.toMillis(c23659BGu.getTimeValue(1932333101));
                MontageUser montageUser = new MontageUser(C18N.A0a(str), str2, 0L);
                HT4 ht4A0J3 = C18N.A0J(c23659BGu, C31176EiK.class, -2034953805, 1565903570);
                if (ht4A0J3 != null && (strA0t = ht4A0J3.A0t(-1155188896)) != null) {
                    EnumC32485FMd enumC32485FMd = (EnumC32485FMd) ht4A0J3.A0h(EnumC32485FMd.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 276611015);
                    HT4 ht4A0J4 = C18N.A0J(c23659BGu, C31176EiK.class, -2034953805, 1565903570);
                    ImmutableList immutableListA0q = (ht4A0J4 == null || (ht4A0J2 = C18N.A0J(ht4A0J4, C31175EiJ.class, -1254888617, -2004740539)) == null || (ht4A0K = AbstractC165647oU.A0K(ht4A0J2, C31190EiY.class, -1744438145, -940333462)) == null) ? null : AbstractC22354AkF.A0q(ht4A0K, C31189EiX.class, 812702662);
                    ImmutableList immutableListA0x = AbstractC165607oQ.A0x(AbstractC165647oU.A0K(c23659BGu, C58462jc.class, -1751597944, 466140728), C30361EJt.class, -913391059, -471836086);
                    ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                    if (C0DB.A00(immutableListA0x)) {
                        C4GG c4ggA0e = C18N.A0e(immutableListA0x);
                        while (c4ggA0e.hasNext()) {
                            C30361EJt c30361EJt = (C30361EJt) c4ggA0e.next();
                            C31193Eib c31193Eib = (C31193Eib) c30361EJt.A0W(C31193Eib.class, -2052045001, 677509763, -1720278224);
                            if (c31193Eib == null) {
                                C30366EJy c30366EJy = (C30366EJy) c30361EJt.A0W(C30366EJy.class, 315161951, 1502358707, -1865625179);
                                if (c30366EJy == null) {
                                    if (C18N.A0K(c30361EJt, 3446719, 1261774150) != null) {
                                        montageFeedbackOverlayA08 = AbstractC30356EJo.A07(c30361EJt);
                                    } else if (C18N.A0K(c30361EJt, 61559079, 252701261) != null) {
                                        montageFeedbackOverlayA08 = AbstractC30356EJo.A03(c30361EJt);
                                    } else if (C18N.A0K(c30361EJt, -57918371, 864418276) != null) {
                                        montageFeedbackOverlayA08 = AbstractC30356EJo.A02(c30361EJt);
                                    } else if (c30361EJt.A0L(-779283193, C58462jc.class, -2086494645) != null) {
                                        montageFeedbackOverlayA08 = AbstractC30356EJo.A04(c30361EJt);
                                    } else if (c30361EJt.A0t(-55181656) != null) {
                                        montageFeedbackOverlayA08 = AbstractC30356EJo.A00(c30361EJt);
                                    } else if (c30361EJt.A0t(-761937713) != null) {
                                        montageFeedbackOverlayA08 = AbstractC30356EJo.A05(c30361EJt);
                                    } else if (c30361EJt.AZk() != null) {
                                        montageFeedbackOverlayA08 = AbstractC30356EJo.A01(c30361EJt);
                                    } else if (c30361EJt.BFz() != null) {
                                        montageFeedbackOverlayA08 = AbstractC30356EJo.A06(c30361EJt);
                                    } else if (c30361EJt.A0t(-881241120) != null) {
                                        C58462jc c58462jcAcP = c30361EJt.AcP();
                                        HashSet hashSetA0x = AnonymousClass001.A0x();
                                        double dA01 = 0.0d;
                                        if (c58462jcAcP != null) {
                                            dA02 = ECF.A02(c58462jcAcP);
                                            dA03 = ECF.A03(c58462jcAcP);
                                            dA04 = ECF.A04(c58462jcAcP);
                                            dA00 = ECF.A00(c58462jcAcP);
                                            dA01 = ECF.A01(c58462jcAcP);
                                        } else {
                                            dA02 = 0.0d;
                                            dA03 = 0.0d;
                                            dA04 = 0.0d;
                                            dA00 = 0.0d;
                                        }
                                        MontageStickerOverlayBounds montageStickerOverlayBounds = new MontageStickerOverlayBounds(dA02, dA03, dA04, dA00, dA01);
                                        HashSet hashSetA0e = AbstractC93764aE.A0e("montageStickerOverlayBounds", hashSetA0x, hashSetA0x);
                                        String strA0r = AbstractC22356AkH.A0r(c30361EJt, -881241120);
                                        C2N6.A07(strA0r, "tagId");
                                        String strValueOf = String.valueOf(c30361EJt.A0u(GraphQLStringDefUtil.A00(), "GraphQLStoryOverlayTagType"));
                                        C2N6.A07(strValueOf, "type");
                                        HT4 ht4A0J5 = C18N.A0J(c30361EJt, C58462jc.class, -309425751, 493758678);
                                        String strA0l = ht4A0J5 != null ? ht4A0J5.A0l() : null;
                                        MontageTagSticker montageTagSticker = new MontageTagSticker();
                                        montageTagSticker.A00 = montageStickerOverlayBounds;
                                        montageTagSticker.A01 = strA0l;
                                        C2N6.A07(strA0r, "tagId");
                                        montageTagSticker.A02 = strA0r;
                                        C2N6.A07(strValueOf, "type");
                                        montageTagSticker.A03 = strValueOf;
                                        montageTagSticker.A04 = Collections.unmodifiableSet(hashSetA0e);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        montageFeedbackOverlayA08 = new MontageFeedbackOverlay(montageTagSticker);
                                    }
                                    builderA0x.add((Object) montageFeedbackOverlayA08);
                                } else if (C18N.A1X(AbstractC165617oR.A0Q(AbstractC30356EJo.A00), 72341328169016093L)) {
                                    Preconditions.checkNotNull(c30366EJy);
                                    C24750yX.A0C(c30366EJy);
                                    montageFeedbackOverlayA08 = AbstractC30356EJo.A09(c30366EJy);
                                    if (montageFeedbackOverlayA08 != null) {
                                        builderA0x.add((Object) montageFeedbackOverlayA08);
                                    }
                                }
                            } else if (C18N.A1X(AbstractC165617oR.A0Q(AbstractC30356EJo.A00), 72341328167508750L)) {
                                Preconditions.checkNotNull(c31193Eib);
                                C24750yX.A0C(c31193Eib);
                                montageFeedbackOverlayA08 = AbstractC30356EJo.A08(c31193Eib);
                                builderA0x.add((Object) montageFeedbackOverlayA08);
                            }
                        }
                    }
                    ImmutableList immutableListA01 = C1C4.A01(builderA0x);
                    HT4 ht4A0O = AbstractC22353AkE.A0O(ht4A0J, C31166EiA.class, 20177218, 82650203, -1283437243);
                    HT4 ht4A0O2 = AbstractC22353AkE.A0O(ht4A0J, Ei9.class, 14617337, 77090322, 12996825);
                    boolean zEquals = ((FbUserSessionImpl) fbUserSession).A00.equals(str);
                    if (ht4A0O == null) {
                        if (ht4A0O2 == null || (ht4A0Q = ECF.A0Q(ht4A0J, Ei8.class, 1356587023)) == null || (strA0m = ht4A0O2.A0m()) == null || (strA0n = ht4A0Q.A0n()) == null) {
                            return null;
                        }
                        int iA05 = AbstractC165607oQ.A05(ht4A0Q);
                        int iA04 = AbstractC165607oQ.A04(ht4A0Q);
                        ImageUrl imageUrl = new ImageUrl(iA04, strA0n, iA05);
                        HashMap mapA0w = AnonymousClass001.A0w();
                        mapA0w.put(C2d6.A02, imageUrl);
                        mapA0w.put(C2d6.A03, imageUrl);
                        C54982cl c54982cl = new C54982cl(strA0m, strA0t);
                        c54982cl.A0G = strA0m;
                        c54982cl.A04 = EnumC55002cn.IMAGE;
                        c54982cl.A07 = new ImageData(new AttachmentImageMap(null, mapA0w), null, C2d9.NONQUICKCAM, "", "", iA05, iA04, false);
                        c54982cl.A0K = "image/jpg";
                        Attachment attachment = new Attachment(c54982cl);
                        c56582g3 = new C56582g3();
                        c56582g3.A07 = EnumC54922cc.A03;
                        c56582g3.A08 = montageUser;
                        c56582g3.A02 = Long.parseLong(str3);
                        c56582g3.A0I = strA0t;
                        c56582g3.A04 = millis;
                        if (enumC32485FMd != null) {
                            int iOrdinal = enumC32485FMd.ordinal();
                            int i = 1;
                            if (iOrdinal != 2) {
                                i = 3;
                                if (iOrdinal != 1) {
                                    i = 2;
                                    if (iOrdinal != 3) {
                                        i = 0;
                                    }
                                }
                            }
                            c56582g3.A01 = i;
                            c56582g3.A0L = A00(pi1).toString();
                            if (sxy == null) {
                                sxy = SXY.A07;
                            }
                            c56582g3.A0K = sxy.toString();
                            c56582g3.A0A = A01(c23659BGu.A0m(), z, zEquals);
                            c56582g3.A0B = ImmutableList.m411of((Object) attachment);
                            c56582g3.A0T = !z;
                            c56582g3.A03 = 6000L;
                            c56582g3.A0Q = true;
                            c56582g3.A0D = immutableListA01;
                            c56582g3.A0S = zEquals;
                            c56582g3.A0E = A02(immutableListA0q);
                            c56582g3.A0G = A03(immutableListA0q);
                            c56582g3.A0M = str4;
                        }
                        return c56582g3.A00();
                    }
                    HT4 ht4A0Q3 = ECF.A0Q(ht4A0J, Ei8.class, 1356587023);
                    if (ht4A0Q3 != null && (strA0t2 = ht4A0J.A0t(752641086)) != null && (strA0m2 = ht4A0O.A0m()) != null && (strA0n2 = ht4A0Q3.A0n()) != null) {
                        int iA052 = AbstractC165607oQ.A05(ht4A0O);
                        int iA042 = AbstractC165607oQ.A04(ht4A0O);
                        String strA0t3 = ht4A0O.A0t(1128191036);
                        if (strA0t3 != null) {
                            try {
                                Charset charsetForName = Charset.forName("UTF-8");
                                try {
                                    C24750yX.A0C(charsetForName);
                                    byteArrayInputStream = new ByteArrayInputStream(AbstractC93744aC.A1Z(strA0t3, charsetForName));
                                    try {
                                        c6nlCgQ = new C55504RjV().CgQ(AbstractC93734aB.A0H(""), byteArrayInputStream);
                                    } catch (Throwable th) {
                                        try {
                                            throw th;
                                        } catch (Throwable th2) {
                                            try {
                                                C0GM.A00(byteArrayInputStream, th);
                                                throw th2;
                                            } catch (IOException e) {
                                                e = e;
                                                c6nlCgQ = null;
                                                C18960nH.A0H(C18M.A00(866), "MontageGqlConverter", e);
                                                if (c6nlCgQ == null) {
                                                }
                                                C54982cl c54982cl2 = new C54982cl(strA0m2, strA0t);
                                                c54982cl2.A0G = strA0m2;
                                                c54982cl2.A04 = EnumC55002cn.VIDEO;
                                                int i2 = i / SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                                                EnumC55022cq enumC55022cq = EnumC55022cq.VIDEO_ATTACHMENT;
                                                Uri uriA042 = C0C4.A04(strA0t2);
                                                uriA04 = C0C4.A04(strA0n2);
                                                VideoData videoData = new VideoData(uriA042, uriA04, enumC55022cq, null, iA052, iA042, 0, i, 0);
                                                videoData.A02 = i2;
                                                videoData.A0G = strA0t2;
                                                c54982cl2.A08 = videoData;
                                                c54982cl2.A0K = "video/mp4";
                                                Attachment attachment2 = new Attachment(c54982cl2);
                                                c56582g3 = new C56582g3();
                                                c56582g3.A07 = EnumC54922cc.A06;
                                                c56582g3.A08 = montageUser;
                                                c56582g3.A02 = Long.parseLong(str3);
                                                c56582g3.A0I = strA0t;
                                                c56582g3.A04 = millis;
                                                if (enumC32485FMd == null) {
                                                }
                                                return c56582g3.A00();
                                            }
                                        }
                                    }
                                } catch (IOException e2) {
                                    e = e2;
                                    c6nlCgQ = null;
                                    C18960nH.A0H(C18M.A00(866), "MontageGqlConverter", e);
                                    if (c6nlCgQ == null) {
                                    }
                                    C54982cl c54982cl22 = new C54982cl(strA0m2, strA0t);
                                    c54982cl22.A0G = strA0m2;
                                    c54982cl22.A04 = EnumC55002cn.VIDEO;
                                    int i22 = i / SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                                    EnumC55022cq enumC55022cq2 = EnumC55022cq.VIDEO_ATTACHMENT;
                                    Uri uriA0422 = C0C4.A04(strA0t2);
                                    uriA04 = C0C4.A04(strA0n2);
                                    VideoData videoData2 = new VideoData(uriA0422, uriA04, enumC55022cq2, null, iA052, iA042, 0, i, 0);
                                    videoData2.A02 = i22;
                                    videoData2.A0G = strA0t2;
                                    c54982cl22.A08 = videoData2;
                                    c54982cl22.A0K = "video/mp4";
                                    Attachment attachment22 = new Attachment(c54982cl22);
                                    c56582g3 = new C56582g3();
                                    c56582g3.A07 = EnumC54922cc.A06;
                                    c56582g3.A08 = montageUser;
                                    c56582g3.A02 = Long.parseLong(str3);
                                    c56582g3.A0I = strA0t;
                                    c56582g3.A04 = millis;
                                    if (enumC32485FMd == null) {
                                    }
                                    return c56582g3.A00();
                                }
                                try {
                                    byteArrayInputStream.close();
                                } catch (IOException e3) {
                                    e = e3;
                                    C18960nH.A0H(C18M.A00(866), "MontageGqlConverter", e);
                                    if (c6nlCgQ == null) {
                                    }
                                    C54982cl c54982cl222 = new C54982cl(strA0m2, strA0t);
                                    c54982cl222.A0G = strA0m2;
                                    c54982cl222.A04 = EnumC55002cn.VIDEO;
                                    int i222 = i / SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                                    EnumC55022cq enumC55022cq22 = EnumC55022cq.VIDEO_ATTACHMENT;
                                    Uri uriA04222 = C0C4.A04(strA0t2);
                                    uriA04 = C0C4.A04(strA0n2);
                                    VideoData videoData22 = new VideoData(uriA04222, uriA04, enumC55022cq22, null, iA052, iA042, 0, i, 0);
                                    videoData22.A02 = i222;
                                    videoData22.A0G = strA0t2;
                                    c54982cl222.A08 = videoData22;
                                    c54982cl222.A0K = "video/mp4";
                                    Attachment attachment222 = new Attachment(c54982cl222);
                                    c56582g3 = new C56582g3();
                                    c56582g3.A07 = EnumC54922cc.A06;
                                    c56582g3.A08 = montageUser;
                                    c56582g3.A02 = Long.parseLong(str3);
                                    c56582g3.A0I = strA0t;
                                    c56582g3.A04 = millis;
                                    if (enumC32485FMd == null) {
                                    }
                                    return c56582g3.A00();
                                }
                            } catch (IOException e4) {
                                e = e4;
                            }
                            int i3 = c6nlCgQ == null ? (int) c6nlCgQ.A04 : 6000;
                            C54982cl c54982cl2222 = new C54982cl(strA0m2, strA0t);
                            c54982cl2222.A0G = strA0m2;
                            c54982cl2222.A04 = EnumC55002cn.VIDEO;
                            int i2222 = i3 / SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                            EnumC55022cq enumC55022cq222 = EnumC55022cq.VIDEO_ATTACHMENT;
                            Uri uriA042222 = C0C4.A04(strA0t2);
                            try {
                                uriA04 = C0C4.A04(strA0n2);
                            } catch (SecurityException | UnsupportedOperationException unused) {
                                uriA04 = null;
                            }
                            VideoData videoData222 = new VideoData(uriA042222, uriA04, enumC55022cq222, null, iA052, iA042, 0, i3, 0);
                            videoData222.A02 = i2222;
                            videoData222.A0G = strA0t2;
                            c54982cl2222.A08 = videoData222;
                            c54982cl2222.A0K = "video/mp4";
                            Attachment attachment2222 = new Attachment(c54982cl2222);
                            c56582g3 = new C56582g3();
                            c56582g3.A07 = EnumC54922cc.A06;
                            c56582g3.A08 = montageUser;
                            c56582g3.A02 = Long.parseLong(str3);
                            c56582g3.A0I = strA0t;
                            c56582g3.A04 = millis;
                            if (enumC32485FMd == null) {
                                int iOrdinal2 = enumC32485FMd.ordinal();
                                int i4 = 1;
                                if (iOrdinal2 != 2) {
                                    i4 = 3;
                                    if (iOrdinal2 != 1) {
                                        i4 = 2;
                                        if (iOrdinal2 != 3) {
                                            i4 = 0;
                                        }
                                    }
                                }
                                c56582g3.A01 = i4;
                                c56582g3.A0L = A00(pi1).toString();
                                if (sxy == null) {
                                    sxy = SXY.A07;
                                }
                                c56582g3.A0K = sxy.toString();
                                c56582g3.A0A = A01(c23659BGu.A0m(), z, zEquals);
                                c56582g3.A0B = ImmutableList.m411of((Object) attachment2222);
                                c56582g3.A0T = !z;
                                c56582g3.A03 = 6000L;
                                c56582g3.A0Q = true;
                                c56582g3.A0D = immutableListA01;
                                c56582g3.A0S = zEquals;
                                c56582g3.A0E = A02(immutableListA0q);
                                c56582g3.A0G = A03(immutableListA0q);
                                c56582g3.A0M = str4;
                                String strA0q = AbstractC22361AkM.A0q(ht4A0J3, C31174EiI.class, 591723371, -622542252);
                                ImmutableList.Builder builder = ImmutableList.builder();
                                ImmutableList.Builder builder2 = ImmutableList.builder();
                                HT4 ht4A0J6 = C18N.A0J(ht4A0J3, C31174EiI.class, 591723371, -622542252);
                                List listA0x = ht4A0J6 != null ? AbstractC165607oQ.A0x(ht4A0J6, C31173EiH.class, -938283306, -1380412789) : C17700kr.A00;
                                ArrayList arrayListA1S = AnonymousClass177.A1S(listA0x);
                                Iterator it = listA0x.iterator();
                                while (it.hasNext()) {
                                    HT4 ht4A0J7 = C18N.A0J(AbstractC93734aB.A0V(it), C31172EiG.class, -1298275357, 1606298010);
                                    builder.add((Object) new EntityAtRange(new Entity(null, ht4A0J7 != null ? ht4A0J7.A0o() : null), 0, 0));
                                    arrayListA1S.add(builder);
                                }
                                HT4 ht4A0J8 = C18N.A0J(ht4A0J3, C31174EiI.class, 591723371, -622542252);
                                List listA0x2 = ht4A0J8 != null ? AbstractC165607oQ.A0x(ht4A0J8, C31171EiF.class, 703796794, -1880454441) : C17700kr.A00;
                                ArrayList arrayListA1S2 = AnonymousClass177.A1S(listA0x2);
                                Iterator it2 = listA0x2.iterator();
                                while (it2.hasNext()) {
                                    HT4 ht4A0J9 = C18N.A0J(AbstractC93734aB.A0V(it2), C31170EiE.class, -1473853826, 2100538586);
                                    builder2.add((Object) new ImageAtRange(new EntityWithImage(new Image((ht4A0J9 == null || (ht4A0Q2 = ECF.A0Q(ht4A0J9, C31169EiD.class, 1918634811)) == null) ? null : ht4A0Q2.A0l())), 0, 0));
                                    arrayListA1S2.add(builder2);
                                }
                                c56582g3.A09 = new MontageAttributionData(builder2.build(), builder.build(), strA0q);
                            }
                        }
                        return c56582g3.A00();
                    }
                    return null;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final MontageCard A05(FbUserSession fbUserSession, C31654EqH c31654EqH) {
        HT4 ht4A0Q;
        String strA0m;
        String strA0n;
        int iA05;
        int iA04;
        C24750yX.A0G(fbUserSession, 1);
        C31162Ei4 c31162Ei4A0w = c31654EqH.A0w();
        HT4 ht4A0J = C18N.A0J(c31654EqH, C31161Ei3.class, 1928847681, 1176585356);
        if (c31162Ei4A0w != null && ht4A0J != null) {
            HT4 ht4A0K = AbstractC165647oU.A0K(ht4A0J, C31160Ei2.class, -1546847679, -1525639674);
            String strA0m2 = c31654EqH.A0m();
            String strA0m3 = ht4A0K.A0m();
            String strA0t = c31162Ei4A0w.A0t(1663147559);
            String strA0t2 = c31162Ei4A0w.A0t(-1473781449);
            HT4 ht4A0J2 = C18N.A0J(ht4A0K, C31158Ei0.class, 987087349, 1548370542);
            if (strA0m2 != null && strA0m3 != null && strA0t != null && strA0t2 != null && ht4A0J2 != null) {
                TreeJNI treeJNIA0L = ht4A0K.A0L(-1330344105, C31159Ei1.class, 1017271495);
                if (treeJNIA0L != null) {
                    boolean z = treeJNIA0L.getBooleanValue(1240610283);
                    long millis = TimeUnit.SECONDS.toMillis(ECF.A07(ht4A0K, 1710014782));
                    HT4 ht4A0O = AbstractC22353AkE.A0O(ht4A0J2, C31157Ehz.class, 20177218, 82650203, 1285459047);
                    HT4 ht4A0O2 = AbstractC22353AkE.A0O(ht4A0J2, C31155Ehx.class, 14617337, 77090322, 1850356035);
                    if (ht4A0O != null) {
                        HT4 ht4A0Q2 = ECF.A0Q(ht4A0O, C31156Ehy.class, -1038979361);
                        if (ht4A0Q2 != null) {
                            strA0m = ht4A0O.A0m();
                            strA0n = ht4A0Q2.A0n();
                            iA05 = AbstractC165607oQ.A05(ht4A0Q2);
                            iA04 = AbstractC165607oQ.A04(ht4A0Q2);
                            if (strA0m != null && strA0n != null) {
                                Uri uri = Uri.parse(strA0n);
                                MontageUser montageUser = new MontageUser(C18N.A0a(strA0t), strA0t2, 0L);
                                boolean zEquals = ((FbUserSessionImpl) fbUserSession).A00.equals(strA0t);
                                EnumC54922cc enumC54922cc = EnumC54922cc.A06;
                                long j = Long.parseLong(strA0m2);
                                MontageMetadata montageMetadataA01 = A01(null, z, zEquals);
                                C54982cl c54982cl = new C54982cl(strA0m, strA0m3);
                                c54982cl.A0G = strA0m;
                                c54982cl.A08 = new VideoData(uri, uri, EnumC55022cq.VIDEO_ATTACHMENT, null, iA05, iA04, 0, 0, 0);
                                return new MontageCard(null, null, enumC54922cc, montageUser, null, montageMetadataA01, null, ImmutableList.m411of((Object) new Attachment(c54982cl)), null, null, null, null, null, strA0m3, null, null, null, null, null, null, 0, 0, j, millis, 0L, !z, false, false, true, false);
                            }
                        }
                    } else if (ht4A0O2 != null && (ht4A0Q = ECF.A0Q(ht4A0O2, C31154Ehw.class, -1131160138)) != null) {
                        strA0m = ht4A0O2.A0m();
                        strA0n = ht4A0Q.A0n();
                        iA05 = AbstractC165607oQ.A05(ht4A0Q);
                        iA04 = AbstractC165607oQ.A04(ht4A0Q);
                        if (strA0m != null) {
                            Uri uri2 = Uri.parse(strA0n);
                            MontageUser montageUser2 = new MontageUser(C18N.A0a(strA0t), strA0t2, 0L);
                            boolean zEquals2 = ((FbUserSessionImpl) fbUserSession).A00.equals(strA0t);
                            EnumC54922cc enumC54922cc2 = EnumC54922cc.A06;
                            long j2 = Long.parseLong(strA0m2);
                            MontageMetadata montageMetadataA012 = A01(null, z, zEquals2);
                            C54982cl c54982cl2 = new C54982cl(strA0m, strA0m3);
                            c54982cl2.A0G = strA0m;
                            c54982cl2.A08 = new VideoData(uri2, uri2, EnumC55022cq.VIDEO_ATTACHMENT, null, iA05, iA04, 0, 0, 0);
                            return new MontageCard(null, null, enumC54922cc2, montageUser2, null, montageMetadataA012, null, ImmutableList.m411of((Object) new Attachment(c54982cl2)), null, null, null, null, null, strA0m3, null, null, null, null, null, null, 0, 0, j2, millis, 0L, !z, false, false, true, false);
                        }
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ImmutableList A06(FbUserSession fbUserSession, C31654EqH c31654EqH) {
        ImmutableList immutableListM410of;
        HT4 ht4A0N;
        C23659BGu c23659BGu;
        MontageCard montageCardA04;
        C24750yX.A0G(fbUserSession, 1);
        C31162Ei4 c31162Ei4A0w = c31654EqH.A0w();
        HT4 ht4A0J = C18N.A0J(c31654EqH, C31165Ei7.class, 2094798502, 1657282333);
        ImmutableList immutableListA0q = ht4A0J != null ? AbstractC22354AkF.A0q(ht4A0J, C31164Ei6.class, -1825073505) : null;
        if (c31162Ei4A0w == null || immutableListA0q == null) {
            immutableListM410of = ImmutableList.m410of();
        } else {
            String strA0m = c31654EqH.A0m();
            SXY sxy = (SXY) c31654EqH.A0h(SXY.A07, -1525469147);
            String strA0t = c31162Ei4A0w.A0t(1663147559);
            String strA0t2 = c31162Ei4A0w.A0t(-1473781449);
            if (strA0m != null && strA0t != null && strA0t2 != null) {
                Pi1 pi1 = (Pi1) c31654EqH.A0h(Pi1.A01, 720037137);
                ImmutableList.Builder builder = ImmutableList.builder();
                C4GG c4ggA0e = C18N.A0e(immutableListA0q);
                while (c4ggA0e.hasNext()) {
                    HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0e);
                    if (ht4A0V != null && (ht4A0N = AbstractC22353AkE.A0N(ht4A0V, C31163Ei5.class, -1496489494)) != null && (c23659BGu = (C23659BGu) AbstractC165607oQ.A0H(ht4A0N, C23659BGu.class, -384758334, 480198697)) != null && (montageCardA04 = A04(sxy, pi1, fbUserSession, c23659BGu, strA0t, strA0t2, strA0m, null)) != null) {
                        builder.add((Object) montageCardA04);
                    }
                }
                immutableListM410of = builder.build();
            }
        }
        C24750yX.A0C(immutableListM410of);
        return immutableListM410of;
    }
}
