package p000X;

/* loaded from: classes9.dex */
public final class L8S extends MFA {

    /* renamed from: $t */
    public final int f2656$t;

    /* JADX WARN: Illegal instructions before constructor call */
    public L8S(C0G0 c0g0, int i) {
        String strA00;
        int i2;
        this.f2656$t = i;
        switch (i) {
            case 0:
                strA00 = "OPENGL";
                i2 = 9;
                break;
            case 1:
                strA00 = "ASHMEM_OTHER";
                i2 = 10;
                break;
            case 2:
                strA00 = AbstractC93724aA.A00(118);
                i2 = 11;
                break;
            case 3:
                strA00 = "ION";
                i2 = 0;
                break;
            case 4:
                strA00 = "MALLOC";
                i2 = 1;
                break;
            case 5:
                strA00 = "GRALLOC";
                i2 = 2;
                break;
            case 6:
                strA00 = "SO_FILE";
                i2 = 3;
                break;
            case 7:
                strA00 = "APK_JAR_ZIP_FILE";
                i2 = 4;
                break;
            case 8:
                strA00 = "ART_OAT_DEX_FILE";
                i2 = 5;
                break;
            case 9:
                strA00 = "DALVIK";
                i2 = 6;
                break;
            case 10:
                strA00 = "THREAD_STACKS";
                i2 = 7;
                break;
            default:
                strA00 = "ANONYMOUS_OTHER";
                i2 = 8;
                break;
        }
        super(c0g0, strA00, i2);
    }
}
