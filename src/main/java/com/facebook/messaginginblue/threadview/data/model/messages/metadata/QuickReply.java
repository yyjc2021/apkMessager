package com.facebook.messaginginblue.threadview.data.model.messages.metadata;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.proxygen.TraceFieldType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165637oT;
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44815L6u;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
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
import p000X.L8J;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class QuickReply implements Parcelable {
    public static volatile QuickReplyContentType A05;
    public static final Parcelable.Creator CREATOR = L8J.A00(9);
    public QuickReplyContentType A00;
    public String A01;
    public String A02;
    public String A03;
    public Set A04;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001b A[Catch: Exception -> 0x007e, TryCatch #0 {Exception -> 0x007e, blocks: (B:3:0x0008, B:5:0x0010, B:6:0x0018, B:7:0x001b, B:11:0x0027, B:13:0x002f, B:14:0x0034, B:16:0x003c, B:17:0x0041, B:19:0x004a, B:20:0x004f, B:22:0x0057, B:8:0x001e), top: B:28:0x0008 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            String strA042 = null;
            String strA043 = null;
            QuickReplyContentType quickReplyContentType = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -798298666:
                                if (!strA1q.equals("prompt_id")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -786701938:
                                if (strA1q.equals("payload")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 110371416:
                                if (strA1q.equals("title")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 831846208:
                                if (strA1q.equals(TraceFieldType.ContentType)) {
                                    quickReplyContentType = (QuickReplyContentType) AbstractC39481nm.A03(abstractC78133k5, c4mv, QuickReplyContentType.class);
                                    hashSetA0x = AbstractC44815L6u.A0p(quickReplyContentType, "type", hashSetA0x);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, QuickReply.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            QuickReply quickReply = new QuickReply();
            quickReply.A01 = strA04;
            quickReply.A02 = strA042;
            quickReply.A03 = strA043;
            quickReply.A00 = quickReplyContentType;
            quickReply.A04 = Collections.unmodifiableSet(hashSetA0x);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return quickReply;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            QuickReply quickReply = (QuickReply) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "payload", quickReply.A01);
            AbstractC39481nm.A0E(c4mk, "prompt_id", quickReply.A02);
            AbstractC39481nm.A0E(c4mk, "title", quickReply.A03);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, quickReply.A00(), TraceFieldType.ContentType);
            c4mk.A0j();
        }
    }

    public QuickReplyContentType A00() {
        if (this.A04.contains("type")) {
            return this.A00;
        }
        if (A05 == null) {
            synchronized (this) {
                if (A05 == null) {
                    A05 = QuickReplyContentType.A04;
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
            if (obj instanceof QuickReply) {
                QuickReply quickReply = (QuickReply) obj;
                if (!C24750yX.areEqual(this.A01, quickReply.A01) || !C24750yX.areEqual(this.A02, quickReply.A02) || !C24750yX.areEqual(this.A03, quickReply.A03) || A00() != quickReply.A00()) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A03(this.A01)));
        return (iA04 * 31) + AbstractC165647oU.A08(A00());
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("QuickReply{payload=");
        sbA0k.append(this.A01);
        sbA0k.append(", promptId=");
        sbA0k.append(this.A02);
        sbA0k.append(", title=");
        sbA0k.append(this.A03);
        sbA0k.append(", type=");
        return AbstractC165637oT.A0v(A00(), sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A01);
        C18P.A10(parcel, this.A02);
        C18P.A10(parcel, this.A03);
        C18P.A0x(parcel, this.A00);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A04);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
