package com.facebook.messaging.business.ads.whatsapp.model;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.composer.model.ComposerTopSheetOpenParams;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165597oP;
import p000X.AbstractC165647oU;
import p000X.AbstractC22362AkN;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93724aA;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.EnumC39391nP;
import p000X.HVy;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes8.dex */
public final class WhatsAppNumberSharingTopSheetOpenParams implements Parcelable, ComposerTopSheetOpenParams {
    public static volatile String A06;
    public static volatile String A07;
    public static volatile String A08;
    public static final Parcelable.Creator CREATOR = HVy.A00(55);
    public Uri A00;
    public ThreadKey A01;
    public String A02;
    public String A03;
    public String A04;
    public Set A05;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001c A[Catch: Exception -> 0x008a, TryCatch #0 {Exception -> 0x008a, blocks: (B:3:0x0009, B:5:0x0011, B:6:0x0019, B:7:0x001c, B:11:0x0028, B:13:0x0030, B:26:0x007f, B:14:0x003a, B:16:0x0042, B:17:0x004b, B:19:0x0053, B:20:0x005c, B:22:0x0064, B:23:0x006e, B:25:0x0076, B:8:0x001f), top: B:32:0x0009 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String str;
            String strA04 = null;
            Uri uri = null;
            String strA042 = null;
            ThreadKey threadKey = null;
            String strA043 = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1979062634:
                                if (strA1q.equals("whatsapp_number")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    str = "whatsappNumber";
                                    C2N6.A07(strA043, "whatsappNumber");
                                    hashSetA0x = AbstractC22362AkN.A13(str, hashSetA0x);
                                    break;
                                }
                                abstractC78133k5.A2B();
                                break;
                            case -1184643414:
                                if (!strA1q.equals("thread_key")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    threadKey = (ThreadKey) AbstractC39481nm.A03(abstractC78133k5, c4mv, ThreadKey.class);
                                    break;
                                }
                            case -561044542:
                                if (strA1q.equals("page_profile_image_uri")) {
                                    uri = (Uri) AbstractC39481nm.A03(abstractC78133k5, c4mv, Uri.class);
                                    break;
                                }
                                break;
                            case 883692091:
                                if (strA1q.equals("page_name")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    str = "pageName";
                                    C2N6.A07(strA04, "pageName");
                                    hashSetA0x = AbstractC22362AkN.A13(str, hashSetA0x);
                                    break;
                                }
                                abstractC78133k5.A2B();
                                break;
                            case 1661853540:
                                if (strA1q.equals("session_id")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    str = "sessionId";
                                    C2N6.A07(strA042, "sessionId");
                                    hashSetA0x = AbstractC22362AkN.A13(str, hashSetA0x);
                                    break;
                                }
                                abstractC78133k5.A2B();
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, WhatsAppNumberSharingTopSheetOpenParams.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new WhatsAppNumberSharingTopSheetOpenParams(uri, threadKey, strA04, strA042, strA043, hashSetA0x);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            WhatsAppNumberSharingTopSheetOpenParams whatsAppNumberSharingTopSheetOpenParams = (WhatsAppNumberSharingTopSheetOpenParams) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "page_name", whatsAppNumberSharingTopSheetOpenParams.A00());
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, whatsAppNumberSharingTopSheetOpenParams.A00, "page_profile_image_uri");
            AbstractC39481nm.A0E(c4mk, "session_id", whatsAppNumberSharingTopSheetOpenParams.A01());
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, whatsAppNumberSharingTopSheetOpenParams.A01, "thread_key");
            AbstractC39481nm.A0E(c4mk, "whatsapp_number", whatsAppNumberSharingTopSheetOpenParams.A02());
            c4mk.A0j();
        }
    }

    public WhatsAppNumberSharingTopSheetOpenParams(Uri uri, ThreadKey threadKey, String str, String str2, String str3, Set set) {
        this.A02 = str;
        this.A00 = uri;
        this.A03 = str2;
        this.A01 = threadKey;
        this.A04 = str3;
        this.A05 = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public String A00() {
        if (this.A05.contains("pageName")) {
            return this.A02;
        }
        if (A06 == null) {
            synchronized (this) {
                if (A06 == null) {
                    A06 = "";
                }
            }
        }
        return A06;
    }

    public String A01() {
        if (this.A05.contains("sessionId")) {
            return this.A03;
        }
        if (A07 == null) {
            synchronized (this) {
                if (A07 == null) {
                    A07 = "";
                }
            }
        }
        return A07;
    }

    public String A02() {
        if (this.A05.contains("whatsappNumber")) {
            return this.A04;
        }
        if (A08 == null) {
            synchronized (this) {
                if (A08 == null) {
                    A08 = "";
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
            if (obj instanceof WhatsAppNumberSharingTopSheetOpenParams) {
                WhatsAppNumberSharingTopSheetOpenParams whatsAppNumberSharingTopSheetOpenParams = (WhatsAppNumberSharingTopSheetOpenParams) obj;
                if (!C24750yX.areEqual(A00(), whatsAppNumberSharingTopSheetOpenParams.A00()) || !C24750yX.areEqual(this.A00, whatsAppNumberSharingTopSheetOpenParams.A00) || !C24750yX.areEqual(A01(), whatsAppNumberSharingTopSheetOpenParams.A01()) || !C24750yX.areEqual(this.A01, whatsAppNumberSharingTopSheetOpenParams.A01) || !C24750yX.areEqual(A02(), whatsAppNumberSharingTopSheetOpenParams.A02())) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(A02(), C2N6.A04(this.A01, C2N6.A04(A01(), C2N6.A04(this.A00, C2N6.A03(A00())))));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("WhatsAppNumberSharingTopSheetOpenParams{pageName=");
        sbA0k.append(A00());
        sbA0k.append(", pageProfileImageUri=");
        sbA0k.append(this.A00);
        sbA0k.append(AbstractC93724aA.A00(54));
        sbA0k.append(A01());
        sbA0k.append(AbstractC165597oP.A00(30));
        sbA0k.append(this.A01);
        sbA0k.append(", whatsappNumber=");
        return AbstractC165647oU.A0b(A02(), sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A02);
        C18P.A0w(parcel, this.A00, i);
        C18P.A10(parcel, this.A03);
        ThreadKey threadKey = this.A01;
        if (threadKey == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            threadKey.writeToParcel(parcel, i);
        }
        C18P.A10(parcel, this.A04);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A05);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
