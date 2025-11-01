package com.facebook.messaging.polling.plugins.interfaces.pollmutation;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.enums.EnumEntries;
import p000X.AbstractC269016z;
import p000X.C18N;
import p000X.C24750yX;
import p000X.EGL;

/* loaded from: classes11.dex */
public final class PollMutationHandlerInterfaceSpec$MutationHandlerOverride extends Enum implements Parcelable {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ PollMutationHandlerInterfaceSpec$MutationHandlerOverride[] A01;
    public static final PollMutationHandlerInterfaceSpec$MutationHandlerOverride A02;
    public static final PollMutationHandlerInterfaceSpec$MutationHandlerOverride A03;
    public static final Parcelable.Creator CREATOR;

    static {
        PollMutationHandlerInterfaceSpec$MutationHandlerOverride pollMutationHandlerInterfaceSpec$MutationHandlerOverride = new PollMutationHandlerInterfaceSpec$MutationHandlerOverride("MSYS", 0);
        A03 = pollMutationHandlerInterfaceSpec$MutationHandlerOverride;
        PollMutationHandlerInterfaceSpec$MutationHandlerOverride pollMutationHandlerInterfaceSpec$MutationHandlerOverride2 = new PollMutationHandlerInterfaceSpec$MutationHandlerOverride("GRAPHQL", 1);
        A02 = pollMutationHandlerInterfaceSpec$MutationHandlerOverride2;
        PollMutationHandlerInterfaceSpec$MutationHandlerOverride[] pollMutationHandlerInterfaceSpec$MutationHandlerOverrideArr = {pollMutationHandlerInterfaceSpec$MutationHandlerOverride, pollMutationHandlerInterfaceSpec$MutationHandlerOverride2};
        A01 = pollMutationHandlerInterfaceSpec$MutationHandlerOverrideArr;
        A00 = AbstractC269016z.A00(pollMutationHandlerInterfaceSpec$MutationHandlerOverrideArr);
        CREATOR = new EGL(18);
    }

    public PollMutationHandlerInterfaceSpec$MutationHandlerOverride(String str, int i) {
        super(str, i);
    }

    public static PollMutationHandlerInterfaceSpec$MutationHandlerOverride valueOf(String str) {
        return (PollMutationHandlerInterfaceSpec$MutationHandlerOverride) Enum.valueOf(PollMutationHandlerInterfaceSpec$MutationHandlerOverride.class, str);
    }

    public static PollMutationHandlerInterfaceSpec$MutationHandlerOverride[] values() {
        return (PollMutationHandlerInterfaceSpec$MutationHandlerOverride[]) A01.clone();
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
