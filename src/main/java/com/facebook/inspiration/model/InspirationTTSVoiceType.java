package com.facebook.inspiration.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18P;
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
public final class InspirationTTSVoiceType implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(84);
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001b A[Catch: Exception -> 0x0090, TryCatch #0 {Exception -> 0x0090, blocks: (B:3:0x0008, B:5:0x0010, B:6:0x0018, B:7:0x001b, B:11:0x0027, B:13:0x0030, B:14:0x003b, B:16:0x0044, B:17:0x0049, B:19:0x0051, B:20:0x0056, B:22:0x005e, B:23:0x0063, B:25:0x006b, B:26:0x0070, B:28:0x0078, B:29:0x007d, B:31:0x0085, B:8:0x001e), top: B:37:0x0008 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            String strA042 = null;
            String strA043 = null;
            String strA044 = null;
            String strA045 = null;
            String strA046 = null;
            String strA047 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1972524216:
                                if (!strA0q.equals("voice_id")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA047 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA047, "voiceId");
                                    break;
                                }
                            case -810883302:
                                if (strA0q.equals("volume")) {
                                    strA046 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 3226745:
                                if (strA0q.equals("icon")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 3373707:
                                if (strA0q.equals("name")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 3493088:
                                if (strA0q.equals("rate")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 106677056:
                                if (strA0q.equals("pitch")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 109780401:
                                if (strA0q.equals("style")) {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationTTSVoiceType.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationTTSVoiceType(strA04, strA042, strA043, strA044, strA045, strA047, strA046);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationTTSVoiceType inspirationTTSVoiceType = (InspirationTTSVoiceType) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "icon", inspirationTTSVoiceType.A00);
            AbstractC39481nm.A0E(c4mk, "name", inspirationTTSVoiceType.A01);
            AbstractC39481nm.A0E(c4mk, "pitch", inspirationTTSVoiceType.A02);
            AbstractC39481nm.A0E(c4mk, "rate", inspirationTTSVoiceType.A03);
            AbstractC39481nm.A0E(c4mk, "style", inspirationTTSVoiceType.A04);
            AbstractC39481nm.A0E(c4mk, "voice_id", inspirationTTSVoiceType.A05);
            AbstractC39481nm.A0E(c4mk, "volume", inspirationTTSVoiceType.A06);
            c4mk.A0j();
        }
    }

    public InspirationTTSVoiceType(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.A00 = str;
        this.A01 = str2;
        this.A02 = str3;
        this.A03 = str4;
        this.A04 = str5;
        C2N6.A07(str6, "voiceId");
        this.A05 = str6;
        this.A06 = str7;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationTTSVoiceType) {
                InspirationTTSVoiceType inspirationTTSVoiceType = (InspirationTTSVoiceType) obj;
                if (!C24750yX.areEqual(this.A00, inspirationTTSVoiceType.A00) || !C24750yX.areEqual(this.A01, inspirationTTSVoiceType.A01) || !C24750yX.areEqual(this.A02, inspirationTTSVoiceType.A02) || !C24750yX.areEqual(this.A03, inspirationTTSVoiceType.A03) || !C24750yX.areEqual(this.A04, inspirationTTSVoiceType.A04) || !C24750yX.areEqual(this.A05, inspirationTTSVoiceType.A05) || !C24750yX.areEqual(this.A06, inspirationTTSVoiceType.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00)))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A00);
        C18P.A10(parcel, this.A01);
        C18P.A10(parcel, this.A02);
        C18P.A10(parcel, this.A03);
        C18P.A10(parcel, this.A04);
        parcel.writeString(this.A05);
        String str = this.A06;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
