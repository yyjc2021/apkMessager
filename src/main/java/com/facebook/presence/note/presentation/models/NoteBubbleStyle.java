package com.facebook.presence.note.presentation.models;

import android.os.Parcel;
import android.os.Parcelable;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.List;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C4M6;
import p000X.ECE;

/* loaded from: classes3.dex */
public final class NoteBubbleStyle extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C4M6(19);
    public final Integer A00;
    public final Integer A01;
    public final List A02;

    @NeverInline
    public NoteBubbleStyle(Integer num, Integer num2, List list) {
        C24750yX.A0G(list, 2);
        this.A01 = num;
        this.A02 = list;
        this.A00 = num2;
    }

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return ECE.A00(128);
            case 2:
                return ECE.A00(99);
            case 3:
                return "LEFT_TO_RIGHT";
            default:
                return "TOP_TO_BOTTOM";
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof NoteBubbleStyle) {
                NoteBubbleStyle noteBubbleStyle = (NoteBubbleStyle) obj;
                if (!C24750yX.areEqual(this.A01, noteBubbleStyle.A01) || !C24750yX.areEqual(this.A02, noteBubbleStyle.A02) || this.A00 != noteBubbleStyle.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA00 = ((AnonymousClass001.A00(this.A01) * 31) + this.A02.hashCode()) * 31;
        Integer num = this.A00;
        return iA00 + (num != null ? A00(num).hashCode() + num.intValue() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        C18P.A0y(parcel, this.A01);
        List list = this.A02;
        parcel.writeInt(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            parcel.writeInt(AnonymousClass001.A01(it.next()));
        }
        Integer num = this.A00;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(A00(num));
        }
    }
}
