package com.facebook.inspiration.model.movableoverlay;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.inspiration.model.movableoverlay.common.InspirationOverlayPosition;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44813L6s;
import p000X.AbstractC44814L6t;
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
import p000X.C54145QqH;
import p000X.ECG;
import p000X.ECJ;
import p000X.EnumC39391nP;
import p000X.EnumC52224Pgn;
import p000X.Pj8;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class InspirationOverlayChannelMessageInfo implements Parcelable {
    public static volatile InspirationOverlayPosition A06;
    public static final Parcelable.Creator CREATOR = new C54145QqH(44);
    public EnumC52224Pgn A00;
    public Pj8 A01;
    public InspirationOverlayPosition A02;
    public String A03;
    public String A04;
    public Set A05;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001d A[Catch: Exception -> 0x0088, TryCatch #0 {Exception -> 0x0088, blocks: (B:3:0x000a, B:5:0x0012, B:6:0x001a, B:7:0x001d, B:11:0x0029, B:13:0x0031, B:14:0x003b, B:16:0x0044, B:17:0x004f, B:19:0x0057, B:20:0x0060, B:22:0x0068, B:23:0x0071, B:25:0x0077, B:8:0x0020), top: B:31:0x000a }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            Pj8 pj8 = null;
            EnumC52224Pgn enumC52224Pgn = null;
            InspirationOverlayPosition inspirationOverlayPositionA0M = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            String strA04 = "";
            String strA042 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -1690722221:
                                if (!strA1q.equals("message_id")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "messageId");
                                    break;
                                }
                            case -1562235024:
                                if (strA1q.equals("thread_id")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA042, "threadId");
                                    break;
                                }
                                break;
                            case -1286065038:
                                if (strA1q.equals("message_type")) {
                                    enumC52224Pgn = (EnumC52224Pgn) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC52224Pgn.class);
                                    break;
                                }
                                break;
                            case -799136893:
                                if (strA1q.equals("entry_point")) {
                                    pj8 = (Pj8) AbstractC39481nm.A03(abstractC78133k5, c4mv, Pj8.class);
                                    break;
                                }
                                break;
                            case -561815496:
                                if (AbstractC44813L6s.A1R(strA1q)) {
                                    inspirationOverlayPositionA0M = AbstractC44814L6t.A0M(abstractC78133k5, c4mv);
                                    hashSetA0x = AbstractC44815L6u.A0p(inspirationOverlayPositionA0M, "overlayPosition", hashSetA0x);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationOverlayChannelMessageInfo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationOverlayChannelMessageInfo(enumC52224Pgn, pj8, inspirationOverlayPositionA0M, strA04, strA042, hashSetA0x);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationOverlayChannelMessageInfo inspirationOverlayChannelMessageInfo = (InspirationOverlayChannelMessageInfo) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationOverlayChannelMessageInfo.A01, "entry_point");
            AbstractC39481nm.A0E(c4mk, "message_id", inspirationOverlayChannelMessageInfo.A03);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationOverlayChannelMessageInfo.A00, "message_type");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationOverlayChannelMessageInfo.A00(), "overlay_position");
            AbstractC39481nm.A0E(c4mk, "thread_id", inspirationOverlayChannelMessageInfo.A04);
            c4mk.A0j();
        }
    }

    public InspirationOverlayChannelMessageInfo(EnumC52224Pgn enumC52224Pgn, Pj8 pj8, InspirationOverlayPosition inspirationOverlayPosition, String str, String str2, Set set) {
        this.A01 = pj8;
        C2N6.A07(str, "messageId");
        this.A03 = str;
        this.A00 = enumC52224Pgn;
        this.A02 = inspirationOverlayPosition;
        C2N6.A07(str2, "threadId");
        this.A04 = str2;
        this.A05 = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public InspirationOverlayPosition A00() {
        if (AbstractC44813L6s.A1S(this.A05)) {
            return this.A02;
        }
        if (A06 == null) {
            synchronized (this) {
                if (A06 == null) {
                    A06 = AbstractC44814L6t.A0L();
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
            if (obj instanceof InspirationOverlayChannelMessageInfo) {
                InspirationOverlayChannelMessageInfo inspirationOverlayChannelMessageInfo = (InspirationOverlayChannelMessageInfo) obj;
                if (this.A01 != inspirationOverlayChannelMessageInfo.A01 || !C24750yX.areEqual(this.A03, inspirationOverlayChannelMessageInfo.A03) || this.A00 != inspirationOverlayChannelMessageInfo.A00 || !C24750yX.areEqual(A00(), inspirationOverlayChannelMessageInfo.A00()) || !C24750yX.areEqual(this.A04, inspirationOverlayChannelMessageInfo.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A04, C2N6.A04(A00(), (C2N6.A04(this.A03, AbstractC165647oU.A08(this.A01) + 31) * 31) + ECJ.A01(this.A00)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0x(parcel, this.A01);
        parcel.writeString(this.A03);
        C18P.A0x(parcel, this.A00);
        AbstractC44815L6u.A0y(parcel, this.A02, i);
        parcel.writeString(this.A04);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A05);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
