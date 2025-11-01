package com.facebook.messaging.polling.plugins.interfaces.pollvoterslistdata;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.enums.EnumEntries;
import p000X.AbstractC22360AkL;
import p000X.AbstractC269016z;
import p000X.EGL;

/* loaded from: classes7.dex */
public final class PollVotersListDataProviderInterfaceSpec$DataSourceOverride extends Enum implements Parcelable {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ PollVotersListDataProviderInterfaceSpec$DataSourceOverride[] A01;
    public static final PollVotersListDataProviderInterfaceSpec$DataSourceOverride A02;
    public static final PollVotersListDataProviderInterfaceSpec$DataSourceOverride A03;
    public static final Parcelable.Creator CREATOR;

    static {
        PollVotersListDataProviderInterfaceSpec$DataSourceOverride pollVotersListDataProviderInterfaceSpec$DataSourceOverride = new PollVotersListDataProviderInterfaceSpec$DataSourceOverride("POLLS_V2", 0);
        A03 = pollVotersListDataProviderInterfaceSpec$DataSourceOverride;
        PollVotersListDataProviderInterfaceSpec$DataSourceOverride pollVotersListDataProviderInterfaceSpec$DataSourceOverride2 = new PollVotersListDataProviderInterfaceSpec$DataSourceOverride("NONE", 1);
        A02 = pollVotersListDataProviderInterfaceSpec$DataSourceOverride2;
        PollVotersListDataProviderInterfaceSpec$DataSourceOverride[] pollVotersListDataProviderInterfaceSpec$DataSourceOverrideArr = {pollVotersListDataProviderInterfaceSpec$DataSourceOverride, pollVotersListDataProviderInterfaceSpec$DataSourceOverride2};
        A01 = pollVotersListDataProviderInterfaceSpec$DataSourceOverrideArr;
        A00 = AbstractC269016z.A00(pollVotersListDataProviderInterfaceSpec$DataSourceOverrideArr);
        CREATOR = EGL.A00(19);
    }

    public PollVotersListDataProviderInterfaceSpec$DataSourceOverride(String str, int i) {
        super(str, i);
    }

    public static PollVotersListDataProviderInterfaceSpec$DataSourceOverride valueOf(String str) {
        return (PollVotersListDataProviderInterfaceSpec$DataSourceOverride) Enum.valueOf(PollVotersListDataProviderInterfaceSpec$DataSourceOverride.class, str);
    }

    public static PollVotersListDataProviderInterfaceSpec$DataSourceOverride[] values() {
        return (PollVotersListDataProviderInterfaceSpec$DataSourceOverride[]) A01.clone();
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
