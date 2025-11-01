package com.facebook.xapp.messaging.threadview.initparams.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.enums.EnumEntries;
import p000X.AbstractC269016z;
import p000X.AbstractC93734aB;
import p000X.C24750yX;
import p000X.C36455HTq;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class ComposerFocusOnLoad implements Parcelable {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ ComposerFocusOnLoad[] A01;
    public static final ComposerFocusOnLoad A02;
    public static final Parcelable.Creator CREATOR;
    public final boolean shouldExpandTextOnLoad;

    static {
        ComposerFocusOnLoad composerFocusOnLoad = new ComposerFocusOnLoad("EXPAND_TEXT", 0, true);
        A02 = composerFocusOnLoad;
        ComposerFocusOnLoad[] composerFocusOnLoadArr = {composerFocusOnLoad, new ComposerFocusOnLoad("DONT_EXPAND_TEXT", 1, false)};
        A01 = composerFocusOnLoadArr;
        A00 = AbstractC269016z.A00(composerFocusOnLoadArr);
        CREATOR = C36455HTq.A00(61);
    }

    public ComposerFocusOnLoad(String str, int i, boolean z) {
        this.shouldExpandTextOnLoad = z;
    }

    public static ComposerFocusOnLoad valueOf(String str) {
        return (ComposerFocusOnLoad) Enum.valueOf(ComposerFocusOnLoad.class, str);
    }

    public static ComposerFocusOnLoad[] values() {
        return (ComposerFocusOnLoad[]) A01.clone();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        AbstractC93734aB.A1J(parcel, this);
    }
}
