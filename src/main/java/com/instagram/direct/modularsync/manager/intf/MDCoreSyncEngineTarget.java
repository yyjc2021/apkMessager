package com.instagram.direct.modularsync.manager.intf;

import kotlin.enums.EnumEntries;
import p000X.AbstractC269016z;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class MDCoreSyncEngineTarget {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MDCoreSyncEngineTarget[] A01;
    public static final MDCoreSyncEngineTarget A02;
    public static final MDCoreSyncEngineTarget A03;
    public static final MDCoreSyncEngineTarget A04;

    static {
        MDCoreSyncEngineTarget mDCoreSyncEngineTarget = new MDCoreSyncEngineTarget("DUMMY", 0);
        A02 = mDCoreSyncEngineTarget;
        MDCoreSyncEngineTarget mDCoreSyncEngineTarget2 = new MDCoreSyncEngineTarget("INSTAGRAM_NETWORK", 1);
        A03 = mDCoreSyncEngineTarget2;
        MDCoreSyncEngineTarget mDCoreSyncEngineTarget3 = new MDCoreSyncEngineTarget("THREADS_NETWORK", 2);
        A04 = mDCoreSyncEngineTarget3;
        MDCoreSyncEngineTarget[] mDCoreSyncEngineTargetArr = {mDCoreSyncEngineTarget, mDCoreSyncEngineTarget2, mDCoreSyncEngineTarget3, new MDCoreSyncEngineTarget("SLIDE_INSTAGRAM_NETWORK", 3)};
        A01 = mDCoreSyncEngineTargetArr;
        A00 = AbstractC269016z.A00(mDCoreSyncEngineTargetArr);
    }

    public MDCoreSyncEngineTarget(String str, int i) {
    }

    public static MDCoreSyncEngineTarget valueOf(String str) {
        return (MDCoreSyncEngineTarget) Enum.valueOf(MDCoreSyncEngineTarget.class, str);
    }

    public static MDCoreSyncEngineTarget[] values() {
        return (MDCoreSyncEngineTarget[]) A01.clone();
    }
}
