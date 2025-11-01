package com.facebook.messaging.model.threads;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC22362AkN;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C38151ky;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C83603uR;
import p000X.ECG;
import p000X.ECJ;
import p000X.ECK;
import p000X.ECL;
import p000X.EDQ;
import p000X.EnumC32467FLj;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes7.dex */
public final class RelatedPageThreadData implements Parcelable {
    public static volatile ImmutableList A06;
    public static volatile ImmutableList A07;
    public static volatile ImmutableMap A08;
    public static final Parcelable.Creator CREATOR = EDQ.A00(48);
    public ThreadPageMessageAssignedAdmin A00;
    public ImmutableList A01;
    public ImmutableList A02;
    public ImmutableMap A03;
    public String A04;
    public Set A05;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:42:0x001c A[Catch: Exception -> 0x00b5, TryCatch #0 {Exception -> 0x00b5, blocks: (B:38:0x0009, B:40:0x0011, B:41:0x0019, B:42:0x001c, B:46:0x0028, B:48:0x0030, B:49:0x0035, B:51:0x003d, B:52:0x005b, B:54:0x0063, B:55:0x0073, B:57:0x007b, B:58:0x0084, B:60:0x008c, B:43:0x001f), top: B:66:0x0009 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            ImmutableMap immutableMap = null;
            String strA04 = null;
            ImmutableList immutableListA01 = null;
            ThreadPageMessageAssignedAdmin threadPageMessageAssignedAdmin = null;
            ImmutableList immutableListA012 = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1674528845:
                                if (!strA1q.equals("thread_biz_inbox_tags")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    immutableListA01 = AbstractC39481nm.A01(abstractC78133k5, c4mv, EnumC32467FLj.class);
                                    C2N6.A07(immutableListA01, "threadBizInboxTags");
                                    hashSetA0x = AbstractC22362AkN.A13("threadBizInboxTags", hashSetA0x);
                                    break;
                                }
                            case -389045295:
                                if (strA1q.equals("thread_page_message_assigned_admin")) {
                                    threadPageMessageAssignedAdmin = (ThreadPageMessageAssignedAdmin) AbstractC39481nm.A03(abstractC78133k5, c4mv, ThreadPageMessageAssignedAdmin.class);
                                    break;
                                }
                                break;
                            case -292760761:
                                if (strA1q.equals("thread_page_message_customer_tags")) {
                                    immutableListA012 = AbstractC39481nm.A01(abstractC78133k5, c4mv, ThreadPageMessageCustomerTag.class);
                                    C2N6.A07(immutableListA012, "threadPageMessageCustomerTags");
                                    hashSetA0x = AbstractC22362AkN.A13("threadPageMessageCustomerTags", hashSetA0x);
                                    break;
                                }
                                break;
                            case 209069228:
                                if (strA1q.equals("last_message_client_tags")) {
                                    immutableMap = (ImmutableMap) AbstractC39481nm.A02(abstractC78133k5, c4mv, C83603uR.A03(C38151ky.A03(String.class), C38151ky.A03(String.class)));
                                    C2N6.A07(immutableMap, "lastMessageClientTags");
                                    hashSetA0x = AbstractC22362AkN.A13("lastMessageClientTags", hashSetA0x);
                                    break;
                                }
                                break;
                            case 1089809220:
                                if (strA1q.equals("page_comm_item_id")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, RelatedPageThreadData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            RelatedPageThreadData relatedPageThreadData = new RelatedPageThreadData();
            relatedPageThreadData.A03 = immutableMap;
            relatedPageThreadData.A04 = strA04;
            relatedPageThreadData.A01 = immutableListA01;
            relatedPageThreadData.A00 = threadPageMessageAssignedAdmin;
            relatedPageThreadData.A02 = immutableListA012;
            relatedPageThreadData.A05 = Collections.unmodifiableSet(hashSetA0x);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return relatedPageThreadData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            RelatedPageThreadData relatedPageThreadData = (RelatedPageThreadData) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, relatedPageThreadData.A02(), "last_message_client_tags");
            AbstractC39481nm.A0E(c4mk, "page_comm_item_id", relatedPageThreadData.A04);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "thread_biz_inbox_tags", relatedPageThreadData.A00());
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, relatedPageThreadData.A00, "thread_page_message_assigned_admin");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "thread_page_message_customer_tags", relatedPageThreadData.A01());
            c4mk.A0j();
        }
    }

    public ImmutableList A00() {
        if (this.A05.contains("threadBizInboxTags")) {
            return this.A01;
        }
        if (A06 == null) {
            synchronized (this) {
                if (A06 == null) {
                    A06 = C18N.A0c();
                }
            }
        }
        return A06;
    }

    public ImmutableList A01() {
        if (this.A05.contains("threadPageMessageCustomerTags")) {
            return this.A02;
        }
        if (A07 == null) {
            synchronized (this) {
                if (A07 == null) {
                    A07 = C18N.A0c();
                }
            }
        }
        return A07;
    }

    public ImmutableMap A02() {
        if (this.A05.contains("lastMessageClientTags")) {
            return this.A03;
        }
        if (A08 == null) {
            synchronized (this) {
                if (A08 == null) {
                    ImmutableMap immutableMap = RegularImmutableMap.A03;
                    C24750yX.A0C(immutableMap);
                    A08 = immutableMap;
                }
            }
        }
        return A08;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof RelatedPageThreadData) {
                RelatedPageThreadData relatedPageThreadData = (RelatedPageThreadData) obj;
                if (!C24750yX.areEqual(A02(), relatedPageThreadData.A02()) || !C24750yX.areEqual(this.A04, relatedPageThreadData.A04) || !C24750yX.areEqual(A00(), relatedPageThreadData.A00()) || !C24750yX.areEqual(this.A00, relatedPageThreadData.A00) || !C24750yX.areEqual(A01(), relatedPageThreadData.A01())) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(A01(), C2N6.A04(this.A00, C2N6.A04(A00(), C2N6.A04(this.A04, C2N6.A03(A02())))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ImmutableMap immutableMap = this.A03;
        if (immutableMap == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C4GG c4ggA0Y = ECJ.A0Y(parcel, immutableMap);
            while (c4ggA0Y.hasNext()) {
                parcel.writeString((String) ECL.A0B(parcel, c4ggA0Y));
            }
        }
        C18P.A10(parcel, this.A04);
        ImmutableList immutableList = this.A01;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                AbstractC93734aB.A1J(parcel, (EnumC32467FLj) c4ggA16.next());
            }
        }
        C18P.A0w(parcel, this.A00, i);
        ImmutableList immutableList2 = this.A02;
        if (immutableList2 == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA162 = ECK.A16(parcel, immutableList2);
            while (c4ggA162.hasNext()) {
                parcel.writeParcelable((ThreadPageMessageCustomerTag) c4ggA162.next(), i);
            }
        }
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A05);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
