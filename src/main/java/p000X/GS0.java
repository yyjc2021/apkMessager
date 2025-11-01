package p000X;

import android.net.Uri;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.attachment.AttachmentImageMap;
import com.facebook.messaging.model.attachment.ImageData;
import com.facebook.messaging.model.attachment.ImageUrl;
import com.facebook.messaging.model.attachment.VideoData;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.MontageUser;
import com.facebook.messaging.montage.model.cards.MontageFeedbackOverlay;
import com.facebook.messaging.montage.model.cards.MontageFeedbackPollOption;
import com.facebook.messaging.montage.model.cards.MontageMessageReaction;
import com.facebook.messaging.montage.model.cards.MontageStickerOverlayBounds;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.model.MediaUploadResult;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes7.dex */
public final class GS0 {
    private final AttachmentImageMap A00(C58462jc c58462jc, C58462jc c58462jc2, C58462jc c58462jc3, C58462jc c58462jc4, C58462jc c58462jc5) {
        if (c58462jc == null && c58462jc2 == null && c58462jc3 == null && c58462jc4 == null && c58462jc5 == null) {
            return null;
        }
        G0S g0s = new G0S();
        if (c58462jc != null) {
            C2d6 c2d6 = C2d6.A02;
            ImageUrl imageUrlA01 = A01(c58462jc);
            if (imageUrlA01 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            g0s.A01.put(c2d6, imageUrlA01);
        }
        if (c58462jc2 != null) {
            C2d6 c2d62 = C2d6.A05;
            ImageUrl imageUrlA012 = A01(c58462jc2);
            if (imageUrlA012 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            g0s.A01.put(c2d62, imageUrlA012);
        }
        if (c58462jc3 != null) {
            C2d6 c2d63 = C2d6.A04;
            ImageUrl imageUrlA013 = A01(c58462jc3);
            if (imageUrlA013 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            g0s.A01.put(c2d63, imageUrlA013);
        }
        if (c58462jc4 != null) {
            C2d6 c2d64 = C2d6.A03;
            ImageUrl imageUrlA014 = A01(c58462jc4);
            if (imageUrlA014 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            g0s.A01.put(c2d64, imageUrlA014);
        }
        if (c58462jc5 != null) {
            C2d6 c2d65 = C2d6.A01;
            ImageUrl imageUrlA015 = A01(c58462jc5);
            if (imageUrlA015 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            g0s.A01.put(c2d65, imageUrlA015);
        }
        return new AttachmentImageMap(g0s);
    }

    public static final ImageUrl A01(C58462jc c58462jc) {
        String strA0n = c58462jc.A0n();
        if (strA0n == null) {
            return null;
        }
        return new ImageUrl(AbstractC165607oQ.A04(c58462jc), strA0n, AbstractC165607oQ.A05(c58462jc));
    }

    public static final HashMultimap A02(C58462jc c58462jc) {
        ImmutableList immutableListA1J;
        String strA0m;
        HashMultimap hashMultimap = new HashMultimap();
        C58462jc c58462jcA0K = C18N.A0K(c58462jc, 928067594, -128024566);
        if (c58462jcA0K != null && (immutableListA1J = c58462jcA0K.A1J(1976236040)) != null) {
            C4GG c4ggA0e = C18N.A0e(immutableListA1J);
            while (c4ggA0e.hasNext()) {
                HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0e);
                HT4 ht4A0J = C18N.A0J(ht4A0V, C58462jc.class, 266399994, 1560647509);
                if (ht4A0J != null && (strA0m = ht4A0J.A0m()) != null) {
                    UserKey userKeyA0a = C18N.A0a(strA0m);
                    C58462jc c58462jcA0K2 = C18N.A0K(ht4A0V, -1687821630, -1079785974);
                    if (c58462jcA0K2 != null) {
                        C4GG c4ggA0e2 = C18N.A0e(c58462jcA0K2.A1J(76320316));
                        while (c4ggA0e2.hasNext()) {
                            HT4 ht4A0V2 = AbstractC93734aB.A0V(c4ggA0e2);
                            String strA0t = ht4A0V2.A0t(-867509719);
                            if (strA0t != null) {
                                hashMultimap.Cjv(userKeyA0a, new MontageMessageReaction(strA0t, 0L, ht4A0V2.getTimeValue(55126294)));
                            }
                        }
                    }
                }
            }
        }
        return hashMultimap;
    }

    private final void A03(C58462jc c58462jc, C54982cl c54982cl, Integer num) {
        C2d9 c2d9;
        C58462jc c58462jcA0K;
        int iA05;
        int iA04;
        String strA0t;
        boolean booleanValue;
        C58462jc c58462jcA0K2;
        C58462jc c58462jcA0K3;
        C58462jc c58462jcA0K4;
        C58462jc c58462jcA0K5;
        C58462jc c58462jcA0K6;
        C58462jc c58462jcA0K7;
        C58462jc c58462jcA0K8;
        C58462jc c58462jcA0K9;
        C24750yX.A0G(num, 2);
        if (num != C0RG.A00) {
            if (num != C0RG.A01) {
                throw AnonymousClass001.A0q(AbstractC10760Rg.A0Z("Unsupported image attachment type: ", num.intValue() != 0 ? "REGULAR_IMAGE" : "ANIMATED_IMAGE"));
            }
            c2d9 = c58462jc.A0h(FMJ.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1442758754) == FMJ.MESSENGER_CAM ? C2d9.QUICKCAM : C2d9.NONQUICKCAM;
            c58462jcA0K = C18N.A0K(c58462jc, -978828488, -104171155);
            if (c58462jcA0K != null) {
                iA05 = AbstractC165607oQ.A05(c58462jcA0K);
                iA04 = AbstractC165607oQ.A04(c58462jcA0K);
            } else {
                iA05 = 0;
                iA04 = 0;
            }
            strA0t = c58462jc.A0t(-1716951072);
            booleanValue = c58462jc.getBooleanValue(-818035591);
            c58462jcA0K2 = C18N.A0K(c58462jc, -1887065940, -104171155);
            c58462jcA0K3 = C18N.A0K(c58462jc, 1914919010, -104171155);
            c58462jcA0K4 = C18N.A0K(c58462jc, -1115792672, -104171155);
            c58462jcA0K5 = C18N.A0K(c58462jc, -2000788369, -104171155);
            c58462jcA0K6 = null;
            c58462jcA0K7 = null;
            c58462jcA0K8 = null;
            c58462jcA0K9 = null;
            if (c58462jcA0K5 == null) {
            }
            c54982cl.A07 = new ImageData(A00(c58462jcA0K, c58462jcA0K2, c58462jcA0K3, c58462jcA0K4, c58462jcA0K5), A00(c58462jcA0K8, c58462jcA0K6, c58462jcA0K7, c58462jcA0K9, c58462jcA0K6), c2d9, strA0t, null, iA05, iA04, booleanValue);
        }
        c2d9 = C2d9.NONQUICKCAM;
        TreeJNI treeJNIA0L = c58462jc.A0L(707581563, C30760EbX.class, 645435840);
        FhO.A00(treeJNIA0L);
        iA05 = (int) ECF.A02(treeJNIA0L);
        iA04 = (int) ECF.A03(treeJNIA0L);
        booleanValue = c58462jc.getBooleanValue(557321209);
        c58462jcA0K = C18N.A0K(c58462jc, -42339645, -104171155);
        c58462jcA0K2 = C18N.A0K(c58462jc, 430547319, -104171155);
        c58462jcA0K3 = C18N.A0K(c58462jc, 746486007, -104171155);
        c58462jcA0K4 = C18N.A0K(c58462jc, 1201820587, -104171155);
        c58462jcA0K8 = C18N.A0K(c58462jc, -1828105316, -104171155);
        c58462jcA0K6 = C18N.A0K(c58462jc, -1998311408, -104171155);
        c58462jcA0K7 = C18N.A0K(c58462jc, -1533690498, -104171155);
        c58462jcA0K9 = C18N.A0K(c58462jc, -1227038140, -104171155);
        strA0t = null;
        c58462jcA0K5 = c58462jcA0K2;
        c54982cl.A07 = new ImageData(A00(c58462jcA0K, c58462jcA0K2, c58462jcA0K3, c58462jcA0K4, c58462jcA0K5), A00(c58462jcA0K8, c58462jcA0K6, c58462jcA0K7, c58462jcA0K9, c58462jcA0K6), c2d9, strA0t, null, iA05, iA04, booleanValue);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x04c6  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x04e1  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x04f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final MontageCard A04(C58462jc c58462jc) {
        EnumC54922cc enumC54922cc;
        String strA0n;
        Uri uriA04;
        MediaResource mediaResourceA0p;
        Attachment attachment;
        C56582g3 c56582g3;
        HT4 ht4A0J;
        String strA0l;
        EnumC55022cq enumC55022cq;
        TreeJNI treeJNIA0L;
        int iA02;
        int iA03;
        int intValue;
        int intValue2;
        int i;
        Uri uriA042;
        String strA0n2;
        Uri uriA043;
        String strA0n3;
        Uri uriA044;
        String strA0k;
        double dA00;
        if (c58462jc != null) {
            String strA0t = c58462jc.A0t(-679371726);
            HT4 ht4A0D = ECH.A0D(c58462jc, C58462jc.class, -1722829110);
            String strA0m = c58462jc.A0m();
            if (strA0t != null && ht4A0D != null && strA0m != null) {
                String strA0m2 = ht4A0D.A0m();
                String strA0l2 = ht4A0D.A0l();
                C1CR c1crA0F = ECH.A0F(ht4A0D);
                if (strA0m2 != null && strA0l2 != null) {
                    C58462jc c58462jcA0K = C18N.A0K(c58462jc, -667514107, 670911037);
                    ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                    C4GG c4ggA0l = ECI.A0l(c58462jc, C31684Eql.class, 2050018379, -1280949323);
                    while (c4ggA0l.hasNext()) {
                        HSI hsi = (HSI) c4ggA0l.next();
                        if (hsi != 0 && hsi.getTypeName() != null && C24750yX.areEqual(hsi.getTypeName(), "StoryOverlayPollSticker")) {
                            GBO gbo = new GBO();
                            HT4 ht4 = (HT4) hsi;
                            C58462jc c58462jcA0K2 = C18N.A0K(ht4, 3446719, 1261774150);
                            if (c58462jcA0K2 != null) {
                                C58462jc c58462jcBOS = hsi.BOS();
                                String strA0m3 = c58462jcA0K2.A0m();
                                if (strA0m3 == null) {
                                    strA0m3 = "";
                                }
                                gbo.A02 = strA0m3;
                                String strA0v = ht4.A0v(GraphQLStringDefUtil.A00(), "GraphQLStoryOverlayPollStyle", 109780401);
                                if (strA0v == null) {
                                    strA0v = "UNSET_OR_UNRECOGNIZED_ENUM_VALUE";
                                }
                                gbo.A04 = strA0v;
                                C58462jc c58462jcA0K3 = C18N.A0K(ht4, -1030340122, -1672642741);
                                if (c58462jcA0K3 == null || (strA0k = c58462jcA0K3.A0k()) == null) {
                                    strA0k = "";
                                }
                                gbo.A03 = strA0k;
                                String strA0o = c58462jcA0K2.A0o();
                                gbo.A05 = strA0o != null ? strA0o : "";
                                gbo.A07 = c58462jcA0K2.getBooleanValue(-282985720);
                                gbo.A00 = c58462jcA0K2.getIntValue(1760627594);
                                double dA01 = 0.0d;
                                double dA02 = c58462jcBOS == null ? 0.0d : ECF.A02(c58462jcBOS);
                                double dA03 = c58462jcBOS == null ? 0.0d : ECF.A03(c58462jcBOS);
                                double dA04 = c58462jcBOS == null ? 0.0d : ECF.A04(c58462jcBOS);
                                if (c58462jcBOS == null) {
                                    dA00 = 0.0d;
                                } else {
                                    dA00 = ECF.A00(c58462jcBOS);
                                    dA01 = ECF.A01(c58462jcBOS);
                                }
                                gbo.A01 = new MontageStickerOverlayBounds(dA02, dA03, dA04, dA00, dA01);
                                ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
                                C4GG c4ggA0l2 = ECI.A0l(c58462jcA0K2, C58462jc.class, -892168674, -2112583108);
                                while (c4ggA0l2.hasNext()) {
                                    HT4 ht42 = (HT4) C18N.A0o(c4ggA0l2);
                                    C1F6 c1f6A17 = ECF.A17();
                                    C58462jc c58462jcA0K4 = C18N.A0K(ht42, -810660181, 596962671);
                                    if (c58462jcA0K4 != null) {
                                        C4GG c4ggA0e = C18N.A0e(c58462jcA0K4.A1J(500969110));
                                        while (c4ggA0e.hasNext()) {
                                            String strA0m4 = ((HT4) C18N.A0o(c4ggA0e)).A0m();
                                            if (strA0m4 != null) {
                                                c1f6A17.A08(strA0m4);
                                            }
                                        }
                                        builderA0x2.add((Object) new MontageFeedbackPollOption(c1f6A17.build(), ht42.A0k(), ht42.getIntValue(100346066), ht42.getIntValue(2082975610), 0));
                                    }
                                }
                                gbo.A06 = AnonymousClass001.A0v(C1C4.A01(builderA0x2));
                            }
                            builderA0x.add((Object) new MontageFeedbackOverlay(gbo.A00()));
                        }
                    }
                    HT4 ht4A0J2 = C18N.A0J(c58462jc, C58462jc.class, -1890252483, 1118603643);
                    if (ht4A0J2 != null) {
                        C5QF c5qf = new C5QF();
                        c5qf.A0D(strA0m);
                        c5qf.A05 = Long.parseLong(strA0t);
                        c5qf.A0V = ThreadKey.A0E(Long.parseLong("0000000000000000"));
                        C79113lz c79113lzA0l = ECF.A0l();
                        EnumC27841Bf enumC27841Bf = EnumC27841Bf.FACEBOOK;
                        ECF.A1T(c79113lzA0l, enumC27841Bf, strA0m2);
                        c79113lzA0l.A0E = strA0l2;
                        c79113lzA0l.A0D = null;
                        c79113lzA0l.A08 = c1crA0F;
                        c5qf.A0L = c79113lzA0l.A00();
                        String strA0m5 = ht4A0J2.A0m();
                        c5qf.A1w = strA0m5;
                        Message messageA0g = AbstractC93734aB.A0g(c5qf);
                        c56582g3 = new C56582g3();
                        c56582g3.A06 = messageA0g;
                        c56582g3.A02 = Long.parseLong("0000000000000000");
                        c56582g3.A0I = strA0m;
                        c56582g3.A04 = Long.parseLong(strA0t);
                        c56582g3.A08 = new MontageUser(new UserKey(enumC27841Bf, strA0m2), strA0l2, 0L);
                        c56582g3.A07 = EnumC54922cc.A04;
                        c56582g3.A0N = strA0m5;
                        c56582g3.A03 = 6000L;
                    } else if (c58462jcA0K != null) {
                        String typeName = c58462jcA0K.getTypeName();
                        String strA0t2 = c58462jcA0K.A0t(-673417101);
                        if (typeName != null && strA0t2 != null) {
                            int iHashCode = typeName.hashCode();
                            try {
                                if (iHashCode != -1142294092) {
                                    if (iHashCode != -1130404652) {
                                        if (iHashCode == -702610223 && typeName.equals("MessageAnimatedImage")) {
                                            enumC54922cc = EnumC54922cc.A03;
                                            HT4 ht4A0J3 = C18N.A0J(c58462jcA0K, C58462jc.class, -1828105316, -104171155);
                                            if (ht4A0J3 != null && (strA0n3 = ht4A0J3.A0n()) != null && (uriA044 = C0C4.A04(strA0n3)) != null) {
                                                int iA05 = AbstractC165607oQ.A05(ht4A0J3);
                                                int iA04 = AbstractC165607oQ.A04(ht4A0J3);
                                                C5VS c5vsA00 = C5VS.A00();
                                                c5vsA00.A02();
                                                c5vsA00.A0G = uriA044;
                                                c5vsA00.A06 = Long.parseLong(strA0t);
                                                c5vsA00.A08 = 6000L;
                                                c5vsA00.A04 = iA05;
                                                c5vsA00.A00 = iA04;
                                                c5vsA00.A0U = new MediaUploadResult(strA0t2);
                                                mediaResourceA0p = AbstractC93734aB.A0p(c5vsA00);
                                                if (mediaResourceA0p.A02() != null) {
                                                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                                                    String strA0t3 = c58462jcA0K.A0t(-673417101);
                                                    if (strA0t3 == null) {
                                                        strA0t3 = "";
                                                    }
                                                    C54982cl c54982cl = new C54982cl(strA0t3, strA0t3);
                                                    c54982cl.A0G = strA0t3;
                                                    String strA0t4 = c58462jcA0K.A0t(-1391167122);
                                                    if (strA0t4 != null) {
                                                        c54982cl.A0K = strA0t4;
                                                    }
                                                    String strA0t5 = c58462jcA0K.A0t(-734768633);
                                                    if (strA0t5 != null) {
                                                        c54982cl.A0H = strA0t5;
                                                    }
                                                    c54982cl.A00 = c58462jcA0K.getIntValue(-734611587);
                                                    String typeName2 = c58462jcA0K.getTypeName();
                                                    if (typeName2 == null) {
                                                        typeName2 = "";
                                                    }
                                                    int iHashCode2 = typeName2.hashCode();
                                                    if (iHashCode2 == -1142294092) {
                                                        if (typeName2.equals("MessageImage")) {
                                                            A03(c58462jcA0K, c54982cl, C0RG.A01);
                                                            if (AbstractC29281Ij.A0A(c54982cl.A0K)) {
                                                                c54982cl.A0K = "image/jpeg";
                                                            }
                                                            attachment = new Attachment(c54982cl);
                                                        }
                                                        attachment = null;
                                                    } else if (iHashCode2 != -1130404652) {
                                                        if (iHashCode2 == -702610223 && typeName2.equals("MessageAnimatedImage")) {
                                                            A03(c58462jcA0K, c54982cl, C0RG.A00);
                                                            attachment = new Attachment(c54982cl);
                                                        }
                                                        attachment = null;
                                                    } else {
                                                        if (typeName2.equals("MessageVideo")) {
                                                            HT4 ht4A0J4 = C18N.A0J(c58462jcA0K, C30761EbY.class, 20623059, 1040143753);
                                                            String strA0t6 = c58462jcA0K.A0t(1448728463);
                                                            int intValue3 = c58462jcA0K.getIntValue(115581542);
                                                            if (ht4A0J4 != null && strA0t6 != null && intValue3 > 0) {
                                                                Enum enumA0h = c58462jcA0K.A0h(EnumC32495FMn.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1617835906);
                                                                if (enumA0h == EnumC32495FMn.FILE_ATTACHMENT) {
                                                                    enumC55022cq = EnumC55022cq.VIDEO_ATTACHMENT;
                                                                    treeJNIA0L = c58462jcA0K.A0L(1839623931, C58462jc.class, 787379136);
                                                                    if (treeJNIA0L == null) {
                                                                        iA02 = (int) ECF.A02(treeJNIA0L);
                                                                        iA03 = (int) ECF.A03(treeJNIA0L);
                                                                    } else {
                                                                        iA02 = 0;
                                                                        iA03 = 0;
                                                                    }
                                                                    intValue = c58462jcA0K.getIntValue(-40300674);
                                                                    intValue2 = c58462jcA0K.getIntValue(801632180);
                                                                    i = intValue3 / SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                                                                    try {
                                                                        uriA042 = C0C4.A04(strA0t6);
                                                                        if (uriA042 != null && (strA0n2 = ht4A0J4.A0n()) != null) {
                                                                            Uri uriA045 = null;
                                                                            try {
                                                                                uriA045 = C0C4.A04(strA0n2);
                                                                            } catch (SecurityException | UnsupportedOperationException unused) {
                                                                            }
                                                                            c54982cl.A08 = new VideoData(uriA042, uriA045, enumC55022cq, null, iA02, iA03, intValue, i, intValue2);
                                                                        }
                                                                    } catch (SecurityException | UnsupportedOperationException unused2) {
                                                                    }
                                                                } else {
                                                                    if (enumA0h == EnumC32495FMn.RECORDED_VIDEO) {
                                                                        enumC55022cq = EnumC55022cq.QUICKCAM;
                                                                    } else if (enumA0h == EnumC32495FMn.RECORDED_STICKER) {
                                                                        enumC55022cq = EnumC55022cq.VIDEO_STICKER;
                                                                    } else if (enumA0h == EnumC32495FMn.VIDEO_MAIL) {
                                                                        enumC55022cq = EnumC55022cq.VIDEO_MAIL;
                                                                    }
                                                                    treeJNIA0L = c58462jcA0K.A0L(1839623931, C58462jc.class, 787379136);
                                                                    if (treeJNIA0L == null) {
                                                                    }
                                                                    intValue = c58462jcA0K.getIntValue(-40300674);
                                                                    intValue2 = c58462jcA0K.getIntValue(801632180);
                                                                    i = intValue3 / SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                                                                    uriA042 = C0C4.A04(strA0t6);
                                                                    if (uriA042 != null) {
                                                                        Uri uriA0452 = null;
                                                                        uriA0452 = C0C4.A04(strA0n2);
                                                                        c54982cl.A08 = new VideoData(uriA042, uriA0452, enumC55022cq, null, iA02, iA03, intValue, i, intValue2);
                                                                    }
                                                                }
                                                            }
                                                            attachment = new Attachment(c54982cl);
                                                        }
                                                        attachment = null;
                                                    }
                                                    arrayListA0t.add(attachment);
                                                    C5QF c5qf2 = new C5QF();
                                                    c5qf2.A0F(arrayListA0t);
                                                    c5qf2.A0H(ImmutableList.m411of((Object) mediaResourceA0p));
                                                    c5qf2.A0D(strA0m);
                                                    long j = mediaResourceA0p.A06;
                                                    c5qf2.A05 = j;
                                                    c5qf2.A0B(A02(c58462jc));
                                                    c5qf2.A0V = ThreadKey.A0E(Long.parseLong("0000000000000000"));
                                                    c5qf2.A15 = builderA0x.build();
                                                    C79113lz c79113lzA0l2 = ECF.A0l();
                                                    EnumC27841Bf enumC27841Bf2 = EnumC27841Bf.FACEBOOK;
                                                    ECF.A1T(c79113lzA0l2, enumC27841Bf2, strA0m2);
                                                    c79113lzA0l2.A0E = strA0l2;
                                                    c79113lzA0l2.A0D = null;
                                                    c79113lzA0l2.A08 = c1crA0F;
                                                    c5qf2.A0L = c79113lzA0l2.A00();
                                                    Message messageA0g2 = AbstractC93734aB.A0g(c5qf2);
                                                    c56582g3 = new C56582g3();
                                                    c56582g3.A07 = enumC54922cc;
                                                    c56582g3.A06 = messageA0g2;
                                                    c56582g3.A08 = new MontageUser(new UserKey(enumC27841Bf2, strA0m2), strA0l2, 0L);
                                                    c56582g3.A02 = Long.parseLong("0000000000000000");
                                                    c56582g3.A0I = strA0m;
                                                    c56582g3.A04 = j;
                                                    c56582g3.A0G = A02(c58462jc);
                                                    c56582g3.A0L = EnumC54942ce.A02.toString();
                                                    c56582g3.A0D = builderA0x.build();
                                                    c56582g3.A0B = ImmutableList.copyOf((Collection) arrayListA0t);
                                                    c56582g3.A0C = ImmutableList.m411of((Object) mediaResourceA0p);
                                                    c56582g3.A03 = mediaResourceA0p.A08;
                                                    ImmutableList.Builder builder = ImmutableList.builder();
                                                    HT4 ht4A0J5 = C18N.A0J(c58462jc, C58462jc.class, -1443070655, 1485736690);
                                                    if (ht4A0J5 != null) {
                                                        C4GG c4ggA0e2 = C18N.A0e(ht4A0J5.A0a(-8202057, C58462jc.class));
                                                        while (c4ggA0e2.hasNext()) {
                                                            HT4 ht43 = (HT4) C18N.A0o(c4ggA0e2);
                                                            String strA0m6 = ht43.A0m();
                                                            if (strA0m6 != null && !strA0m6.equals(strA0m2) && (ht4A0J = C18N.A0J(ht43, C58462jc.class, 266399994, -81999001)) != null && (strA0l = ht4A0J.A0l()) != null) {
                                                                C1CP c1cpA0g = AbstractC22352AkD.A0g();
                                                                c1cpA0g.A01(enumC27841Bf2, strA0m6);
                                                                c1cpA0g.A0v = strA0l;
                                                                new User(c1cpA0g);
                                                                builder.add((Object) new MontageUser(new UserKey(enumC27841Bf2, strA0m6), strA0l, 0L));
                                                            }
                                                        }
                                                    }
                                                    c56582g3.A0E = C1C4.A01(builder);
                                                    c56582g3.A0T = false;
                                                    c56582g3.A0S = true;
                                                }
                                            }
                                        }
                                    } else if (typeName.equals("MessageVideo")) {
                                        enumC54922cc = EnumC54922cc.A06;
                                        String strA0t7 = c58462jcA0K.A0t(1448728463);
                                        long jA07 = ECF.A07(c58462jcA0K, 115581542);
                                        HT4 ht4A0J6 = C18N.A0J(c58462jcA0K, C30761EbY.class, 20623059, 1040143753);
                                        String strA0n4 = ht4A0J6 != null ? ht4A0J6.A0n() : null;
                                        if (strA0t7 != null && strA0n4 != null && (uriA043 = C0C4.A04(strA0t7)) != null) {
                                            C5VS c5vsA002 = C5VS.A00();
                                            c5vsA002.A07(C5VO.A0I);
                                            c5vsA002.A0G = uriA043;
                                            Uri uriA046 = null;
                                            try {
                                                uriA046 = C0C4.A04(strA0n4);
                                            } catch (SecurityException | UnsupportedOperationException unused3) {
                                            }
                                            c5vsA002.A0F = uriA046;
                                            c5vsA002.A0U = new MediaUploadResult(strA0t2);
                                            c5vsA002.A06 = Long.parseLong(strA0t);
                                            c5vsA002.A08 = jA07;
                                            mediaResourceA0p = AbstractC93734aB.A0p(c5vsA002);
                                            if (mediaResourceA0p.A02() != null) {
                                            }
                                        }
                                    }
                                } else if (typeName.equals("MessageImage")) {
                                    enumC54922cc = EnumC54922cc.A03;
                                    HT4 ht4A0J7 = C18N.A0J(c58462jcA0K, C58462jc.class, -978828488, -104171155);
                                    if (ht4A0J7 != null && (strA0n = ht4A0J7.A0n()) != null && (uriA04 = C0C4.A04(strA0n)) != null) {
                                        int iA052 = AbstractC165607oQ.A05(ht4A0J7);
                                        int iA042 = AbstractC165607oQ.A04(ht4A0J7);
                                        C5VS c5vsA003 = C5VS.A00();
                                        c5vsA003.A02();
                                        c5vsA003.A0G = uriA04;
                                        c5vsA003.A06 = Long.parseLong(strA0t);
                                        c5vsA003.A08 = 6000L;
                                        c5vsA003.A04 = iA052;
                                        c5vsA003.A00 = iA042;
                                        c5vsA003.A0U = new MediaUploadResult(strA0t2);
                                        mediaResourceA0p = AbstractC93734aB.A0p(c5vsA003);
                                        if (mediaResourceA0p.A02() != null) {
                                        }
                                    }
                                }
                            } catch (SecurityException | UnsupportedOperationException unused4) {
                            }
                        }
                    }
                    return c56582g3.A00();
                }
            }
        }
        return null;
    }
}
