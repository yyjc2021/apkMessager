package com.facebook.stickers.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import p000X.AbstractC93744aC;
import p000X.C24750yX;
import p000X.C51248OoS;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class StickerSuggestionRule implements Parcelable {
    public static final Parcelable.Creator CREATOR = C51248OoS.A00(6);
    public String A00;
    public String A01;
    public Pattern A02;

    public StickerSuggestionRule(String str, String str2) {
        this.A01 = str2;
        this.A00 = str;
        Pattern patternCompile = null;
        if (str2 != null) {
            try {
                patternCompile = Pattern.compile(str2, 2);
            } catch (PatternSyntaxException unused) {
            }
        }
        this.A02 = patternCompile;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof StickerSuggestionRule)) {
                StickerSuggestionRule stickerSuggestionRule = (StickerSuggestionRule) obj;
                if (!C24750yX.areEqual(this.A01, stickerSuggestionRule.A01) || !C24750yX.areEqual(this.A00, stickerSuggestionRule.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93744aC.A03(this.A01, this.A00);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeValue(this.A01);
        parcel.writeValue(this.A00);
    }
}
