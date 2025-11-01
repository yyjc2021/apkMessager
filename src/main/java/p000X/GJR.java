package p000X;

import android.net.Uri;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.messaging.montage.model.art.ArtAsset;
import com.facebook.messaging.montage.model.art.ArtItem;
import com.facebook.messaging.montage.model.art.ArtPickerCategory;
import com.facebook.messaging.montage.model.art.ImageAsset;
import com.facebook.messaging.montage.model.art.StickerAsset;
import com.facebook.messaging.montage.model.art.TextAsset;
import com.facebook.stickers.model.Sticker;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GJR {
    /* JADX WARN: Multi-variable type inference failed */
    public static ImmutableList A00(ImmutableList immutableList, ImmutableList immutableList2, Map map) {
        StickerAsset stickerAsset;
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            C58462jc c58462jcA0S = ECF.A0S(it);
            C194519Fr c194519Fr = (C194519Fr) c58462jcA0S.A0L(-1890252483, C194519Fr.class, -1095075201);
            if (c194519Fr != null) {
                Sticker sticker = (Sticker) map.get(c194519Fr.A0m());
                if (sticker != null) {
                    StickerAsset stickerAsset2 = new StickerAsset(FKP.STICKER, c58462jcA0S);
                    stickerAsset2.A00 = sticker;
                    stickerAsset = stickerAsset2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builder.add((Object) stickerAsset);
                }
            } else {
                HT4 ht4A0Q = ECF.A0Q(c58462jcA0S, C58462jc.class, -102393834);
                if (ht4A0Q != null && ht4A0Q.A0n() != null) {
                    ImageAsset imageAsset = new ImageAsset(FKP.IMAGE, c58462jcA0S);
                    imageAsset.A00 = null;
                    stickerAsset = imageAsset;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builder.add((Object) stickerAsset);
                }
            }
        }
        C4GG it2 = immutableList2.iterator();
        while (it2.hasNext()) {
            TextAsset textAsset = new TextAsset(FKP.TEXT, it2.next());
            textAsset.A00 = 0;
            textAsset.A02 = null;
            textAsset.A01 = null;
            textAsset.A04 = null;
            textAsset.A03 = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            builder.add((Object) textAsset);
        }
        return builder.build();
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ArtItem A01(C31690Eqr c31690Eqr, ArtPickerCategory artPickerCategory, Map map) {
        Uri uriA04;
        G64 g64;
        String strA0n;
        String strA0n2;
        String strA0m;
        Uri uriA042;
        C30768Ebf c30768EbfA0w;
        String strA0n3;
        Uri uriA043;
        String strA0n4;
        if (Platform.stringIsNullOrEmpty(c31690Eqr.A0m())) {
            String strA0t = c31690Eqr.A0t(-538310583);
            Uri uriA044 = null;
            if (strA0t == null) {
                return null;
            }
            EnumC32505FMz enumC32505FMzA00 = EnumC32505FMz.A00(c31690Eqr.A0v(GraphQLStringDefUtil.A00(), "GraphQLMessengerMontageCompositionBakeType", -326499872));
            HT4 ht4A0J = C18N.A0J(c31690Eqr, C31680Eqh.class, 1330532588, -1025429687);
            if (ht4A0J == null || (strA0n2 = ht4A0J.A0n()) == null) {
                uriA04 = null;
            } else {
                try {
                    uriA04 = C0C4.A04(strA0n2);
                } catch (SecurityException | UnsupportedOperationException unused) {
                    uriA04 = null;
                }
            }
            HT4 ht4A0J2 = C18N.A0J(c31690Eqr, C30767Ebe.class, 1430247244, 1058135562);
            if (ht4A0J2 != null && (strA0n = ht4A0J2.A0n()) != null) {
                try {
                    uriA044 = C0C4.A04(strA0n);
                } catch (SecurityException | UnsupportedOperationException unused2) {
                }
            }
            g64 = new G64();
            g64.A0F = strA0t;
            g64.A02 = enumC32505FMzA00;
            ImmutableList immutableListA00 = A00(c31690Eqr.A0w(), c31690Eqr.A0c(-1204326699, C58462jc.class, -1929595768), map);
            Preconditions.checkNotNull(immutableListA00);
            g64.A09 = ImmutableList.copyOf((Collection) immutableListA00);
            g64.A0A = ImmutableList.sortedCopyOf(AbstractC40221pF.A00(ArtAsset.A00), A00(c31690Eqr.A0c(-1753640102, C58462jc.class, 2086273132), c31690Eqr.A0c(809769986, C58462jc.class, -1929595768), map));
            g64.A01 = uriA04;
            g64.A00 = uriA044;
            g64.A0B = artPickerCategory.A02;
            g64.A0C = artPickerCategory.A04;
            g64.A05 = artPickerCategory.A00;
            g64.A0E = c31690Eqr.A0t(288844156);
            g64.A0D = c31690Eqr.A0t(1946354292);
        } else {
            Sticker sticker = (Sticker) map.get(c31690Eqr.A0m());
            if (sticker != null) {
                g64 = new G64();
                g64.A0F = sticker.A0D;
                g64.A08 = sticker;
            } else {
                if (c31690Eqr.getTypeName() == null || !C0RG.A01.equals(GGm.A00(c31690Eqr.getTypeName())) || (strA0m = c31690Eqr.A0m()) == null) {
                    return null;
                }
                HT4 ht4A0J3 = C18N.A0J(c31690Eqr, C31680Eqh.class, 1330532588, -1025429687);
                if (ht4A0J3 == null || (strA0n4 = ht4A0J3.A0n()) == null) {
                    uriA042 = null;
                } else {
                    try {
                        uriA042 = C0C4.A04(strA0n4);
                    } catch (SecurityException | UnsupportedOperationException unused3) {
                        uriA042 = null;
                    }
                }
                ImmutableList.Builder builder = ImmutableList.builder();
                C31634Epx c31634Epx = (C31634Epx) c31690Eqr.A0L(-1903223260, C31634Epx.class, -732922123);
                if (c31634Epx != null) {
                    C4GG it = c31634Epx.A0w().iterator();
                    while (it.hasNext()) {
                        C31632Epv c31632EpvA0w = ((C31633Epw) it.next()).A0w();
                        if (c31632EpvA0w != null && (c30768EbfA0w = c31632EpvA0w.A0w()) != null && (strA0n3 = c30768EbfA0w.A0n()) != null) {
                            try {
                                uriA043 = C0C4.A04(strA0n3);
                            } catch (SecurityException | UnsupportedOperationException unused4) {
                            }
                            if (uriA043 == null) {
                                return null;
                            }
                            String strA0t2 = c30768EbfA0w.A0t(-196041627);
                            if (!"image/gif".equalsIgnoreCase(strA0t2)) {
                                boolean z = "image/webp".equalsIgnoreCase(strA0t2);
                                int iA05 = AbstractC165607oQ.A05(c30768EbfA0w);
                                int iA04 = AbstractC165607oQ.A04(c30768EbfA0w);
                                FZN fzn = new FZN();
                                fzn.A02 = uriA043;
                                fzn.A03 = z;
                                fzn.A01 = iA05;
                                fzn.A00 = iA04;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                builder.add((Object) fzn);
                            }
                        }
                    }
                }
                C40763JRi c40763JRi = new C40763JRi(uriA042, builder.build(), c31690Eqr.A0t(1746464963));
                g64 = new G64();
                g64.A0F = strA0m;
                g64.A04 = c40763JRi;
            }
            g64.A0B = artPickerCategory.A02;
            g64.A0C = artPickerCategory.A04;
            g64.A05 = artPickerCategory.A00;
        }
        return new ArtItem(g64);
    }
}
