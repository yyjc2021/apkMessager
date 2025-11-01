package com.facebook.ipc.inspiration.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.inspiration.model.InspirationBackgroundStyleModel;
import com.facebook.inspiration.model.InspirationVideoSegment;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC165637oT;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54143QqF;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InitialContentConfig implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(60);
    public InspirationBackgroundStyleModel A00;
    public ImmutableList A01;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:19:0x004d A[Catch: Exception -> 0x0057, TRY_LEAVE, TryCatch #0 {Exception -> 0x0057, blocks: (B:3:0x0005, B:5:0x000d, B:13:0x0031, B:15:0x0039, B:19:0x004d, B:10:0x0020, B:12:0x0028, B:16:0x0044), top: B:25:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            InspirationBackgroundStyleModel inspirationBackgroundStyleModel = null;
            ImmutableList immutableListM410of = ImmutableList.m410of();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != 1037544677) {
                            if (iHashCode == 1528128831 && strA0q.equals("initial_video_segments")) {
                                immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, InspirationVideoSegment.class);
                                C2N6.A07(immutableListM410of, "initialVideoSegments");
                            } else {
                                abstractC78133k5.A2B();
                            }
                        } else if (strA0q.equals("initial_background_style_model")) {
                            inspirationBackgroundStyleModel = (InspirationBackgroundStyleModel) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationBackgroundStyleModel.class);
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InitialContentConfig.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InitialContentConfig(inspirationBackgroundStyleModel, immutableListM410of);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InitialContentConfig initialContentConfig = (InitialContentConfig) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, initialContentConfig.A00, "initial_background_style_model");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "initial_video_segments", initialContentConfig.A01);
            c4mk.A0j();
        }
    }

    public InitialContentConfig(InspirationBackgroundStyleModel inspirationBackgroundStyleModel, ImmutableList immutableList) {
        this.A00 = inspirationBackgroundStyleModel;
        C2N6.A07(immutableList, "initialVideoSegments");
        this.A01 = immutableList;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InitialContentConfig) {
                InitialContentConfig initialContentConfig = (InitialContentConfig) obj;
                if (!C24750yX.areEqual(this.A00, initialContentConfig.A00) || !C24750yX.areEqual(this.A01, initialContentConfig.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A03(this.A00));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("InitialContentConfig{initialBackgroundStyleModel=");
        sbA0k.append(this.A00);
        sbA0k.append(", initialVideoSegments=");
        return AbstractC165637oT.A0v(this.A01, sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        InspirationBackgroundStyleModel inspirationBackgroundStyleModel = this.A00;
        if (inspirationBackgroundStyleModel == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationBackgroundStyleModel.writeToParcel(parcel, i);
        }
        C4GG c4ggA0a = C18P.A0a(parcel, this.A01);
        while (c4ggA0a.hasNext()) {
            ((InspirationVideoSegment) c4ggA0a.next()).writeToParcel(parcel, i);
        }
    }
}
