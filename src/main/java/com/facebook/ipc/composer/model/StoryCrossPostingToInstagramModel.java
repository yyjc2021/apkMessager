package com.facebook.ipc.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54143QqF;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class StoryCrossPostingToInstagramModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(44);
    public String A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0019 A[Catch: Exception -> 0x0089, TryCatch #0 {Exception -> 0x0089, blocks: (B:3:0x0006, B:5:0x000e, B:6:0x0016, B:7:0x0019, B:11:0x0025, B:13:0x002e, B:14:0x0033, B:16:0x003b, B:17:0x0040, B:19:0x0048, B:20:0x004d, B:22:0x0055, B:23:0x005a, B:25:0x0062, B:26:0x0067, B:28:0x006f, B:8:0x001c), top: B:34:0x0006 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            boolean zA1S = false;
            boolean zA1S2 = false;
            boolean zA1S3 = false;
            boolean zA1S4 = false;
            boolean zA1S5 = false;
            String strA04 = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -890828557:
                                if (!strA0q.equals("xpost_destination_id")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -836641179:
                                if (strA0q.equals("is_adding_gradient_on_client")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -670999895:
                                if (strA0q.equals("is_after_successful_account_linking")) {
                                    zA1S2 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 291597968:
                                if (strA0q.equals("should_add_gradient_for_story_share_to_instagram_aspect_ratio")) {
                                    zA1S5 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1138845599:
                                if (strA0q.equals("is_cross_posting_to_instagram")) {
                                    zA1S3 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1817191996:
                                if (strA0q.equals("is_cross_posting_to_instagram_setting_checked_on_server")) {
                                    zA1S4 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, StoryCrossPostingToInstagramModel.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            StoryCrossPostingToInstagramModel storyCrossPostingToInstagramModel = new StoryCrossPostingToInstagramModel();
            storyCrossPostingToInstagramModel.A01 = zA1S;
            storyCrossPostingToInstagramModel.A02 = zA1S2;
            storyCrossPostingToInstagramModel.A03 = zA1S3;
            storyCrossPostingToInstagramModel.A04 = zA1S4;
            storyCrossPostingToInstagramModel.A05 = zA1S5;
            storyCrossPostingToInstagramModel.A00 = strA04;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return storyCrossPostingToInstagramModel;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            StoryCrossPostingToInstagramModel storyCrossPostingToInstagramModel = (StoryCrossPostingToInstagramModel) obj;
            c4mk.A0m();
            boolean z = storyCrossPostingToInstagramModel.A01;
            c4mk.A16("is_adding_gradient_on_client");
            c4mk.A1D(z);
            boolean z2 = storyCrossPostingToInstagramModel.A02;
            c4mk.A16("is_after_successful_account_linking");
            c4mk.A1D(z2);
            boolean z3 = storyCrossPostingToInstagramModel.A03;
            c4mk.A16("is_cross_posting_to_instagram");
            c4mk.A1D(z3);
            boolean z4 = storyCrossPostingToInstagramModel.A04;
            c4mk.A16("is_cross_posting_to_instagram_setting_checked_on_server");
            c4mk.A1D(z4);
            boolean z5 = storyCrossPostingToInstagramModel.A05;
            c4mk.A16("should_add_gradient_for_story_share_to_instagram_aspect_ratio");
            c4mk.A1D(z5);
            AbstractC39481nm.A0E(c4mk, "xpost_destination_id", storyCrossPostingToInstagramModel.A00);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof StoryCrossPostingToInstagramModel) {
                StoryCrossPostingToInstagramModel storyCrossPostingToInstagramModel = (StoryCrossPostingToInstagramModel) obj;
                if (this.A01 != storyCrossPostingToInstagramModel.A01 || this.A02 != storyCrossPostingToInstagramModel.A02 || this.A03 != storyCrossPostingToInstagramModel.A03 || this.A04 != storyCrossPostingToInstagramModel.A04 || this.A05 != storyCrossPostingToInstagramModel.A05 || !C24750yX.areEqual(this.A00, storyCrossPostingToInstagramModel.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A00, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A05(this.A01), this.A02), this.A03), this.A04), this.A05));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A01 ? 1 : 0);
        parcel.writeInt(this.A02 ? 1 : 0);
        parcel.writeInt(this.A03 ? 1 : 0);
        parcel.writeInt(this.A04 ? 1 : 0);
        parcel.writeInt(this.A05 ? 1 : 0);
        String str = this.A00;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            AbstractC50866Og1.A14(parcel, str);
        }
    }
}
