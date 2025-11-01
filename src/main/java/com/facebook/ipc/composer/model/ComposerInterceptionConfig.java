package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC50865Og0;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93734aB;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.EnumC39391nP;
import p000X.Phm;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes11.dex */
public final class ComposerInterceptionConfig implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(69);
    public ImmutableList A00;
    public ImmutableList A01;
    public ImmutableList A02;
    public String A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0021 A[Catch: Exception -> 0x009e, TryCatch #0 {Exception -> 0x009e, blocks: (B:3:0x000e, B:5:0x0016, B:6:0x001e, B:7:0x0021, B:11:0x002d, B:13:0x0035, B:14:0x0041, B:16:0x0049, B:17:0x0053, B:19:0x005b, B:20:0x0067, B:22:0x006f, B:8:0x0024), top: B:28:0x000e }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            ImmutableList immutableListM410of = ImmutableList.m410of();
            ImmutableList immutableListM410of2 = ImmutableList.m410of();
            String strA04 = "UNSET_OR_UNRECOGNIZED_ENUM_VALUE";
            ImmutableList immutableListM410of3 = ImmutableList.m410of();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1388555244:
                                if (!strA1q.equals("allowed_attachment_types")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, Phm.class);
                                    C2N6.A07(immutableListM410of, "allowedAttachmentTypes");
                                    break;
                                }
                            case -1325618488:
                                if (strA1q.equals("supported_locales")) {
                                    immutableListM410of3 = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    C2N6.A07(immutableListM410of3, "supportedLocales");
                                    break;
                                }
                                break;
                            case -146603982:
                                if (strA1q.equals("excluded_attachment_types")) {
                                    immutableListM410of2 = AbstractC39481nm.A01(abstractC78133k5, c4mv, Phm.class);
                                    C2N6.A07(immutableListM410of2, "excludedAttachmentTypes");
                                    break;
                                }
                                break;
                            case 1506456611:
                                if (strA1q.equals("interception_product_type")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "interceptionProductType");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerInterceptionConfig.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerInterceptionConfig composerInterceptionConfig = new ComposerInterceptionConfig();
            C2N6.A07(immutableListM410of, "allowedAttachmentTypes");
            composerInterceptionConfig.A00 = immutableListM410of;
            C2N6.A07(immutableListM410of2, "excludedAttachmentTypes");
            composerInterceptionConfig.A01 = immutableListM410of2;
            C2N6.A07(strA04, "interceptionProductType");
            composerInterceptionConfig.A03 = strA04;
            C2N6.A07(immutableListM410of3, "supportedLocales");
            composerInterceptionConfig.A02 = immutableListM410of3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerInterceptionConfig;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerInterceptionConfig composerInterceptionConfig = (ComposerInterceptionConfig) obj;
            c4mk.A0m();
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "allowed_attachment_types", composerInterceptionConfig.A00);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "excluded_attachment_types", composerInterceptionConfig.A01);
            AbstractC39481nm.A0E(c4mk, "interception_product_type", composerInterceptionConfig.A03);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "supported_locales", composerInterceptionConfig.A02);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerInterceptionConfig) {
                ComposerInterceptionConfig composerInterceptionConfig = (ComposerInterceptionConfig) obj;
                if (!C24750yX.areEqual(this.A00, composerInterceptionConfig.A00) || !C24750yX.areEqual(this.A01, composerInterceptionConfig.A01) || !C24750yX.areEqual(this.A03, composerInterceptionConfig.A03) || !C24750yX.areEqual(this.A02, composerInterceptionConfig.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(this.A03, C2N6.A04(this.A01, C2N6.A03(this.A00))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C4GG c4ggA0a = C18P.A0a(parcel, this.A00);
        while (c4ggA0a.hasNext()) {
            AbstractC93734aB.A1J(parcel, (Phm) c4ggA0a.next());
        }
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A01);
        while (c4ggA0a2.hasNext()) {
            AbstractC93734aB.A1J(parcel, (Phm) c4ggA0a2.next());
        }
        parcel.writeString(this.A03);
        C4GG c4ggA0a3 = C18P.A0a(parcel, this.A02);
        while (c4ggA0a3.hasNext()) {
            C18O.A0z(parcel, c4ggA0a3);
        }
    }
}
