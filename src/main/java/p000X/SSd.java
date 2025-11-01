package p000X;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;

/* loaded from: classes11.dex */
public final class SSd extends AbstractC22836AsU {
    public SSd(C118825ig c118825ig, HTZ htz) {
        super(c118825ig, htz);
    }

    @Override // p000X.AbstractC22836AsU
    public /* bridge */ /* synthetic */ View A0O(Context context) {
        C24750yX.A0G(context, 0);
        return new SKU(context);
    }

    @Override // p000X.AbstractC22836AsU
    public /* bridge */ /* synthetic */ Object A0Q(View view, C118825ig c118825ig, HTZ htz, Object obj) {
        HTZ htzB0l;
        SKU sku = (SKU) view;
        C24750yX.A0G(sku, 0);
        C18P.A1I(c118825ig, htz);
        C59143Tj7 c59143Tj7 = sku.A00;
        c59143Tj7.A0L = sku;
        c59143Tj7.A06 = htz.Ap7(38, 4.0f);
        c59143Tj7.A03 = htz.Ap7(36, 4.0f);
        c59143Tj7.A0X = (htz.AnO(41) == null && htz.AnO(45) == null) ? null : new C29972E3n(5, htz, c118825ig, sku);
        c59143Tj7.A0W = (htz.AnO(43) == null && htz.AnO(44) == null) ? null : new C29972E3n(6, htz, c118825ig, sku);
        HTZ htzB0l2 = htz.B0l(42);
        boolean z = false;
        if (htzB0l2 != null && htzB0l2.A05 == 17026) {
            z = true;
        }
        c59143Tj7.A0Z = z;
        HTZ htzB0l3 = htz.B0l(42);
        int iA00 = 0;
        c59143Tj7.A0F = (htzB0l3 == null || !htzB0l3.getBoolean(38, false)) ? null : new ColorDrawable(-16777216);
        HTZ htzB0l4 = htz.B0l(42);
        float fAp7 = htzB0l4 != null ? htzB0l4.Ap7(36, 0.25f) : 0.25f;
        HTZ htzB0l5 = htz.B0l(42);
        float fAp72 = htzB0l5 != null ? htzB0l5.Ap7(35, 0.75f) : 0.75f;
        float fA01 = AbstractC066207a.A01(fAp7, 0.0f, 1.0f);
        c59143Tj7.A09 = C09670Ly.A01(255.0f * fA01);
        c59143Tj7.A08 = C09670Ly.A01(AbstractC066207a.A01(fAp72, fA01, 1.0f) * 255.0f) - c59143Tj7.A09;
        HTZ htzB0l6 = htz.B0l(42);
        c59143Tj7.A0V = htzB0l6 != null ? new L73(14, htzB0l6, c118825ig) : null;
        HTZ htzB0l7 = htz.B0l(42);
        c59143Tj7.A0U = htzB0l7 != null ? new L73(15, htzB0l7, c118825ig) : null;
        HTZ htzB0l8 = htz.B0l(42);
        if (htzB0l8 != null && (htzB0l = htzB0l8.B0l(42)) != null) {
            iA00 = AbstractC36660Hb9.A00(c118825ig, htzB0l, 0);
        }
        sku.setBackgroundColor(iA00);
        sku.A01.D40(obj instanceof C2IB ? (C2IB) obj : null);
        return null;
    }

    @Override // p000X.AbstractC22836AsU
    public /* bridge */ /* synthetic */ void A0R(View view, C118825ig c118825ig, HTZ htz) {
        SKU sku = (SKU) view;
        C24750yX.A0G(sku, 0);
        C59143Tj7 c59143Tj7 = sku.A00;
        if (c59143Tj7.A02 - 1.0f > 0.05f) {
            C03R c03rA00 = C59143Tj7.A00(c59143Tj7, 1.0f);
            C59143Tj7.A03(c59143Tj7, 1.0d, C18N.A00(c03rA00.first), C18N.A00(c03rA00.second), true);
        }
        c59143Tj7.A0L = null;
        c59143Tj7.A0Q = null;
        c59143Tj7.A0X = null;
        c59143Tj7.A0W = null;
        c59143Tj7.A0B = 0;
        c59143Tj7.A0C = 0;
        c59143Tj7.A0P.A0D.remove(c59143Tj7);
        c59143Tj7.A0N.A0D.remove(c59143Tj7);
        c59143Tj7.A0O.A0D.remove(c59143Tj7);
        c59143Tj7.A07(C0RG.A00);
        c59143Tj7.A06 = 4.0f;
        sku.A01.D40(null);
    }

    @Override // p000X.AbstractC22836AsU
    public /* bridge */ /* synthetic */ void A0S(View view, C118825ig c118825ig, HTZ htz, Object obj) {
    }

    @Override // p000X.C4E5
    public /* bridge */ /* synthetic */ Object AJp(Context context) {
        C24750yX.A0G(context, 0);
        return new SKU(context);
    }
}
