package com.facebook.messaging.nativepagereply.faq.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC22362AkN;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.EIV;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes7.dex */
public final class AutomatedResponseAttachmentModel implements Parcelable {
    public static volatile String A05;
    public static final Parcelable.Creator CREATOR = EIV.A00(30);
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public Set A04;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:30:0x0077 A[Catch: Exception -> 0x009c, TRY_LEAVE, TryCatch #0 {Exception -> 0x009c, blocks: (B:3:0x0009, B:5:0x0011, B:23:0x005e, B:25:0x0066, B:26:0x006b, B:30:0x0077, B:14:0x002d, B:16:0x0035, B:17:0x003b, B:19:0x0043, B:20:0x0048, B:22:0x0050, B:27:0x006e), top: B:36:0x0009 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String str;
            String strA04;
            String strA042 = null;
            String strA043 = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            String str2 = "";
            String str3 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        int iA03 = ECG.A03(abstractC78133k5, strA1q);
                        if (iA03 != -290474766) {
                            if (iA03 != 3355) {
                                if (iA03 != 116079) {
                                    if (iA03 == 3575610) {
                                        str = "type";
                                        if (strA1q.equals("type")) {
                                            strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                            str2 = strA04;
                                            C2N6.A07(strA04, str);
                                        }
                                    }
                                    abstractC78133k5.A2B();
                                } else {
                                    str = "url";
                                    if (strA1q.equals("url")) {
                                        strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                        str3 = strA04;
                                        C2N6.A07(strA04, str);
                                    }
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA1q.equals("id")) {
                                strA043 = AbstractC39481nm.A04(abstractC78133k5);
                            } else {
                                abstractC78133k5.A2B();
                            }
                        } else if (strA1q.equals("class_name")) {
                            strA042 = AbstractC39481nm.A04(abstractC78133k5);
                            C2N6.A07(strA042, "className");
                            hashSetA0x = AbstractC22362AkN.A13("className", hashSetA0x);
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, AutomatedResponseAttachmentModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            AutomatedResponseAttachmentModel automatedResponseAttachmentModel = new AutomatedResponseAttachmentModel();
            automatedResponseAttachmentModel.A00 = strA042;
            automatedResponseAttachmentModel.A01 = strA043;
            C2N6.A07(str2, "type");
            automatedResponseAttachmentModel.A02 = str2;
            C2N6.A07(str3, "url");
            automatedResponseAttachmentModel.A03 = str3;
            automatedResponseAttachmentModel.A04 = Collections.unmodifiableSet(hashSetA0x);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return automatedResponseAttachmentModel;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            AutomatedResponseAttachmentModel automatedResponseAttachmentModel = (AutomatedResponseAttachmentModel) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "class_name", automatedResponseAttachmentModel.A00());
            AbstractC39481nm.A0E(c4mk, "id", automatedResponseAttachmentModel.A01);
            AbstractC39481nm.A0E(c4mk, "type", automatedResponseAttachmentModel.A02);
            AbstractC39481nm.A0E(c4mk, "url", automatedResponseAttachmentModel.A03);
            c4mk.A0j();
        }
    }

    public String A00() {
        if (this.A04.contains("className")) {
            return this.A00;
        }
        if (A05 == null) {
            synchronized (this) {
                if (A05 == null) {
                    A05 = "EntBusinessMessageWithItems";
                }
            }
        }
        return A05;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AutomatedResponseAttachmentModel) {
                AutomatedResponseAttachmentModel automatedResponseAttachmentModel = (AutomatedResponseAttachmentModel) obj;
                if (!C24750yX.areEqual(A00(), automatedResponseAttachmentModel.A00()) || !C24750yX.areEqual(this.A01, automatedResponseAttachmentModel.A01) || !C24750yX.areEqual(this.A02, automatedResponseAttachmentModel.A02) || !C24750yX.areEqual(this.A03, automatedResponseAttachmentModel.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(A00()))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A00);
        C18P.A10(parcel, this.A01);
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A04);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
