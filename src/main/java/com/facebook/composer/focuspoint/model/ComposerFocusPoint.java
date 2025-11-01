package com.facebook.composer.focuspoint.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class ComposerFocusPoint implements Parcelable {
    public static final Parcelable.Creator CREATOR = AbstractC44810L6p.A0S(11);
    public Float A00;
    public Float A01;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:19:0x003f A[Catch: Exception -> 0x0050, TRY_LEAVE, TryCatch #0 {Exception -> 0x0050, blocks: (B:3:0x0002, B:5:0x000a, B:13:0x0029, B:15:0x0032, B:19:0x003f, B:10:0x001b, B:12:0x0024, B:16:0x0036), top: B:25:0x0002 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            Float fA0k = null;
            Float fA0k2 = null;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != 120) {
                            if (iHashCode == 121 && strA0q.equals("y")) {
                                fA0k2 = AbstractC50866Og1.A0k(abstractC78133k5, c4mv);
                            } else {
                                abstractC78133k5.A2B();
                            }
                        } else if (strA0q.equals("x")) {
                            fA0k = AbstractC50866Og1.A0k(abstractC78133k5, c4mv);
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, ComposerFocusPoint.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            ComposerFocusPoint composerFocusPoint = new ComposerFocusPoint();
            composerFocusPoint.A00 = fA0k;
            composerFocusPoint.A01 = fA0k2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return composerFocusPoint;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            ComposerFocusPoint composerFocusPoint = (ComposerFocusPoint) obj;
            c4mk.A0m();
            AbstractC39481nm.A0B(c4mk, composerFocusPoint.A00, "x");
            AbstractC39481nm.A0B(c4mk, composerFocusPoint.A01, "y");
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ComposerFocusPoint) {
                ComposerFocusPoint composerFocusPoint = (ComposerFocusPoint) obj;
                if (!C24750yX.areEqual(this.A00, composerFocusPoint.A00) || !C24750yX.areEqual(this.A01, composerFocusPoint.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A03(this.A00));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        AbstractC50866Og1.A13(parcel, this.A00);
        Float f = this.A01;
        if (f == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeFloat(f.floatValue());
        }
    }
}
