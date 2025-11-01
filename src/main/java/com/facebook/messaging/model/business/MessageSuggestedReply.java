package com.facebook.messaging.model.business;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C34174GAs;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.EDQ;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes7.dex */
public final class MessageSuggestedReply implements Parcelable {
    public static volatile String A05;
    public static final Parcelable.Creator CREATOR = EDQ.A00(24);
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public Set A04;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:39:0x0018 A[Catch: Exception -> 0x006c, TryCatch #0 {Exception -> 0x006c, blocks: (B:35:0x0005, B:37:0x000d, B:38:0x0015, B:39:0x0018, B:43:0x0024, B:45:0x002c, B:46:0x0034, B:48:0x003c, B:49:0x0043, B:51:0x004b, B:52:0x0052, B:54:0x005a, B:40:0x001b), top: B:60:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            C34174GAs c34174GAs = new C34174GAs();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case 3575610:
                                if (!strA1q.equals("type")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    c34174GAs.A00(AbstractC39481nm.A04(abstractC78133k5));
                                    break;
                                }
                            case 102727412:
                                if (strA1q.equals("label")) {
                                    c34174GAs.A01 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1111657942:
                                if (strA1q.equals("gen_a_i_content")) {
                                    c34174GAs.A00 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1363517698:
                                if (strA1q.equals("trigger_id")) {
                                    String strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    c34174GAs.A02 = strA04;
                                    C2N6.A07(strA04, "triggerId");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, MessageSuggestedReply.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new MessageSuggestedReply(c34174GAs);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MessageSuggestedReply messageSuggestedReply = (MessageSuggestedReply) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "gen_a_i_content", messageSuggestedReply.A00);
            AbstractC39481nm.A0E(c4mk, "label", messageSuggestedReply.A01);
            AbstractC39481nm.A0E(c4mk, "trigger_id", messageSuggestedReply.A02);
            AbstractC39481nm.A0E(c4mk, "type", messageSuggestedReply.A00());
            c4mk.A0j();
        }
    }

    public MessageSuggestedReply(C34174GAs c34174GAs) {
        this.A00 = c34174GAs.A00;
        this.A01 = c34174GAs.A01;
        String str = c34174GAs.A02;
        C2N6.A07(str, "triggerId");
        this.A02 = str;
        this.A03 = c34174GAs.A03;
        this.A04 = Collections.unmodifiableSet(c34174GAs.A04);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public String A00() {
        if (this.A04.contains("type")) {
            return this.A03;
        }
        if (A05 == null) {
            synchronized (this) {
                if (A05 == null) {
                    A05 = "UNSET_OR_UNRECOGNIZED_ENUM_VALUE";
                }
            }
        }
        return A05;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MessageSuggestedReply) {
                MessageSuggestedReply messageSuggestedReply = (MessageSuggestedReply) obj;
                if (!C24750yX.areEqual(this.A00, messageSuggestedReply.A00) || !C24750yX.areEqual(this.A01, messageSuggestedReply.A01) || !C24750yX.areEqual(this.A02, messageSuggestedReply.A02) || !C24750yX.areEqual(A00(), messageSuggestedReply.A00())) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(A00(), C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A00);
        C18P.A10(parcel, this.A01);
        parcel.writeString(this.A02);
        C18P.A10(parcel, this.A03);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A04);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
