package com.facebook.messaging.photos.editing;

import com.facebook.messaging.montage.model.art.ArtItem;
import com.facebook.messaging.montage.model.art.CompositionInfo;
import com.facebook.messaging.photos.editing.layer.Layer;
import p000X.AbstractC93724aA;
import p000X.C0RG;
import p000X.C1D3;
import p000X.C40823JTz;
import p000X.C41734Jmf;
import p000X.EnumC39740Iu9;
import p000X.EnumC39770Iud;
import p000X.EnumC39878IwN;
import p000X.FKQ;
import p000X.FKR;

/* loaded from: classes8.dex */
public class SmartStickerLayer extends Layer {
    public C1D3 A00;
    public Integer A01;

    /* JADX WARN: Illegal instructions before constructor call */
    public SmartStickerLayer(C1D3 c1d3, ArtItem artItem) {
        EnumC39770Iud enumC39770Iud = EnumC39770Iud.CENTER;
        FKQ fkq = FKQ.CENTER;
        FKR fkr = FKR.CENTER;
        super(artItem, new C40823JTz(enumC39770Iud, fkq, fkr, 1.0f, 1.0f, 0.0f, 0.0f), new C40823JTz(enumC39770Iud, fkq, fkr, 1.0f, 1.0f, 0.0f, 0.0f), null, 0.0f, 1.0f);
        A03(true);
        this.A01 = C0RG.A00;
        this.A00 = c1d3;
    }

    @Override // com.facebook.messaging.photos.editing.layer.Layer
    public boolean A05() {
        return false;
    }

    @Override // com.facebook.messaging.photos.editing.layer.Layer
    public boolean A06() {
        EnumC39878IwN enumC39878IwN;
        ArtItem artItem = this.A06;
        return (artItem == null || (enumC39878IwN = artItem.A03) == null || enumC39878IwN.equals(EnumC39878IwN.BATTERY)) ? false : true;
    }

    public void A0B(Integer num) {
        Integer num2;
        Integer num3;
        int i;
        int i2;
        int i3;
        int i4;
        this.A01 = num;
        C41734Jmf.A00(this, EnumC39740Iu9.BACKGROUND_CHANGE);
        CompositionInfo compositionInfo = this.A07;
        String str = null;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        if (compositionInfo == null) {
            num2 = C0RG.A0u;
            num3 = C0RG.A0N;
            i = -1;
            i2 = 0;
            i3 = -1;
            i4 = -1;
        } else {
            num2 = compositionInfo.A0B;
            num3 = compositionInfo.A0C;
            i = compositionInfo.A00;
            i2 = compositionInfo.A09;
            str5 = compositionInfo.A0L;
            i3 = compositionInfo.A0A;
            str4 = compositionInfo.A0J;
            str = compositionInfo.A0D;
            str2 = compositionInfo.A0G;
            str3 = compositionInfo.A0H;
            i4 = compositionInfo.A08;
            i5 = compositionInfo.A01;
            i6 = compositionInfo.A02;
            i7 = compositionInfo.A03;
            i8 = compositionInfo.A04;
        }
        Integer num4 = num3;
        String str6 = str;
        this.A07 = new CompositionInfo(num2, num4, str6, null, null, str2, str3, str4, 1 - this.A01.intValue() != 0 ? AbstractC93724aA.A00(312) : "monochrome", str5, i, i5, i6, i7, i8, 0, -1, -1, i4, i2, i3);
    }
}
