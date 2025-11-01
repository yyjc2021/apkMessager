package p000X;

import android.net.Uri;
import com.facebook.cameracore.ardelivery.model.ARAssetType;
import com.facebook.cameracore.ardelivery.model.ARCapabilityMinVersionModeling;
import com.facebook.cameracore.ardelivery.model.AREffectAsyncAsset;
import com.facebook.cameracore.ardelivery.model.ARRequestAsset;
import com.facebook.cameracore.ardelivery.model.VersionedCapability;
import com.facebook.expression.effect.interactive.metadata.InteractiveEffectMetadata;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.montage.model.art.EffectAsset;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.Mcw, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47136Mcw {
    /* JADX WARN: Removed duplicated region for block: B:194:0x049d  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x04e4  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0536  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x053a  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0541  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0547  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C44896LAu A00(C45868LlX c45868LlX, QXL qxl, C8I3 c8i3, String str, String str2, String str3) {
        HT4 ht4A0K;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        Uri uriA04;
        int iA03;
        int iA032;
        InteractiveEffectMetadata interactiveEffectMetadata;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        String strA0L;
        Iterator<E> it;
        boolean z13;
        boolean z14;
        C8I3 c8i32;
        HT4 ht4A0J3;
        String strA0t;
        C45867LlW c45867LlWA0w;
        C45560Lfw c45560LfwA0w;
        C45560Lfw c45560LfwA0w2;
        String strA0t2;
        C45560Lfw c45560LfwA0w3;
        HT4 ht4;
        String strA0n;
        C45560Lfw c45560LfwA0w4;
        TreeJNI treeJNIA0R;
        C45560Lfw c45560LfwA0w5;
        TreeJNI treeJNIA0R2;
        String strA0n2;
        C8I3 c8i3A00 = c8i3;
        HT4 ht4A0J4 = C18N.A0J(c45868LlX, C45556Lfs.class, 297668752, -21220122);
        Uri uriA042 = null;
        if (ht4A0J4 == null || (ht4A0K = AbstractC165647oU.A0K(ht4A0J4, C45555Lfr.class, -485812761, -1649242420)) == null || (ht4A0J = C18N.A0J(ht4A0K, C45553Lfp.class, 2066854973, 325805698)) == null || (ht4A0J2 = C18N.A0J(ht4A0K, C45553Lfp.class, 2066854973, 325805698)) == null || ht4A0J2.A0n() == null) {
            return null;
        }
        String strA0l = c45868LlX.A0l();
        if (strA0l == null) {
            strA0l = "";
        }
        HT4 ht4A0J5 = C18N.A0J(c45868LlX, C45561Lfx.class, 2074606664, 457859475);
        Uri uriA043 = (ht4A0J5 == null || (strA0n2 = ht4A0J5.A0n()) == null) ? null : C0C4.A04(strA0n2);
        C45867LlW c45867LlWA0w2 = c45868LlX.A0w();
        Integer numA0q = (c45867LlWA0w2 == null || (c45560LfwA0w5 = c45867LlWA0w2.A0w()) == null || (treeJNIA0R2 = c45560LfwA0w5.A0R(C45559Lfv.class, -1134504910)) == null) ? null : ECH.A0q(treeJNIA0R2, 113126854);
        C45867LlW c45867LlWA0w3 = c45868LlX.A0w();
        Integer numA0q2 = (c45867LlWA0w3 == null || (c45560LfwA0w4 = c45867LlWA0w3.A0w()) == null || (treeJNIA0R = c45560LfwA0w4.A0R(C45559Lfv.class, -1134504910)) == null) ? null : ECH.A0q(treeJNIA0R, -1221029593);
        C45867LlW c45867LlWA0w4 = c45868LlX.A0w();
        if (c45867LlWA0w4 == null || c45867LlWA0w4.A0w() == null || (c45867LlWA0w = c45868LlX.A0w()) == null || (c45560LfwA0w = c45867LlWA0w.A0w()) == null || c45560LfwA0w.A0R(C45559Lfv.class, -1134504910) == null) {
            uriA04 = null;
            iA03 = 0;
            iA032 = 0;
        } else {
            C45867LlW c45867LlWA0w5 = c45868LlX.A0w();
            if (c45867LlWA0w5 == null || (c45560LfwA0w3 = c45867LlWA0w5.A0w()) == null || (ht4 = (HT4) c45560LfwA0w3.A0R(C45559Lfv.class, -1134504910)) == null || (strA0n = ht4.A0n()) == null || (uriA04 = C0C4.A04(strA0n)) == null) {
                C45867LlW c45867LlWA0w6 = c45868LlX.A0w();
                uriA04 = (c45867LlWA0w6 == null || (c45560LfwA0w2 = c45867LlWA0w6.A0w()) == null || (strA0t2 = c45560LfwA0w2.A0t(635999834)) == null) ? null : C0C4.A04(strA0t2);
            }
            iA03 = C18P.A03(numA0q);
            iA032 = C18P.A03(numA0q2);
        }
        C45867LlW c45867LlWA0w7 = c45868LlX.A0w();
        if (c45867LlWA0w7 != null && (strA0t = c45867LlWA0w7.A0t(635999834)) != null) {
            uriA042 = C0C4.A04(strA0t);
        }
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        if (ht4A0K.getBooleanValue(969679704)) {
            C4GG c4ggA0h = AbstractC93754aD.A0h(ht4A0K, C45546Lfi.class, 1373807071, 1883584513);
            C24750yX.A0C(c4ggA0h);
            while (c4ggA0h.hasNext()) {
                HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0h);
                String strA0m = ht4A0V.A0m();
                String strA0t3 = ht4A0V.A0t(-734768633);
                String strA0n3 = ht4A0V.A0n();
                String strA0t4 = ht4A0V.A0t(1152095023);
                String strA0t5 = ht4A0V.A0t(-553259998);
                if (strA0m != null && strA0t3 != null && strA0n3 != null && strA0t4 != null && strA0t5 != null) {
                    VersionedCapability versionedCapability = VersionedCapability.Facetracker;
                    long intValue = ht4A0V.getIntValue(1681295657);
                    long intValue2 = ht4A0V.getIntValue(789880110);
                    ARRequestAsset.CompressionMethod compressionMethodA00 = AbstractC47115Mcb.A00(AbstractC44812L6r.A0H(ht4A0V), ARAssetType.SUPPORT);
                    EffectAsset effectAsset = new EffectAsset();
                    effectAsset.A08 = strA0t3;
                    effectAsset.A09 = strA0n3;
                    effectAsset.A04 = versionedCapability;
                    effectAsset.A05 = strA0t4;
                    effectAsset.A01 = intValue;
                    effectAsset.A02 = intValue2;
                    effectAsset.A07 = strA0m;
                    effectAsset.A00 = 0;
                    effectAsset.A03 = compressionMethodA00;
                    effectAsset.A06 = strA0t5;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builderA0x.add((Object) effectAsset);
                }
            }
        }
        HT4 ht4A0J6 = C18N.A0J(ht4A0K, C45547Lfj.class, 433807033, -670867652);
        if (ht4A0J6 != null && qxl != null) {
            qxl.A06 = QXL.A00(ht4A0J6, qxl);
        }
        C4GG c4ggA0h2 = AbstractC93754aD.A0h(ht4A0K, C45554Lfq.class, -1814642612, -115622131);
        C24750yX.A0C(c4ggA0h2);
        while (c4ggA0h2.hasNext()) {
            HT4 ht4A0V2 = AbstractC93734aB.A0V(c4ggA0h2);
            String strA0m2 = ht4A0V2.A0m();
            String strA0t6 = ht4A0V2.A0t(-734768633);
            String strA0n4 = ht4A0V2.A0n();
            String strA0t7 = ht4A0V2.A0t(1152095023);
            String strA0t8 = ht4A0V2.A0t(-553259998);
            if (strA0m2 != null && strA0t6 != null && strA0n4 != null && strA0t7 != null && strA0t8 != null) {
                VersionedCapability versionedCapability2 = VersionedCapability.Segmentation;
                long intValue3 = ht4A0V2.getIntValue(1681295657);
                long intValue4 = ht4A0V2.getIntValue(789880110);
                ARRequestAsset.CompressionMethod compressionMethodA002 = AbstractC47115Mcb.A00(AbstractC44812L6r.A0H(ht4A0V2), ARAssetType.SUPPORT);
                EffectAsset effectAsset2 = new EffectAsset();
                effectAsset2.A08 = strA0t6;
                effectAsset2.A09 = strA0n4;
                effectAsset2.A04 = versionedCapability2;
                effectAsset2.A05 = strA0t7;
                effectAsset2.A01 = intValue3;
                effectAsset2.A02 = intValue4;
                effectAsset2.A07 = strA0m2;
                effectAsset2.A00 = 0;
                effectAsset2.A03 = compressionMethodA002;
                effectAsset2.A06 = strA0t8;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                builderA0x.add((Object) effectAsset2);
            }
        }
        C4GG c4ggA0h3 = AbstractC93754aD.A0h(ht4A0K, C45551Lfn.class, 1404118985, 1792395871);
        C24750yX.A0C(c4ggA0h3);
        while (c4ggA0h3.hasNext()) {
            HT4 ht4A0V3 = AbstractC93734aB.A0V(c4ggA0h3);
            String strA0m3 = ht4A0V3.A0m();
            String strA0t9 = ht4A0V3.A0t(-734768633);
            String strA0n5 = ht4A0V3.A0n();
            String strA0t10 = ht4A0V3.A0t(1152095023);
            String strA0t11 = ht4A0V3.A0t(-553259998);
            if (strA0m3 != null && strA0t9 != null && strA0n5 != null && strA0t10 != null && strA0t11 != null) {
                VersionedCapability versionedCapability3 = VersionedCapability.HairSegmentation;
                long intValue5 = ht4A0V3.getIntValue(1681295657);
                long intValue6 = ht4A0V3.getIntValue(789880110);
                ARRequestAsset.CompressionMethod compressionMethodA003 = AbstractC47115Mcb.A00(AbstractC44812L6r.A0H(ht4A0V3), ARAssetType.SUPPORT);
                EffectAsset effectAsset3 = new EffectAsset();
                effectAsset3.A08 = strA0t9;
                effectAsset3.A09 = strA0n5;
                effectAsset3.A04 = versionedCapability3;
                effectAsset3.A05 = strA0t10;
                effectAsset3.A01 = intValue5;
                effectAsset3.A02 = intValue6;
                effectAsset3.A07 = strA0m3;
                effectAsset3.A00 = 0;
                effectAsset3.A03 = compressionMethodA003;
                effectAsset3.A06 = strA0t11;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                builderA0x.add((Object) effectAsset3);
            }
        }
        String strA0m4 = c45868LlX.A0m();
        String strA0m5 = ht4A0K.A0m();
        ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
        C4GG c4ggA0h4 = AbstractC93754aD.A0h(ht4A0K, C45548Lfk.class, -1269628825, -1889572093);
        C24750yX.A0C(c4ggA0h4);
        while (c4ggA0h4.hasNext()) {
            HT4 ht4A0V4 = AbstractC93734aB.A0V(c4ggA0h4);
            VersionedCapability versionedCapabilityA00 = AbstractC47105McN.A00(ht4A0V4.A0t(-1096319662));
            if (versionedCapabilityA00 != null) {
                builderA0x2.add((Object) new ARCapabilityMinVersionModeling(versionedCapabilityA00, ht4A0V4.getIntValue(-294914069)));
            }
        }
        HT4 ht4A0J7 = C18N.A0J(c45868LlX, C45558Lfu.class, 1170570220, 1075530037);
        if (ht4A0J7 != null) {
            String strA0l2 = ht4A0J7.A0l();
            if (strA0l2 == null) {
                throw AnonymousClass001.A0O();
            }
            interactiveEffectMetadata = new InteractiveEffectMetadata();
            interactiveEffectMetadata.A00 = strA0l2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            interactiveEffectMetadata = null;
        }
        ImmutableList immutableListA0x = AbstractC165607oQ.A0x(ht4A0K, C45550Lfm.class, 1622223251, 53962983);
        ImmutableMap.Builder builderA0O = C18O.A0O();
        C4GG c4ggA0e = C18N.A0e(immutableListA0x);
        while (c4ggA0e.hasNext()) {
            HT4 ht4A0V5 = AbstractC93734aB.A0V(c4ggA0e);
            if (ht4A0V5.A0t(110541305) != null) {
                C53433QHc c53433QHc = new C53433QHc();
                ht4A0V5.A0t(3355);
                ht4A0V5.A0t(-1025374145);
                c53433QHc.A01 = ht4A0V5.A0k();
                HT4 ht42 = (HT4) ht4A0V5.A0R(C45549Lfl.class, -1493652421);
                if (ht42 != null) {
                    c53433QHc.A00 = ht42.A0n();
                }
                builderA0O.put(ht4A0V5.A0t(110541305), c53433QHc);
            }
        }
        ImmutableMap immutableMapA0R = AbstractC93744aC.A0R(builderA0O);
        String strA0k = (c45868LlX.A0L(757376421, C45557Lft.class, 1406756942) == null || (ht4A0J3 = C18N.A0J(c45868LlX, C45557Lft.class, 757376421, 1406756942)) == null) ? null : ht4A0J3.A0k();
        String strA0t12 = ht4A0K.A0t(1113849080);
        if (strA0t12 != null) {
            try {
                AbstractC38141kx abstractC38141kxA0F = C37991kY.A00().A0F(strA0t12);
                if (abstractC38141kxA0F != null) {
                    AbstractC38141kx abstractC38141kxA0G = abstractC38141kxA0F.A0G("capabilities");
                    if (abstractC38141kxA0G != null) {
                        Iterator it2 = abstractC38141kxA0G.iterator();
                        z = false;
                        z2 = false;
                        z3 = false;
                        z4 = false;
                        z5 = false;
                        z6 = false;
                        z7 = false;
                        z8 = false;
                        z9 = false;
                        z10 = false;
                        z11 = false;
                        z12 = false;
                        while (it2.hasNext()) {
                            try {
                                AbstractC38141kx abstractC38141kxA0G2 = ((AbstractC38141kx) it2.next()).A0G("name");
                                if (abstractC38141kxA0G2 != null && (strA0L = abstractC38141kxA0G2.A0L()) != null) {
                                    switch (strA0L.hashCode()) {
                                        case -1556160343:
                                            if (!strA0L.equals("touchGestures")) {
                                                break;
                                            } else {
                                                z10 = true;
                                                break;
                                            }
                                        case -1243032724:
                                            if (!strA0L.equals("platformEvents")) {
                                                break;
                                            } else {
                                                z12 = true;
                                                break;
                                            }
                                        case -1206124005:
                                            if (!strA0L.equals("multipeer")) {
                                                break;
                                            } else {
                                                z3 = true;
                                                break;
                                            }
                                        case -1091287984:
                                            if (!strA0L.equals("overlay")) {
                                                break;
                                            } else {
                                                z = true;
                                                break;
                                            }
                                        case -428649439:
                                            if (!strA0L.equals("avatarSDK")) {
                                                break;
                                            } else {
                                                z11 = true;
                                                break;
                                            }
                                        case 286271104:
                                            if (!strA0L.equals("galleryPicker")) {
                                                break;
                                            } else {
                                                z2 = true;
                                                break;
                                            }
                                        case 336367072:
                                            if (!strA0L.equals("multipeer_messaging")) {
                                                break;
                                            } else {
                                                z4 = true;
                                                break;
                                            }
                                        case 536552354:
                                            if (!strA0L.equals("segmentation")) {
                                                break;
                                            } else {
                                                z8 = true;
                                                break;
                                            }
                                        case 767422259:
                                            if (!strA0L.equals(AbstractC93724aA.A00(195))) {
                                                break;
                                            } else {
                                                z5 = true;
                                                break;
                                            }
                                        case 803179334:
                                            if (!strA0L.equals("worldTracker")) {
                                                break;
                                            } else {
                                                z6 = true;
                                                break;
                                            }
                                        case 975887215:
                                            if (!strA0L.equals("audioFBA")) {
                                                break;
                                            } else {
                                                z9 = true;
                                                break;
                                            }
                                        case 1020096767:
                                            if (!strA0L.equals("previewCaptureOutput")) {
                                                break;
                                            } else {
                                                z7 = true;
                                                break;
                                            }
                                    }
                                }
                            } catch (IOException e) {
                                e = e;
                                strA0t12 = null;
                                C18960nH.A0J("MessengerMaskEffectItemFactory", "Parsing manifest failed", e);
                                ARRequestAsset.CompressionMethod compressionMethodA004 = AbstractC47115Mcb.A00(AbstractC44812L6r.A0H(ht4A0J), ARAssetType.EFFECT);
                                ArrayList arrayListA0t = AnonymousClass001.A0t();
                                it = AbstractC165607oQ.A0x(ht4A0J, C45552Lfo.class, -2095121329, 1875030395).iterator();
                                while (it.hasNext()) {
                                }
                                C44896LAu c44896LAu = new C44896LAu();
                                c44896LAu.A0r = strA0m4;
                                c44896LAu.A0i = str3;
                                c44896LAu.A0b = strA0m5;
                                Uri uri = uriA043;
                                c44896LAu.A0D = uri;
                                c44896LAu.A0A = uri;
                                c44896LAu.A0n = str;
                                c44896LAu.A0o = str2;
                                if (!z3) {
                                }
                                c8i32 = C8I3.UNKNOWN;
                                if (c8i3A00 == c8i32) {
                                }
                                if (c8i3A00 == null) {
                                }
                                c44896LAu.A0L = c8i3A00;
                                String str4 = strA0l;
                                c44896LAu.A0q = str4;
                                c44896LAu.A0p = str4;
                                c44896LAu.A0U = c45868LlX.A0t(776152767);
                                c44896LAu.A0y = c45868LlX.getBooleanValue(256772561);
                                c44896LAu.A0J = EnumC44898LAw.A01;
                                String str5 = strA0l;
                                c44896LAu.A0c = str5;
                                c44896LAu.A0a = str5;
                                c44896LAu.A0H = interactiveEffectMetadata;
                                c44896LAu.A0f = strA0k;
                                c44896LAu.A0T = immutableMapA0R;
                                c44896LAu.A0l = ht4A0J.A0n();
                                c44896LAu.A0k = ht4A0J.A0t(1152095023);
                                c44896LAu.A0Q = builderA0x.build();
                                c44896LAu.A0m = ht4A0K.A0t(-2130593485);
                                c44896LAu.A06 = ht4A0J.getIntValue(1681295657);
                                c44896LAu.A07 = ht4A0J.getIntValue(789880110);
                                c44896LAu.A0G = compressionMethodA004;
                                c44896LAu.A0P = ImmutableList.copyOf((Collection) arrayListA0t);
                                ImmutableList immutableListA0e = c45868LlX.A0e(PhE.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1585575718);
                                C24750yX.A0C(immutableListA0e);
                                c44896LAu.A0R = immutableListA0e;
                                c44896LAu.A0O = builderA0x2.build();
                                c44896LAu.A15 = ht4A0K.getBooleanValue(969679704);
                                c44896LAu.A1A = ht4A0K.getBooleanValue(-1026561853);
                                c44896LAu.A16 = z8;
                                c44896LAu.A1E = z6;
                                c44896LAu.A1B = z7;
                                c44896LAu.A1C = z;
                                c44896LAu.A0X = ht4A0J.A0t(-553259998);
                                c44896LAu.A0w = c45868LlX.getBooleanValue(1107783685);
                                c44896LAu.A00 = c45868LlX.getDoubleValue(-77102307);
                                c44896LAu.A0s = z2;
                                c44896LAu.A11 = z3;
                                c44896LAu.A13 = z12;
                                c44896LAu.A10 = z13;
                                c44896LAu.A0u = z5;
                                c44896LAu.A0t = z9;
                                c44896LAu.A0B = uriA04;
                                c44896LAu.A03 = iA03;
                                c44896LAu.A02 = iA032;
                                c44896LAu.A0C = uriA042;
                                c44896LAu.A1D = z10;
                                c44896LAu.A17 = z11;
                                c44896LAu.A0h = strA0t12;
                                return c44896LAu;
                            }
                        }
                    } else {
                        z = false;
                        z2 = false;
                        z3 = false;
                        z4 = false;
                        z5 = false;
                        z6 = false;
                        z7 = false;
                        z8 = false;
                        z9 = false;
                        z10 = false;
                        z11 = false;
                        z12 = false;
                    }
                } else {
                    z = false;
                    z2 = false;
                    z3 = false;
                    z4 = false;
                    z5 = false;
                    z6 = false;
                    z7 = false;
                    z8 = false;
                    z9 = false;
                    z10 = false;
                    z11 = false;
                    z12 = false;
                    strA0t12 = null;
                }
            } catch (IOException e2) {
                e = e2;
                z = false;
                z2 = false;
                z3 = false;
                z4 = false;
                z5 = false;
                z6 = false;
                z7 = false;
                z8 = false;
                z9 = false;
                z10 = false;
                z11 = false;
                z12 = false;
            }
        }
        ARRequestAsset.CompressionMethod compressionMethodA0042 = AbstractC47115Mcb.A00(AbstractC44812L6r.A0H(ht4A0J), ARAssetType.EFFECT);
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        it = AbstractC165607oQ.A0x(ht4A0J, C45552Lfo.class, -2095121329, 1875030395).iterator();
        while (it.hasNext()) {
            HT4 ht4A0V6 = AbstractC93734aB.A0V(it);
            String strA0m6 = ht4A0V6.A0m();
            String strA0t13 = ht4A0V6.A0t(-553259998);
            String strA0n6 = ht4A0V6.A0n();
            if (strA0m6 != null && strA0t13 != null && strA0n6 != null) {
                arrayListA0t2.add(new AREffectAsyncAsset(strA0m6, strA0t13, AbstractC93764aE.A0R(ht4A0V6, 1492260284), strA0n6, compressionMethodA0042, false));
            }
        }
        C44896LAu c44896LAu2 = new C44896LAu();
        c44896LAu2.A0r = strA0m4;
        c44896LAu2.A0i = str3;
        c44896LAu2.A0b = strA0m5;
        Uri uri2 = uriA043;
        c44896LAu2.A0D = uri2;
        c44896LAu2.A0A = uri2;
        c44896LAu2.A0n = str;
        c44896LAu2.A0o = str2;
        if (!z3) {
            z13 = true;
            z14 = true;
            if (!z4) {
                z13 = z4;
                z14 = false;
            }
        }
        c8i32 = C8I3.UNKNOWN;
        if (c8i3A00 == c8i32) {
            if (z14) {
                c8i3A00 = C8I3.MULTIPEER;
            } else {
                ImmutableList immutableListA0R = AbstractC93764aE.A0R(c45868LlX, -1853997837);
                if (immutableListA0R.isEmpty()) {
                    c8i3A00 = C8I3.THIRD_PARTY;
                } else {
                    c8i3A00 = C8I3.A00((String) C18N.A0p(immutableListA0R));
                    C24750yX.A0C(c8i3A00);
                }
            }
        }
        if (c8i3A00 == null) {
            c8i3A00 = c8i32;
        }
        c44896LAu2.A0L = c8i3A00;
        String str42 = strA0l;
        c44896LAu2.A0q = str42;
        c44896LAu2.A0p = str42;
        c44896LAu2.A0U = c45868LlX.A0t(776152767);
        c44896LAu2.A0y = c45868LlX.getBooleanValue(256772561);
        c44896LAu2.A0J = EnumC44898LAw.A01;
        String str52 = strA0l;
        c44896LAu2.A0c = str52;
        c44896LAu2.A0a = str52;
        c44896LAu2.A0H = interactiveEffectMetadata;
        c44896LAu2.A0f = strA0k;
        c44896LAu2.A0T = immutableMapA0R;
        c44896LAu2.A0l = ht4A0J.A0n();
        c44896LAu2.A0k = ht4A0J.A0t(1152095023);
        c44896LAu2.A0Q = builderA0x.build();
        c44896LAu2.A0m = ht4A0K.A0t(-2130593485);
        c44896LAu2.A06 = ht4A0J.getIntValue(1681295657);
        c44896LAu2.A07 = ht4A0J.getIntValue(789880110);
        c44896LAu2.A0G = compressionMethodA0042;
        c44896LAu2.A0P = ImmutableList.copyOf((Collection) arrayListA0t2);
        ImmutableList immutableListA0e2 = c45868LlX.A0e(PhE.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1585575718);
        C24750yX.A0C(immutableListA0e2);
        c44896LAu2.A0R = immutableListA0e2;
        c44896LAu2.A0O = builderA0x2.build();
        c44896LAu2.A15 = ht4A0K.getBooleanValue(969679704);
        c44896LAu2.A1A = ht4A0K.getBooleanValue(-1026561853);
        c44896LAu2.A16 = z8;
        c44896LAu2.A1E = z6;
        c44896LAu2.A1B = z7;
        c44896LAu2.A1C = z;
        c44896LAu2.A0X = ht4A0J.A0t(-553259998);
        c44896LAu2.A0w = c45868LlX.getBooleanValue(1107783685);
        c44896LAu2.A00 = c45868LlX.getDoubleValue(-77102307);
        c44896LAu2.A0s = z2;
        c44896LAu2.A11 = z3;
        c44896LAu2.A13 = z12;
        c44896LAu2.A10 = z13;
        c44896LAu2.A0u = z5;
        c44896LAu2.A0t = z9;
        c44896LAu2.A0B = uriA04;
        c44896LAu2.A03 = iA03;
        c44896LAu2.A02 = iA032;
        c44896LAu2.A0C = uriA042;
        c44896LAu2.A1D = z10;
        c44896LAu2.A17 = z11;
        c44896LAu2.A0h = strA0t12;
        return c44896LAu2;
    }
}
