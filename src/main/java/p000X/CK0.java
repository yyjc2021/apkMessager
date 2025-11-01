package p000X;

import kotlin.enums.EnumEntries;

/* loaded from: classes6.dex */
public final class CK0 extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CK0[] A01;
    public static final CK0 A02;
    public static final CK0 A03;
    public static final CK0 A04;
    public static final CK0 A05;

    static {
        CK0 ck0 = new CK0("TEXT_NULL", 0);
        A03 = ck0;
        CK0 ck02 = new CK0("VOICE_NULL", 1);
        A05 = ck02;
        CK0 ck03 = new CK0("TEXT", 2);
        A02 = ck03;
        CK0 ck04 = new CK0("VOICE", 3);
        A04 = ck04;
        CK0[] ck0Arr = {ck0, ck02, ck03, ck04};
        A01 = ck0Arr;
        A00 = AbstractC269016z.A00(ck0Arr);
    }

    public CK0(String str, int i) {
        super(str, i);
    }

    public static CK0 valueOf(String str) {
        return (CK0) Enum.valueOf(CK0.class, str);
    }

    public static CK0[] values() {
        return (CK0[]) A01.clone();
    }
}
