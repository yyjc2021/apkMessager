package com.facebook.presence.model.upi;

import kotlin.enums.EnumEntries;
import kotlinx.serialization.Serializable;
import p000X.AbstractC269016z;
import p000X.AnonymousClass016;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C47R;
import p000X.C55281Reg;

@Serializable
/* loaded from: classes10.dex */
public final class PresencePollingMode extends Enum {
    public static final C0K4 A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ PresencePollingMode[] A02;
    public static final PresencePollingMode A03;
    public static final PresencePollingMode A04;
    public static final Companion Companion;
    public final int mode;

    public final class Companion {
        public final C47R serializer() {
            return (C47R) PresencePollingMode.A00.getValue();
        }
    }

    static {
        PresencePollingMode presencePollingMode = new PresencePollingMode("BuddyListPolling", 0, 0);
        A04 = presencePollingMode;
        PresencePollingMode presencePollingMode2 = new PresencePollingMode("BuddyListAndAdditionalContactsPolling", 1, 1);
        A03 = presencePollingMode2;
        PresencePollingMode[] presencePollingModeArr = {presencePollingMode, presencePollingMode2, new PresencePollingMode("Disabled", 2, 2)};
        A02 = presencePollingModeArr;
        A01 = AbstractC269016z.A00(presencePollingModeArr);
        Companion = new Companion();
        A00 = AnonymousClass016.A00(C0RG.A01, C55281Reg.A00);
    }

    public PresencePollingMode(String str, int i, int i2) {
        super(str, i);
        this.mode = i2;
    }

    public static PresencePollingMode valueOf(String str) {
        return (PresencePollingMode) Enum.valueOf(PresencePollingMode.class, str);
    }

    public static PresencePollingMode[] values() {
        return (PresencePollingMode[]) A02.clone();
    }
}
