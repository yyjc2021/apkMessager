package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC50865Og0;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93764aE;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes11.dex */
public final class ComposerProductExclusiveModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(94);
    public Boolean A00;
    public Integer A01;
    public Integer A02;
    public String A03;
    public String A04;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0018 A[Catch: Exception -> 0x0078, TryCatch #0 {Exception -> 0x0078, blocks: (B:3:0x0005, B:5:0x000d, B:6:0x0015, B:7:0x0018, B:11:0x0024, B:13:0x002c, B:14:0x0031, B:16:0x0039, B:17:0x003e, B:19:0x0046, B:20:0x004b, B:22:0x0053, B:23:0x0058, B:25:0x0060, B:8:0x001b), top: B:31:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            Integer numA0l = null;
            Integer numA0l2 = null;
            String strA04 = null;
            Boolean boolA0h = null;
            String strA042 = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1141419726:
                                if (!strA1q.equals("notif_enabled")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    boolA0h = AbstractC50866Og1.A0h(abstractC78133k5, c4mv);
                                    break;
                                }
                            case -1032367819:
                                if (strA1q.equals("access_type")) {
                                    numA0l = AbstractC50866Og1.A0l(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 506361563:
                                if (strA1q.equals("group_id")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 767170141:
                                if (strA1q.equals("expiration_time")) {
                                    numA0l2 = AbstractC50866Og1.A0l(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 1753008747:
                                if (strA1q.equals("product_id")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerProductExclusiveModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerProductExclusiveModel composerProductExclusiveModel = new ComposerProductExclusiveModel();
            composerProductExclusiveModel.A01 = numA0l;
            composerProductExclusiveModel.A02 = numA0l2;
            composerProductExclusiveModel.A03 = strA04;
            composerProductExclusiveModel.A00 = boolA0h;
            composerProductExclusiveModel.A04 = strA042;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerProductExclusiveModel;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerProductExclusiveModel composerProductExclusiveModel = (ComposerProductExclusiveModel) obj;
            c4mk.A0m();
            AbstractC39481nm.A0C(c4mk, composerProductExclusiveModel.A01, "access_type");
            AbstractC39481nm.A0C(c4mk, composerProductExclusiveModel.A02, "expiration_time");
            AbstractC39481nm.A0E(c4mk, "group_id", composerProductExclusiveModel.A03);
            AbstractC39481nm.A09(c4mk, composerProductExclusiveModel.A00, "notif_enabled");
            AbstractC39481nm.A0E(c4mk, "product_id", composerProductExclusiveModel.A04);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerProductExclusiveModel) {
                ComposerProductExclusiveModel composerProductExclusiveModel = (ComposerProductExclusiveModel) obj;
                if (!C24750yX.areEqual(this.A01, composerProductExclusiveModel.A01) || !C24750yX.areEqual(this.A02, composerProductExclusiveModel.A02) || !C24750yX.areEqual(this.A03, composerProductExclusiveModel.A03) || !C24750yX.areEqual(this.A00, composerProductExclusiveModel.A00) || !C24750yX.areEqual(this.A04, composerProductExclusiveModel.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A04, C2N6.A04(this.A00, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A03(this.A01)))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0y(parcel, this.A01);
        C18P.A0y(parcel, this.A02);
        C18P.A10(parcel, this.A03);
        AbstractC93764aE.A0o(parcel, this.A00);
        String str = this.A04;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
