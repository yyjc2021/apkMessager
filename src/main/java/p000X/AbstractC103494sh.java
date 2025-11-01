package p000X;

/* renamed from: X.4sh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC103494sh {
    public static volatile Integer A00;

    public static int A00() throws Throwable {
        if (A00 == null) {
            int[] iArrA00 = AbstractC103504si.A00("(RenderThread)");
            A00 = Integer.valueOf(iArrA00.length != 1 ? -1 : iArrA00[0]);
        }
        return A00.intValue();
    }
}
