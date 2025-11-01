package com.facebook.xapp.messaging.threadview.theme.custom.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C36455HTq;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes5.dex */
public final class GradientBackground implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C36455HTq(85);
    public int A00;
    public int A01;
    public ImmutableList A02;

    /* loaded from: classes8.dex */
    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:24:0x005a A[Catch: Exception -> 0x0072, TRY_LEAVE, TryCatch #0 {Exception -> 0x0072, blocks: (B:3:0x0006, B:5:0x000e, B:18:0x0045, B:20:0x004d, B:24:0x005a, B:12:0x0026, B:14:0x002e, B:15:0x0033, B:17:0x003b, B:21:0x0051), top: B:30:0x0006 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            int iA1y = 0;
            int iA1y2 = 0;
            ImmutableList immutableListM410of = ImmutableList.m410of();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        int iA03 = ECG.A03(abstractC78133k5, strA1q);
                        if (iA03 != -1515786429) {
                            if (iA03 != -1221029593) {
                                if (iA03 == 113126854 && strA1q.equals(Property.ICON_TEXT_FIT_WIDTH)) {
                                    iA1y2 = abstractC78133k5.A1y();
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA1q.equals(Property.ICON_TEXT_FIT_HEIGHT)) {
                                iA1y = abstractC78133k5.A1y();
                            }
                        } else if (strA1q.equals("gradients")) {
                            immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, GradientParams.class);
                            C2N6.A07(immutableListM410of, "gradients");
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, GradientBackground.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            GradientBackground gradientBackground = new GradientBackground();
            C2N6.A07(immutableListM410of, "gradients");
            gradientBackground.A02 = immutableListM410of;
            gradientBackground.A00 = iA1y;
            gradientBackground.A01 = iA1y2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return gradientBackground;
        }
    }

    /* loaded from: classes8.dex */
    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            GradientBackground gradientBackground = (GradientBackground) obj;
            c4mk.A0m();
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "gradients", gradientBackground.A02);
            int i = gradientBackground.A00;
            c4mk.A16(Property.ICON_TEXT_FIT_HEIGHT);
            c4mk.A0q(i);
            int i2 = gradientBackground.A01;
            c4mk.A16(Property.ICON_TEXT_FIT_WIDTH);
            c4mk.A0q(i2);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof GradientBackground) {
                GradientBackground gradientBackground = (GradientBackground) obj;
                if (!C24750yX.areEqual(this.A02, gradientBackground.A02) || this.A00 != gradientBackground.A00 || this.A01 != gradientBackground.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((C2N6.A03(this.A02) * 31) + this.A00) * 31) + this.A01;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C4GG c4ggA0a = C18P.A0a(parcel, this.A02);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((GradientParams) c4ggA0a.next(), i);
        }
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
    }
}
