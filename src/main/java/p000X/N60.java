package p000X;

import android.net.Uri;
import com.facebook.cameracore.ardelivery.model.ARAssetType;
import com.facebook.cameracore.ardelivery.model.ARCapabilityMinVersionModeling;
import com.facebook.cameracore.ardelivery.model.AREffectAsyncAsset;
import com.facebook.cameracore.ardelivery.model.ARRequestAsset;
import com.facebook.cameracore.ardelivery.model.VersionedCapability;
import com.facebook.expression.effect.interactive.metadata.InteractiveEffectMetadata;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.graphservice.tree.TreeBuilderJNI;
import com.facebook.messaging.montage.model.art.ArtPickerCategory;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class N60 {
    /* JADX WARN: Removed duplicated region for block: B:205:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x029a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static EffectItem A00(Uri uri, Uri uri2, Uri uri3, Uri uri4, InteractiveEffectMetadata interactiveEffectMetadata, C194569Fw c194569Fw, ArtPickerCategory artPickerCategory, QXL qxl, ImmutableList immutableList, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, double d, long j, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        ImmutableList immutableListA0x;
        ImmutableList immutableListCopyOf;
        TreeBuilderJNI treeBuilderJNI;
        HT4 ht4A0J = C18N.A0J(c194569Fw, C194559Fv.class, 2066854973, 1869436202);
        if (ht4A0J == null || ht4A0J.A0n() == null || Platform.stringIsNullOrEmpty(str)) {
            return null;
        }
        HT4 ht4A0J2 = C18N.A0J(c194569Fw, C45625LhI.class, 433807033, 1533542159);
        if (ht4A0J2 != null && qxl != null) {
            qxl.A06 = QXL.A00(ht4A0J2, qxl);
        }
        String strA0m = c194569Fw.A0m();
        boolean booleanValue = c194569Fw.getBooleanValue(-1026561853);
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C24750yX.A0C(c194569Fw.A0c(-1269628825, LhJ.class, -711665180));
        C4GG c4ggA0h = AbstractC93754aD.A0h(c194569Fw, LhJ.class, -1269628825, -711665180);
        while (c4ggA0h.hasNext()) {
            HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0h);
            VersionedCapability versionedCapabilityA00 = AbstractC47105McN.A00(ht4A0V.A0t(-1096319662));
            if (versionedCapabilityA00 != null) {
                builderA0x.add((Object) new ARCapabilityMinVersionModeling(versionedCapabilityA00, ht4A0V.getIntValue(-294914069)));
            }
        }
        ImmutableList immutableListA0x2 = AbstractC165607oQ.A0x(c194569Fw, C45626LhK.class, 1622223251, 2056282931);
        HashMap mapA0w = AnonymousClass001.A0w();
        Iterator<E> it = immutableListA0x2.iterator();
        while (it.hasNext()) {
            HT4 ht4A0K = AbstractC165647oU.A0K(AbstractC93734aB.A0V(it), C58462jc.class, -137250823, -1010146059);
            mapA0w.put(ht4A0K.A0t(110541305), ht4A0K.isValidGraphServicesJNIModel() ? ht4A0K.reinterpret(C58462jc.class, -1010146059) : ((ht4A0K instanceof Tree) && ht4A0K.isValidGraphServicesJNIModel() && (treeBuilderJNI = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder("MediaEffectInstructionVariant", C64Z.class, -1010146059, ht4A0K)) != null) ? treeBuilderJNI.getResult(C58462jc.class, -1010146059) : null);
        }
        ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf((Map) mapA0w);
        String strA0t = c194569Fw.A0t(1113849080);
        try {
        } catch (IOException e) {
            e = e;
            z5 = false;
        }
        try {
            Iterator it2 = C37991kY.A00().A0F(strA0t).A0G("capabilities").iterator();
            z6 = false;
            z7 = false;
            z8 = false;
            z9 = false;
            z10 = false;
            z11 = false;
            while (it2.hasNext()) {
                try {
                    AbstractC38141kx abstractC38141kxA0G = ((AbstractC38141kx) it2.next()).A0G("name");
                    if (abstractC38141kxA0G != null) {
                        if (abstractC38141kxA0G.A0L().equals("overlay")) {
                            z6 = true;
                        } else if (abstractC38141kxA0G.A0L().equals("avatarSDK")) {
                            z7 = true;
                        } else if (abstractC38141kxA0G.A0L().equals("galleryPicker")) {
                            z8 = true;
                        } else if (abstractC38141kxA0G.A0L().equals("multiplayer")) {
                            z9 = true;
                        } else if (abstractC38141kxA0G.A0L().equals("platformEvents")) {
                            z10 = true;
                        } else if (abstractC38141kxA0G.A0L().equals("audioFBA")) {
                            z11 = true;
                        }
                    }
                } catch (IOException e2) {
                    e = e2;
                    z5 = true;
                    C18960nH.A0J("EffectItemFactory", "Parsing manifest failed", e);
                    immutableListA0x = AbstractC165607oQ.A0x(ht4A0J, C45627LhL.class, -2095121329, 756805030);
                    if (immutableListA0x.isEmpty()) {
                    }
                    ARRequestAsset.CompressionMethod compressionMethodA00 = AbstractC47115Mcb.A00(AbstractC44812L6r.A0H(ht4A0J), ARAssetType.EFFECT);
                    String str11 = artPickerCategory.A02;
                    String str12 = artPickerCategory.A04;
                    C8I3 c8i3 = artPickerCategory.A00;
                    EnumC44898LAw enumC44898LAw = EnumC44898LAw.A01;
                    if (str == null) {
                    }
                }
            }
            z5 = true;
        } catch (IOException e3) {
            e = e3;
            z5 = true;
            z6 = false;
            z7 = false;
            z8 = false;
            z9 = false;
            z10 = false;
            z11 = false;
            C18960nH.A0J("EffectItemFactory", "Parsing manifest failed", e);
            immutableListA0x = AbstractC165607oQ.A0x(ht4A0J, C45627LhL.class, -2095121329, 756805030);
            if (immutableListA0x.isEmpty()) {
            }
            ARRequestAsset.CompressionMethod compressionMethodA002 = AbstractC47115Mcb.A00(AbstractC44812L6r.A0H(ht4A0J), ARAssetType.EFFECT);
            String str112 = artPickerCategory.A02;
            String str122 = artPickerCategory.A04;
            C8I3 c8i32 = artPickerCategory.A00;
            EnumC44898LAw enumC44898LAw2 = EnumC44898LAw.A01;
            if (str == null) {
            }
        }
        immutableListA0x = AbstractC165607oQ.A0x(ht4A0J, C45627LhL.class, -2095121329, 756805030);
        if (immutableListA0x.isEmpty()) {
            immutableListCopyOf = null;
        } else {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator<E> it3 = immutableListA0x.iterator();
            while (it3.hasNext()) {
                HT4 ht4A0V2 = AbstractC93734aB.A0V(it3);
                Preconditions.checkNotNull(ht4A0V2.A0m());
                Preconditions.checkNotNull(ht4A0V2.A0t(-553259998));
                Preconditions.checkNotNull(ht4A0V2.A0n());
                arrayListA0t.add(new AREffectAsyncAsset(ht4A0V2.A0m(), ht4A0V2.A0t(-553259998), AbstractC93764aE.A0R(ht4A0V2, 1492260284), ht4A0V2.A0n(), AbstractC47115Mcb.A00(AbstractC44812L6r.A0H(ht4A0V2), ARAssetType.ASYNC), false));
            }
            immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0t);
        }
        ARRequestAsset.CompressionMethod compressionMethodA0022 = AbstractC47115Mcb.A00(AbstractC44812L6r.A0H(ht4A0J), ARAssetType.EFFECT);
        String str1122 = artPickerCategory.A02;
        String str1222 = artPickerCategory.A04;
        C8I3 c8i322 = artPickerCategory.A00;
        EnumC44898LAw enumC44898LAw22 = EnumC44898LAw.A01;
        if (str == null) {
            Preconditions.checkNotNull(str);
            throw C0RU.createAndThrow();
        }
        Preconditions.checkNotNull(immutableMapCopyOf);
        String strA0n = ht4A0J.A0n();
        return new EffectItem(uri4, uri, uri2, uri3, compressionMethodA0022, interactiveEffectMetadata, enumC44898LAw22, c8i322, builderA0x.build(), immutableListCopyOf != null ? ImmutableList.copyOf((Collection) immutableListCopyOf) : null, immutableList, immutableMapCopyOf, str6, str8, str10, ht4A0J.A0t(-553259998), strA0m, str, str9, str2, z5 ? strA0t : null, str7, ht4A0J.A0t(1152095023), strA0n, c194569Fw.A0t(-2130593485), str1122, str1222, str5, str4, str3, d, j, ht4A0J.getIntValue(1681295657), ht4A0J.getIntValue(789880110), z8, z11, z4 && (c8i322 == C8I3.AVATAR_EFFECT || c8i322 == C8I3.AVATAR_IRL_PRESETS), z3, z2, z, z9, z10, z7, booleanValue, z6);
    }

    public static EffectItem A01(C31690Eqr c31690Eqr, ArtPickerCategory artPickerCategory, QXL qxl, boolean z) {
        Uri uriA04;
        HT4 ht4A0J;
        InteractiveEffectMetadata interactiveEffectMetadata;
        String strA0n;
        String strA0n2;
        String strA0n3;
        boolean booleanValue = c31690Eqr.getBooleanValue(-1179762421);
        HT4 ht4A0J2 = C18N.A0J(c31690Eqr, C30767Ebe.class, 1430247244, 1058135562);
        if (ht4A0J2 == null || (strA0n3 = ht4A0J2.A0n()) == null) {
            uriA04 = null;
        } else {
            uriA04 = null;
            try {
                uriA04 = C0C4.A04(strA0n3);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
        }
        HT4 ht4A0J3 = C18N.A0J(c31690Eqr, C31680Eqh.class, 1330532588, -1025429687);
        Uri uriA0H = (ht4A0J3 == null || (strA0n2 = ht4A0J3.A0n()) == null) ? null : AbstractC93734aB.A0H(strA0n2);
        if (c31690Eqr.getTypeName() != null && GGm.A00(c31690Eqr.getTypeName()).intValue() == 3 && (ht4A0J = C18N.A0J(c31690Eqr, C58462jc.class, 1319521860, -1577353497)) != null) {
            String strA0t = c31690Eqr.A0t(288844156);
            String strA0t2 = c31690Eqr.A0t(1946354292);
            String strA0t3 = c31690Eqr.A0t(1122409670);
            String strA0t4 = ht4A0J.A0t(1487625096);
            String strA0t5 = ht4A0J.A0t(397309536);
            HT4 ht4A0J4 = C18N.A0J(ht4A0J, C58462jc.class, 348785034, 183988541);
            Uri uriA042 = null;
            if (ht4A0J4 != null) {
                C194569Fw c194569Fw = (C194569Fw) ht4A0J4.A0K(2071492874, C194569Fw.class, -287252873);
                HT4 ht4A0J5 = C18N.A0J(ht4A0J, C58462jc.class, 757376421, 1415341403);
                String strA0k = ht4A0J5 != null ? ht4A0J5.A0k() : null;
                String strA0m = ht4A0J.A0m();
                HT4 ht4A0J6 = C18N.A0J(ht4A0J, C58462jc.class, 1170570220, 1890556353);
                if (ht4A0J6 == null) {
                    interactiveEffectMetadata = null;
                } else {
                    String strA0l = ht4A0J6.A0l();
                    C0OO.A00(strA0l);
                    C24750yX.A0G(strA0l, 0);
                    interactiveEffectMetadata = new InteractiveEffectMetadata();
                    interactiveEffectMetadata.A00 = strA0l;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                HT4 ht4A0J7 = C18N.A0J(ht4A0J, C58462jc.class, -506198829, 1495182038);
                if (ht4A0J7 != null && (strA0n = ht4A0J7.A0n()) != null) {
                    try {
                        uriA042 = C0C4.A04(strA0n);
                    } catch (SecurityException | UnsupportedOperationException unused2) {
                        uriA042 = null;
                    }
                }
                return A00(uriA04, uriA0H, uriA042, null, interactiveEffectMetadata, c194569Fw, artPickerCategory, qxl, ht4A0J.A0e(PhE.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1585575718), ht4A0J.A0l(), strA0k, strA0m, strA0t, strA0t2, ht4A0J.A0t(776152767), strA0t3, null, strA0t4, strA0t5, ht4A0J.getDoubleValue(-77102307), 0L, booleanValue, ht4A0J.getBooleanValue(256772561), ht4A0J.getBooleanValue(1107783685), z);
            }
        }
        return null;
    }
}
