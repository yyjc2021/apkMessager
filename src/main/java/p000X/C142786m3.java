package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import com.facebook.common.util.TriState;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.stickers.model.AvatarStickerMetadata;
import com.facebook.stickers.model.Sticker;
import com.facebook.stickers.model.StickerCapabilities;
import com.facebook.stickers.model.StickerPack;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;

/* renamed from: X.6m3 */
/* loaded from: classes4.dex */
public final class C142786m3 {
    public Float A00;
    public final Context A01;
    public final Boolean A02;
    public final C125385vH A03;
    public final C142796m4 A04;

    public C142786m3() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A01 = contextA00;
        this.A04 = (C142796m4) C272118f.A01(68955);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        this.A03 = (C125385vH) C28231Dh.A01(contextA00, 69183);
        this.A02 = Boolean.valueOf(((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(36314420934156734L));
    }

    public static int A00(C142786m3 c142786m3) {
        Resources resources = c142786m3.A01.getResources();
        int i = resources.getDisplayMetrics().widthPixels;
        C142826m7 c142826m7 = c142786m3.A04.A00;
        C24750yX.A0G(c142826m7, 2);
        C36518HWv c36518HWvA00 = AbstractC36517HWu.A00(resources, c142826m7, i, i - resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190092));
        return (c36518HWvA00.A01 - c36518HWvA00.A03) - c36518HWvA00.A04;
    }

    public static Uri A01(C58462jc c58462jc) {
        String strA0n;
        if (c58462jc == null || (strA0n = c58462jc.A0n()) == null) {
            return null;
        }
        return C0C4.A04(strA0n);
    }

    public static StickerCapabilities A02(InterfaceC165317nj interfaceC165317nj) {
        TriState triStateValueOf = TriState.valueOf(interfaceC165317nj.AuQ());
        TriState triStateValueOf2 = TriState.valueOf(interfaceC165317nj.AuS());
        TriState triStateValueOf3 = TriState.valueOf(interfaceC165317nj.AuU());
        TriState triStateValueOf4 = TriState.valueOf(interfaceC165317nj.AuZ());
        TriState triStateValueOf5 = TriState.valueOf(interfaceC165317nj.AuX());
        return AbstractC1718680i.A01(triStateValueOf, triStateValueOf2, triStateValueOf3, TriState.valueOf(interfaceC165317nj.AuV()), TriState.valueOf(interfaceC165317nj.AuW()), triStateValueOf5, triStateValueOf4);
    }

    public static StickerPack A03(C7HF c7hf) {
        ImmutableList immutableListA0a;
        String strA0n;
        String strA0n2;
        String strA0n3;
        HT4 ht4A0J = C18N.A0J(c7hf, C58462jc.class, -687617957, -715416304);
        if (ht4A0J == null) {
            throw new C160167f2("node tray_button is missing");
        }
        String strA0m = c7hf.A0m();
        Preconditions.checkNotNull(strA0m);
        C24750yX.A0G(strA0m, 0);
        String strA0l = c7hf.A0l();
        String strA0t = c7hf.A0t(-1409097913);
        String strA0j = c7hf.A0j();
        HT4 ht4A0J2 = C18N.A0J(c7hf, C58462jc.class, 2074606664, -60314278);
        Uri uriA04 = (ht4A0J2 == null || (strA0n3 = ht4A0J2.A0n()) == null) ? null : C0C4.A04(strA0n3);
        HT4 ht4A0J3 = C18N.A0J(c7hf, C58462jc.class, 696777252, -60314278);
        Uri uriA042 = (ht4A0J3 == null || (strA0n2 = ht4A0J3.A0n()) == null) ? null : C0C4.A04(strA0n2);
        HT4 ht4A0J4 = C18N.A0J(ht4A0J, C58462jc.class, -1039745817, -60314278);
        Uri uriA043 = (ht4A0J4 == null || (strA0n = ht4A0J4.A0n()) == null) ? null : C0C4.A04(strA0n);
        int intValue = c7hf.getIntValue(106934601);
        long timeValue = c7hf.getTimeValue(-472881199);
        boolean booleanValue = c7hf.getBooleanValue(1785469597);
        boolean booleanValue2 = c7hf.getBooleanValue(-1025689693);
        boolean booleanValue3 = c7hf.getBooleanValue(-1473037314);
        boolean booleanValue4 = c7hf.getBooleanValue(-834872350);
        boolean booleanValue5 = c7hf.getBooleanValue(-1234615273);
        boolean booleanValue6 = c7hf.getBooleanValue(-1730642919);
        boolean booleanValue7 = c7hf.getBooleanValue(-237239854);
        StickerCapabilities stickerCapabilitiesA01 = AbstractC1718680i.A01(AbstractC93744aC.A0D(c7hf, 2131704662), AbstractC93744aC.A0D(c7hf, -1687276926), AbstractC93744aC.A0D(c7hf, -418104533), AbstractC93744aC.A0D(c7hf, 647178427), AbstractC93744aC.A0D(c7hf, -1672298513), AbstractC93744aC.A0D(c7hf, 1061423467), AbstractC93744aC.A0D(c7hf, -772418639));
        ImmutableList immutableListA0Z = c7hf.A0Z(-35060340);
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        HT4 ht4A0J5 = C18N.A0J(c7hf, C58462jc.class, 1531715286, -348313025);
        if (ht4A0J5 != null && (immutableListA0a = ht4A0J5.A0a(-581489812, C58462jc.class)) != null) {
            C4GG it = immutableListA0a.iterator();
            while (it.hasNext()) {
                String strA0m2 = AbstractC93734aB.A0V(it).A0m();
                Preconditions.checkNotNull(strA0m2);
                builderA0x.add((Object) strA0m2);
            }
        }
        return new StickerPack(uriA042, uriA043, null, uriA04, stickerCapabilitiesA01, strA0t, strA0j, strA0m, strA0l, immutableListA0Z, builderA0x.build(), intValue, timeValue, booleanValue5, false, booleanValue, booleanValue2, booleanValue3, booleanValue7, booleanValue4, booleanValue6);
    }

