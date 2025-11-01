package com.facebook.inspiration.model;

import android.os.Parcel;
import android.os.Parcelable;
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
import p000X.AbstractC44810L6p;
import p000X.AbstractC44815L6u;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54144QqG;
import p000X.ECJ;
import p000X.EnumC39391nP;
import p000X.EnumC52256PjB;
import p000X.Pfm;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationPostAction implements Parcelable {
    public static volatile EnumC52256PjB A09;
    public static volatile Pfm A0A;
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(76);
    public EnumC52256PjB A00;
    public Pfm A01;
    public Set A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:51:0x001f A[Catch: Exception -> 0x00a9, TryCatch #0 {Exception -> 0x00a9, blocks: (B:47:0x000c, B:49:0x0014, B:50:0x001c, B:51:0x001f, B:55:0x002b, B:57:0x0033, B:58:0x0038, B:60:0x0040, B:61:0x0045, B:63:0x004d, B:64:0x0052, B:66:0x005a, B:67:0x0067, B:69:0x006f, B:70:0x0074, B:72:0x007c, B:73:0x0089, B:75:0x0091, B:76:0x0096, B:78:0x009e, B:52:0x0022), top: B:84:0x000c }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            Pfm pfm = null;
            EnumC52256PjB enumC52256PjB = null;
            boolean zA1S = false;
            boolean zA1S2 = false;
            boolean zA1S3 = false;
            boolean zA1S4 = false;
            boolean zA1S5 = false;
            boolean zA1S6 = false;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1995111224:
                                if (!strA0q.equals("should_finish_call_site_after_posting")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    zA1S3 = abstractC78133k5.A1S();
                                    break;
                                }
                            case -1823185856:
                                if (strA0q.equals("should_defer_privacy_setting")) {
                                    zA1S2 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1652788405:
                                if (strA0q.equals("should_skip_share_sheet")) {
                                    zA1S5 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1422950858:
                                if (strA0q.equals("action")) {
                                    pfm = (Pfm) AbstractC39481nm.A03(abstractC78133k5, c4mv, Pfm.class);
                                    hashSetA0x = AbstractC44815L6u.A0p(pfm, "action", hashSetA0x);
                                    break;
                                }
                                break;
                            case -990468793:
                                if (strA0q.equals("should_post_from_camera")) {
                                    zA1S4 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -934964668:
                                if (strA0q.equals("reason")) {
                                    enumC52256PjB = (EnumC52256PjB) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC52256PjB.class);
                                    hashSetA0x = AbstractC44815L6u.A0p(enumC52256PjB, "reason", hashSetA0x);
                                    break;
                                }
                                break;
                            case 1136065199:
                                if (strA0q.equals("should_use_bottom_share_sheet")) {
                                    zA1S6 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1196218381:
                                if (strA0q.equals("should_auto_trim_and_auto_zoom_crop")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationPostAction.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationPostAction(enumC52256PjB, pfm, hashSetA0x, zA1S, zA1S2, zA1S3, zA1S4, zA1S5, zA1S6);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationPostAction inspirationPostAction = (InspirationPostAction) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationPostAction.A01(), "action");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationPostAction.A00(), "reason");
            boolean z = inspirationPostAction.A03;
            c4mk.A16("should_auto_trim_and_auto_zoom_crop");
            c4mk.A1D(z);
            boolean z2 = inspirationPostAction.A04;
            c4mk.A16("should_defer_privacy_setting");
            c4mk.A1D(z2);
            boolean z3 = inspirationPostAction.A05;
            c4mk.A16("should_finish_call_site_after_posting");
            c4mk.A1D(z3);
            boolean z4 = inspirationPostAction.A06;
            c4mk.A16("should_post_from_camera");
            c4mk.A1D(z4);
            boolean z5 = inspirationPostAction.A07;
            c4mk.A16("should_skip_share_sheet");
            c4mk.A1D(z5);
            AbstractC50866Og1.A1I(c4mk, "should_use_bottom_share_sheet", inspirationPostAction.A08);
        }
    }

    public InspirationPostAction(EnumC52256PjB enumC52256PjB, Pfm pfm, Set set, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.A01 = pfm;
        this.A00 = enumC52256PjB;
        this.A03 = z;
        this.A04 = z2;
        this.A05 = z3;
        this.A06 = z4;
        this.A07 = z5;
        this.A08 = z6;
        this.A02 = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public EnumC52256PjB A00() {
        if (this.A02.contains("reason")) {
            return this.A00;
        }
        if (A09 == null) {
            synchronized (this) {
                if (A09 == null) {
                    A09 = EnumC52256PjB.A02;
                }
            }
        }
        return A09;
    }

    public Pfm A01() {
        if (this.A02.contains("action")) {
            return this.A01;
        }
        if (A0A == null) {
            synchronized (this) {
                if (A0A == null) {
                    A0A = Pfm.A09;
                }
            }
        }
        return A0A;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationPostAction) {
                InspirationPostAction inspirationPostAction = (InspirationPostAction) obj;
                if (A01() != inspirationPostAction.A01() || A00() != inspirationPostAction.A00() || this.A03 != inspirationPostAction.A03 || this.A04 != inspirationPostAction.A04 || this.A05 != inspirationPostAction.A05 || this.A06 != inspirationPostAction.A06 || this.A07 != inspirationPostAction.A07 || this.A08 != inspirationPostAction.A08) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(((AbstractC165647oU.A08(A01()) + 31) * 31) + ECJ.A01(A00()), this.A03), this.A04), this.A05), this.A06), this.A07), this.A08);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("InspirationPostAction{action=");
        sbA0k.append(A01());
        sbA0k.append(", reason=");
        sbA0k.append(A00());
        sbA0k.append(", shouldAutoTrimAndAutoZoomCrop=");
        sbA0k.append(this.A03);
        sbA0k.append(", shouldDeferPrivacySetting=");
        sbA0k.append(this.A04);
        sbA0k.append(", shouldFinishCallSiteAfterPosting=");
        sbA0k.append(this.A05);
        sbA0k.append(", shouldPostFromCamera=");
        sbA0k.append(this.A06);
        sbA0k.append(", shouldSkipShareSheet=");
        sbA0k.append(this.A07);
        sbA0k.append(", shouldUseBottomShareSheet=");
        return AbstractC165647oU.A0c(sbA0k, this.A08);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0x(parcel, this.A01);
        C18P.A0x(parcel, this.A00);
        parcel.writeInt(this.A03 ? 1 : 0);
        parcel.writeInt(this.A04 ? 1 : 0);
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeInt(this.A06 ? 1 : 0);
        parcel.writeInt(this.A07 ? 1 : 0);
        parcel.writeInt(this.A08 ? 1 : 0);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A02);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
