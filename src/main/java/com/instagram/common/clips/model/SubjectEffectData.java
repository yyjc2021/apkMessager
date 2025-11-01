package com.instagram.common.clips.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22360AkL;
import p000X.AbstractC22364AkP;
import p000X.AbstractC36441HSw;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C05A;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C42123Jvq;

/* loaded from: classes8.dex */
public final class SubjectEffectData implements Parcelable {
    public static final Parcelable.Creator CREATOR = C42123Jvq.A00(4);
    public final Integer A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final List A04;
    public final Map A05;

    public SubjectEffectData() {
        this(null, null, null, "body", C17700kr.A00, C05A.A0E());
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SubjectEffectData) {
                SubjectEffectData subjectEffectData = (SubjectEffectData) obj;
                if (!C24750yX.areEqual(this.A02, subjectEffectData.A02) || !C24750yX.areEqual(this.A03, subjectEffectData.A03) || !C24750yX.areEqual(this.A01, subjectEffectData.A01) || !C24750yX.areEqual(this.A04, subjectEffectData.A04) || !C24750yX.areEqual(this.A05, subjectEffectData.A05) || !C24750yX.areEqual(this.A00, subjectEffectData.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A05, AnonymousClass002.A03(this.A04, AnonymousClass001.A04(this.A01, ((C18P.A05(this.A02) * 31) + C18P.A05(this.A03)) * 31))) + AbstractC93734aB.A02(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SubjectEffectData(originalMaskUri=");
        sbA0k.append(this.A02);
        sbA0k.append(", uploadId=");
        sbA0k.append(this.A03);
        sbA0k.append(", generationPrompt=");
        sbA0k.append(this.A01);
        sbA0k.append(", subjectCutouts=");
        sbA0k.append(this.A04);
        sbA0k.append(", effectCustomizations=");
        sbA0k.append(this.A05);
        sbA0k.append(", effectColor=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
        parcel.writeString(this.A01);
        Iterator itA12 = AbstractC22359AkK.A12(parcel, this.A04);
        while (itA12.hasNext()) {
            ((SubjectCutout) itA12.next()).writeToParcel(parcel, i);
        }
        Map map = this.A05;
        parcel.writeInt(map.size());
        Iterator itA122 = AnonymousClass001.A12(map);
        while (itA122.hasNext()) {
            parcel.writeFloat(C18N.A00(AbstractC36441HSw.A0D(parcel, itA122)));
        }
        parcel.writeInt(AbstractC22364AkP.A01(parcel, this.A00));
    }

    public SubjectEffectData(Integer num, String str, String str2, String str3, List list, Map map) {
        AbstractC22360AkL.A1O(str3, list);
        this.A02 = str;
        this.A03 = str2;
        this.A01 = str3;
        this.A04 = list;
        this.A05 = map;
        this.A00 = num;
    }
}
