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
public final class BizAppGlobalScopeSummary implements Parcelable {
    public static final Parcelable.Creator CREATOR = L8J.A00(41);
    public int A00;
    public long A01;
    public MIF A02;
    public ImmutableList A03;
    public String A04;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001d A[Catch: Exception -> 0x0095, TryCatch #0 {Exception -> 0x0095, blocks: (B:3:0x000a, B:5:0x0012, B:6:0x001a, B:7:0x001d, B:11:0x0029, B:13:0x0031, B:14:0x003b, B:16:0x0043, B:17:0x0048, B:19:0x0050, B:20:0x005a, B:22:0x0062, B:23:0x006b, B:25:0x0073, B:8:0x0020), top: B:31:0x000a }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            int iA1y = 0;
            long jA16 = 0;
            MIF mif = null;
            ImmutableList immutableListM410of = ImmutableList.m410of();
            String strA04 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1408207997:
                                if (!strA1q.equals("assets")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, BizAppAssetSummary.class);
                                    C2N6.A07(immutableListM410of, "assets");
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
                            case 1582344960:
                                if (strA1q.equals("asset_count")) {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, BizAppGlobalScopeSummary.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            BizAppGlobalScopeSummary bizAppGlobalScopeSummary = new BizAppGlobalScopeSummary();
            bizAppGlobalScopeSummary.A00 = iA1y;
            C2N6.A07(immutableListM410of, "assets");
            bizAppGlobalScopeSummary.A03 = immutableListM410of;
            bizAppGlobalScopeSummary.A01 = jA16;
            C2N6.A07(strA04, "scopeName");
            bizAppGlobalScopeSummary.A04 = strA04;
            bizAppGlobalScopeSummary.A02 = mif;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return bizAppGlobalScopeSummary;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            BizAppGlobalScopeSummary bizAppGlobalScopeSummary = (BizAppGlobalScopeSummary) obj;
            c4mk.A0m();
            int i = bizAppGlobalScopeSummary.A00;
            c4mk.A16("asset_count");
            c4mk.A0q(i);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "assets", bizAppGlobalScopeSummary.A03);
            long j = bizAppGlobalScopeSummary.A01;
            c4mk.A16("scope_id");
            c4mk.A0u(j);
            AbstractC39481nm.A0E(c4mk, "scope_name", bizAppGlobalScopeSummary.A04);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, bizAppGlobalScopeSummary.A02, "scope_type");
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BizAppGlobalScopeSummary) {
                BizAppGlobalScopeSummary bizAppGlobalScopeSummary = (BizAppGlobalScopeSummary) obj;
                if (this.A00 != bizAppGlobalScopeSummary.A00 || !C24750yX.areEqual(this.A03, bizAppGlobalScopeSummary.A03) || this.A01 != bizAppGlobalScopeSummary.A01 || !C24750yX.areEqual(this.A04, bizAppGlobalScopeSummary.A04) || this.A02 != bizAppGlobalScopeSummary.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A04, C2N6.A01(C2N6.A04(this.A03, this.A00 + 31), this.A01));
        return (iA04 * 31) + AbstractC165647oU.A08(this.A02);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A03);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((BizAppAssetSummary) c4ggA0a.next(), i);
        }
        parcel.writeLong(this.A01);
        parcel.writeString(this.A04);
        parcel.writeInt(ECK.A02(parcel, this.A02));
    }
}
