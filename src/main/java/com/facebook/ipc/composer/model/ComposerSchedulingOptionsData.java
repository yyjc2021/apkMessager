package com.facebook.ipc.composer.model;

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
import p000X.AbstractC165647oU;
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
import p000X.C54143QqF;
import p000X.ECI;
import p000X.ECK;
import p000X.EnumC39391nP;
import p000X.PfC;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class ComposerSchedulingOptionsData implements Parcelable {
    public static volatile PfC A05;
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(1);
    public PfC A00;
    public ImmutableList A01;
    public Long A02;
    public Set A03;
    public boolean A04;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x001e A[Catch: Exception -> 0x008c, TryCatch #0 {Exception -> 0x008c, blocks: (B:3:0x000b, B:5:0x0013, B:6:0x001b, B:7:0x001e, B:11:0x002a, B:13:0x0032, B:14:0x0041, B:16:0x004a, B:17:0x004f, B:19:0x0057, B:20:0x0063, B:22:0x006b, B:8:0x0021), top: B:28:0x000b }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            boolean zA1S = false;
            PfC pfC = null;
            Long lA19 = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            ImmutableList immutableListM410of = ImmutableList.m410of();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1863833901:
                                if (!strA0q.equals("publish_mode")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    pfC = (PfC) AbstractC39481nm.A03(abstractC78133k5, c4mv, PfC.class);
                                    hashSetA0x = AbstractC44815L6u.A0p(pfC, "publishMode", hashSetA0x);
                                    break;
                                }
                            case 3560141:
                                if (strA0q.equals("time")) {
                                    lA19 = ECK.A19(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 1553848418:
                                if (strA0q.equals("recommended_times")) {
                                    immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, Long.class);
                                    C2N6.A07(immutableListM410of, "recommendedTimes");
                                    break;
                                }
                                break;
                            case 1812233007:
                                if (strA0q.equals("post_later_enabled")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerSchedulingOptionsData.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerSchedulingOptionsData composerSchedulingOptionsData = new ComposerSchedulingOptionsData();
            composerSchedulingOptionsData.A04 = zA1S;
            composerSchedulingOptionsData.A00 = pfC;
            C2N6.A07(immutableListM410of, "recommendedTimes");
            composerSchedulingOptionsData.A01 = immutableListM410of;
            composerSchedulingOptionsData.A02 = lA19;
            composerSchedulingOptionsData.A03 = Collections.unmodifiableSet(hashSetA0x);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerSchedulingOptionsData;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerSchedulingOptionsData composerSchedulingOptionsData = (ComposerSchedulingOptionsData) obj;
            c4mk.A0m();
            boolean z = composerSchedulingOptionsData.A04;
            c4mk.A16("post_later_enabled");
            c4mk.A1D(z);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, composerSchedulingOptionsData.A00(), "publish_mode");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "recommended_times", composerSchedulingOptionsData.A01);
            AbstractC39481nm.A0D(c4mk, composerSchedulingOptionsData.A02, "time");
            c4mk.A0j();
        }
    }

    public PfC A00() {
        if (this.A03.contains("publishMode")) {
            return this.A00;
        }
        if (A05 == null) {
            synchronized (this) {
                if (A05 == null) {
                    A05 = PfC.A02;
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
            if (obj instanceof ComposerSchedulingOptionsData) {
                ComposerSchedulingOptionsData composerSchedulingOptionsData = (ComposerSchedulingOptionsData) obj;
                if (this.A04 != composerSchedulingOptionsData.A04 || A00() != composerSchedulingOptionsData.A00() || !C24750yX.areEqual(this.A01, composerSchedulingOptionsData.A01) || !C24750yX.areEqual(this.A02, composerSchedulingOptionsData.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(this.A01, (C2N6.A05(this.A04) * 31) + AbstractC165647oU.A08(A00())));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A04 ? 1 : 0);
        C18P.A0x(parcel, this.A00);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A01);
        while (c4ggA0a.hasNext()) {
            parcel.writeLong(ECI.A07(c4ggA0a));
        }
        C18P.A0z(parcel, this.A02);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A03);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
