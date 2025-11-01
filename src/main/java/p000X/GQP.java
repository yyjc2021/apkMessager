package p000X;

import android.graphics.Color;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.font.FontAsset;
import com.facebook.messaging.montage.model.art.ArtAsset;
import com.facebook.messaging.montage.model.art.ArtItem;
import com.facebook.messaging.montage.model.art.ImageAsset;
import com.facebook.messaging.montage.model.art.LazyArtAsset;
import com.facebook.messaging.montage.model.art.StickerAsset;
import com.facebook.messaging.montage.model.art.TextAsset;
import com.facebook.messaging.photos.editing.ImageLayer;
import com.facebook.messaging.photos.editing.LocationSmartStickerLayer;
import com.facebook.messaging.photos.editing.SmartStickerLayer;
import com.facebook.messaging.photos.editing.StickerLayer;
import com.facebook.messaging.photos.editing.layer.Layer;
import com.facebook.messaging.photos.editing.layer.TextLayer;
import com.facebook.stickers.model.Sticker;
import java.text.DateFormat;
import java.util.Date;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GQP {
    public final C1D3 A00 = (C1D3) C272118f.A01(16469);

    public static final C40823JTz A00(ArtAsset artAsset) {
        C24750yX.A0G(artAsset, 0);
        float f = artAsset.A00().A03;
        float f2 = artAsset.A00().A00;
        float f3 = artAsset.A00().A01;
        float f4 = artAsset.A00().A02;
        EnumC39770Iud enumC39770Iud = artAsset.A00().A04;
        C24750yX.A0B(enumC39770Iud);
        FKQ fkq = artAsset.A00().A05;
        C24750yX.A0B(fkq);
        FKR fkr = artAsset.A00().A06;
        C24750yX.A0B(fkr);
        return new C40823JTz(enumC39770Iud, fkq, fkr, f, f2, f3, f4);
    }

    public static final C40823JTz A01(ArtAsset artAsset) {
        C24750yX.A0G(artAsset, 0);
        float f = artAsset.A01().A03;
        float f2 = artAsset.A01().A00;
        float f3 = artAsset.A01().A01;
        float f4 = artAsset.A01().A02;
        EnumC39770Iud enumC39770Iud = artAsset.A01().A04;
        C24750yX.A0B(enumC39770Iud);
        FKQ fkq = artAsset.A01().A05;
        C24750yX.A0B(fkq);
        FKR fkr = artAsset.A01().A06;
        C24750yX.A0B(fkr);
        return new C40823JTz(enumC39770Iud, fkq, fkr, f, f2, f3, f4);
    }

    public SmartStickerLayer A02(ArtItem artItem, int i) {
        EnumC39878IwN enumC39878IwN = artItem.A03;
        if (AnonymousClass001.A1S(enumC39878IwN) && enumC39878IwN != null) {
            int iOrdinal = enumC39878IwN.ordinal();
            if (iOrdinal == 0) {
                LocationSmartStickerLayer locationSmartStickerLayer = new LocationSmartStickerLayer(this.A00, artItem);
                locationSmartStickerLayer.A00 = i;
                return locationSmartStickerLayer;
            }
            if (iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) {
                return new SmartStickerLayer(this.A00, artItem);
            }
        }
        return null;
    }

    public Layer A03(ArtAsset artAsset, ArtItem artItem, Integer num) {
        ImageAsset imageAsset;
        Object obj;
        String strA0n;
        Object obj2;
        Object obj3;
        if (!(artAsset instanceof TextAsset)) {
            if (artAsset instanceof StickerAsset) {
                StickerAsset stickerAsset = (StickerAsset) artAsset;
                float fA03 = stickerAsset.A03();
                float fA02 = stickerAsset.A02();
                C40823JTz c40823JTzA00 = A00(artAsset);
                C40823JTz c40823JTzA01 = A01(artAsset);
                Sticker sticker = stickerAsset.A00;
                StickerLayer stickerLayer = new StickerLayer(artItem, c40823JTzA00, c40823JTzA01, stickerAsset.A04(), fA03, fA02);
                stickerLayer.A00 = sticker;
                return stickerLayer;
            }
            if (!(artAsset instanceof ImageAsset) || (obj = (imageAsset = (ImageAsset) artAsset).A03) == null) {
                return null;
            }
            if (imageAsset.A04) {
                HT4 ht4A0Q = ECF.A0Q((HT4) obj, C58462jc.class, -102393834);
                if (ht4A0Q == null) {
                    return null;
                }
                strA0n = ht4A0Q.A0n();
            } else {
                strA0n = imageAsset.A00;
            }
            if (strA0n == null) {
                return null;
            }
            float fA032 = imageAsset.A03();
            float fA022 = imageAsset.A02();
            C40823JTz c40823JTzA002 = A00(artAsset);
            C40823JTz c40823JTzA012 = A01(artAsset);
            String strA04 = imageAsset.A04();
            Object obj4 = imageAsset.A03;
            return new ImageLayer(artItem, c40823JTzA002, c40823JTzA012, strA0n, strA04, fA032, fA022, obj4 == null ? false : ((TreeJNI) obj4).getBooleanValue(1738762375), false, false);
        }
        TextAsset textAsset = (TextAsset) artAsset;
        Integer num2 = C0RG.A00;
        boolean zA1X = AbstractC93744aC.A1X(num, num2);
        boolean z = num == num2;
        boolean z2 = ((LazyArtAsset) textAsset).A04;
        String strA0t = (!z2 || (obj3 = ((LazyArtAsset) textAsset).A03) == null) ? textAsset.A04 : ((HT4) obj3).A0t(951530617);
        if (textAsset.A07() == EnumC32439FKg.TIME) {
            strA0t = DateFormat.getTimeInstance(3, this.A00.A04()).format(new Date());
            z = false;
        }
        float fA033 = textAsset.A03();
        float fA023 = textAsset.A02();
        C40823JTz c40823JTzA003 = A00(artAsset);
        C40823JTz c40823JTzA013 = A01(artAsset);
        int color = (!z2 || (obj2 = ((LazyArtAsset) textAsset).A03) == null) ? textAsset.A00 : Color.parseColor(AbstractC10760Rg.A0Z("#", ((HT4) obj2).A0t(94842723)));
        FKG fkgA06 = textAsset.A06();
        FontAsset fontAssetA05 = textAsset.A05();
        EnumC32439FKg enumC32439FKgA07 = textAsset.A07();
        TextLayer textLayer = new TextLayer(artItem, c40823JTzA003, c40823JTzA013, textAsset.A04(), fA033, fA023);
        textLayer.A06 = 1;
        textLayer.A0A = strA0t;
        textLayer.A04 = color;
        textLayer.A03 = 0;
        textLayer.A08 = fkgA06;
        textLayer.A07 = fontAssetA05;
        textLayer.A0C = zA1X;
        textLayer.A0D = z;
        textLayer.A09 = enumC32439FKgA07;
        textLayer.A0B = num2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return textLayer;
    }
}
