package com.facebook.pages.bizapp.config.model.businessscoping;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC165647oU;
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
import p000X.ECK;
import p000X.EnumC39391nP;
import p000X.L8J;
import p000X.MIF;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class BizAppGlobalScope implements Parcelable {
    public static final Parcelable.Creator CREATOR = L8J.A00(40);
    public long A00;
    public MIF A01;
    public ImmutableList A02;
    public String A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001c A[Catch: Exception -> 0x0087, TryCatch #0 {Exception -> 0x0087, blocks: (B:3:0x0009, B:5:0x0011, B:6:0x0019, B:7:0x001c, B:11:0x0028, B:13:0x0030, B:14:0x003c, B:16:0x0044, B:17:0x0049, B:19:0x0051, B:20:0x005b, B:22:0x0063, B:8:0x001f), top: B:28:0x0009 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            long jA16 = 0;
            MIF mif = null;
            ImmutableList immutableListM410of = ImmutableList.m410of();
            String strA04 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -2143834150:
                                if (!strA1q.equals("assets_list")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, BizAppAsset.class);
                                    C2N6.A07(immutableListM410of, "assetsList");
                                    break;
                                }
                            case -487349530:
                                if (strA1q.equals("scope_id")) {
                                    jA16 = abstractC78133k5.A16();
                                    break;
                                }
                                break;
                            case -191313514:
                                if (strA1q.equals("scope_name")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "scopeName");
                                    break;
                                }
                                break;
                            case -191111611:
                                if (strA1q.equals("scope_type")) {
                                    mif = (MIF) AbstractC39481nm.A03(abstractC78133k5, c4mv, MIF.class);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, BizAppGlobalScope.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            BizAppGlobalScope bizAppGlobalScope = new BizAppGlobalScope();
            C2N6.A07(immutableListM410of, "assetsList");
            bizAppGlobalScope.A02 = immutableListM410of;
            bizAppGlobalScope.A00 = jA16;
            C2N6.A07(strA04, "scopeName");
            bizAppGlobalScope.A03 = strA04;
            bizAppGlobalScope.A01 = mif;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return bizAppGlobalScope;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            BizAppGlobalScope bizAppGlobalScope = (BizAppGlobalScope) obj;
            c4mk.A0m();
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "assets_list", bizAppGlobalScope.A02);
            long j = bizAppGlobalScope.A00;
            c4mk.A16("scope_id");
            c4mk.A0u(j);
            AbstractC39481nm.A0E(c4mk, "scope_name", bizAppGlobalScope.A03);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, bizAppGlobalScope.A01, "scope_type");
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BizAppGlobalScope) {
                BizAppGlobalScope bizAppGlobalScope = (BizAppGlobalScope) obj;
                if (!C24750yX.areEqual(this.A02, bizAppGlobalScope.A02) || this.A00 != bizAppGlobalScope.A00 || !C24750yX.areEqual(this.A03, bizAppGlobalScope.A03) || this.A01 != bizAppGlobalScope.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A03, C2N6.A01(C2N6.A03(this.A02), this.A00));
        return (iA04 * 31) + AbstractC165647oU.A08(this.A01);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C4GG c4ggA0a = C18P.A0a(parcel, this.A02);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((BizAppAsset) c4ggA0a.next(), i);
        }
        parcel.writeLong(this.A00);
        parcel.writeString(this.A03);
        parcel.writeInt(ECK.A02(parcel, this.A01));
    }
}
