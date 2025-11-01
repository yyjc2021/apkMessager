package com.facebook.inspiration.model.movableoverlay;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC22364AkP;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54145QqH;
import p000X.ECK;
import p000X.EnumC39391nP;
import p000X.QYl;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationTextStyle implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54145QqH.A04(82);
    public int A00;
    public int A01;
    public int A02;
    public Integer A03;
    public String A04;
    public boolean A05;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0018 A[Catch: Exception -> 0x008a, TryCatch #0 {Exception -> 0x008a, blocks: (B:3:0x0005, B:5:0x000d, B:6:0x0015, B:7:0x0018, B:11:0x0024, B:13:0x002c, B:14:0x0033, B:16:0x003c, B:17:0x0044, B:19:0x004d, B:20:0x0054, B:22:0x005d, B:23:0x0064, B:25:0x006d, B:26:0x0074, B:28:0x007d, B:8:0x001b), top: B:34:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            QYl qYl = new QYl();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1206692474:
                                if (!strA0q.equals("is_blocking_color_inverted")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    qYl.A05 = abstractC78133k5.A1S();
                                    break;
                                }
                            case -1023723150:
                                if (strA0q.equals("text_blocking_type")) {
                                    qYl.A00(AbstractC39481nm.A04(abstractC78133k5));
                                    break;
                                }
                                break;
                            case 232784224:
                                if (strA0q.equals("text_blocking_color_override")) {
                                    qYl.A03 = AbstractC50866Og1.A0l(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 909085312:
                                if (strA0q.equals("text_blocking_vertical_padding")) {
                                    qYl.A02 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 1372058244:
                                if (strA0q.equals("text_blocking_corner_radius")) {
                                    qYl.A00 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 1759212334:
                                if (strA0q.equals("text_blocking_horizontal_padding")) {
                                    qYl.A01 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationTextStyle.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationTextStyle(qYl);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationTextStyle inspirationTextStyle = (InspirationTextStyle) obj;
            c4mk.A0m();
            boolean z = inspirationTextStyle.A05;
            c4mk.A16("is_blocking_color_inverted");
            c4mk.A1D(z);
            AbstractC39481nm.A0C(c4mk, inspirationTextStyle.A03, "text_blocking_color_override");
            int i = inspirationTextStyle.A00;
            c4mk.A16("text_blocking_corner_radius");
            c4mk.A0q(i);
            int i2 = inspirationTextStyle.A01;
            c4mk.A16("text_blocking_horizontal_padding");
            c4mk.A0q(i2);
            AbstractC39481nm.A0E(c4mk, "text_blocking_type", inspirationTextStyle.A04);
            ECK.A1W(c4mk, "text_blocking_vertical_padding", inspirationTextStyle.A02);
        }
    }

    public InspirationTextStyle(QYl qYl) {
        this.A05 = qYl.A05;
        this.A03 = qYl.A03;
        this.A00 = qYl.A00;
        this.A01 = qYl.A01;
        String str = qYl.A04;
        C2N6.A07(str, "textBlockingType");
        this.A04 = str;
        this.A02 = qYl.A02;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationTextStyle) {
                InspirationTextStyle inspirationTextStyle = (InspirationTextStyle) obj;
                if (this.A05 != inspirationTextStyle.A05 || !C24750yX.areEqual(this.A03, inspirationTextStyle.A03) || this.A00 != inspirationTextStyle.A00 || this.A01 != inspirationTextStyle.A01 || !C24750yX.areEqual(this.A04, inspirationTextStyle.A04) || this.A02 != inspirationTextStyle.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C2N6.A04(this.A04, (((C2N6.A04(this.A03, C2N6.A05(this.A05)) * 31) + this.A00) * 31) + this.A01) * 31) + this.A02;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeInt(AbstractC22364AkP.A01(parcel, this.A03));
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
        parcel.writeString(this.A04);
        parcel.writeInt(this.A02);
    }
}
