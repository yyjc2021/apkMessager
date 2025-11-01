package p000X;

/* renamed from: X.14c */
/* loaded from: classes.dex */
public class C261814c {
    public final C262614k A00;
    public final Object A01;
    public final Object A02;

    public String toString() {
        String str;
        C262614k c262614k = this.A00;
        String string = c262614k.A02.toString();
        switch (C0C1.A01(c262614k.A00).intValue()) {
            case 0:
                str = "FIRE_AND_FORGET";
                break;
            case 1:
                str = "ACKNOWLEDGED_DELIVERY";
                break;
            default:
                str = "ASSURED_DELIVERY";
                break;
        }
        return AbstractC10760Rg.A0b(string, str, ' ');
    }

    public C261814c(C262614k c262614k, Object obj, Object obj2) {
        this.A00 = c262614k;
        this.A02 = obj;
        this.A01 = obj2;
    }
}
