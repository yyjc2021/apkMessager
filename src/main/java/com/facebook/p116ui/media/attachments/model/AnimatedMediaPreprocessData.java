package com.facebook.p116ui.media.attachments.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C51248OoS;
import p000X.ECK;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class AnimatedMediaPreprocessData implements Parcelable {
    public static final Parcelable.Creator CREATOR = C51248OoS.A00(59);
    public int A00;
    public int A01;
    public EffectItem A02 = null;
    public ImmutableList A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public boolean A08;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001b A[Catch: Exception -> 0x0097, TryCatch #0 {Exception -> 0x0097, blocks: (B:3:0x0008, B:5:0x0010, B:6:0x0018, B:7:0x001b, B:11:0x0027, B:13:0x002f, B:14:0x0034, B:16:0x003c, B:17:0x0041, B:19:0x0049, B:20:0x004e, B:22:0x0056, B:23:0x005d, B:25:0x0065, B:26:0x006a, B:28:0x0072, B:29:0x0077, B:31:0x007f, B:32:0x0084, B:34:0x008c, B:8:0x001e), top: B:40:0x0008 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            ImmutableList immutableListA01 = null;
            String strA04 = null;
            String strA042 = null;
            String strA043 = null;
            int iA1y = 0;
            int iA1y2 = 0;
            String strA044 = null;
            boolean zA1S = false;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1846629290:
                                if (!strA0q.equals("animated_type")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -1146848184:
                                if (strA0q.equals("input_local_media_uri")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -951398263:
                                if (strA0q.equals("overlay_bitmap_without_animated_images_uri")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 215688456:
                                if (strA0q.equals("output_width")) {
                                    iA1y2 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 944906150:
                                if (strA0q.equals("animated_image_transcoding_data_list")) {
                                    immutableListA01 = AbstractC39481nm.A01(abstractC78133k5, c4mv, AnimatedImageTranscodingData.class);
                                    break;
                                }
                                break;
                            case 1072490876:
                                if (strA0q.equals("should_transcode_from_image")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1661245211:
                                if (strA0q.equals("effect_text")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1958380069:
                                if (strA0q.equals("output_height")) {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, AnimatedMediaPreprocessData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new AnimatedMediaPreprocessData(immutableListA01, strA04, strA042, strA043, strA044, iA1y, iA1y2, zA1S);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            AnimatedMediaPreprocessData animatedMediaPreprocessData = (AnimatedMediaPreprocessData) obj;
            c4mk.A0m();
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "animated_image_transcoding_data_list", animatedMediaPreprocessData.A03);
            AbstractC39481nm.A0E(c4mk, "animated_type", animatedMediaPreprocessData.A04);
            AbstractC39481nm.A0E(c4mk, "effect_text", animatedMediaPreprocessData.A05);
            AbstractC39481nm.A0E(c4mk, "input_local_media_uri", animatedMediaPreprocessData.A06);
            int i = animatedMediaPreprocessData.A00;
            c4mk.A16("output_height");
            c4mk.A0q(i);
            int i2 = animatedMediaPreprocessData.A01;
            c4mk.A16("output_width");
            c4mk.A0q(i2);
            AbstractC39481nm.A0E(c4mk, "overlay_bitmap_without_animated_images_uri", animatedMediaPreprocessData.A07);
            AbstractC50866Og1.A1I(c4mk, "should_transcode_from_image", animatedMediaPreprocessData.A08);
        }
    }

    public AnimatedMediaPreprocessData(ImmutableList immutableList, String str, String str2, String str3, String str4, int i, int i2, boolean z) {
        this.A03 = immutableList;
        this.A04 = str;
        this.A05 = str2;
        this.A06 = str3;
        this.A00 = i;
        this.A01 = i2;
        this.A07 = str4;
        this.A08 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AnimatedMediaPreprocessData) {
                AnimatedMediaPreprocessData animatedMediaPreprocessData = (AnimatedMediaPreprocessData) obj;
                if (!C24750yX.areEqual(this.A03, animatedMediaPreprocessData.A03) || !C24750yX.areEqual(this.A04, animatedMediaPreprocessData.A04) || !C24750yX.areEqual(this.A02, animatedMediaPreprocessData.A02) || !C24750yX.areEqual(this.A05, animatedMediaPreprocessData.A05) || !C24750yX.areEqual(this.A06, animatedMediaPreprocessData.A06) || this.A00 != animatedMediaPreprocessData.A00 || this.A01 != animatedMediaPreprocessData.A01 || !C24750yX.areEqual(this.A07, animatedMediaPreprocessData.A07) || this.A08 != animatedMediaPreprocessData.A08) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A04(this.A07, (((C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A02, C2N6.A04(this.A04, C2N6.A03(this.A03))))) * 31) + this.A00) * 31) + this.A01), this.A08);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ImmutableList immutableList = this.A03;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                parcel.writeParcelable((AnimatedImageTranscodingData) c4ggA16.next(), i);
            }
        }
        C18P.A10(parcel, this.A04);
        C18P.A0w(parcel, this.A02, i);
        C18P.A10(parcel, this.A05);
        C18P.A10(parcel, this.A06);
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
        C18P.A10(parcel, this.A07);
        parcel.writeInt(this.A08 ? 1 : 0);
    }
}