    public Sticker A04(C7IY c7iy) {
        String strA0l;
        String strA0m;
        EnumC143496nE enumC143496nE = (EnumC143496nE) c7iy.A0h(EnumC143496nE.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -2030994180);
        InterfaceC165317nj o0d = (C154147Ib) c7iy.A0L(3432985, C154147Ib.class, -1755654713);
        if (o0d == null && enumC143496nE == EnumC143496nE.PAIR_AI_GENERATED) {
            o0d = new O0D(this);
        }
        String strA0m2 = c7iy.A0m();
        if (strA0m2 != null) {
            C58462jc c58462jcA0K = C18N.A0K(c7iy, -277615898, -60314278);
            if (A01(c58462jcA0K) != null) {
                EnumC143496nE enumC143496nE2 = EnumC143496nE.AVATAR;
                if (enumC143496nE != enumC143496nE2) {
                    if (o0d == null) {
                        throw new C160167f2("node pack is missing");
                    }
                    String id = o0d.getId();
                    Preconditions.checkNotNull(id);
                    C24750yX.A0G(id, 0);
                    String strA0s = c7iy.A0s();
                    Uri uriA01 = A01(c58462jcA0K);
                    Preconditions.checkNotNull(uriA01);
                    Uri uriA012 = A01(C18N.A0K(c7iy, -1421463617, -60314278));
                    Uri uriA013 = A01(C18N.A0K(c7iy, 696777252, -60314278));
                    StickerCapabilities stickerCapabilitiesA02 = A02(o0d);
                    Uri uriA014 = A01(C18N.A0K(c7iy, -1929818138, -60314278));
                    String strA0t = c7iy.A0t(-852058268);
                    Uri uriA04 = strA0t != null ? C0C4.A04(strA0t) : null;
                    String strA0t2 = c7iy.A0t(468458700);
                    Uri uriA042 = strA0t2 != null ? C0C4.A04(strA0t2) : null;
                    EnumC39979Iy0 enumC39979Iy0 = (EnumC39979Iy0) c7iy.A0h(EnumC39979Iy0.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1462603535);
                    if (uriA01 != null) {
                        return new Sticker(uriA01, null, uriA012, null, uriA013, null, uriA014, uriA04, uriA042, enumC39979Iy0, enumC143496nE, null, stickerCapabilitiesA02, strA0m2, id, strA0s, null, false, false);
                    }
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                HT4 ht4A0J = C18N.A0J(c7iy, C7HG.class, -1599248542, 1518210797);
                if (ht4A0J == null) {
                    strA0l = null;
                    strA0m = null;
                } else {
                    strA0l = ht4A0J.A0l();
                    strA0m = ht4A0J.A0m();
                }
                Uri uriA043 = null;
                AvatarStickerMetadata avatarStickerMetadata = new AvatarStickerMetadata(strA0l, 1, strA0m, null, false);
                String strA0m3 = c7iy.A0m();
                Preconditions.checkNotNull(strA0m3);
                C24750yX.A0G(strA0m3, 0);
                String strA0s2 = c7iy.A0s();
                Uri uriA015 = A01(c58462jcA0K);
                Preconditions.checkNotNull(uriA015);
                Uri uriA016 = A01(C18N.A0K(c7iy, -1421463617, -60314278));
                Uri uriA017 = A01(C18N.A0K(c7iy, 696777252, -60314278));
                String strA0t3 = c7iy.A0t(-852058268);
                if (strA0t3 != null) {
                    uriA043 = C0C4.A04(strA0t3);
                }
                String strA0t4 = c7iy.A0t(468458700);
                Uri uriA044 = strA0t4 != null ? C0C4.A04(strA0t4) : null;
                TriState triStateValueOf = TriState.valueOf(true);
                StickerCapabilities stickerCapabilities = new StickerCapabilities(triStateValueOf, triStateValueOf, triStateValueOf, triStateValueOf, triStateValueOf, triStateValueOf, triStateValueOf);
                boolean booleanValue = c7iy.getBooleanValue(1371047461);
                if (uriA015 != null) {
                    return new Sticker(uriA015, null, uriA016, null, uriA017, null, null, uriA043, uriA044, null, enumC143496nE2, avatarStickerMetadata, stickerCapabilities, strA0m3, "2191329907595522", strA0s2, null, booleanValue, false);
                }
                throw AnonymousClass001.A0P("Required value was null.");
            }
        }
        throw new C160167f2("Either sticker id or static web uri is missing");
    }

    public String A05() {
        Float fValueOf = this.A00;
        if (fValueOf == null) {
            fValueOf = Float.valueOf(Math.min(this.A01.getResources().getDisplayMetrics().density, 3.0f));
            this.A00 = fValueOf;
        }
        return String.valueOf(fValueOf);
    }

    public void A06(C84783ws c84783ws) {
        c84783ws.A05(Integer.valueOf(A00(this)), "preview_size");
        c84783ws.A05("image/webp", "animated_media_type");
        c84783ws.A05(this.A02.booleanValue() ? "image/webp" : "image/png", "media_type");
        c84783ws.A05(A05(), "scaling_factor");
        c84783ws.A05(Boolean.valueOf(AbstractC879047q.A01(this.A03.A00, true)), "sticker_labels_enabled");
    }
}
