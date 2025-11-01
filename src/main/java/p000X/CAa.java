package p000X;

/* loaded from: classes6.dex */
public final class CAa extends AbstractC26053CPw {
    public final C4ZN A00;
    public final Integer A01;
    public final Integer A02;
    public final String A03;

    public CAa(C4ZN c4zn, Integer num, Integer num2, String str) {
        this.A02 = num;
        this.A03 = str;
        this.A01 = num2;
        this.A00 = c4zn;
        if (num == null && str == null) {
            throw AnonymousClass001.A0P("Must provide either Remote Image Drawable resource or Remote Image Drawable URI");
        }
    }

    public CAa() {
        this(null, null, null, null);
        throw C0RU.createAndThrow();
    }
}
