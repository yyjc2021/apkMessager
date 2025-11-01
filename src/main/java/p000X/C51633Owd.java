package p000X;

import android.graphics.Bitmap;

/* renamed from: X.Owd */
/* loaded from: classes10.dex */
public final class C51633Owd extends OGP {
    public static final String __redex_internal_original_name = "TiledMapDrawable$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ int A03;
    public final /* synthetic */ AbstractC51615OwL A04;
    public final /* synthetic */ C53997QlF A05;

    public C51633Owd(AbstractC51615OwL abstractC51615OwL, C53997QlF c53997QlF, int i, int i2, int i3, int i4) {
        this.A04 = abstractC51615OwL;
        this.A01 = i;
        this.A02 = i2;
        this.A03 = i3;
        this.A00 = i4;
        this.A05 = c53997QlF;
    }

    @Override // p000X.OGP
    public void A00() {
        this.A05.A04();
    }

    @Override // p000X.OGP, java.lang.Runnable
    public void run() {
        boolean z;
        AbstractC51615OwL abstractC51615OwL = this.A04;
        int i = this.A01;
        int i2 = this.A02;
        int i3 = this.A03;
        C53997QlF c53997QlFA09 = abstractC51615OwL.A09(i, i2, i3);
        if (c53997QlFA09 != InterfaceC56038Rum.A00) {
            z = false;
            if (c53997QlFA09 != null) {
            }
            NOh.A02.post(new C51632Owc(this, c53997QlFA09, z));
        }
        c53997QlFA09 = new C53997QlF(c53997QlFA09.A01, c53997QlFA09.A00);
        Bitmap bitmap = C53997QlF.A0F;
        synchronized (c53997QlFA09) {
            if (c53997QlFA09.A05 != bitmap) {
                C53997QlF.A01(c53997QlFA09);
            }
            c53997QlFA09.A05 = bitmap;
        }
        z = true;
        c53997QlFA09.A02 = i;
        c53997QlFA09.A03 = i2;
        c53997QlFA09.A04 = i3;
        NOh.A02.post(new C51632Owc(this, c53997QlFA09, z));
    }
}
