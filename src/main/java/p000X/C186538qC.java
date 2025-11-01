package p000X;

/* renamed from: X.8qC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C186538qC extends C0RQ implements C08Q {

    /* renamed from: $t */
    public final int f436$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C186538qC(C140626hx c140626hx, int i) {
        super(4);
        this.f436$t = i;
        this.A00 = c140626hx;
    }

    @Override // p000X.C08Q
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        C4H5 c4h5Adn;
        String str;
        int i = this.f436$t;
        String str2 = (String) obj;
        String str3 = (String) obj2;
        boolean zA1U = AnonymousClass001.A1U(obj3);
        String str4 = (String) obj4;
        C24750yX.A0G(str2, 0);
        int length = str2.length();
        if (i != 0) {
            if (length != 0) {
                c4h5Adn = ((C140626hx) this.A00).Adn();
                str = "video";
                AbstractC169187vW.A01(c4h5Adn, str3, str, str4, zA1U);
            }
        } else if (length != 0) {
            c4h5Adn = ((C140626hx) this.A00).Adn();
            str = "image";
            AbstractC169187vW.A01(c4h5Adn, str3, str, str4, zA1U);
        }
        return C0Es.A00;
    }
}
