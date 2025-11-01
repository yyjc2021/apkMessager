package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.BitSet;
import java.util.HashMap;

/* renamed from: X.GaH */
/* loaded from: classes7.dex */
public final class ViewOnClickListenerC34484GaH implements View.OnClickListener {

    /* renamed from: $t */
    public final int f1787$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final String A03;

    public ViewOnClickListenerC34484GaH(Object obj, Object obj2, Object obj3, String str, int i) {
        this.f1787$t = i;
        this.A01 = obj2;
        this.A00 = obj;
        this.A02 = obj3;
        this.A03 = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws NumberFormatException {
        int iA05;
        int i;
        switch (this.f1787$t) {
            case 0:
                iA05 = C0DX.A05(1430067227);
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                Context context = (Context) this.A00;
                ThreadKey threadKey = (ThreadKey) this.A02;
                String str = this.A03;
                LAo lAoA00 = AbstractC44889LAi.A00(context, fbUserSession);
                String strValueOf = String.valueOf(threadKey.A05);
                String strA15 = AbstractC93734aB.A15(threadKey);
                HashMap mapA0w = AnonymousClass001.A0w();
                HashMap mapA0w2 = AnonymousClass001.A0w();
                BitSet bitSetA1D = AbstractC93734aB.A1D(5);
                mapA0w.put("page_id", strA15);
                bitSetA1D.set(4);
                mapA0w.put("customer_id", strValueOf);
                bitSetA1D.set(1);
                mapA0w.put("feedback_type", "sentimental");
                bitSetA1D.set(3);
                mapA0w.put("feedback", str);
                bitSetA1D.set(2);
                mapA0w.put(AbstractC76793hO.A00(439), 0L);
                bitSetA1D.set(0);
                mapA0w.put("surface", "messenger_in_product_control");
                C49944O5d c49944O5d = new C49944O5d(context, 1);
                if (bitSetA1D.nextClearBit(0) < 5) {
                    throw AnonymousClass001.A0P("Missing Required Props");
                }
                AbstractC165637oT.A0s(c49944O5d, AbstractC76793hO.A00(405), mapA0w, mapA0w2).A00(context, lAoA00);
                i = -1111522129;
                break;
            case 1:
                int iA052 = C0DX.A05(-738328584);
                String str2 = this.A03;
                if (str2 != null && str2.length() != 0) {
                    try {
                        Uri uriA04 = C0C4.A04(str2);
                        if (uriA04 != null) {
                            G21 g21 = (G21) this.A02;
                            ECH.A0K(g21.A02).A0M(AbstractC93734aB.A0B((View) this.A01), uriA04, (FbUserSession) this.A00, "CommerceProductItemViewController.getXMAOnClickListener");
                        }
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                }
                C0DX.A0B(-2090768949, iA052);
                return;
            case 2:
                iA05 = C0DX.A05(930948484);
                K4W k4w = (K4W) this.A02;
                FbUserSession fbUserSession2 = (FbUserSession) this.A01;
                Context contextA03 = AbstractC22354AkF.A03(this.A00);
                String str3 = this.A03;
                CallerContext callerContext = K4W.A0B;
                K4W.A00(contextA03, fbUserSession2, k4w, AbstractC10760Rg.A0Z("https://m.facebook.com/nfx/cowatch/?video_id=", str3));
                i = 2054244030;
                break;
            default:
                iA05 = C0DX.A05(-463920090);
                C35347GqU c35347GqU = (C35347GqU) this.A00;
                HRI hri = c35347GqU.A0C;
                if (hri != null) {
                    Integer num = ((G3Q) this.A01).A01;
                    InterfaceC36423HSd interfaceC36423HSd = (InterfaceC36423HSd) this.A02;
                    FN5 fn5 = c35347GqU.A09;
                    String str4 = this.A03;
                    Integer num2 = c35347GqU.A0G;
                    if (num2 == null) {
                        num2 = (Integer) c35347GqU.A0H.get(EG7.A00(interfaceC36423HSd));
                    }
                    hri.CSB(fn5, interfaceC36423HSd, num, num2, str4);
                }
                i = -1393854860;
                break;
        }
        C0DX.A0B(i, iA05);
    }
}
