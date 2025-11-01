package com.facebook.messaging.model.threads;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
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
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C186178pZ;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.EnumC39391nP;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes4.dex */
public final class ThreadConnectivityData implements Parcelable {
    public static volatile String A05;
    public static volatile String A06;
    public static final Parcelable.Creator CREATOR = new C186178pZ(36);
    public final ImmutableList A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final Set A04;

    /* loaded from: classes7.dex */
    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001f A[Catch: Exception -> 0x008a, TryCatch #0 {Exception -> 0x008a, blocks: (B:3:0x000c, B:5:0x0014, B:6:0x001c, B:7:0x001f, B:11:0x002b, B:13:0x0033, B:14:0x003f, B:16:0x0047, B:18:0x004f, B:27:0x0082, B:28:0x0089, B:19:0x0054, B:21:0x005c, B:22:0x0066, B:24:0x006e, B:8:0x0022), top: B:32:0x000c }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            String strA042 = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            ImmutableList immutableListM410of = ImmutableList.m410of();
            String strA043 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -491008490:
                                if (!strA1q.equals("context_params")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, ThreadConnectivityContextParam.class);
                                    C2N6.A07(immutableListM410of, "contextParams");
                                    break;
                                }
                            case -375826566:
                                if (strA1q.equals("connectivity_status")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    if (strA04 == null) {
                                        C2N6.A07(strA04, "connectivityStatus");
                                        throw C0RU.createAndThrow();
                                    }
                                    hashSetA0x = AbstractC22362AkN.A13("connectivityStatus", hashSetA0x);
                                    break;
                                }
                                break;
                            case 1029136534:
                                if (strA1q.equals("first_sender_id")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA043, "firstSenderId");
                                    break;
                                }
                                break;
                            case 1116948426:
                                if (strA1q.equals("context_type")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA042, "contextType");
                                    hashSetA0x = AbstractC22362AkN.A13("contextType", hashSetA0x);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ThreadConnectivityData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new ThreadConnectivityData(immutableListM410of, strA04, strA042, strA043, hashSetA0x);
        }
    }

    /* loaded from: classes7.dex */
    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ThreadConnectivityData threadConnectivityData = (ThreadConnectivityData) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "connectivity_status", threadConnectivityData.A00());
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "context_params", threadConnectivityData.A00);
            AbstractC39481nm.A0E(c4mk, "context_type", threadConnectivityData.A01());
            AbstractC39481nm.A0E(c4mk, "first_sender_id", threadConnectivityData.A03);
            c4mk.A0j();
        }
    }

    public ThreadConnectivityData(Parcel parcel) {
        ClassLoader classLoaderA0Q = C18O.A0Q(this);
        if (parcel.readInt() == 0) {
            this.A01 = null;
        } else {
            this.A01 = parcel.readString();
        }
        int i = parcel.readInt();
        ArrayList arrayListA0u = AnonymousClass001.A0u(i);
        int iA02 = 0;
        int iA01 = 0;
        while (iA01 < i) {
            iA01 = C18O.A01(parcel, classLoaderA0Q, arrayListA0u, iA01);
        }
        this.A00 = ImmutableList.copyOf((Collection) arrayListA0u);
        this.A02 = parcel.readInt() != 0 ? parcel.readString() : null;
        this.A03 = parcel.readString();
        HashSet hashSetA0x = AnonymousClass001.A0x();
        int i2 = parcel.readInt();
        while (iA02 < i2) {
            iA02 = C18O.A02(parcel, hashSetA0x, iA02);
        }
        this.A04 = Collections.unmodifiableSet(hashSetA0x);
    }

    public ThreadConnectivityData(ImmutableList immutableList, String str, String str2, String str3, Set set) {
        this.A01 = str;
        if (immutableList != null) {
            this.A00 = immutableList;
            this.A02 = str2;
            if (str3 != null) {
                this.A03 = str3;
                this.A04 = Collections.unmodifiableSet(set);
                return;
            }
            C2N6.A07(str3, "firstSenderId");
        } else {
            C2N6.A07(immutableList, "contextParams");
        }
        throw C0RU.createAndThrow();
    }

    @NeverInline
    public String A00() {
        if (this.A04.contains("connectivityStatus")) {
            return this.A01;
        }
        if (A05 == null) {
            synchronized (this) {
                if (A05 == null) {
                    A05 = "UNCONNECTED";
                }
            }
        }
        return A05;
    }

    @NeverInline
    public String A01() {
        if (this.A04.contains("contextType")) {
            return this.A02;
        }
        if (A06 == null) {
            synchronized (this) {
                if (A06 == null) {
                    A06 = "NONE";
                }
            }
        }
        return A06;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ThreadConnectivityData) {
                ThreadConnectivityData threadConnectivityData = (ThreadConnectivityData) obj;
                if (!C24750yX.areEqual(A00(), threadConnectivityData.A00()) || !C24750yX.areEqual(this.A00, threadConnectivityData.A00) || !C24750yX.areEqual(A01(), threadConnectivityData.A01()) || !C24750yX.areEqual(this.A03, threadConnectivityData.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, C2N6.A04(A01(), C2N6.A04(this.A00, C2N6.A03(A00()))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A01);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A00);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((ThreadConnectivityContextParam) c4ggA0a.next(), i);
        }
        C18P.A10(parcel, this.A02);
        parcel.writeString(this.A03);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A04);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
