package com.facebook.inspiration.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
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
import p000X.C53702QYd;
import p000X.C54145QqH;
import p000X.EnumC39391nP;
import p000X.PhA;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationVideoTemplateVideoTransition implements Parcelable {
    public static volatile InspirationVideoTemplateTransitionContext A07;
    public static final Parcelable.Creator CREATOR = C54145QqH.A04(1);
    public int A00;
    public int A01;
    public InspirationVideoTemplateTransitionContext A02;
    public ImmutableList A03;
    public String A04;
    public String A05;
    public Set A06;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0021 A[Catch: Exception -> 0x009b, TryCatch #0 {Exception -> 0x009b, blocks: (B:3:0x000e, B:5:0x0016, B:6:0x001e, B:7:0x0021, B:11:0x002d, B:13:0x0036, B:14:0x0046, B:16:0x004e, B:17:0x0053, B:19:0x005b, B:20:0x0067, B:22:0x006f, B:23:0x0074, B:25:0x007d, B:26:0x0088, B:28:0x0090, B:8:0x0024), top: B:34:0x000e }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            int iA1y = 0;
            String strA04 = null;
            int iA1y2 = 0;
            InspirationVideoTemplateTransitionContext inspirationVideoTemplateTransitionContext = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            ImmutableList immutableListM410of = ImmutableList.m410of();
            String strA042 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -896505829:
                                if (!strA0q.equals(Property.SYMBOL_Z_ORDER_SOURCE)) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                            case -895907771:
                                if (strA0q.equals("transition_id")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA042, "transitionId");
                                    break;
                                }
                                break;
                            case -478065615:
                                if (strA0q.equals("duration_ms")) {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 23286762:
                                if (strA0q.equals("iglu_effects")) {
                                    immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, InspirationVideoTemplateVideoIGLUEffect.class);
                                    C2N6.A07(immutableListM410of, "igluEffects");
                                    break;
                                }
                                break;
                            case 1106770299:
                                if (strA0q.equals("start_time_ms")) {
                                    iA1y2 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 1367221445:
                                if (strA0q.equals("transition_context")) {
                                    inspirationVideoTemplateTransitionContext = (InspirationVideoTemplateTransitionContext) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationVideoTemplateTransitionContext.class);
                                    hashSetA0x = AbstractC44815L6u.A0p(inspirationVideoTemplateTransitionContext, "transitionContext", hashSetA0x);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationVideoTemplateVideoTransition.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationVideoTemplateVideoTransition(inspirationVideoTemplateTransitionContext, immutableListM410of, strA04, strA042, hashSetA0x, iA1y, iA1y2);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationVideoTemplateVideoTransition inspirationVideoTemplateVideoTransition = (InspirationVideoTemplateVideoTransition) obj;
            c4mk.A0m();
            int i = inspirationVideoTemplateVideoTransition.A00;
            c4mk.A16("duration_ms");
            c4mk.A0q(i);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "iglu_effects", inspirationVideoTemplateVideoTransition.A03);
            AbstractC39481nm.A0E(c4mk, Property.SYMBOL_Z_ORDER_SOURCE, inspirationVideoTemplateVideoTransition.A04);
            int i2 = inspirationVideoTemplateVideoTransition.A01;
            c4mk.A16("start_time_ms");
            c4mk.A0q(i2);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationVideoTemplateVideoTransition.A00(), "transition_context");
            AbstractC39481nm.A0E(c4mk, "transition_id", inspirationVideoTemplateVideoTransition.A05);
            c4mk.A0j();
        }
    }

    public InspirationVideoTemplateVideoTransition(InspirationVideoTemplateTransitionContext inspirationVideoTemplateTransitionContext, ImmutableList immutableList, String str, String str2, Set set, int i, int i2) {
        this.A00 = i;
        C2N6.A07(immutableList, "igluEffects");
        this.A03 = immutableList;
        this.A04 = str;
        this.A01 = i2;
        this.A02 = inspirationVideoTemplateTransitionContext;
        C2N6.A07(str2, "transitionId");
        this.A05 = str2;
        this.A06 = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public InspirationVideoTemplateTransitionContext A00() {
        if (this.A06.contains("transitionContext")) {
            return this.A02;
        }
        if (A07 == null) {
            synchronized (this) {
                if (A07 == null) {
                    C53702QYd c53702QYd = new C53702QYd();
                    c53702QYd.A00(PhA.IN_BETWEEN);
                    A07 = new InspirationVideoTemplateTransitionContext(c53702QYd);
                }
            }
        }
        return A07;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationVideoTemplateVideoTransition) {
                InspirationVideoTemplateVideoTransition inspirationVideoTemplateVideoTransition = (InspirationVideoTemplateVideoTransition) obj;
                if (this.A00 != inspirationVideoTemplateVideoTransition.A00 || !C24750yX.areEqual(this.A03, inspirationVideoTemplateVideoTransition.A03) || !C24750yX.areEqual(this.A04, inspirationVideoTemplateVideoTransition.A04) || this.A01 != inspirationVideoTemplateVideoTransition.A01 || !C24750yX.areEqual(A00(), inspirationVideoTemplateVideoTransition.A00()) || !C24750yX.areEqual(this.A05, inspirationVideoTemplateVideoTransition.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A05, C2N6.A04(A00(), (C2N6.A04(this.A04, C2N6.A04(this.A03, this.A00 + 31)) * 31) + this.A01));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A03);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((InspirationVideoTemplateVideoIGLUEffect) c4ggA0a.next(), i);
        }
        C18P.A10(parcel, this.A04);
        parcel.writeInt(this.A01);
        C18P.A0w(parcel, this.A02, i);
        parcel.writeString(this.A05);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A06);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
