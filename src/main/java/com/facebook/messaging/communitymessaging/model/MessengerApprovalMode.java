package com.facebook.messaging.communitymessaging.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.enums.EnumEntries;
import p000X.AbstractC22360AkL;
import p000X.AbstractC269016z;
import p000X.AnonymousClass016;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C22441Alg;
import p000X.C29276Dq1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class MessengerApprovalMode implements Parcelable {
    public static final C0K4 A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ MessengerApprovalMode[] A02;
    public static final MessengerApprovalMode A03;
    public static final MessengerApprovalMode A04;
    public static final Parcelable.Creator CREATOR;
    public final int value;

    static {
        MessengerApprovalMode messengerApprovalMode = new MessengerApprovalMode("OPEN", 0, 0);
        A04 = messengerApprovalMode;
        MessengerApprovalMode messengerApprovalMode2 = new MessengerApprovalMode("APPROVALS", 1, 1);
        A03 = messengerApprovalMode2;
        MessengerApprovalMode[] messengerApprovalModeArr = {messengerApprovalMode, messengerApprovalMode2};
        A02 = messengerApprovalModeArr;
        A01 = AbstractC269016z.A00(messengerApprovalModeArr);
        CREATOR = C22441Alg.A01(42);
        A00 = AnonymousClass016.A00(C0RG.A01, C29276Dq1.A00);
    }

    public MessengerApprovalMode(String str, int i, int i2) {
        this.value = i2;
    }

    public static MessengerApprovalMode valueOf(String str) {
        return (MessengerApprovalMode) Enum.valueOf(MessengerApprovalMode.class, str);
    }

    public static MessengerApprovalMode[] values() {
        return (MessengerApprovalMode[]) A02.clone();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        AbstractC22360AkL.A0z(parcel, this);
    }
}
