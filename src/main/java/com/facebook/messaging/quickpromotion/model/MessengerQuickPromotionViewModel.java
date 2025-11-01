package com.facebook.messaging.quickpromotion.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.google.common.collect.ImmutableList;
import java.util.List;
import p000X.AbstractC157667aQ;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22357AkI;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C18O;
import p000X.C1C4;
import p000X.C24750yX;
import p000X.C86253zw;
import p000X.EGL;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class MessengerQuickPromotionViewModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = new EGL(39);
    public long A00;
    public ImmutableList A01;
    public Long A02;
    public Long A03;
    public Long A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;

    /* loaded from: classes7.dex */
    public final class BulletListItem implements Parcelable {
        public static final Parcelable.Creator CREATOR = EGL.A00(38);
        public String A00;
        public String A01;
        public String A02;
        public String A03;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            C24750yX.A0G(parcel, 0);
            parcel.writeString(this.A03);
            parcel.writeString(this.A02);
            parcel.writeString(this.A01);
            parcel.writeString(this.A00);
        }
    }

    public MessengerQuickPromotionViewModel(InterstitialTriggerContext interstitialTriggerContext, C86253zw c86253zw) {
        this.A09 = AbstractC157667aQ.A00(interstitialTriggerContext, c86253zw.mResultSet.getString(0, 4));
        this.A05 = AbstractC157667aQ.A00(interstitialTriggerContext, AbstractC22357AkI.A0r(c86253zw, 0));
        this.A07 = AbstractC157667aQ.A00(interstitialTriggerContext, c86253zw.mResultSet.getString(0, 10));
        this.A08 = AbstractC157667aQ.A00(interstitialTriggerContext, AbstractC22357AkI.A0x(c86253zw, 0));
        this.A03 = c86253zw.mResultSet.getNullableLong(0, 9);
        this.A04 = c86253zw.mResultSet.getNullableLong(0, 11);
        this.A02 = c86253zw.mResultSet.getNullableLong(0, 13);
        this.A06 = AbstractC22357AkI.A0y(c86253zw, 0);
        this.A00 = AbstractC22353AkE.A06(c86253zw);
        String string = c86253zw.mResultSet.getString(0, 36);
        List listA0t = (string == null || (listA0t = C18O.A0w(string, "<>", 0)) == null) ? AnonymousClass001.A0t() : listA0t;
        String string2 = c86253zw.mResultSet.getString(0, 37);
        List listA0t2 = (string2 == null || (listA0t2 = C18O.A0w(string2, "<>", 0)) == null) ? AnonymousClass001.A0t() : listA0t2;
        String string3 = c86253zw.mResultSet.getString(0, 38);
        List listA0t3 = (string3 == null || (listA0t3 = C18O.A0w(string3, "<>", 0)) == null) ? AnonymousClass001.A0t() : listA0t3;
        String string4 = c86253zw.mResultSet.getString(0, 39);
        List listA0t4 = (string4 == null || (listA0t4 = C18O.A0w(string4, "<>", 0)) == null) ? AnonymousClass001.A0t() : listA0t4;
        ImmutableList.Builder builder = ImmutableList.builder();
        int iMax = Math.max(listA0t.size(), listA0t2.size());
        for (int i = 0; i < iMax; i++) {
            String strA0w = C18N.A0w(listA0t, i);
            String strA0w2 = C18N.A0w(listA0t2, i);
            String strA0w3 = C18N.A0w(listA0t3, i);
            String strA0w4 = C18N.A0w(listA0t4, i);
            BulletListItem bulletListItem = new BulletListItem();
            bulletListItem.A03 = strA0w;
            bulletListItem.A02 = strA0w2;
            bulletListItem.A01 = strA0w3;
            bulletListItem.A00 = strA0w4;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            builder.add((Object) bulletListItem);
        }
        this.A01 = C1C4.A01(builder);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeLong(this.A00);
        parcel.writeString(this.A09);
        parcel.writeString(this.A05);
        parcel.writeString(this.A06);
        parcel.writeString(this.A07);
        parcel.writeString(this.A08);
        parcel.writeLong(AbstractC93754aD.A0A(this.A03));
        parcel.writeLong(AbstractC93754aD.A0A(this.A04));
        Long l = this.A02;
        parcel.writeLong(l != null ? l.longValue() : 0L);
        parcel.writeTypedList(this.A01);
    }
}
