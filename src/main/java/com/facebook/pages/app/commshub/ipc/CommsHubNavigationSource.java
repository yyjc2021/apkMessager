package com.facebook.pages.app.commshub.ipc;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.enums.EnumEntries;
import p000X.AbstractC22360AkL;
import p000X.AbstractC269016z;
import p000X.L8J;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CommsHubNavigationSource implements Parcelable {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CommsHubNavigationSource[] A01;
    public static final CommsHubNavigationSource A02;
    public static final CommsHubNavigationSource A03;
    public static final CommsHubNavigationSource A04;
    public static final CommsHubNavigationSource A05;
    public static final CommsHubNavigationSource A06;
    public static final CommsHubNavigationSource A07;
    public static final CommsHubNavigationSource A08;
    public static final CommsHubNavigationSource A09;
    public static final CommsHubNavigationSource A0A;
    public static final CommsHubNavigationSource A0B;
    public static final Parcelable.Creator CREATOR;
    public final String value;

    static {
        CommsHubNavigationSource commsHubNavigationSource = new CommsHubNavigationSource("PUSH_NOTIFICATION", 0, "push_notification");
        A08 = commsHubNavigationSource;
        CommsHubNavigationSource commsHubNavigationSource2 = new CommsHubNavigationSource("THREAD_LIST", 1, "thread_list");
        A0A = commsHubNavigationSource2;
        CommsHubNavigationSource commsHubNavigationSource3 = new CommsHubNavigationSource("SEARCH_RESULT", 2, "search_result");
        A09 = commsHubNavigationSource3;
        CommsHubNavigationSource commsHubNavigationSource4 = new CommsHubNavigationSource("CONTACT_DETAIL", 3, "contact_detail");
        A03 = commsHubNavigationSource4;
        CommsHubNavigationSource commsHubNavigationSource5 = new CommsHubNavigationSource("JEWEL_NOTIFICATION", 4, "jewel_notification");
        A05 = commsHubNavigationSource5;
        CommsHubNavigationSource commsHubNavigationSource6 = new CommsHubNavigationSource("BUSINESS_INITIATED_THREAD", 5, "business_initiated_thread");
        A02 = commsHubNavigationSource6;
        CommsHubNavigationSource commsHubNavigationSource7 = new CommsHubNavigationSource("IG_COMMENT", 6, "ig_comment");
        A04 = commsHubNavigationSource7;
        CommsHubNavigationSource commsHubNavigationSource8 = new CommsHubNavigationSource("PRIVATE_REPLY", 7, "private_reply");
        A07 = commsHubNavigationSource8;
        CommsHubNavigationSource commsHubNavigationSource9 = new CommsHubNavigationSource("THREAD_VIEW", 8, "thread_view");
        A0B = commsHubNavigationSource9;
        CommsHubNavigationSource commsHubNavigationSource10 = new CommsHubNavigationSource("LEADS_CENTER", 9, "leads_center");
        A06 = commsHubNavigationSource10;
        CommsHubNavigationSource[] commsHubNavigationSourceArr = {commsHubNavigationSource, commsHubNavigationSource2, commsHubNavigationSource3, commsHubNavigationSource4, commsHubNavigationSource5, commsHubNavigationSource6, commsHubNavigationSource7, commsHubNavigationSource8, commsHubNavigationSource9, commsHubNavigationSource10, new CommsHubNavigationSource("CREATE_ORDER_RICH_TIP_INTRO", 10, "create_order_rich_tip_intro")};
        A01 = commsHubNavigationSourceArr;
        A00 = AbstractC269016z.A00(commsHubNavigationSourceArr);
        CREATOR = new L8J(28);
    }

    public CommsHubNavigationSource(String str, int i, String str2) {
        this.value = str2;
    }

    public static CommsHubNavigationSource valueOf(String str) {
        return (CommsHubNavigationSource) Enum.valueOf(CommsHubNavigationSource.class, str);
    }

    public static CommsHubNavigationSource[] values() {
        return (CommsHubNavigationSource[]) A01.clone();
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
