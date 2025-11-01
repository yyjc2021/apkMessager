package p000X;

/* loaded from: classes9.dex */
public abstract class L76 {
    public static void A00(int value, String name) {
        if (value < 0) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0h(name, AbstractC50862Ofx.A00(133), value));
        }
    }

    public static void A01(Object key, Object value) {
        if (key == null) {
            throw AnonymousClass001.A0R(AnonymousClass001.A0Z(value, "null key in entry: null=", AnonymousClass001.A0k()));
        }
        if (value != null) {
            return;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("null value in entry: ");
        sbA0k.append(key);
        throw AnonymousClass001.A0R(AnonymousClass001.A0e("=null", sbA0k));
    }
}
