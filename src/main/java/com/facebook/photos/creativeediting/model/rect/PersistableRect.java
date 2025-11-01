package com.facebook.photos.creativeediting.model.rect;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC22353AkE;
import p000X.AbstractC36440HSv;
import p000X.AbstractC39461ni;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44814L6t;
import p000X.AbstractC50865Og0;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C44888LAh;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C53479QJe;
import p000X.EnumC39391nP;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class PersistableRect implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C44888LAh(76);
    public final float A00;
    public final float A01;
    public final float A02;
    public final float A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:39:0x0018 A[Catch: Exception -> 0x0067, TryCatch #0 {Exception -> 0x0067, blocks: (B:35:0x0005, B:37:0x000d, B:38:0x0015, B:39:0x0018, B:43:0x0024, B:45:0x002c, B:46:0x0033, B:48:0x003c, B:49:0x0043, B:51:0x004b, B:52:0x0052, B:54:0x005a, B:40:0x001b), top: B:60:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            C53479QJe c53479QJe = new C53479QJe();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1383228885:
                                if (!strA0q.equals("bottom")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    c53479QJe.A00 = abstractC78133k5.A1e();
                                    break;
                                }
                            case 115029:
                                if (strA0q.equals("top")) {
                                    c53479QJe.A03 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 3317767:
                                if (strA0q.equals("left")) {
                                    c53479QJe.A01 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 108511772:
                                if (strA0q.equals("right")) {
                                    c53479QJe.A02 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, PersistableRect.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new PersistableRect(c53479QJe);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            PersistableRect persistableRect = (PersistableRect) obj;
            c4mk.A0m();
            float f = persistableRect.A00;
            c4mk.A16("bottom");
            c4mk.A0p(f);
            float f2 = persistableRect.A01;
            c4mk.A16("left");
            c4mk.A0p(f2);
            float f3 = persistableRect.A02;
            c4mk.A16("right");
            c4mk.A0p(f3);
            AbstractC44814L6t.A1M(c4mk, "top", persistableRect.A03);
        }
    }

    public PersistableRect(float f, float f2, float f3, float f4) {
        this.A00 = f;
        this.A01 = f2;
        this.A02 = f3;
        this.A03 = f4;
    }

    public PersistableRect(Parcel parcel) {
        AbstractC22353AkE.A1T(this);
        this.A00 = parcel.readFloat();
        this.A01 = parcel.readFloat();
        this.A02 = parcel.readFloat();
        this.A03 = parcel.readFloat();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PersistableRect) {
                PersistableRect persistableRect = (PersistableRect) obj;
                if (this.A00 != persistableRect.A00 || this.A01 != persistableRect.A01 || this.A02 != persistableRect.A02 || this.A03 != persistableRect.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36440HSv.A05(AbstractC36440HSv.A05(AbstractC36440HSv.A05(AbstractC50865Og0.A01(this.A00), this.A01), this.A02), this.A03);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PersistableRect{bottom=");
        sbA0k.append(this.A00);
        sbA0k.append(", left=");
        sbA0k.append(this.A01);
        sbA0k.append(", right=");
        sbA0k.append(this.A02);
        sbA0k.append(", top=");
        sbA0k.append(this.A03);
        return C18O.A0n(sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.A00);
        parcel.writeFloat(this.A01);
        parcel.writeFloat(this.A02);
        parcel.writeFloat(this.A03);
    }

    public PersistableRect(C53479QJe c53479QJe) {
        this.A00 = c53479QJe.A00;
        this.A01 = c53479QJe.A01;
        this.A02 = c53479QJe.A02;
        this.A03 = c53479QJe.A03;
    }
}
