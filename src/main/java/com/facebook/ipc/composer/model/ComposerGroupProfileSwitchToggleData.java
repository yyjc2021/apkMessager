package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC165637oT;
import p000X.AbstractC165647oU;
import p000X.AbstractC22351AkC;
import p000X.AbstractC36434HSp;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC50865Og0;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.EnumC39391nP;
import p000X.EnumC56755SUp;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes11.dex */
public final class ComposerGroupProfileSwitchToggleData implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(64);
    public EnumC56755SUp A00;
    public String A01;
    public String A02;
    public String A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0017 A[Catch: Exception -> 0x006c, TryCatch #0 {Exception -> 0x006c, blocks: (B:3:0x0004, B:5:0x000c, B:6:0x0014, B:7:0x0017, B:11:0x0023, B:13:0x002b, B:14:0x0030, B:16:0x0038, B:17:0x003d, B:19:0x0045, B:20:0x004a, B:22:0x0052, B:8:0x001a), top: B:28:0x0004 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            String strA042 = null;
            String strA043 = null;
            EnumC56755SUp enumC56755SUp = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1102636175:
                                if (!strA1q.equals("profile_id")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -174080651:
                                if (strA1q.equals("profile_image_url")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1223707489:
                                if (strA1q.equals("profile_name")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1223909392:
                                if (strA1q.equals("profile_type")) {
                                    enumC56755SUp = (EnumC56755SUp) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC56755SUp.class);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerGroupProfileSwitchToggleData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerGroupProfileSwitchToggleData composerGroupProfileSwitchToggleData = new ComposerGroupProfileSwitchToggleData();
            composerGroupProfileSwitchToggleData.A01 = strA04;
            composerGroupProfileSwitchToggleData.A02 = strA042;
            composerGroupProfileSwitchToggleData.A03 = strA043;
            composerGroupProfileSwitchToggleData.A00 = enumC56755SUp;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerGroupProfileSwitchToggleData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerGroupProfileSwitchToggleData composerGroupProfileSwitchToggleData = (ComposerGroupProfileSwitchToggleData) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "profile_id", composerGroupProfileSwitchToggleData.A01);
            AbstractC39481nm.A0E(c4mk, "profile_image_url", composerGroupProfileSwitchToggleData.A02);
            AbstractC39481nm.A0E(c4mk, "profile_name", composerGroupProfileSwitchToggleData.A03);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerGroupProfileSwitchToggleData.A00, "profile_type");
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerGroupProfileSwitchToggleData) {
                ComposerGroupProfileSwitchToggleData composerGroupProfileSwitchToggleData = (ComposerGroupProfileSwitchToggleData) obj;
                if (!C24750yX.areEqual(this.A01, composerGroupProfileSwitchToggleData.A01) || !C24750yX.areEqual(this.A02, composerGroupProfileSwitchToggleData.A02) || !C24750yX.areEqual(this.A03, composerGroupProfileSwitchToggleData.A03) || this.A00 != composerGroupProfileSwitchToggleData.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A03(this.A01)));
        return (iA04 * 31) + AbstractC165647oU.A08(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ComposerGroupProfileSwitchToggleData{profileId=");
        sbA0k.append(this.A01);
        sbA0k.append(AbstractC36434HSp.A00(28));
        sbA0k.append(this.A02);
        sbA0k.append(AbstractC22351AkC.A00(212));
        sbA0k.append(this.A03);
        sbA0k.append(", profileType=");
        return AbstractC165637oT.A0v(this.A00, sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A01);
        C18P.A10(parcel, this.A02);
        C18P.A10(parcel, this.A03);
        EnumC56755SUp enumC56755SUp = this.A00;
        if (enumC56755SUp == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            AbstractC93734aB.A1J(parcel, enumC56755SUp);
        }
    }
}
