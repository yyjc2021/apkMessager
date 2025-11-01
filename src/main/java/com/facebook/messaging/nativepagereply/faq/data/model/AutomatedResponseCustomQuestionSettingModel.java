package com.facebook.messaging.nativepagereply.faq.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.EIV;
import p000X.EnumC39391nP;
import p000X.G3H;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes7.dex */
public final class AutomatedResponseCustomQuestionSettingModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = EIV.A00(34);
    public ImmutableList A00;
    public String A01;
    public boolean A02;
    public boolean A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:29:0x0074 A[Catch: Exception -> 0x007e, TRY_LEAVE, TryCatch #0 {Exception -> 0x007e, blocks: (B:3:0x0005, B:5:0x000d, B:23:0x005d, B:25:0x0065, B:29:0x0074, B:14:0x0029, B:16:0x0031, B:17:0x003f, B:19:0x0047, B:20:0x004e, B:22:0x0056, B:26:0x006b), top: B:35:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            G3H g3h = new G3H();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        int iA03 = ECG.A03(abstractC78133k5, strA1q);
                        if (iA03 != -2117646568) {
                            if (iA03 != -745056942) {
                                if (iA03 != -626538377) {
                                    if (iA03 == 3355 && strA1q.equals("id")) {
                                        g3h.A01 = AbstractC39481nm.A04(abstractC78133k5);
                                    } else {
                                        abstractC78133k5.A2B();
                                    }
                                } else if (strA1q.equals("faq_platforms")) {
                                    ImmutableList immutableListA01 = AbstractC39481nm.A01(abstractC78133k5, c4mv, String.class);
                                    g3h.A00 = immutableListA01;
                                    C2N6.A07(immutableListA01, "faqPlatforms");
                                }
                            } else if (strA1q.equals("fuzzy_match_enabled")) {
                                g3h.A03 = abstractC78133k5.A1S();
                            }
                        } else if (strA1q.equals("faq_enabled")) {
                            g3h.A02 = abstractC78133k5.A1S();
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, AutomatedResponseCustomQuestionSettingModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new AutomatedResponseCustomQuestionSettingModel(g3h);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            AutomatedResponseCustomQuestionSettingModel automatedResponseCustomQuestionSettingModel = (AutomatedResponseCustomQuestionSettingModel) obj;
            c4mk.A0m();
            boolean z = automatedResponseCustomQuestionSettingModel.A02;
            c4mk.A16("faq_enabled");
            c4mk.A1D(z);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "faq_platforms", automatedResponseCustomQuestionSettingModel.A00);
            boolean z2 = automatedResponseCustomQuestionSettingModel.A03;
            c4mk.A16("fuzzy_match_enabled");
            c4mk.A1D(z2);
            AbstractC39481nm.A0E(c4mk, "id", automatedResponseCustomQuestionSettingModel.A01);
            c4mk.A0j();
        }
    }

    public AutomatedResponseCustomQuestionSettingModel(G3H g3h) {
        this.A02 = g3h.A02;
        ImmutableList immutableList = g3h.A00;
        C2N6.A07(immutableList, "faqPlatforms");
        this.A00 = immutableList;
        this.A03 = g3h.A03;
        this.A01 = g3h.A01;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AutomatedResponseCustomQuestionSettingModel) {
                AutomatedResponseCustomQuestionSettingModel automatedResponseCustomQuestionSettingModel = (AutomatedResponseCustomQuestionSettingModel) obj;
                if (this.A02 != automatedResponseCustomQuestionSettingModel.A02 || !C24750yX.areEqual(this.A00, automatedResponseCustomQuestionSettingModel.A00) || this.A03 != automatedResponseCustomQuestionSettingModel.A03 || !C24750yX.areEqual(this.A01, automatedResponseCustomQuestionSettingModel.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A02(C2N6.A04(this.A00, C2N6.A05(this.A02)), this.A03));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A02 ? 1 : 0);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A00);
        while (c4ggA0a.hasNext()) {
            C18O.A0z(parcel, c4ggA0a);
        }
        parcel.writeInt(this.A03 ? 1 : 0);
        String str = this.A01;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
