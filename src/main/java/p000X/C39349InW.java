package p000X;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import redex.C$StoreFenceHelper;

/* renamed from: X.InW, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39349InW extends AbstractC22836AsU {
    public C39349InW(C118825ig c118825ig, HTZ htz) {
        super(c118825ig, htz);
    }

    @Override // p000X.AbstractC22836AsU
    public /* bridge */ /* synthetic */ View A0O(Context context) {
        C24750yX.A0G(context, 0);
        return new C36585HZv(context);
    }

    @Override // p000X.AbstractC22836AsU
    public /* bridge */ /* synthetic */ Object A0Q(View view, C118825ig c118825ig, HTZ htz, Object obj) {
        Drawable drawableA01;
        JA3 ja3;
        int iA00;
        float fA00;
        float fA002;
        String str;
        AbstractC93764aE.A13(view, c118825ig, htz);
        CZA cza = ((CX8) HYL.A07(htz, c118825ig)).A01;
        if (cza == null) {
            throw C18N.A0j();
        }
        HTZ htzB0l = htz.B0l(42);
        if (htzB0l != null) {
            HTZ htzA08 = htzB0l.A08();
            drawableA01 = htzA08 != null ? HY0.A00().A02.A01(c118825ig, htzA08, new HTZ(13314)) : null;
            iA00 = AbstractC36657Hb6.A00(c118825ig, htzB0l);
            fA00 = AbstractC36540HXt.A00(htzB0l, 0.0f, 40);
            fA002 = AbstractC36540HXt.A00(htzB0l, 0.0f, 46);
            Context context = c118825ig.A00;
            HTZ htzB0l2 = htzB0l.B0l(52);
            int iA002 = htzB0l2 != null ? AbstractC36660Hb9.A00(c118825ig, htzB0l2, 0) : 0;
            C24750yX.A0F(context);
            float fAp7 = htzB0l.Ap7(58, 0.0f);
            C24750yX.A0G(context, 0);
            float fA003 = AbstractC41124JcZ.A00(context, fAp7);
            float fA004 = AbstractC41124JcZ.A00(context, htzB0l.Ap7(57, 0.0f));
            float fA005 = AbstractC41124JcZ.A00(context, htzB0l.Ap7(59, 0.0f));
            ja3 = new JA3();
            ja3.A03 = iA002;
            ja3.A00 = fA003;
            ja3.A01 = fA004;
            ja3.A02 = fA005;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            drawableA01 = null;
            ja3 = null;
            iA00 = 0;
            fA00 = 0.0f;
            fA002 = 0.0f;
        }
        String string = htz.getString(40);
        for (Integer num : AbstractC22354AkF.A1b()) {
            switch (num.intValue()) {
                case 1:
                    str = "shark-fin";
                    break;
                case 2:
                    str = "none";
                    break;
                default:
                    str = "default";
                    break;
            }
            if (str.equals(string)) {
                JAV jav = new JAV();
                jav.A03 = drawableA01;
                jav.A02 = iA00;
                jav.A00 = fA00;
                jav.A01 = fA002;
                jav.A05 = num;
                jav.A04 = ja3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                J96 j96 = new J96();
                j96.A01 = cza;
                j96.A00 = jav;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                Context context2 = c118825ig.A00;
                C24750yX.A0C(context2);
                C37078HiB c37078HiB = new C37078HiB();
                c37078HiB.A00 = context2;
                c37078HiB.A05 = j96;
                c37078HiB.A03 = AbstractC36435HSq.A0W();
                JAV jav2 = j96.A00;
                if (jav2.A00 != 0.0f && jav2.A02 != 0) {
                    Paint paintA0V = AbstractC36435HSq.A0V(5);
                    AbstractC36435HSq.A1Q(paintA0V);
                    paintA0V.setStrokeWidth(jav2.A00);
                    paintA0V.setColor(jav2.A02);
                    c37078HiB.A01 = paintA0V;
                }
                JAV jav3 = j96.A00;
                JA3 ja32 = jav3.A04;
                if (ja32 != null && ja32.A02 != 0.0f && ja32.A03 != 0) {
                    Paint paintA0V2 = AbstractC36435HSq.A0V(5);
                    AbstractC36435HSq.A1R(paintA0V2);
                    JA3 ja33 = jav3.A04;
                    if (ja33 != null) {
                        int i = ja33.A03;
                        paintA0V2.setColor(i);
                        paintA0V2.setShadowLayer(ja33.A02, ja33.A00, ja33.A01, i);
                    }
                    c37078HiB.A02 = paintA0V2;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                view.setBackground(c37078HiB);
                return null;
            }
        }
        throw C18N.A0j();
    }

    @Override // p000X.AbstractC22836AsU
    public /* bridge */ /* synthetic */ void A0S(View view, C118825ig c118825ig, HTZ htz, Object obj) {
        C24750yX.A0G(view, 0);
        view.setBackground(null);
    }

    @Override // p000X.C4E5
    public /* bridge */ /* synthetic */ Object AJp(Context context) {
        C24750yX.A0G(context, 0);
        return new C36585HZv(context);
    }
}
