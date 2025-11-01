package com.facebook.inspiration.model.movableoverlay;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.photos.creativeediting.model.rect.PersistableRect;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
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
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54145QqH;
import p000X.ECG;
import p000X.EnumC39391nP;
import p000X.PhX;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes9.dex */
public final class InspirationTextMention implements Parcelable {
    public static volatile PhX A08;
    public static final Parcelable.Creator CREATOR = new C54145QqH(79);
    public PhX A00;
    public ImmutableList A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public Set A07;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:48:0x0022 A[Catch: Exception -> 0x00aa, TryCatch #0 {Exception -> 0x00aa, blocks: (B:44:0x000f, B:46:0x0017, B:47:0x001f, B:48:0x0022, B:52:0x002e, B:54:0x0036, B:55:0x003b, B:57:0x0043, B:58:0x004d, B:60:0x0055, B:61:0x005a, B:63:0x0063, B:64:0x006e, B:66:0x0076, B:67:0x007b, B:69:0x0083, B:70:0x008d, B:72:0x0095, B:49:0x0025), top: B:78:0x000f }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            String strA042 = null;
            String strA043 = null;
            PhX phX = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            ImmutableList immutableListM410of = ImmutableList.m410of();
            String strA044 = "";
            String strA045 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -2030994180:
                                if (!strA1q.equals("sticker_type")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    phX = (PhX) AbstractC39481nm.A03(abstractC78133k5, c4mv, PhX.class);
                                    hashSetA0x = AbstractC44815L6u.A0p(phX, "stickerType", hashSetA0x);
                                    break;
                                }
                            case -1383205195:
                                if (strA1q.equals("bounds")) {
                                    immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, PersistableRect.class);
                                    C2N6.A07(immutableListM410of, "bounds");
                                    break;
                                }
                                break;
                            case -877823861:
                                if (strA1q.equals("image_url")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -151588877:
                                if (strA1q.equals("tag_f_b_i_d")) {
                                    strA045 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA045, "tagFBID");
                                    break;
                                }
                                break;
                            case 3373707:
                                if (strA1q.equals("name")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1521602940:
                                if (strA1q.equals("highlighting_name")) {
                                    strA044 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA044, "highlightingName");
                                    break;
                                }
                                break;
                            case 1565793390:
                                if (strA1q.equals("short_name")) {
                                    strA043 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationTextMention.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationTextMention(phX, immutableListM410of, strA044, strA04, strA042, strA043, strA045, hashSetA0x);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationTextMention inspirationTextMention = (InspirationTextMention) obj;
            c4mk.A0m();
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "bounds", inspirationTextMention.A01);
            AbstractC39481nm.A0E(c4mk, "highlighting_name", inspirationTextMention.A02);
            AbstractC39481nm.A0E(c4mk, "image_url", inspirationTextMention.A03);
            AbstractC39481nm.A0E(c4mk, "name", inspirationTextMention.A04);
            AbstractC39481nm.A0E(c4mk, "short_name", inspirationTextMention.A05);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationTextMention.A00(), "sticker_type");
            AbstractC39481nm.A0E(c4mk, "tag_f_b_i_d", inspirationTextMention.A06);
            c4mk.A0j();
        }
    }

    public InspirationTextMention(PhX phX, ImmutableList immutableList, String str, String str2, String str3, String str4, String str5, Set set) {
        C2N6.A07(immutableList, "bounds");
        this.A01 = immutableList;
        C2N6.A07(str, "highlightingName");
        this.A02 = str;
        this.A03 = str2;
        this.A04 = str3;
        this.A05 = str4;
        this.A00 = phX;
        C2N6.A07(str5, "tagFBID");
        this.A06 = str5;
        this.A07 = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public PhX A00() {
        if (this.A07.contains("stickerType")) {
            return this.A00;
        }
        if (A08 == null) {
            synchronized (this) {
                if (A08 == null) {
                    A08 = PhX.A17;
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
            if (obj instanceof InspirationTextMention) {
                InspirationTextMention inspirationTextMention = (InspirationTextMention) obj;
                if (!C24750yX.areEqual(this.A01, inspirationTextMention.A01) || !C24750yX.areEqual(this.A02, inspirationTextMention.A02) || !C24750yX.areEqual(this.A03, inspirationTextMention.A03) || !C24750yX.areEqual(this.A04, inspirationTextMention.A04) || !C24750yX.areEqual(this.A05, inspirationTextMention.A05) || A00() != inspirationTextMention.A00() || !C24750yX.areEqual(this.A06, inspirationTextMention.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A06, (C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A03(this.A01))))) * 31) + AbstractC165647oU.A08(A00()));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C4GG c4ggA0a = C18P.A0a(parcel, this.A01);
        while (c4ggA0a.hasNext()) {
            ((PersistableRect) c4ggA0a.next()).writeToParcel(parcel, i);
        }
        parcel.writeString(this.A02);
        C18P.A10(parcel, this.A03);
        C18P.A10(parcel, this.A04);
        C18P.A10(parcel, this.A05);
        C18P.A0x(parcel, this.A00);
        parcel.writeString(this.A06);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A07);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
