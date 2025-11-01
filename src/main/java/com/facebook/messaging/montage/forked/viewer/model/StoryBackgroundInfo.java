package com.facebook.messaging.montage.forked.viewer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C56592g5;
import p000X.C61592qo;
import p000X.EnumC39391nP;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes2.dex */
public final class StoryBackgroundInfo implements Parcelable {
    public static volatile String A04;
    public static final Parcelable.Creator CREATOR = new C61592qo(46);
    public final ImmutableList A00;
    public final String A01;
    public final String A02;
    public final Set A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:58:0x0061 A[Catch: Exception -> 0x006b, TRY_LEAVE, TryCatch #0 {Exception -> 0x006b, blocks: (B:37:0x0005, B:39:0x000d, B:52:0x004a, B:54:0x0052, B:58:0x0061, B:46:0x0028, B:48:0x0030, B:49:0x0038, B:51:0x0040, B:55:0x0058), top: B:64:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            C56592g5 c56592g5 = new C56592g5();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        abstractC78133k5.A22();
                        int iHashCode = strA1q.hashCode();
                        if (iHashCode != -1354842768) {
                            if (iHashCode != -962590849) {
                                if (iHashCode == -507058317 && strA1q.equals("font_color")) {
                                    c56592g5.A02 = AbstractC39481nm.A04(abstractC78133k5);
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA1q.equals("direction")) {
                                c56592g5.A01(AbstractC39481nm.A04(abstractC78133k5));
                            }
                        } else if (strA1q.equals("colors")) {
                            c56592g5.A00(AbstractC39481nm.A01(abstractC78133k5, c4mv, String.class));
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, StoryBackgroundInfo.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new StoryBackgroundInfo(c56592g5);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            StoryBackgroundInfo storyBackgroundInfo = (StoryBackgroundInfo) obj;
            c4mk.A0m();
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "colors", storyBackgroundInfo.A00);
            AbstractC39481nm.A0E(c4mk, "direction", storyBackgroundInfo.A00());
            AbstractC39481nm.A0E(c4mk, "font_color", storyBackgroundInfo.A01);
            c4mk.A0j();
        }
    }

    public StoryBackgroundInfo(Parcel parcel) {
        getClass().getClassLoader();
        int i = parcel.readInt();
        ArrayList arrayListA0u = AnonymousClass001.A0u(i);
        int iA02 = 0;
        int iA022 = 0;
        while (iA022 < i) {
            iA022 = C18O.A02(parcel, arrayListA0u, iA022);
        }
        this.A00 = ImmutableList.copyOf((Collection) arrayListA0u);
        this.A02 = parcel.readInt() != 0 ? parcel.readString() : null;
        this.A01 = C18P.A0j(parcel);
        HashSet hashSetA0x = AnonymousClass001.A0x();
        int i2 = parcel.readInt();
        while (iA02 < i2) {
            iA02 = C18O.A02(parcel, hashSetA0x, iA02);
        }
        this.A03 = Collections.unmodifiableSet(hashSetA0x);
    }

    public String A00() {
        if (this.A03.contains("direction")) {
            return this.A02;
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
                if (!C24750yX.areEqual(this.A00, storyBackgroundInfo.A00) || !C24750yX.areEqual(A00(), storyBackgroundInfo.A00()) || !C24750yX.areEqual(this.A01, storyBackgroundInfo.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A04(A00(), C2N6.A03(this.A00)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C4GG c4ggA0a = C18P.A0a(parcel, this.A00);
        while (c4ggA0a.hasNext()) {
            C18O.A0z(parcel, c4ggA0a);
        }
        C18P.A10(parcel, this.A02);
        C18P.A10(parcel, this.A01);
        Set set = this.A03;
        parcel.writeInt(set.size());
        Iterator it = set.iterator();
        while (it.hasNext()) {
            C18O.A0z(parcel, it);
        }
    }

    public StoryBackgroundInfo(C56592g5 c56592g5) {
        ImmutableList immutableList = c56592g5.A00;
        if (immutableList != null) {
            this.A00 = immutableList;
            this.A02 = c56592g5.A01;
            this.A01 = c56592g5.A02;
            this.A03 = Collections.unmodifiableSet(c56592g5.A03);
            return;
        }
        C2N6.A07(immutableList, "colors");
        throw C0RU.createAndThrow();
    }
}
