package p000X;

/* loaded from: classes8.dex */
public abstract class JBW {
    public static final String A00(Integer num) {
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return "media_type = 1";
        }
        if (iIntValue == 1) {
            return "media_type = 3";
        }
        if (iIntValue != 2) {
            throw C18N.A16();
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append('(');
        sbA0k.append(A00(C0RG.A00));
        sbA0k.append(" OR ");
        return AbstractC22360AkL.A0t(A00(C0RG.A01), sbA0k);
    }
}
