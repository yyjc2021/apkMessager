package com.facebook.inspiration.model.movableoverlay;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC165647oU;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44815L6u;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54145QqH;
import p000X.EnumC39391nP;
import p000X.QJZ;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class TextToolActiveState implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54145QqH.A04(87);
    public InspirationTextParams A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:39:0x0018 A[Catch: Exception -> 0x006a, TryCatch #0 {Exception -> 0x006a, blocks: (B:35:0x0005, B:37:0x000d, B:38:0x0015, B:39:0x0018, B:43:0x0024, B:45:0x002c, B:46:0x0033, B:48:0x003b, B:49:0x0042, B:51:0x004a, B:52:0x0055, B:54:0x005d, B:40:0x001b), top: B:60:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            QJZ qjz = new QJZ();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -749623631:
                                if (!strA0q.equals("is_color_picker_shown")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    qjz.A01 = abstractC78133k5.A1S();
                                    break;
                                }
                            case -623355043:
                                if (strA0q.equals("is_creating_new_text")) {
                                    qjz.A02 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -31153390:
                                if (strA0q.equals("current_text_params")) {
                                    qjz.A00 = (InspirationTextParams) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationTextParams.class);
                                    break;
                                }
                                break;
                            case 1962668006:
                                if (strA0q.equals("is_interactive_effect_editing_mode")) {
                                    qjz.A03 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, TextToolActiveState.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new TextToolActiveState(qjz);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            TextToolActiveState textToolActiveState = (TextToolActiveState) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, textToolActiveState.A00, "current_text_params");
            boolean z = textToolActiveState.A01;
            c4mk.A16("is_color_picker_shown");
            c4mk.A1D(z);
            boolean z2 = textToolActiveState.A02;
            c4mk.A16("is_creating_new_text");
            c4mk.A1D(z2);
            AbstractC50866Og1.A1I(c4mk, "is_interactive_effect_editing_mode", textToolActiveState.A03);
        }
    }

    public TextToolActiveState(QJZ qjz) {
        this.A00 = qjz.A00;
        this.A01 = qjz.A01;
        this.A02 = qjz.A02;
        this.A03 = qjz.A03;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public TextToolActiveState(InspirationTextParams inspirationTextParams, boolean z, boolean z2, boolean z3) {
        this.A00 = inspirationTextParams;
        this.A01 = z;
        this.A02 = z2;
        this.A03 = z3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof TextToolActiveState) {
                TextToolActiveState textToolActiveState = (TextToolActiveState) obj;
                if (!C24750yX.areEqual(this.A00, textToolActiveState.A00) || this.A01 != textToolActiveState.A01 || this.A02 != textToolActiveState.A02 || this.A03 != textToolActiveState.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A03(this.A00), this.A01), this.A02), this.A03);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("TextToolActiveState{currentTextParams=");
        sbA0k.append(this.A00);
        sbA0k.append(", isColorPickerShown=");
        sbA0k.append(this.A01);
        sbA0k.append(", isCreatingNewText=");
        sbA0k.append(this.A02);
        sbA0k.append(", isInteractiveEffectEditingMode=");
        return AbstractC165647oU.A0c(sbA0k, this.A03);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        AbstractC44815L6u.A0w(parcel, this.A00, i);
        parcel.writeInt(this.A01 ? 1 : 0);
        parcel.writeInt(this.A02 ? 1 : 0);
        parcel.writeInt(this.A03 ? 1 : 0);
    }
}
