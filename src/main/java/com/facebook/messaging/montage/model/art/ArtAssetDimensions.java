package com.facebook.messaging.montage.model.art;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import p000X.C51T;
import p000X.C58462jc;
import p000X.ECF;
import p000X.EDQ;
import p000X.EnumC39770Iud;
import p000X.FKQ;
import p000X.FKR;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class ArtAssetDimensions implements Parcelable {
    public static final Parcelable.Creator CREATOR = EDQ.A00(87);
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public EnumC39770Iud A04;
    public FKQ A05;
    public FKR A06;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x004c A[PHI: r0
      0x004c: PHI (r0v1 X.FKQ) = (r0v0 X.FKQ), (r0v4 X.FKQ), (r0v4 X.FKQ), (r0v4 X.FKQ), (r0v4 X.FKQ) binds: [B:70:0x0097, B:51:0x0043, B:53:0x0049, B:61:0x007a, B:58:0x006f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArtAssetDimensions A00(C58462jc c58462jc, C58462jc c58462jc2, C58462jc c58462jc3) {
        double dA04;
        double dA00;
        double doubleValue;
        double doubleValue2;
        FKQ fkq;
        FKR fkr;
        String strA0v;
        if (c58462jc != null) {
            dA04 = ECF.A04(c58462jc);
            dA00 = ECF.A00(c58462jc);
        } else {
            dA04 = 0.0d;
            dA00 = 0.0d;
        }
        if (c58462jc2 != null) {
            doubleValue = c58462jc2.getDoubleValue(-1626102044);
            doubleValue2 = c58462jc2.getDoubleValue(35219410);
        } else {
            doubleValue = 0.0d;
            doubleValue2 = 0.0d;
        }
        EnumC39770Iud enumC39770Iud = EnumC39770Iud.UNSET;
        if (c58462jc3 != null && (strA0v = c58462jc3.A0v(GraphQLStringDefUtil.A00(), "GraphQLMessengerMontageAssetHorizontalAlignmentType", -618494286)) != null) {
            switch (strA0v.hashCode()) {
                case 2332679:
                    if (!strA0v.equals("LEFT")) {
                        fkq = FKQ.CENTER;
                        break;
                    } else {
                        fkq = FKQ.LEFT;
                        break;
                    }
                case 77974012:
                    if (strA0v.equals("RIGHT")) {
                        fkq = FKQ.RIGHT;
                        break;
                    }
                    break;
            }
        } else {
            fkq = FKQ.CENTER;
            if (c58462jc3 == null) {
                fkr = FKR.CENTER;
            }
            ArtAssetDimensions artAssetDimensions = new ArtAssetDimensions();
            artAssetDimensions.A03 = (float) dA04;
            artAssetDimensions.A00 = (float) dA00;
            artAssetDimensions.A01 = (float) doubleValue;
            artAssetDimensions.A02 = (float) doubleValue2;
            artAssetDimensions.A04 = enumC39770Iud;
            artAssetDimensions.A05 = fkq;
            artAssetDimensions.A06 = fkr;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return artAssetDimensions;
        }
        String strA0v2 = c58462jc3.A0v(GraphQLStringDefUtil.A00(), "GraphQLMessengerMontageAssetVerticalAlignmentType", -657136764);
        if (strA0v2 != null) {
            switch (strA0v2.hashCode()) {
                case 83253:
                    if (strA0v2.equals("TOP")) {
                        fkr = FKR.TOP;
                        break;
                    }
                    break;
                case 1965067819:
                    if (strA0v2.equals("BOTTOM")) {
                        fkr = FKR.BOTTOM;
                        break;
                    }
                    break;
            }
        }
        ArtAssetDimensions artAssetDimensions2 = new ArtAssetDimensions();
        artAssetDimensions2.A03 = (float) dA04;
        artAssetDimensions2.A00 = (float) dA00;
        artAssetDimensions2.A01 = (float) doubleValue;
        artAssetDimensions2.A02 = (float) doubleValue2;
        artAssetDimensions2.A04 = enumC39770Iud;
        artAssetDimensions2.A05 = fkq;
        artAssetDimensions2.A06 = fkr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return artAssetDimensions2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.A03);
        parcel.writeFloat(this.A00);
        parcel.writeFloat(this.A01);
        parcel.writeFloat(this.A02);
        C51T.A0F(parcel, this.A04);
        C51T.A0F(parcel, this.A05);
        C51T.A0F(parcel, this.A06);
    }
}
