package com.facebook.messaging.highlightstab.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.List;
import kotlinx.serialization.Serializable;
import p000X.AbstractC22359AkK;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0JW;
import p000X.C0K4;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2WP;
import p000X.C47R;
import p000X.ECH;
import p000X.ELt;
import p000X.HHC;
import p000X.HHD;
import p000X.HHE;
import p000X.HHF;
import p000X.HHG;
import p000X.HHH;
import p000X.HHI;
import p000X.HHJ;

@Serializable
/* loaded from: classes7.dex */
public final class HighlightsFeedContent extends C0JW implements Parcelable {
    public static final C47R[] A0t;
    public int A00;
    public int A01;
    public Boolean A02;
    public Boolean A03;
    public Double A04;
    public Integer A05;
    public Integer A06;
    public Integer A07;
    public Integer A08;
    public Integer A09;
    public Integer A0A;
    public Integer A0B;
    public Long A0C;
    public Long A0D;
    public Long A0E;
    public Long A0F;
    public Long A0G;
    public Long A0H;
    public Long A0I;
    public Long A0J;
    public Long A0K;
    public Long A0L;
    public String A0M;
    public String A0N;
    public String A0O;
    public String A0P;
    public String A0Q;
    public String A0R;
    public String A0S;
    public String A0T;
    public String A0U;
    public String A0V;
    public String A0W;
    public String A0X;
    public String A0Y;
    public String A0Z;
    public String A0a;
    public String A0b;
    public String A0c;
    public String A0d;
    public String A0e;
    public String A0f;
    public List A0g;
    public List A0h;
    public List A0i;
    public List A0j;
    public List A0k;
    public List A0l;
    public List A0m;
    public List A0n;
    public C0K4 A0o;
    public C0K4 A0p;
    public C0K4 A0q;
    public boolean A0r;
    public boolean A0s;
    public static final Companion Companion = new Companion();
    public static final Parcelable.Creator CREATOR = ELt.A00(43);

    public final class Companion {
        public final C47R serializer() {
            return HHE.A00;
        }
    }

