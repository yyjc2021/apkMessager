package p000X;

import kotlin.enums.EnumEntries;

/* renamed from: X.1iw */
/* loaded from: classes2.dex */
public final class EnumC37101iw extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC37101iw[] A01;
    public static final EnumC37101iw A02;
    public static final EnumC37101iw A03;

    static {
        EnumC37101iw enumC37101iw = new EnumC37101iw("THREAD_LIST", 0);
        A03 = enumC37101iw;
        EnumC37101iw enumC37101iw2 = new EnumC37101iw("MORE_THREADS", 1);
        A02 = enumC37101iw2;
        EnumC37101iw[] enumC37101iwArr = {enumC37101iw, enumC37101iw2};
        A01 = enumC37101iwArr;
        A00 = AbstractC269016z.A00(enumC37101iwArr);
    }

    public EnumC37101iw(String str, int i) {
        super(str, i);
    }

    public static EnumC37101iw valueOf(String str) {
        return (EnumC37101iw) Enum.valueOf(EnumC37101iw.class, str);
    }

    public static EnumC37101iw[] values() {
        return (EnumC37101iw[]) A01.clone();
    }
}
