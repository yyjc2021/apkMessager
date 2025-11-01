package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.9S7, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C9S7 extends C94B {
    private AnonymousClass271 A05(Uri uri, C41681s6 c41681s6, InterfaceC187048r6 interfaceC187048r6, float f, float f2) throws Resources.NotFoundException {
        if (!(this instanceof C140896iS)) {
            C140886iR c140886iR = (C140886iR) this;
            float f3 = f2 == 0.0f ? 1.0f : f / f2;
            Context context = c41681s6.A0C;
            Drawable drawable = context.getApplicationContext().getDrawable(C01872._name_removed__res_0x7f1800de);
            C53E c53eA06 = C53C.A06(c41681s6);
            C53G c53gA00 = C53T.A00(C53F.A0P);
            c53gA00.A07(drawable);
            c53gA00.A01(InterfaceC84623wX.A01);
            c53gA00.A0J = true;
            c53gA00.A0C = interfaceC187048r6 == null ? null : AbstractC177898Xk.A00(context, (C113465Tw) C273418w.A0D(c140886iR.A00), interfaceC187048r6.B7U());
            c53eA06.A2R(new C53F(c53gA00));
            c53eA06.A0V(f3);
            c53eA06.A2O(f3);
            c53eA06.A17(2132023709);
            c53eA06.A1C(c53eA06.A02.A05(C01882._name_removed__res_0x7f190013));
            c53eA06.A1I(C01882._name_removed__res_0x7f190025);
            c53eA06.A0M();
            c53eA06.A2P(uri);
            c53eA06.A2T(C140886iR.A01);
            AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
            anonymousClass273A00.A2O(c53eA06);
            return anonymousClass273A00.A00;
        }
        float f4 = f2 == 0.0f ? 1.0f : f / f2;
        C62O c62o = null;
        if (interfaceC187048r6 != null) {
            int iAbD = interfaceC187048r6.Af5().A0E.AbD();
            float dimension = c41681s6.A0C.getResources().getDimension(C01882._name_removed__res_0x7f19000a);
            C62O c62o2 = new C62O(GradientDrawable.Orientation.TOP_BOTTOM, null);
            c62o2.setColor(iAbD);
            c62o2.setCornerRadius(dimension);
            c62o = c62o2;
        }
        C53E c53eA062 = C53C.A06(c41681s6);
        C53G c53gA002 = C53T.A00(C53F.A0P);
        c53gA002.A07(c62o);
        c53gA002.A0E = InterfaceC84623wX.A09;
        c53gA002.A01(InterfaceC84623wX.A01);
        c53gA002.A0J = true;
        c53eA062.A2R(new C53F(c53gA002));
        c53eA062.A0V(f4);
        c53eA062.A2O(f4);
        c53eA062.A17(2132023216);
        c53eA062.A0a(120.0f);
        c53eA062.A0M();
        c53eA062.A2P(uri);
        c53eA062.A2T(C140896iS.A00);
        AnonymousClass273 anonymousClass273A002 = AbstractC474926y.A00(c41681s6);
        anonymousClass273A002.A2O(c53eA062);
        return anonymousClass273A002.A00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a8  */
    /* JADX WARN: Type inference failed for: r1v11, types: [X.L6A] */
    @Override // p000X.C94B
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A04(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC187048r6 interfaceC187048r6, InterfaceC22305AjS interfaceC22305AjS, C181488gO c181488gO, InterfaceC187018r0 interfaceC187018r0) {
        float f;
        Uri uriA01;
        float f2;
        HT4 ht4A0J;
        C119085j7 c119085j7;
        String uri;
        int intValue;
        int intValue2;
        C118265hN c118265hNBG0;
        C18P.A1J(c181488gO, c41681s6);
        InterfaceC22304AjR interfaceC22304AjR = c181488gO.A03.A09;
        C138736ef c138736efAyI = null;
        if (interfaceC22304AjR != null && (c118265hNBG0 = interfaceC22304AjR.BG0()) != null) {
            c138736efAyI = c118265hNBG0.AyI();
        }
        Object obj = HTY.A01;
        if (c138736efAyI == null || c138736efAyI.mTypeTag != 1449442550 || (ht4A0J = C18N.A0J(c138736efAyI, C58462jc.class, -1421463617, -1912895114)) == null) {
            f = 1.0f;
            uriA01 = null;
            interfaceC187048r6 = null;
            f2 = 1.0f;
        } else {
            HT4 ht4 = (HT4) ht4A0J.A0K(569259244, C9FP.class, 1224696283);
            if (ht4 == null || ht4.A0t(-196041627) == null) {
                C119085j7 c119085j7A0x = c138736efAyI.A0x();
                C24750yX.A0F(c119085j7A0x);
                c119085j7 = c119085j7A0x;
                if (c119085j7A0x != null) {
                    uri = c119085j7.getUri();
                    C119085j7 c119085j72 = c119085j7;
                    intValue = c119085j72.getIntValue(113126854);
                    intValue2 = c119085j72.getIntValue(-1221029593);
                    if (uri != null || intValue == 0 || intValue2 == 0 || (uriA01 = C0C4.A01(new AnonymousClass154(), uri)) == null) {
                        f = intValue;
                        f2 = intValue2;
                        uriA01 = null;
                        interfaceC187048r6 = null;
                    } else {
                        f = intValue;
                        f2 = intValue2;
                    }
                }
            } else {
                String strA0t = ht4.A0t(-196041627);
                if (AbstractC18140lj.A0c(EnumC118355hZ.A08.value, strA0t, true) || AbstractC18140lj.A0c(EnumC118355hZ.A02.value, strA0t, true)) {
                    c119085j7 = (L6A) ht4.A0M(443297555, C119085j7.class, 537206042);
                }
                uri = c119085j7.getUri();
                C119085j7 c119085j722 = c119085j7;
                intValue = c119085j722.getIntValue(113126854);
                intValue2 = c119085j722.getIntValue(-1221029593);
                if (uri != null) {
                    f = intValue;
                    f2 = intValue2;
                    uriA01 = null;
                    interfaceC187048r6 = null;
                }
            }
        }
        return A05(uriA01, c41681s6, interfaceC187048r6, f, f2);
    }
}
