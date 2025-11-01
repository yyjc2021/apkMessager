package com.facebook.stories.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44815L6u;
import p000X.AbstractC50865Og0;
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
import p000X.C51248OoS;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class StoryBackgroundInfo implements Parcelable {
    public static volatile String A04;
    public static final Parcelable.Creator CREATOR = C51248OoS.A00(42);
    public ImmutableList A00;
    public String A01;
    public String A02;
    public Set A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:24:0x0060 A[Catch: Exception -> 0x007e, TRY_LEAVE, TryCatch #0 {Exception -> 0x007e, blocks: (B:3:0x000a, B:5:0x0012, B:18:0x004b, B:20:0x0053, B:24:0x0060, B:12:0x002a, B:14:0x0032, B:15:0x003b, B:17:0x0043, B:21:0x0057), top: B:30:0x000a }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA04 = null;
            String strA042 = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            ImmutableList immutableListM410of = ImmutableList.m410of();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -1354842768) {
                            if (iHashCode != -962590849) {
                                if (iHashCode == -507058317 && strA0q.equals("font_color")) {
                                    strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA0q.equals("direction")) {
                                strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                hashSetA0x = AbstractC44815L6u.A0p(strA04, "direction", hashSetA0x);
                            }
                        } else if (strA0q.equals("colors")) {
                            immutableListM410of = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                            C2N6.A07(immutableListM410of, "colors");
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, StoryBackgroundInfo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            StoryBackgroundInfo storyBackgroundInfo = new StoryBackgroundInfo();
            C2N6.A07(immutableListM410of, "colors");
            storyBackgroundInfo.A00 = immutableListM410of;
            storyBackgroundInfo.A01 = strA04;
            storyBackgroundInfo.A02 = strA042;
            storyBackgroundInfo.A03 = Collections.unmodifiableSet(hashSetA0x);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return storyBackgroundInfo;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            StoryBackgroundInfo storyBackgroundInfo = (StoryBackgroundInfo) obj;
            c4mk.A0m();
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "colors", storyBackgroundInfo.A00);
            AbstractC39481nm.A0E(c4mk, "direction", storyBackgroundInfo.A00());
            AbstractC39481nm.A0E(c4mk, "font_color", storyBackgroundInfo.A02);
            c4mk.A0j();
        }
    }

    public String A00() {
        if (this.A03.contains("direction")) {
            return this.A01;
        }
        if (A04 == null) {
            synchronized (this) {
                if (A04 == null) {
                    A04 = "TOP_BOTTOM";
                }
            }
        }
        return A04;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof StoryBackgroundInfo) {
                StoryBackgroundInfo storyBackgroundInfo = (StoryBackgroundInfo) obj;
                if (!C24750yX.areEqual(this.A00, storyBackgroundInfo.A00) || !C24750yX.areEqual(A00(), storyBackgroundInfo.A00()) || !C24750yX.areEqual(this.A02, storyBackgroundInfo.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(A00(), C2N6.A03(this.A00)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C4GG c4ggA0a = C18P.A0a(parcel, this.A00);
        while (c4ggA0a.hasNext()) {
            C18O.A0z(parcel, c4ggA0a);
        }
        C18P.A10(parcel, this.A01);
        C18P.A10(parcel, this.A02);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A03);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
