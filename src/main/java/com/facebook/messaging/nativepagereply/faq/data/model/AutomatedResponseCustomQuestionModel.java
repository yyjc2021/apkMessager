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
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.ECH;
import p000X.EIV;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes7.dex */
public final class AutomatedResponseCustomQuestionModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = EIV.A00(33);
    public int A00;
    public AutomatedResponseAttachmentModel A01;
    public ImmutableList A02;
    public String A03;
    public String A04;
    public boolean A05;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001d A[Catch: Exception -> 0x0086, TryCatch #0 {Exception -> 0x0086, blocks: (B:3:0x000a, B:5:0x0012, B:6:0x001a, B:7:0x001d, B:11:0x0029, B:13:0x0031, B:14:0x003b, B:16:0x0043, B:17:0x0048, B:19:0x0050, B:20:0x0055, B:22:0x005d, B:23:0x0062, B:25:0x006a, B:26:0x006f, B:28:0x0077, B:8:0x0020), top: B:34:0x000a }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            AutomatedResponseAttachmentModel automatedResponseAttachmentModel = null;
            int iA1y = 0;
            boolean zA1S = false;
            ImmutableList immutableListM410of = ImmutableList.m410of();
            String strA0z = "";
            String strA0z2 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1963501277:
                                if (!strA1q.equals("attachment")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    automatedResponseAttachmentModel = (AutomatedResponseAttachmentModel) AbstractC39481nm.A03(abstractC78133k5, c4mv, AutomatedResponseAttachmentModel.class);
                                    break;
                                }
                            case -1165870106:
                                if (strA1q.equals("question")) {
                                    strA0z = ECH.A0z(abstractC78133k5, "question");
                                    break;
                                }
                                break;
                            case -1083124733:
                                if (strA1q.equals("should_show_in_menu")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -340323263:
                                if (strA1q.equals("response")) {
                                    strA0z2 = ECH.A0z(abstractC78133k5, "response");
                                    break;
                                }
                                break;
                            case 100346066:
                                if (strA1q.equals("index")) {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 241352577:
                                if (strA1q.equals("buttons")) {
                                    immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, AutomatedResponseButtonModel.class);
                                    C2N6.A07(immutableListM410of, "buttons");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, AutomatedResponseCustomQuestionModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new AutomatedResponseCustomQuestionModel(automatedResponseAttachmentModel, immutableListM410of, strA0z, strA0z2, iA1y, zA1S);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            AutomatedResponseCustomQuestionModel automatedResponseCustomQuestionModel = (AutomatedResponseCustomQuestionModel) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, automatedResponseCustomQuestionModel.A01, "attachment");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "buttons", automatedResponseCustomQuestionModel.A02);
            int i = automatedResponseCustomQuestionModel.A00;
            c4mk.A16("index");
            c4mk.A0q(i);
            AbstractC39481nm.A0E(c4mk, "question", automatedResponseCustomQuestionModel.A03);
            AbstractC39481nm.A0E(c4mk, "response", automatedResponseCustomQuestionModel.A04);
            boolean z = automatedResponseCustomQuestionModel.A05;
            c4mk.A16("should_show_in_menu");
            c4mk.A1D(z);
            c4mk.A0j();
        }
    }

    public AutomatedResponseCustomQuestionModel(AutomatedResponseAttachmentModel automatedResponseAttachmentModel, ImmutableList immutableList, String str, String str2, int i, boolean z) {
        this.A01 = automatedResponseAttachmentModel;
        C2N6.A07(immutableList, "buttons");
        this.A02 = immutableList;
        this.A00 = i;
        C2N6.A07(str, "question");
        this.A03 = str;
        C2N6.A07(str2, "response");
        this.A04 = str2;
        this.A05 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AutomatedResponseCustomQuestionModel) {
                AutomatedResponseCustomQuestionModel automatedResponseCustomQuestionModel = (AutomatedResponseCustomQuestionModel) obj;
                if (!C24750yX.areEqual(this.A01, automatedResponseCustomQuestionModel.A01) || !C24750yX.areEqual(this.A02, automatedResponseCustomQuestionModel.A02) || this.A00 != automatedResponseCustomQuestionModel.A00 || !C24750yX.areEqual(this.A03, automatedResponseCustomQuestionModel.A03) || !C24750yX.areEqual(this.A04, automatedResponseCustomQuestionModel.A04) || this.A05 != automatedResponseCustomQuestionModel.A05) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A04(this.A04, C2N6.A04(this.A03, (C2N6.A04(this.A02, C2N6.A03(this.A01)) * 31) + this.A00)), this.A05);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        AutomatedResponseAttachmentModel automatedResponseAttachmentModel = this.A01;
        if (automatedResponseAttachmentModel == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeParcelable(automatedResponseAttachmentModel, i);
        }
        C4GG c4ggA0a = C18P.A0a(parcel, this.A02);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((AutomatedResponseButtonModel) c4ggA0a.next(), i);
        }
        parcel.writeInt(this.A00);
        parcel.writeString(this.A03);
        parcel.writeString(this.A04);
        parcel.writeInt(this.A05 ? 1 : 0);
    }
}
