package p000X;

/* renamed from: X.MiG, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47446MiG {
    public static final OYW A00(EnumC44982LFw enumC44982LFw, boolean z) {
        OYW c49952O5p;
        AbstractC47445MiF abstractC47445MiF = AbstractC47445MiF.$redex_init_class;
        switch (enumC44982LFw.ordinal()) {
            case 0:
                c49952O5p = new LES(null, false, z);
                break;
            case 1:
                c49952O5p = new LG3(0.75f, z);
                break;
            case 2:
                c49952O5p = new LG3(0.75f, false);
                break;
            case 3:
                c49952O5p = new LES(Float.valueOf(0.75f), true, z);
                break;
            case 4:
                c49952O5p = LE0.A00;
                break;
            case 5:
                c49952O5p = C49953O5q.A00;
                break;
            case 6:
                c49952O5p = new C49952O5p(0.75f, z);
                break;
            case 7:
                c49952O5p = new LG3(0.75f, true);
                break;
            case 8:
                c49952O5p = new C49952O5p(1.0f, z);
                break;
            default:
                throw C18N.A16();
        }
        return c49952O5p;
    }
}
