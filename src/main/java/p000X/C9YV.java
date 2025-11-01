package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.9YV, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9YV {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C9YV[] A01;
    public static final C9YV A02;
    public static final C9YV A03;
    public static final C9YV A04;
    public static final C9YV A05;
    public static final C9YV A06;
    public final EnumC34141dR iconName;

    static {
        C9YV c9yv = new C9YV(EnumC34141dR.A3S, "STOP", 0);
        A06 = c9yv;
        C9YV c9yv2 = new C9YV(EnumC34141dR.A2m, "PREVIEW", 1);
        A04 = c9yv2;
        EnumC34141dR enumC34141dR = EnumC34141dR.A2e;
        C9YV c9yv3 = new C9YV(enumC34141dR, "PAUSE", 2);
        A02 = c9yv3;
        C9YV c9yv4 = new C9YV(enumC34141dR, "PAUSE_AND_LAUNCH_RECORDING_CONTROLS", 3);
        A03 = c9yv4;
        C9YV c9yv5 = new C9YV(EnumC34141dR.A3A, "RELAUNCH_RECORDING_CONTROLS", 4);
        A05 = c9yv5;
        C9YV[] c9yvArr = {c9yv, c9yv2, c9yv3, c9yv4, c9yv5};
        A01 = c9yvArr;
        A00 = AbstractC269016z.A00(c9yvArr);
    }

    public C9YV(EnumC34141dR enumC34141dR, String str, int i) {
        this.iconName = enumC34141dR;
    }

    public static C9YV valueOf(String str) {
        return (C9YV) Enum.valueOf(C9YV.class, str);
    }

    public static C9YV[] values() {
        return (C9YV[]) A01.clone();
    }
}
