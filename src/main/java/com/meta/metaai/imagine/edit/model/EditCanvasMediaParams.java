package com.meta.metaai.imagine.edit.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.MediaEditE2eeParams;
import java.util.List;
import p000X.AbstractC36440HSv;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C18P;
import p000X.C18Q;
import p000X.C24750yX;
import p000X.C42123Jvq;

/* loaded from: classes8.dex */
public final class EditCanvasMediaParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = C42123Jvq.A00(31);
    public final ImageAspectRatio A00;
    public final MediaEditE2eeParams A01;
    public final Integer A02;
    public final Integer A03;
    public final Integer A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final List A0A;

    public EditCanvasMediaParams(ImageAspectRatio imageAspectRatio, MediaEditE2eeParams mediaEditE2eeParams, Integer num, Integer num2, Integer num3, String str, String str2, String str3, String str4, String str5, List list) {
        C18P.A1I(num, str);
        C24750yX.A0G(list, 11);
        this.A03 = num;
        this.A06 = str;
        this.A05 = str2;
        this.A07 = str3;
        this.A04 = num2;
        this.A02 = num3;
        this.A00 = imageAspectRatio;
        this.A09 = str4;
        this.A08 = str5;
        this.A01 = mediaEditE2eeParams;
        this.A0A = list;
    }

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "CANVAS_IMAGE";
            case 1:
                return "CANVAS_IMAGE_MEMU";
            case 2:
                return "META_AI_SENT_IMAGE";
            case 3:
                return "META_AI_SENT_MEMU_IMAGE";
            case 4:
                return "USER_SENT_IMAGE_IN_CHAT_THREAD";
            default:
                return "USER_SELECTED_LOCAL_IMAGE";
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof EditCanvasMediaParams) {
                EditCanvasMediaParams editCanvasMediaParams = (EditCanvasMediaParams) obj;
                if (this.A03 != editCanvasMediaParams.A03 || !C24750yX.areEqual(this.A06, editCanvasMediaParams.A06) || !C24750yX.areEqual(this.A05, editCanvasMediaParams.A05) || !C24750yX.areEqual(this.A07, editCanvasMediaParams.A07) || !C24750yX.areEqual(this.A04, editCanvasMediaParams.A04) || !C24750yX.areEqual(this.A02, editCanvasMediaParams.A02) || this.A00 != editCanvasMediaParams.A00 || !C24750yX.areEqual(this.A09, editCanvasMediaParams.A09) || !C24750yX.areEqual(this.A08, editCanvasMediaParams.A08) || !C24750yX.areEqual(this.A01, editCanvasMediaParams.A01) || !C24750yX.areEqual(this.A0A, editCanvasMediaParams.A0A)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Integer num = this.A03;
        return C18N.A07(this.A0A, (((((((((((((((AnonymousClass001.A04(this.A06, C18Q.A03(num, A00(num)) * 31) + C18P.A05(this.A05)) * 31) + C18P.A05(this.A07)) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A00)) * 31) + C18P.A05(this.A09)) * 31) + C18P.A05(this.A08)) * 31) + AbstractC93734aB.A02(this.A01)) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("EditCanvasMediaParams(mediaType=");
        sbA0k.append(A00(this.A03));
        sbA0k.append(", mediaUrl=");
        sbA0k.append(this.A06);
        sbA0k.append(", imagineMediaId=");
        AbstractC36440HSv.A1H(sbA0k, this.A05);
        sbA0k.append(this.A07);
        sbA0k.append(", mediaWidth=");
        sbA0k.append(this.A04);
        sbA0k.append(", mediaHeight=");
        sbA0k.append(this.A02);
        sbA0k.append(", aspectRatio=");
        sbA0k.append(this.A00);
        sbA0k.append(", responseId=");
        AbstractC36440HSv.A1M(sbA0k, this.A09);
        sbA0k.append(this.A08);
        sbA0k.append(", editE2eeParams=");
        sbA0k.append(this.A01);
        sbA0k.append(", historyMediaUrls=");
        return AnonymousClass001.A0a(this.A0A, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(A00(this.A03));
        parcel.writeString(this.A06);
        parcel.writeString(this.A05);
        parcel.writeString(this.A07);
        C18P.A0y(parcel, this.A04);
        C18P.A0y(parcel, this.A02);
        parcel.writeParcelable(this.A00, i);
        parcel.writeString(this.A09);
        parcel.writeString(this.A08);
        parcel.writeParcelable(this.A01, i);
        parcel.writeStringList(this.A0A);
    }
}
