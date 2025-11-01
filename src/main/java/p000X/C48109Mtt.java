package p000X;

import android.content.res.Resources;
import android.graphics.Typeface;
import com.facebook.payments.p2p.model.PaymentTransaction;
import com.google.common.base.Preconditions;
import redex.C$StoreFenceHelper;

/* renamed from: X.Mtt */
/* loaded from: classes9.dex */
public final class C48109Mtt {
    public Resources A00;
    public InterfaceC76673fl A01;
    public MPF A02;
    public C2VJ A03;

    public static C48049Msj A00(EnumC46560MFn enumC46560MFn, C48109Mtt c48109Mtt, PaymentTransaction paymentTransaction, boolean z) {
        Typeface typeface;
        Resources resources;
        int i;
        String string;
        int iOrdinal = enumC46560MFn.ordinal();
        if (iOrdinal == 0) {
            typeface = Typeface.DEFAULT_BOLD;
            resources = c48109Mtt.A00;
            i = 2132031436;
        } else {
            if (iOrdinal != 1) {
                string = "";
                typeface = Typeface.DEFAULT;
                long j = Long.parseLong(paymentTransaction.A0A) * 1000;
                int i2 = z ? 2132034662 : 2132034661;
                if (j > 0) {
                    string = AbstractC93744aC.A0l(c48109Mtt.A00, c48109Mtt.A03.A03(j), i2);
                }
                C48049Msj c48049Msj = new C48049Msj();
                Preconditions.checkNotNull(typeface);
                Preconditions.checkNotNull(string);
                c48049Msj.A00 = typeface;
                c48049Msj.A01 = enumC46560MFn;
                c48049Msj.A02 = string;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c48049Msj;
            }
            typeface = Typeface.DEFAULT_BOLD;
            resources = c48109Mtt.A00;
            i = 2132031435;
        }
        string = resources.getString(i);
        C48049Msj c48049Msj2 = new C48049Msj();
        Preconditions.checkNotNull(typeface);
        Preconditions.checkNotNull(string);
        c48049Msj2.A00 = typeface;
        c48049Msj2.A01 = enumC46560MFn;
        c48049Msj2.A02 = string;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c48049Msj2;
    }
}
