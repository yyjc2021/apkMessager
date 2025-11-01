package com.facebook.inspiration.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ipc.media.data.MediaData;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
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
import p000X.C54144QqG;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationBackgroundStyleModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(60);
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public MediaData A05;
    public boolean A06;
    public boolean A07;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001f A[Catch: Exception -> 0x0099, TryCatch #0 {Exception -> 0x0099, blocks: (B:3:0x000c, B:5:0x0014, B:6:0x001c, B:7:0x001f, B:11:0x002b, B:13:0x0033, B:14:0x0038, B:16:0x0040, B:17:0x0045, B:19:0x004d, B:20:0x0052, B:22:0x005a, B:23:0x005f, B:25:0x0067, B:26:0x006c, B:28:0x0074, B:29:0x0079, B:31:0x0081, B:32:0x0086, B:34:0x008e, B:8:0x0022), top: B:40:0x000c }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            boolean zA1S = false;
            boolean zA1S2 = false;
            int iA1y = 0;
            int iA1y2 = 0;
            MediaData mediaDataA0U = null;
            int iA1y3 = -11184811;
            int iA1y4 = -11184811;
            int iA1y5 = -1;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1744488390:
                                if (!strA0q.equals("precapture_top_gradient_color")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    iA1y4 = abstractC78133k5.A1y();
                                    break;
                                }
                            case -1135075477:
                                if (strA0q.equals("selected_precapture_background_media")) {
                                    mediaDataA0U = AbstractC50866Og1.A0U(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -845089385:
                                if (strA0q.equals("placeholder_color")) {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 4418903:
                                if (strA0q.equals("selected_background_style_index")) {
                                    iA1y5 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 29346539:
                                if (strA0q.equals("is_ready_with_background_styles")) {
                                    zA1S2 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 253731646:
                                if (strA0q.equals("selected_background_collection_index")) {
                                    iA1y2 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 542032428:
                                if (strA0q.equals("precapture_bottom_gradient_color")) {
                                    iA1y3 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 912668126:
                                if (strA0q.equals("is_added_local_gradient_backgrounds")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationBackgroundStyleModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationBackgroundStyleModel(mediaDataA0U, iA1y, iA1y3, iA1y4, iA1y2, iA1y5, zA1S, zA1S2);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationBackgroundStyleModel inspirationBackgroundStyleModel = (InspirationBackgroundStyleModel) obj;
            c4mk.A0m();
            boolean z = inspirationBackgroundStyleModel.A06;
            c4mk.A16("is_added_local_gradient_backgrounds");
            c4mk.A1D(z);
            boolean z2 = inspirationBackgroundStyleModel.A07;
            c4mk.A16("is_ready_with_background_styles");
            c4mk.A1D(z2);
            int i = inspirationBackgroundStyleModel.A00;
            c4mk.A16("placeholder_color");
            c4mk.A0q(i);
            int i2 = inspirationBackgroundStyleModel.A01;
            c4mk.A16("precapture_bottom_gradient_color");
            c4mk.A0q(i2);
            int i3 = inspirationBackgroundStyleModel.A02;
            c4mk.A16("precapture_top_gradient_color");
            c4mk.A0q(i3);
            int i4 = inspirationBackgroundStyleModel.A03;
            c4mk.A16("selected_background_collection_index");
            c4mk.A0q(i4);
            int i5 = inspirationBackgroundStyleModel.A04;
            c4mk.A16("selected_background_style_index");
            c4mk.A0q(i5);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationBackgroundStyleModel.A05, "selected_precapture_background_media");
            c4mk.A0j();
        }
    }

    public InspirationBackgroundStyleModel(MediaData mediaData, int i, int i2, int i3, int i4, int i5, boolean z, boolean z2) {
        this.A06 = z;
        this.A07 = z2;
        this.A00 = i;
        this.A01 = i2;
        this.A02 = i3;
        this.A03 = i4;
        this.A04 = i5;
        this.A05 = mediaData;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationBackgroundStyleModel) {
                InspirationBackgroundStyleModel inspirationBackgroundStyleModel = (InspirationBackgroundStyleModel) obj;
                if (this.A06 != inspirationBackgroundStyleModel.A06 || this.A07 != inspirationBackgroundStyleModel.A07 || this.A00 != inspirationBackgroundStyleModel.A00 || this.A01 != inspirationBackgroundStyleModel.A01 || this.A02 != inspirationBackgroundStyleModel.A02 || this.A03 != inspirationBackgroundStyleModel.A03 || this.A04 != inspirationBackgroundStyleModel.A04 || !C24750yX.areEqual(this.A05, inspirationBackgroundStyleModel.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A05, (((((((((C2N6.A02(C2N6.A05(this.A06), this.A07) * 31) + this.A00) * 31) + this.A01) * 31) + this.A02) * 31) + this.A03) * 31) + this.A04);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A06 ? 1 : 0);
        parcel.writeInt(this.A07 ? 1 : 0);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A02);
        parcel.writeInt(this.A03);
        parcel.writeInt(this.A04);
        MediaData mediaData = this.A05;
        if (mediaData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            mediaData.writeToParcel(parcel, i);
        }
    }
}
