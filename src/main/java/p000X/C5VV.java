package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.5VV */
/* loaded from: classes4.dex */
public final class C5VV extends Enum {
    public static final C0K4 A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ C5VV[] A02;
    public static final C5VV A03;
    public static final C5VV A04;
    public static final C5VV A05;
    public final String DBSerialValue;

    static {
        C5VV c5vv = new C5VV("QUICK_CAM", 0, "QUICK_CAM");
        A05 = c5vv;
        C5VV c5vv2 = new C5VV("CAMERA_CORE", 1, "CAMERA_CORE");
        A03 = c5vv2;
        C5VV c5vv3 = new C5VV("OTHER", 2, "OTHER");
        A04 = c5vv3;
        C5VV[] c5vvArr = {c5vv, c5vv2, c5vv3};
        A02 = c5vvArr;
        A01 = AbstractC269016z.A00(c5vvArr);
        A00 = AnonymousClass016.A01(C5VW.A00);
    }

    public C5VV(String str, int i, String str2) {
        super(str, i);
        this.DBSerialValue = str2;
    }

    public static C5VV valueOf(String str) {
        return (C5VV) Enum.valueOf(C5VV.class, str);
    }

    public static C5VV[] values() {
        return (C5VV[]) A02.clone();
    }
}
