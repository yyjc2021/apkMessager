package com.facebook.messaging.aibot.imagine.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.enums.EnumEntries;
import p000X.AbstractC269016z;
import p000X.C186178pZ;
import p000X.C18N;
import p000X.C24750yX;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class MsgrGenAiImagineIntentFeature implements Parcelable {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MsgrGenAiImagineIntentFeature[] A01;
    public static final MsgrGenAiImagineIntentFeature A02;
    public static final MsgrGenAiImagineIntentFeature A03;
    public static final Parcelable.Creator CREATOR;
    public final String value;

    static {
        MsgrGenAiImagineIntentFeature msgrGenAiImagineIntentFeature = new MsgrGenAiImagineIntentFeature("IMAGINE_THIS", 0, "imagine_this");
        A03 = msgrGenAiImagineIntentFeature;
        MsgrGenAiImagineIntentFeature msgrGenAiImagineIntentFeature2 = new MsgrGenAiImagineIntentFeature("EDIT_USER_IMAGE", 1, "edit_user_image");
        A02 = msgrGenAiImagineIntentFeature2;
        MsgrGenAiImagineIntentFeature[] msgrGenAiImagineIntentFeatureArr = {msgrGenAiImagineIntentFeature, msgrGenAiImagineIntentFeature2};
        A01 = msgrGenAiImagineIntentFeatureArr;
        A00 = AbstractC269016z.A00(msgrGenAiImagineIntentFeatureArr);
        CREATOR = new C186178pZ(10);
    }

    public MsgrGenAiImagineIntentFeature(String str, int i, String str2) {
        this.value = str2;
    }

    public static MsgrGenAiImagineIntentFeature valueOf(String str) {
        return (MsgrGenAiImagineIntentFeature) Enum.valueOf(MsgrGenAiImagineIntentFeature.class, str);
    }

    public static MsgrGenAiImagineIntentFeature[] values() {
        return (MsgrGenAiImagineIntentFeature[]) A01.clone();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        C18N.A1D(parcel, this);
    }
}
