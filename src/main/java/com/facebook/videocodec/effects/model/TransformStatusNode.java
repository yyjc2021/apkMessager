package com.facebook.videocodec.effects.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC36440HSv;
import p000X.AbstractC39461ni;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C36455HTq;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes8.dex */
public final class TransformStatusNode implements Parcelable {
    public static final Parcelable.Creator CREATOR = C36455HTq.A00(4);
    public float A00;
    public float A01;
    public float A02;
    public float A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:39:0x0017 A[Catch: Exception -> 0x0068, TryCatch #0 {Exception -> 0x0068, blocks: (B:35:0x0004, B:37:0x000c, B:38:0x0014, B:39:0x0017, B:43:0x0023, B:45:0x002b, B:46:0x0030, B:48:0x0038, B:49:0x003d, B:51:0x0045, B:52:0x004a, B:54:0x0052, B:40:0x001a), top: B:60:0x0004 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            float fA1e = 0.0f;
            float fA1e2 = 0.0f;
            float fA1e3 = 0.0f;
            float fA1e4 = 0.0f;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        switch (ECG.A03(abstractC78133k5, strA1q)) {
                            case -66751122:
                                if (!strA1q.equals("rotation_in_degrees")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    fA1e3 = abstractC78133k5.A1e();
                                    break;
                                }
                            case 109250890:
                                if (strA1q.equals("scale")) {
                                    fA1e4 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 1381039842:
                                if (strA1q.equals("position_x")) {
                                    fA1e = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 1381039843:
                                if (strA1q.equals("position_y")) {
                                    fA1e2 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, TransformStatusNode.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            TransformStatusNode transformStatusNode = new TransformStatusNode();
            transformStatusNode.A00 = fA1e;
            transformStatusNode.A01 = fA1e2;
            transformStatusNode.A02 = fA1e3;
            transformStatusNode.A03 = fA1e4;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return transformStatusNode;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            TransformStatusNode transformStatusNode = (TransformStatusNode) obj;
            c4mk.A0m();
            float f = transformStatusNode.A00;
            c4mk.A16("position_x");
            c4mk.A0p(f);
            float f2 = transformStatusNode.A01;
            c4mk.A16("position_y");
            c4mk.A0p(f2);
            float f3 = transformStatusNode.A02;
            c4mk.A16("rotation_in_degrees");
            c4mk.A0p(f3);
            float f4 = transformStatusNode.A03;
            c4mk.A16("scale");
            c4mk.A0p(f4);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof TransformStatusNode) {
                TransformStatusNode transformStatusNode = (TransformStatusNode) obj;
                if (this.A00 != transformStatusNode.A00 || this.A01 != transformStatusNode.A01 || this.A02 != transformStatusNode.A02 || this.A03 != transformStatusNode.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36440HSv.A05(AbstractC36440HSv.A05(AbstractC36440HSv.A05(Float.floatToIntBits(this.A00) + 31, this.A01), this.A02), this.A03);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.A00);
        parcel.writeFloat(this.A01);
        parcel.writeFloat(this.A02);
        parcel.writeFloat(this.A03);
    }
}
