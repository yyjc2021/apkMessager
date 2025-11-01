package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class Pe0 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ Pe0[] A01;
    public static final Pe0 A02;
    public static final Pe0 A03;
    public static final Pe0 A04;

    static {
        Pe0 pe0 = new Pe0("DISCONNECTED", 0);
        A04 = pe0;
        Pe0 pe02 = new Pe0("CONNECTING", 1);
        A03 = pe02;
        Pe0 pe03 = new Pe0("CONNECTED", 2);
        A02 = pe03;
        Pe0[] pe0Arr = {pe0, pe02, pe03};
        A01 = pe0Arr;
        A00 = AbstractC269016z.A00(pe0Arr);
    }

    public Pe0(String str, int i) {
    }

    public static Pe0 valueOf(String str) {
        return (Pe0) Enum.valueOf(Pe0.class, str);
    }

    public static Pe0[] values() {
        return (Pe0[]) A01.clone();
    }
}
