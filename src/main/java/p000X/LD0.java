package p000X;

import kotlin.enums.EnumEntries;

/* loaded from: classes9.dex */
public final class LD0 extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ LD0[] A01;
    public static final LD0 A02;
    public static final LD0 A03;
    public static final LD0 A04;

    static {
        LD0 ld0 = new LD0("CDN_URL", 0);
        A02 = ld0;
        LD0 ld02 = new LD0("MEDIA_ID", 1);
        A04 = ld02;
        LD0 ld03 = new LD0("HANDLE", 2);
        A03 = ld03;
        LD0[] ld0Arr = {ld0, ld02, ld03};
        A01 = ld0Arr;
        A00 = AbstractC269016z.A00(ld0Arr);
    }

    public LD0(String str, int i) {
        super(str, i);
    }

    public static LD0 valueOf(String str) {
        return (LD0) Enum.valueOf(LD0.class, str);
    }

    public static LD0[] values() {
        return (LD0[]) A01.clone();
    }
}
