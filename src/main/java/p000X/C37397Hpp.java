package p000X;

import android.graphics.Typeface;

/* renamed from: X.Hpp */
/* loaded from: classes8.dex */
public final class C37397Hpp extends C0TO {
    public final /* synthetic */ C41964JsZ A00;
    public final /* synthetic */ J7y A01;

    public C37397Hpp(C41964JsZ c41964JsZ, J7y j7y) {
        this.A00 = c41964JsZ;
        this.A01 = j7y;
    }

    @Override // p000X.C0TO
    public void A01(int i) {
        this.A00.A02 = true;
        this.A01.A01(i);
    }

    @Override // p000X.C0TO
    public void A03(Typeface typeface) {
        C41964JsZ c41964JsZ = this.A00;
        Typeface typefaceCreate = Typeface.create(typeface, c41964JsZ.A07);
        c41964JsZ.A01 = typefaceCreate;
        c41964JsZ.A02 = true;
        this.A01.A02(typefaceCreate, false);
    }
}
