package p000X;

/* loaded from: classes9.dex */
public abstract /* synthetic */ class N67 {
    public static String A00(OY6 oy6) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(oy6.B0q());
        sbA0k.append('_');
        sbA0k.append(oy6.B0s());
        sbA0k.append('_');
        return AnonymousClass001.A0e(oy6.B0m(), sbA0k);
    }

    public static String A01(OY6 oy6, String str) {
        if (AbstractC44810L6p.A02(str, 1) == 0) {
            return A00(oy6);
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(oy6.B0q());
        sbA0k.append('_');
        sbA0k.append(oy6.B0s());
        sbA0k.append('_');
        return AnonymousClass001.A0e(str, sbA0k);
    }
}
