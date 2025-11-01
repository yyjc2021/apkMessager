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
import p000X.AbstractC165647oU;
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
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.ECK;
import p000X.EIV;
import p000X.EnumC32477FLv;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes7.dex */
public final class AutomatedResponseButtonModel implements Parcelable {
    public static volatile EnumC32477FLv A04;
    public static final Parcelable.Creator CREATOR = EIV.A00(31);
    public EnumC32477FLv A00;
    public String A01;
    public String A02;
    public Set A03;

    public class Deserializer extends JsonDeserializer {
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String str;
            String strA04;
            EnumC32477FLv enumC32477FLv = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            String str2 = "";
            String str3 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        int iA03 = ECG.A03(abstractC78133k5, strA1q);
                        if (iA03 != 116079) {
                            if (iA03 != 3575610) {
                                if (iA03 == 951530617) {
                                    str = "content";
                                    if (strA1q.equals("content")) {
                                        strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                        str2 = strA04;
                                        C2N6.A07(strA04, str);
                                    }
                                }
                            } else if (strA1q.equals("type")) {
                                enumC32477FLv = (EnumC32477FLv) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC32477FLv.class);
                                C2N6.A07(enumC32477FLv, "type");
                                hashSetA0x = AbstractC22362AkN.A13("type", hashSetA0x);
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
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, AutomatedResponseButtonModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            AutomatedResponseButtonModel automatedResponseButtonModel = new AutomatedResponseButtonModel();
            C2N6.A07(str2, "content");
            automatedResponseButtonModel.A01 = str2;
            automatedResponseButtonModel.A00 = enumC32477FLv;
            C2N6.A07(str3, "url");
            automatedResponseButtonModel.A02 = str3;
            automatedResponseButtonModel.A03 = Collections.unmodifiableSet(hashSetA0x);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return automatedResponseButtonModel;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            AutomatedResponseButtonModel automatedResponseButtonModel = (AutomatedResponseButtonModel) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "content", automatedResponseButtonModel.A01);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, automatedResponseButtonModel.A00(), "type");
            AbstractC39481nm.A0E(c4mk, "url", automatedResponseButtonModel.A02);
            c4mk.A0j();
        }
    }

    public EnumC32477FLv A00() {
        if (this.A03.contains("type")) {
            return this.A00;
        }
        if (A04 == null) {
            synchronized (this) {
                if (A04 == null) {
                    A04 = EnumC32477FLv.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                }
            }
        }
        return A04;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AutomatedResponseButtonModel) {
                AutomatedResponseButtonModel automatedResponseButtonModel = (AutomatedResponseButtonModel) obj;
                if (!C24750yX.areEqual(this.A01, automatedResponseButtonModel.A01) || A00() != automatedResponseButtonModel.A00() || !C24750yX.areEqual(this.A02, automatedResponseButtonModel.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, (C2N6.A03(this.A01) * 31) + AbstractC165647oU.A08(A00()));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        parcel.writeInt(ECK.A02(parcel, this.A00));
        parcel.writeString(this.A02);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A03);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