    static {
        C47R[] c47rArr = new C47R[52];
        boolean zA1X = C18O.A1X(new C47R[]{null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null}, c47rArr);
        C2WP c2wp = new C2WP(HHI.A00);
        C2WP c2wp2 = new C2WP(HHJ.A00);
        C2WP c2wp3 = new C2WP(HHG.A00);
        HHC hhc = HHC.A00;
        ECH.A1Y(new C47R[]{null, c2wp, c2wp2, c2wp3, new C2WP(hhc), new C2WP(hhc), new C2WP(HHH.A00), new C2WP(HHF.A00), new C2WP(HHD.A00), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null}, zA1X ? 1 : 0, c47rArr);
        A0t = c47rArr;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof HighlightsFeedContent) {
                HighlightsFeedContent highlightsFeedContent = (HighlightsFeedContent) obj;
                if (!C24750yX.areEqual(this.A0O, highlightsFeedContent.A0O) || !C24750yX.areEqual(this.A0Y, highlightsFeedContent.A0Y) || this.A01 != highlightsFeedContent.A01 || !C24750yX.areEqual(this.A0d, highlightsFeedContent.A0d) || !C24750yX.areEqual(this.A0U, highlightsFeedContent.A0U) || !C24750yX.areEqual(this.A0P, highlightsFeedContent.A0P) || !C24750yX.areEqual(this.A0L, highlightsFeedContent.A0L) || !C24750yX.areEqual(this.A0f, highlightsFeedContent.A0f) || !C24750yX.areEqual(this.A0N, highlightsFeedContent.A0N) || !C24750yX.areEqual(this.A0c, highlightsFeedContent.A0c) || !C24750yX.areEqual(this.A0F, highlightsFeedContent.A0F) || !C24750yX.areEqual(this.A06, highlightsFeedContent.A06) || !C24750yX.areEqual(this.A05, highlightsFeedContent.A05) || !C24750yX.areEqual(this.A0H, highlightsFeedContent.A0H) || !C24750yX.areEqual(this.A0G, highlightsFeedContent.A0G) || !C24750yX.areEqual(this.A0M, highlightsFeedContent.A0M) || !C24750yX.areEqual(this.A07, highlightsFeedContent.A07) || !C24750yX.areEqual(this.A09, highlightsFeedContent.A09) || !C24750yX.areEqual(this.A08, highlightsFeedContent.A08) || !C24750yX.areEqual(this.A0V, highlightsFeedContent.A0V) || !C24750yX.areEqual(this.A0T, highlightsFeedContent.A0T) || !C24750yX.areEqual(this.A0W, highlightsFeedContent.A0W) || !C24750yX.areEqual(this.A0I, highlightsFeedContent.A0I) || !C24750yX.areEqual(this.A0S, highlightsFeedContent.A0S) || !C24750yX.areEqual(this.A03, highlightsFeedContent.A03) || !C24750yX.areEqual(this.A0Z, highlightsFeedContent.A0Z) || !C24750yX.areEqual(this.A0a, highlightsFeedContent.A0a) || !C24750yX.areEqual(this.A04, highlightsFeedContent.A04) || !C24750yX.areEqual(this.A0m, highlightsFeedContent.A0m) || !C24750yX.areEqual(this.A0n, highlightsFeedContent.A0n) || !C24750yX.areEqual(this.A0j, highlightsFeedContent.A0j) || !C24750yX.areEqual(this.A0g, highlightsFeedContent.A0g) || !C24750yX.areEqual(this.A0l, highlightsFeedContent.A0l) || !C24750yX.areEqual(this.A0k, highlightsFeedContent.A0k) || !C24750yX.areEqual(this.A0h, highlightsFeedContent.A0h) || !C24750yX.areEqual(this.A0i, highlightsFeedContent.A0i) || !C24750yX.areEqual(this.A0J, highlightsFeedContent.A0J) || !C24750yX.areEqual(this.A0Q, highlightsFeedContent.A0Q) || !C24750yX.areEqual(this.A02, highlightsFeedContent.A02) || !C24750yX.areEqual(this.A0B, highlightsFeedContent.A0B) || !C24750yX.areEqual(this.A0E, highlightsFeedContent.A0E) || !C24750yX.areEqual(this.A0K, highlightsFeedContent.A0K) || !C24750yX.areEqual(this.A0A, highlightsFeedContent.A0A) || !C24750yX.areEqual(this.A0b, highlightsFeedContent.A0b) || this.A00 != highlightsFeedContent.A00 || !C24750yX.areEqual(this.A0C, highlightsFeedContent.A0C) || !C24750yX.areEqual(this.A0R, highlightsFeedContent.A0R) || !C24750yX.areEqual(this.A0e, highlightsFeedContent.A0e) || !C24750yX.areEqual(this.A0D, highlightsFeedContent.A0D) || !C24750yX.areEqual(this.A0X, highlightsFeedContent.A0X) || this.A0r != highlightsFeedContent.A0r || this.A0s != highlightsFeedContent.A0s) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC56782gY.A01((((((((((((((((((((((((((((AnonymousClass002.A03(this.A0i, AnonymousClass002.A03(this.A0h, AnonymousClass002.A03(this.A0k, AnonymousClass002.A03(this.A0l, AnonymousClass002.A03(this.A0g, AnonymousClass002.A03(this.A0j, AnonymousClass002.A03(this.A0n, AnonymousClass002.A03(this.A0m, (((((((((((((((((((((((((((((((((((((((((((((((((((AnonymousClass001.A04(this.A0Y, AbstractC93734aB.A03(this.A0O)) + this.A01) * 31) + C18P.A05(this.A0d)) * 31) + C18P.A05(this.A0U)) * 31) + C18P.A05(this.A0P)) * 31) + AnonymousClass001.A00(this.A0L)) * 31) + C18P.A05(this.A0f)) * 31) + C18P.A05(this.A0N)) * 31) + C18P.A05(this.A0c)) * 31) + AnonymousClass001.A00(this.A0F)) * 31) + AnonymousClass001.A00(this.A06)) * 31) + AnonymousClass001.A00(this.A05)) * 31) + AnonymousClass001.A00(this.A0H)) * 31) + AnonymousClass001.A00(this.A0G)) * 31) + C18P.A05(this.A0M)) * 31) + AnonymousClass001.A00(this.A07)) * 31) + AnonymousClass001.A00(this.A09)) * 31) + AnonymousClass001.A00(this.A08)) * 31) + C18P.A05(this.A0V)) * 31) + C18P.A05(this.A0T)) * 31) + C18P.A05(this.A0W)) * 31) + AnonymousClass001.A00(this.A0I)) * 31) + C18P.A05(this.A0S)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + C18P.A05(this.A0Z)) * 31) + C18P.A05(this.A0a)) * 31) + AnonymousClass001.A00(this.A04)) * 31)))))))) + AnonymousClass001.A00(this.A0J)) * 31) + C18P.A05(this.A0Q)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A0B)) * 31) + AnonymousClass001.A00(this.A0E)) * 31) + AnonymousClass001.A00(this.A0K)) * 31) + AnonymousClass001.A00(this.A0A)) * 31) + C18P.A05(this.A0b)) * 31) + this.A00) * 31) + AnonymousClass001.A00(this.A0C)) * 31) + C18P.A05(this.A0R)) * 31) + C18P.A05(this.A0e)) * 31) + AnonymousClass001.A00(this.A0D)) * 31) + AbstractC93734aB.A04(this.A0X)) * 31, this.A0r) + AbstractC56782gY.A02(this.A0s);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A0O);
        parcel.writeString(this.A0Y);
        parcel.writeInt(this.A01);
        parcel.writeString(this.A0d);
        parcel.writeString(this.A0U);
        parcel.writeString(this.A0P);
        C18P.A0z(parcel, this.A0L);
        parcel.writeString(this.A0f);
        parcel.writeString(this.A0N);
        parcel.writeString(this.A0c);
        C18P.A0z(parcel, this.A0F);
        C18P.A0y(parcel, this.A06);
        C18P.A0y(parcel, this.A05);
        C18P.A0z(parcel, this.A0H);
        C18P.A0z(parcel, this.A0G);
        parcel.writeString(this.A0M);
        C18P.A0y(parcel, this.A07);
        C18P.A0y(parcel, this.A09);
        C18P.A0y(parcel, this.A08);
        parcel.writeString(this.A0V);
        parcel.writeString(this.A0T);
        parcel.writeString(this.A0W);
        C18P.A0z(parcel, this.A0I);
        parcel.writeString(this.A0S);
        AbstractC93764aE.A0o(parcel, this.A03);
        parcel.writeString(this.A0Z);
        parcel.writeString(this.A0a);
        Double d = this.A04;
        if (d == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeDouble(d.doubleValue());
        }
        Iterator itA12 = AbstractC22359AkK.A12(parcel, this.A0m);
        while (itA12.hasNext()) {
            ((HighlightsReactionContent) itA12.next()).writeToParcel(parcel, i);
        }
        Iterator itA122 = AbstractC22359AkK.A12(parcel, this.A0n);
        while (itA122.hasNext()) {
            ((HighlightsReplyMessageContent) itA122.next()).writeToParcel(parcel, i);
        }
        Iterator itA123 = AbstractC22359AkK.A12(parcel, this.A0j);
        while (itA123.hasNext()) {
            ((HighlightsImmersiveMessageContent) itA123.next()).writeToParcel(parcel, i);
        }
        Iterator itA124 = AbstractC22359AkK.A12(parcel, this.A0g);
        while (itA124.hasNext()) {
            ((HighlightsAttachmentContent) itA124.next()).writeToParcel(parcel, i);
        }
        Iterator itA125 = AbstractC22359AkK.A12(parcel, this.A0l);
        while (itA125.hasNext()) {
            ((HighlightsAttachmentContent) itA125.next()).writeToParcel(parcel, i);
        }
        Iterator itA126 = AbstractC22359AkK.A12(parcel, this.A0k);
        while (itA126.hasNext()) {
            ((HighlightsMemberContent) itA126.next()).writeToParcel(parcel, i);
        }
        Iterator itA127 = AbstractC22359AkK.A12(parcel, this.A0h);
        while (itA127.hasNext()) {
            ((HighlightsGenAiContent) itA127.next()).writeToParcel(parcel, i);
        }
        Iterator itA128 = AbstractC22359AkK.A12(parcel, this.A0i);
        while (itA128.hasNext()) {
            ((HighlightsEventContent) itA128.next()).writeToParcel(parcel, i);
        }
        C18P.A0z(parcel, this.A0J);
        parcel.writeString(this.A0Q);
        AbstractC93764aE.A0o(parcel, this.A02);
        C18P.A0y(parcel, this.A0B);
        C18P.A0z(parcel, this.A0E);
        C18P.A0z(parcel, this.A0K);
        C18P.A0y(parcel, this.A0A);
        parcel.writeString(this.A0b);
        parcel.writeInt(this.A00);
        C18P.A0z(parcel, this.A0C);
        parcel.writeString(this.A0R);
        parcel.writeString(this.A0e);
        C18P.A0z(parcel, this.A0D);
        parcel.writeString(this.A0X);
        parcel.writeInt(this.A0r ? 1 : 0);
        parcel.writeInt(this.A0s ? 1 : 0);
    }
}
