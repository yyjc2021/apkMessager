package com.facebook.messaging.nativepagereply.faq.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C186178pZ;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.EnumC39391nP;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes5.dex */
public final class AutomatedResponseCustomQuestionDetailsModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C186178pZ(55);
    public final AutomatedResponseCustomQuestionListModel A00;
    public final AutomatedResponseCustomQuestionSettingModel A01;

    /* loaded from: classes7.dex */
    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:48:0x0047 A[Catch: Exception -> 0x0051, TRY_LEAVE, TryCatch #0 {Exception -> 0x0051, blocks: (B:32:0x0002, B:34:0x000a, B:42:0x002e, B:44:0x0036, B:48:0x0047, B:39:0x001d, B:41:0x0025, B:45:0x003e), top: B:54:0x0002 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            AutomatedResponseCustomQuestionListModel automatedResponseCustomQuestionListModel = null;
            AutomatedResponseCustomQuestionSettingModel automatedResponseCustomQuestionSettingModel = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        int iA03 = ECG.A03(abstractC78133k5, strA1q);
                        if (iA03 != 892689447) {
                            if (iA03 == 1477888551 && strA1q.equals("faq_setting")) {
                                automatedResponseCustomQuestionSettingModel = (AutomatedResponseCustomQuestionSettingModel) AbstractC39481nm.A03(abstractC78133k5, c4mv, AutomatedResponseCustomQuestionSettingModel.class);
                            } else {
                                abstractC78133k5.A2B();
                            }
                        } else if (strA1q.equals("faq_list")) {
                            automatedResponseCustomQuestionListModel = (AutomatedResponseCustomQuestionListModel) AbstractC39481nm.A03(abstractC78133k5, c4mv, AutomatedResponseCustomQuestionListModel.class);
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, AutomatedResponseCustomQuestionDetailsModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new AutomatedResponseCustomQuestionDetailsModel(automatedResponseCustomQuestionListModel, automatedResponseCustomQuestionSettingModel);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            AutomatedResponseCustomQuestionDetailsModel automatedResponseCustomQuestionDetailsModel = (AutomatedResponseCustomQuestionDetailsModel) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, automatedResponseCustomQuestionDetailsModel.A00, "faq_list");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, automatedResponseCustomQuestionDetailsModel.A01, "faq_setting");
            c4mk.A0j();
        }
    }

    public AutomatedResponseCustomQuestionDetailsModel(Parcel parcel) {
        ClassLoader classLoader = getClass().getClassLoader();
        if (parcel.readInt() == 0) {
            this.A00 = null;
        } else {
            this.A00 = (AutomatedResponseCustomQuestionListModel) parcel.readParcelable(classLoader);
        }
        this.A01 = parcel.readInt() != 0 ? (AutomatedResponseCustomQuestionSettingModel) parcel.readParcelable(classLoader) : null;
    }

    public AutomatedResponseCustomQuestionDetailsModel(AutomatedResponseCustomQuestionListModel automatedResponseCustomQuestionListModel, AutomatedResponseCustomQuestionSettingModel automatedResponseCustomQuestionSettingModel) {
        this.A00 = automatedResponseCustomQuestionListModel;
        this.A01 = automatedResponseCustomQuestionSettingModel;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AutomatedResponseCustomQuestionDetailsModel) {
                AutomatedResponseCustomQuestionDetailsModel automatedResponseCustomQuestionDetailsModel = (AutomatedResponseCustomQuestionDetailsModel) obj;
                if (!C24750yX.areEqual(this.A00, automatedResponseCustomQuestionDetailsModel.A00) || !C24750yX.areEqual(this.A01, automatedResponseCustomQuestionDetailsModel.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A03(this.A00));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0w(parcel, this.A00, i);
        AutomatedResponseCustomQuestionSettingModel automatedResponseCustomQuestionSettingModel = this.A01;
        if (automatedResponseCustomQuestionSettingModel == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeParcelable(automatedResponseCustomQuestionSettingModel, i);
        }
    }
}
