package com.facebook.inspiration.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.util.Collections;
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
import p000X.C0RU;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54144QqG;
import p000X.EnumC39391nP;
import p000X.InterfaceC56089Rve;
import p000X.QYi;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationTTSParams implements Parcelable {
    public static volatile InspirationTTSVoiceType A05;
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(83);
    public int A00;
    public InspirationTTSVoiceType A01;
    public String A02;
    public String A03;
    public Set A04;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:39:0x0018 A[Catch: Exception -> 0x007b, TryCatch #0 {Exception -> 0x007b, blocks: (B:35:0x0005, B:37:0x000d, B:38:0x0015, B:39:0x0018, B:43:0x0024, B:45:0x002d, B:46:0x003a, B:48:0x0043, B:49:0x004a, B:51:0x0053, B:52:0x005f, B:54:0x0068, B:40:0x001b), top: B:60:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            QYi qYi = new QYi();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -2123270763:
                                if (!strA0q.equals("text_for_t_t_s")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    String strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    qYi.A02 = strA04;
                                    C2N6.A07(strA04, "textForTTS");
                                    break;
                                }
                            case -1390516411:
                                if (strA0q.equals("tts_state")) {
                                    qYi.A00 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -952155149:
                                if (strA0q.equals("tts_voice_type")) {
                                    qYi.A00((InspirationTTSVoiceType) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationTTSVoiceType.class));
                                    break;
                                }
                                break;
                            case 1566608644:
                                if (strA0q.equals("unique_id_of_text_element_for_t_t_s")) {
                                    String strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    qYi.A03 = strA042;
                                    C2N6.A07(strA042, "uniqueIdOfTextElementForTTS");
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationTTSParams.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationTTSParams(qYi);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationTTSParams inspirationTTSParams = (InspirationTTSParams) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "text_for_t_t_s", inspirationTTSParams.A02);
            int i = inspirationTTSParams.A00;
            c4mk.A16("tts_state");
            c4mk.A0q(i);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationTTSParams.A00(), "tts_voice_type");
            AbstractC39481nm.A0E(c4mk, "unique_id_of_text_element_for_t_t_s", inspirationTTSParams.A03);
            c4mk.A0j();
        }
    }

    public InspirationTTSParams(QYi qYi) {
        String str = qYi.A02;
        C2N6.A07(str, "textForTTS");
        this.A02 = str;
        this.A00 = qYi.A00;
        this.A01 = qYi.A01;
        String str2 = qYi.A03;
        C2N6.A07(str2, "uniqueIdOfTextElementForTTS");
        this.A03 = str2;
        this.A04 = Collections.unmodifiableSet(qYi.A04);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public InspirationTTSVoiceType A00() {
        if (this.A04.contains("ttsVoiceType")) {
            return this.A01;
        }
        if (A05 == null) {
            synchronized (this) {
                if (A05 == null) {
                    A05 = InterfaceC56089Rve.A01;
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
            if (obj instanceof InspirationTTSParams) {
                InspirationTTSParams inspirationTTSParams = (InspirationTTSParams) obj;
                if (!C24750yX.areEqual(this.A02, inspirationTTSParams.A02) || this.A00 != inspirationTTSParams.A00 || !C24750yX.areEqual(A00(), inspirationTTSParams.A00()) || !C24750yX.areEqual(this.A03, inspirationTTSParams.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, C2N6.A04(A00(), (C2N6.A03(this.A02) * 31) + this.A00));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A02);
        parcel.writeInt(this.A00);
        AbstractC44815L6u.A0w(parcel, this.A01, i);
        parcel.writeString(this.A03);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A04);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
