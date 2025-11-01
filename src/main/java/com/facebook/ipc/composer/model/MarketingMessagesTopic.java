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
import p000X.AbstractC44810L6p;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54143QqF;
import p000X.EnumC39391nP;
import p000X.EnumC39958Ixf;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class MarketingMessagesTopic implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(32);
    public EnumC39958Ixf A00;
    public String A01;
    public String A02;
    public boolean A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0017 A[Catch: Exception -> 0x006e, TryCatch #0 {Exception -> 0x006e, blocks: (B:3:0x0004, B:5:0x000c, B:6:0x0014, B:7:0x0017, B:11:0x0023, B:13:0x002b, B:14:0x0030, B:16:0x0039, B:17:0x003e, B:19:0x0046, B:20:0x004f, B:22:0x0058, B:8:0x001a), top: B:28:0x0004 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            EnumC39958Ixf enumC39958Ixf = null;
            boolean zA1S = false;
            String strA04 = null;
            String strA042 = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1696396258:
                                if (!strA0q.equals("should_remove_topic_selection_screen")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                            case -92376248:
                                if (strA0q.equals("topic_title")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -70023844:
                                if (strA0q.equals("frequency")) {
                                    enumC39958Ixf = (EnumC39958Ixf) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC39958Ixf.class);
                                    break;
                                }
                                break;
                            case 388719358:
                                if (strA0q.equals("topic_i_d")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, MarketingMessagesTopic.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            MarketingMessagesTopic marketingMessagesTopic = new MarketingMessagesTopic();
            marketingMessagesTopic.A00 = enumC39958Ixf;
            marketingMessagesTopic.A03 = zA1S;
            marketingMessagesTopic.A01 = strA04;
            marketingMessagesTopic.A02 = strA042;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return marketingMessagesTopic;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MarketingMessagesTopic marketingMessagesTopic = (MarketingMessagesTopic) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, marketingMessagesTopic.A00, "frequency");
            boolean z = marketingMessagesTopic.A03;
            c4mk.A16("should_remove_topic_selection_screen");
            c4mk.A1D(z);
            AbstractC39481nm.A0E(c4mk, "topic_i_d", marketingMessagesTopic.A01);
            AbstractC39481nm.A0E(c4mk, "topic_title", marketingMessagesTopic.A02);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MarketingMessagesTopic) {
                MarketingMessagesTopic marketingMessagesTopic = (MarketingMessagesTopic) obj;
                if (this.A00 != marketingMessagesTopic.A00 || this.A03 != marketingMessagesTopic.A03 || !C24750yX.areEqual(this.A01, marketingMessagesTopic.A01) || !C24750yX.areEqual(this.A02, marketingMessagesTopic.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A02(AbstractC165647oU.A08(this.A00) + 31, this.A03)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0x(parcel, this.A00);
        parcel.writeInt(this.A03 ? 1 : 0);
        C18P.A10(parcel, this.A01);
        String str = this.A02;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
