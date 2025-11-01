package com.facebook.ipc.composer.model;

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
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44815L6u;
import p000X.AbstractC50865Og0;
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
import p000X.ECH;
import p000X.EnumC39391nP;
import p000X.Pi3;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes11.dex */
public final class ComposerCallToAction implements Parcelable {
    public static volatile Pi3 A09;
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(38);
    public Pi3 A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public Set A08;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0020 A[Catch: Exception -> 0x00d6, TryCatch #0 {Exception -> 0x00d6, blocks: (B:3:0x000d, B:5:0x0015, B:6:0x001d, B:7:0x0020, B:11:0x002c, B:13:0x0034, B:14:0x003e, B:16:0x0046, B:17:0x004b, B:19:0x0053, B:20:0x0058, B:22:0x0060, B:23:0x0065, B:25:0x006d, B:26:0x0072, B:28:0x007a, B:29:0x007f, B:31:0x0087, B:32:0x0096, B:34:0x009e, B:8:0x0023), top: B:40:0x000d }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            Pi3 pi3 = null;
            String strA042 = null;
            String strA043 = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            String strA0z = "";
            String strA044 = "";
            String strA0z2 = "";
            String strA0z3 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -2060497896:
                                if (!strA1q.equals("subtitle")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA0z2 = ECH.A0z(abstractC78133k5, "subtitle");
                                    break;
                                }
                            case -1972636704:
                                if (strA1q.equals("call_to_action_type")) {
                                    pi3 = (Pi3) AbstractC39481nm.A03(abstractC78133k5, c4mv, Pi3.class);
                                    hashSetA0x = AbstractC44815L6u.A0p(pi3, "callToActionType", hashSetA0x);
                                    break;
                                }
                                break;
                            case -1137642768:
                                if (strA1q.equals("app_destination")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -940876875:
                                if (strA1q.equals("marketing_messages_topic")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 3321850:
                                if (strA1q.equals("link")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 102727412:
                                if (strA1q.equals("label")) {
                                    strA0z = ECH.A0z(abstractC78133k5, "label");
                                    break;
                                }
                                break;
                            case 110371416:
                                if (strA1q.equals("title")) {
                                    strA0z3 = ECH.A0z(abstractC78133k5, "title");
                                    break;
                                }
                                break;
                            case 1176525014:
                                if (strA1q.equals("link_image")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA044, "linkImage");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerCallToAction.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerCallToAction composerCallToAction = new ComposerCallToAction();
            composerCallToAction.A01 = strA04;
            composerCallToAction.A00 = pi3;
            C2N6.A07(strA0z, "label");
            composerCallToAction.A02 = strA0z;
            composerCallToAction.A03 = strA042;
            C2N6.A07(strA044, "linkImage");
            composerCallToAction.A04 = strA044;
            composerCallToAction.A05 = strA043;
            C2N6.A07(strA0z2, "subtitle");
            composerCallToAction.A06 = strA0z2;
            C2N6.A07(strA0z3, "title");
            composerCallToAction.A07 = strA0z3;
            composerCallToAction.A08 = Collections.unmodifiableSet(hashSetA0x);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerCallToAction;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerCallToAction composerCallToAction = (ComposerCallToAction) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "app_destination", composerCallToAction.A01);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerCallToAction.A00(), "call_to_action_type");
            AbstractC39481nm.A0E(c4mk, "label", composerCallToAction.A02);
            AbstractC39481nm.A0E(c4mk, "link", composerCallToAction.A03);
            AbstractC39481nm.A0E(c4mk, "link_image", composerCallToAction.A04);
            AbstractC39481nm.A0E(c4mk, "marketing_messages_topic", composerCallToAction.A05);
            AbstractC39481nm.A0E(c4mk, "subtitle", composerCallToAction.A06);
            AbstractC39481nm.A0E(c4mk, "title", composerCallToAction.A07);
            c4mk.A0j();
        }
    }

    public Pi3 A00() {
        if (this.A08.contains("callToActionType")) {
            return this.A00;
        }
        if (A09 == null) {
            synchronized (this) {
                if (A09 == null) {
                    A09 = Pi3.A02;
                }
            }
        }
        return A09;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerCallToAction) {
                ComposerCallToAction composerCallToAction = (ComposerCallToAction) obj;
                if (!C24750yX.areEqual(this.A01, composerCallToAction.A01) || A00() != composerCallToAction.A00() || !C24750yX.areEqual(this.A02, composerCallToAction.A02) || !C24750yX.areEqual(this.A03, composerCallToAction.A03) || !C24750yX.areEqual(this.A04, composerCallToAction.A04) || !C24750yX.areEqual(this.A05, composerCallToAction.A05) || !C24750yX.areEqual(this.A06, composerCallToAction.A06) || !C24750yX.areEqual(this.A07, composerCallToAction.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, (C2N6.A03(this.A01) * 31) + AbstractC165647oU.A08(A00())))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A01);
        C18P.A0x(parcel, this.A00);
        parcel.writeString(this.A02);
        C18P.A10(parcel, this.A03);
        parcel.writeString(this.A04);
        C18P.A10(parcel, this.A05);
        parcel.writeString(this.A06);
        parcel.writeString(this.A07);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A08);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
