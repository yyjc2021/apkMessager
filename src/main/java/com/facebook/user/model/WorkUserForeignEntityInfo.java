package com.facebook.user.model;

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
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2LE;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C61592qo;
import p000X.ECG;
import p000X.EnumC28091Ch;
import p000X.EnumC39391nP;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes2.dex */
public final class WorkUserForeignEntityInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C61592qo(78);
    public final EnumC28091Ch A00;
    public final String A01;

    /* loaded from: classes7.dex */
    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:48:0x0043 A[Catch: Exception -> 0x004d, TRY_LEAVE, TryCatch #0 {Exception -> 0x004d, blocks: (B:32:0x0002, B:34:0x000a, B:42:0x002a, B:44:0x0032, B:48:0x0043, B:39:0x001d, B:41:0x0025, B:45:0x003a), top: B:54:0x0002 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            EnumC28091Ch enumC28091Ch = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        int iA03 = ECG.A03(abstractC78133k5, strA1q);
                        if (iA03 != -1335224239) {
                            if (iA03 == 3575610 && strA1q.equals("type")) {
                                enumC28091Ch = (EnumC28091Ch) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC28091Ch.class);
                            } else {
                                abstractC78133k5.A2B();
                            }
                        } else if (strA1q.equals("detail")) {
                            strA04 = AbstractC39481nm.A04(abstractC78133k5);
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, WorkUserForeignEntityInfo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new WorkUserForeignEntityInfo(enumC28091Ch, strA04);
        }
    }

    /* loaded from: classes7.dex */
    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            WorkUserForeignEntityInfo workUserForeignEntityInfo = (WorkUserForeignEntityInfo) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "detail", workUserForeignEntityInfo.A01);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, workUserForeignEntityInfo.A00, "type");
            c4mk.A0j();
        }
    }

    public WorkUserForeignEntityInfo(EnumC28091Ch enumC28091Ch, String str) {
        this.A01 = str;
        this.A00 = enumC28091Ch;
    }

    public WorkUserForeignEntityInfo(Parcel parcel) {
        getClass().getClassLoader();
        if (parcel.readInt() == 0) {
            this.A01 = null;
        } else {
            this.A01 = parcel.readString();
        }
        this.A00 = parcel.readInt() != 0 ? EnumC28091Ch.values()[parcel.readInt()] : null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof WorkUserForeignEntityInfo) {
                WorkUserForeignEntityInfo workUserForeignEntityInfo = (WorkUserForeignEntityInfo) obj;
                if (!C24750yX.areEqual(this.A01, workUserForeignEntityInfo.A01) || this.A00 != workUserForeignEntityInfo.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = C2N6.A03(this.A01);
        EnumC28091Ch enumC28091Ch = this.A00;
        return (iA03 * 31) + (enumC28091Ch == null ? -1 : enumC28091Ch.ordinal());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A01);
        EnumC28091Ch enumC28091Ch = this.A00;
        if (enumC28091Ch == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(enumC28091Ch.ordinal());
        }
    }

    public WorkUserForeignEntityInfo(C2LE c2le) {
        this.A01 = c2le.A01;
        this.A00 = c2le.A00;
    }
}
