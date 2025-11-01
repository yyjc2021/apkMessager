package p000X;

import android.content.Context;
import android.text.Spanned;
import android.view.View;

/* renamed from: X.AsY, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22840AsY implements InterfaceC89214Ea {
    public final C118825ig A00;

    public C22840AsY(C118825ig c118825ig) {
        this.A00 = c118825ig;
    }

    @Override // p000X.InterfaceC89214Ea
    public /* bridge */ /* synthetic */ Object ABW(Context context, Object obj, Object obj2, Object obj3) {
        Spanned spanned;
        View view = (View) obj;
        if (obj3 instanceof JUF) {
            JUF juf = (JUF) obj3;
            C118825ig c118825ig = this.A00;
            C18P.A1I(juf, view);
            CharSequence charSequence = juf.A04;
            if ((charSequence instanceof Spanned) && (spanned = (Spanned) charSequence) != null && c118825ig.A02.Abr().AsY() != null) {
                Object[] spans = spanned.getSpans(0, spanned.length(), B6Y.class);
                C24750yX.A0C(spans);
                for (Object obj4 : spans) {
                    B6Y b6y = (B6Y) obj4;
                    C118825ig c118825ig2 = b6y.A00;
                    HTZ htz = b6y.A01;
                    InterfaceC162197iL interfaceC162197iLA01 = C5LL.A01(AbstractC22781ArY.A00(c118825ig2, htz), null);
                    C53F c53fA02 = AbstractC22781ArY.A02(c118825ig2, htz);
                    C24750yX.A0G(htz, 0);
                    AbstractC40408JCz.A00(B6Y.A02, AbstractC22781ArY.A01(c118825ig2, htz), c53fA02, interfaceC162197iLA01, b6y, "BloksRichTextImageSpan", htz.getBoolean(74, false));
                    b6y.A02 = view;
                }
            }
        }
        return null;
    }

    @Override // p000X.C4H0
    public /* synthetic */ Object ABe(InterfaceC89194Dx interfaceC89194Dx, Object obj, Object obj2, Object obj3) {
        return AbstractC50392Jv.A00(interfaceC89194Dx, this, obj, obj2, obj3);
    }

    @Override // p000X.C4H0
    public /* synthetic */ String Ajd() {
        return C2GW.A01(this);
    }

    @Override // p000X.C4H0
    public /* synthetic */ InterfaceC90814Lr Aux() {
        return C2GW.A00(this);
    }

    @Override // p000X.C4H0
    public /* bridge */ /* synthetic */ boolean D95(Object obj, Object obj2, Object obj3, Object obj4) {
        return true;
    }

    @Override // p000X.C4H0
    public /* synthetic */ void DGK(InterfaceC89194Dx interfaceC89194Dx, Object obj, Object obj2, Object obj3, Object obj4) {
        AbstractC50392Jv.A01(interfaceC89194Dx, this, obj, obj2, obj3, obj4);
    }

    @Override // p000X.InterfaceC89214Ea
    public /* bridge */ /* synthetic */ void DGL(Object obj, Object obj2, Object obj3, Object obj4) {
        Spanned spanned;
        View view = (View) obj;
        if (obj3 instanceof JUF) {
            JUF juf = (JUF) obj3;
            view.setContentDescription(null);
            C118825ig c118825ig = this.A00;
            C24750yX.A0G(juf, 1);
            CharSequence charSequence = juf.A04;
            if (!(charSequence instanceof Spanned) || (spanned = (Spanned) charSequence) == null || c118825ig.A02.Abr().AsY() == null) {
                return;
            }
            Object[] spans = spanned.getSpans(0, spanned.length(), B6Y.class);
            C24750yX.A0C(spans);
            for (Object obj5 : spans) {
                C37190Hk8 c37190Hk8 = (C37190Hk8) obj5;
                c37190Hk8.A02 = null;
                C1075053c.A01().Cmq(c37190Hk8.A03);
            }
        }
    }
}
