package com.facebook.presence.model.upi;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;
import kotlinx.serialization.Serializable;
import p000X.AbstractC269016z;
import p000X.AnonymousClass016;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C47R;
import p000X.C55279Ree;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Serializable
/* loaded from: classes10.dex */
public final class AppState {
    public static final C0K4 A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ AppState[] A02;
    public static final AppState A03;
    public static final AppState A04;
    public static final Companion Companion;
    public final int value;

    public final class Companion {
        public final C47R serializer() {
            return (C47R) AppState.A00.getValue();
        }
    }

    static {
        AppState appState = new AppState("BACKGROUND", 0, 0);
        A03 = appState;
        AppState appState2 = new AppState("FOREGROUND", 1, 1);
        A04 = appState2;
        AppState[] appStateArr = {appState, appState2, new AppState(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 2, 2)};
        A02 = appStateArr;
        A01 = AbstractC269016z.A00(appStateArr);
        Companion = new Companion();
        A00 = AnonymousClass016.A00(C0RG.A01, C55279Ree.A00);
    }

    public AppState(String str, int i, int i2) {
        this.value = i2;
    }

    public static AppState valueOf(String str) {
        return (AppState) Enum.valueOf(AppState.class, str);
    }

    public static AppState[] values() {
        return (AppState[]) A02.clone();
    }
}
