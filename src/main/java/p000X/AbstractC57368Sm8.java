package p000X;

/* renamed from: X.Sm8, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57368Sm8 {
    public static final void A00(int i, int i2) {
        StringBuilder sbA0k;
        if (i <= 0 || i2 <= 0) {
            sbA0k = AnonymousClass001.A0k();
            sbA0k.append("both minLines ");
            sbA0k.append(i);
            sbA0k.append(" and maxLines ");
            sbA0k.append(i2);
            sbA0k.append(" must be greater than zero");
        } else {
            if (i <= i2) {
                return;
            }
            sbA0k = AnonymousClass001.A0k();
            sbA0k.append("minLines ");
            sbA0k.append(i);
            sbA0k.append(" must be less than or equal to maxLines ");
            sbA0k.append(i2);
        }
        throw AnonymousClass001.A0L(sbA0k.toString());
    }
}
