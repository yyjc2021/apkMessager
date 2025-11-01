package com.facebook.messaging.montage.model.art;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.montage.model.cards.MontageFeedbackOverlay;
import com.facebook.stickers.model.Sticker;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC165607oQ;
import p000X.C40763JRi;
import p000X.C51T;
import p000X.C8I3;
import p000X.EDQ;
import p000X.EnumC32505FMz;
import p000X.EnumC39878IwN;
import p000X.EnumC39884IwT;
import p000X.FLH;
import p000X.G64;

/* loaded from: classes7.dex */
public final class ArtItem extends BaseItem {
    public static final Parcelable.Creator CREATOR = EDQ.A00(89);
    public FLH A00;
    public EnumC39884IwT A01;
    public C40763JRi A02;
    public EnumC39878IwN A03;
    public MontageFeedbackOverlay A04;
    public Sticker A05;
    public ImmutableList A06;
    public ImmutableList A07;

    public ArtItem(G64 g64) {
        String str = g64.A0F;
        EnumC32505FMz enumC32505FMz = g64.A02;
        Uri uri = g64.A01;
        Uri uri2 = g64.A00;
        String str2 = g64.A0B;
        String str3 = g64.A0C;
        C8I3 c8i3 = g64.A05;
        String str4 = g64.A0E;
        String str5 = g64.A0D;
        this.A09 = str;
        super.A03 = enumC32505FMz;
        super.A02 = uri;
        super.A01 = uri2;
        super.A05 = str2;
        super.A06 = str3;
        super.A04 = c8i3;
        this.A08 = str4;
        super.A07 = str5;
        this.A06 = g64.A09;
        this.A07 = g64.A0A;
        this.A02 = g64.A04;
        this.A05 = g64.A08;
        this.A03 = g64.A06;
        this.A01 = g64.A03;
        this.A00 = null;
        this.A04 = g64.A07;
    }

    @Override // com.facebook.messaging.montage.model.art.BaseItem
    public long A01() {
        Sticker sticker = this.A05;
        if (sticker != null) {
            return Long.parseLong(sticker.A0D);
        }
        Object obj = this.A06;
        if (obj == null && (obj = this.A03) == null && (obj = this.A01) == null && (obj = this.A02) == null) {
            return 0L;
        }
        return AbstractC165607oQ.A06(obj);
    }

    @Override // com.facebook.messaging.montage.model.art.BaseItem, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeValue(this.A05);
        parcel.writeValue(this.A02);
        parcel.writeValue(this.A03);
        parcel.writeValue(this.A01);
        parcel.writeValue(this.A00);
        C51T.A0A(parcel, this.A06);
        C51T.A0A(parcel, this.A07);
    }
}
