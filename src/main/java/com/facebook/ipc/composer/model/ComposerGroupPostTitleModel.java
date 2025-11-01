package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC50865Og0;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93734aB;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.EnumC39391nP;
import p000X.EnumC56741STy;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes11.dex */
public final class ComposerGroupPostTitleModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC50865Og0.A0U(62);
    public EnumC56741STy A00;
    public String A01;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:19:0x0043 A[Catch: Exception -> 0x0054, TRY_LEAVE, TryCatch #0 {Exception -> 0x0054, blocks: (B:3:0x0002, B:5:0x000a, B:13:0x002a, B:15:0x0032, B:19:0x0043, B:10:0x001d, B:12:0x0025, B:16:0x003a), top: B:25:0x0002 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            EnumC56741STy enumC56741STy = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        int iA03 = ECG.A03(abstractC78133k5, strA1q);
                        if (iA03 != -1906182463) {
                            if (iA03 == -1773347647 && strA1q.equals("title_type")) {
                                enumC56741STy = (EnumC56741STy) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC56741STy.class);
                            } else {
                                abstractC78133k5.A2B();
                            }
                        } else if (strA1q.equals("post_message_title")) {
                            strA04 = AbstractC39481nm.A04(abstractC78133k5);
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerGroupPostTitleModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerGroupPostTitleModel composerGroupPostTitleModel = new ComposerGroupPostTitleModel();
            composerGroupPostTitleModel.A01 = strA04;
            composerGroupPostTitleModel.A00 = enumC56741STy;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerGroupPostTitleModel;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerGroupPostTitleModel composerGroupPostTitleModel = (ComposerGroupPostTitleModel) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "post_message_title", composerGroupPostTitleModel.A01);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerGroupPostTitleModel.A00, "title_type");
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerGroupPostTitleModel) {
                ComposerGroupPostTitleModel composerGroupPostTitleModel = (ComposerGroupPostTitleModel) obj;
                if (!C24750yX.areEqual(this.A01, composerGroupPostTitleModel.A01) || this.A00 != composerGroupPostTitleModel.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = C2N6.A03(this.A01);
        return (iA03 * 31) + AbstractC165647oU.A08(this.A00);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A01);
        EnumC56741STy enumC56741STy = this.A00;
        if (enumC56741STy == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            AbstractC93734aB.A1J(parcel, enumC56741STy);
        }
    }
}
