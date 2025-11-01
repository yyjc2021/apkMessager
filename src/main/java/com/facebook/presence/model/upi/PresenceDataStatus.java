package com.facebook.presence.model.upi;

import kotlin.enums.EnumEntries;
import kotlinx.serialization.Serializable;
import p000X.AbstractC269016z;
import p000X.AnonymousClass016;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C47R;
import p000X.C55280Ref;

@Serializable
/* loaded from: classes10.dex */
public final class PresenceDataStatus extends Enum {
    public static final C0K4 A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ PresenceDataStatus[] A02;
    public static final PresenceDataStatus A03;
    public static final Companion Companion;
    public final int value;

    public final class Companion {
        public final C47R serializer() {
            return (C47R) PresenceDataStatus.A00.getValue();
        }
    }

    static {
        PresenceDataStatus presenceDataStatus = new PresenceDataStatus("FULL_LIST", 0, 0);
        A03 = presenceDataStatus;
        PresenceDataStatus[] presenceDataStatusArr = {presenceDataStatus, new PresenceDataStatus("INCREMENTAL", 1, 1)};
        A02 = presenceDataStatusArr;
        A01 = AbstractC269016z.A00(presenceDataStatusArr);
        Companion = new Companion();
        A00 = AnonymousClass016.A00(C0RG.A01, C55280Ref.A00);
    }

    public PresenceDataStatus(String str, int i, int i2) {
        super(str, i);
        this.value = i2;
    }

    public static PresenceDataStatus valueOf(String str) {
        return (PresenceDataStatus) Enum.valueOf(PresenceDataStatus.class, str);
    }

    public static PresenceDataStatus[] values() {
        return (PresenceDataStatus[]) A02.clone();
    }
}
