package com.facebook.payments.checkout.errors.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C40883JWm;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.EnumC39391nP;
import p000X.EnumC46672MKy;
import p000X.L8J;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes8.dex */
public final class CallToAction implements Parcelable {
    public static volatile EnumC46672MKy A04;
    public static final Parcelable.Creator CREATOR = new L8J(81);
    public EnumC46672MKy A00;
    public String A01;
    public String A02;
    public Set A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:58:0x0062 A[Catch: Exception -> 0x006c, TRY_LEAVE, TryCatch #0 {Exception -> 0x006c, blocks: (B:37:0x0005, B:39:0x000d, B:52:0x0048, B:54:0x0050, B:58:0x0062, B:46:0x0025, B:48:0x002d, B:49:0x0039, B:51:0x0041, B:55:0x0059), top: B:64:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            C40883JWm c40883JWm = new C40883JWm();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        int iA03 = ECG.A03(abstractC78133k5, strA1q);
                        if (iA03 != 3321850) {
                            if (iA03 != 3575610) {
                                if (iA03 == 102727412 && strA1q.equals("label")) {
                                    String strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    c40883JWm.A01 = strA04;
                                    C2N6.A07(strA04, "label");
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA1q.equals("type")) {
                                c40883JWm.A00((EnumC46672MKy) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC46672MKy.class));
                            }
                        } else if (strA1q.equals("link")) {
                            c40883JWm.A02 = AbstractC39481nm.A04(abstractC78133k5);
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, CallToAction.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new CallToAction(c40883JWm);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            CallToAction callToAction = (CallToAction) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "label", callToAction.A01);
            AbstractC39481nm.A0E(c4mk, "link", callToAction.A02);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, callToAction.A00(), "type");
            c4mk.A0j();
        }
    }

    public CallToAction(C40883JWm c40883JWm) {
        String str = c40883JWm.A01;
        C2N6.A07(str, "label");
        this.A01 = str;
        this.A02 = c40883JWm.A02;
        this.A00 = c40883JWm.A00;
        this.A03 = Collections.unmodifiableSet(c40883JWm.A03);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public EnumC46672MKy A00() {
        if (this.A03.contains("type")) {
            return this.A00;
        }
        if (A04 == null) {
            synchronized (this) {
                if (A04 == null) {
                    A04 = EnumC46672MKy.A02;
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
            if (obj instanceof CallToAction) {
                CallToAction callToAction = (CallToAction) obj;
                if (!C24750yX.areEqual(this.A01, callToAction.A01) || !C24750yX.areEqual(this.A02, callToAction.A02) || A00() != callToAction.A00()) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A02, C2N6.A03(this.A01));
        return (iA04 * 31) + AbstractC165647oU.A08(A00());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A01);
        C18P.A10(parcel, this.A02);
        C18P.A0x(parcel, this.A00);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A03);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
