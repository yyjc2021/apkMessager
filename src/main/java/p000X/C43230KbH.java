package p000X;

import android.net.Uri;
import android.view.View;
import com.facebook.privacy.e2ee.KeyPairVersion;
import com.meta.compose.material3.bottomsheet.AnchoredDraggableState;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* renamed from: X.KbH */
/* loaded from: classes8.dex */
public final class C43230KbH implements C0RO, Function1 {

    /* renamed from: $t */
    public final int f2473$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public C43230KbH(Object obj, Object obj2, int i) {
        this.f2473$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Uri uriA04;
        switch (this.f2473$t) {
            case 0:
                InterfaceC44074Kqf interfaceC44074Kqf = (InterfaceC44074Kqf) this.A00;
                S49 s49 = (S49) this.A01;
                long jA00 = C58570TUn.A00(1.0f, ((S46) obj).A00);
                EnumC56735STs enumC56735STs = s49.A01;
                Function3 function3 = T8R.A00;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (enumC56735STs == EnumC56735STs.A03 ? jA00 & KeyPairVersion.UINT32MAX : jA00 >> 32));
                AnchoredDraggableState anchoredDraggableState = ((K2C) interfaceC44074Kqf).A00;
                JP3 jp3 = anchoredDraggableState.A09;
                float fA05 = anchoredDraggableState.A05(fIntBitsToFloat);
                AnchoredDraggableState anchoredDraggableState2 = jp3.A00;
                anchoredDraggableState2.A02.Cz8(fA05);
                anchoredDraggableState2.A01.Cz8(0.0f);
                break;
            case 1:
                C41641Jkx c41641Jkx = (C41641Jkx) this.A00;
                View view = (View) this.A01;
                if (c41641Jkx.A00 == 0) {
                    RunnableC37413Hq6 runnableC37413Hq6 = c41641Jkx.A0A;
                    C0B9.A00(view, runnableC37413Hq6);
                    if (view.isAttachedToWindow()) {
                        view.requestApplyInsets();
                    }
                    view.addOnAttachStateChangeListener(runnableC37413Hq6);
                    C0VV.A01(view, runnableC37413Hq6);
                }
                c41641Jkx.A00++;
                break;
            case 2:
                C37332Hnu c37332Hnu = (C37332Hnu) this.A00;
                HT4 ht4 = (HT4) this.A01;
                C41800Jnn c41800Jnn = c37332Hnu.A09;
                String strA0n = ht4.A0n();
                if (strA0n != null && (uriA04 = C0C4.A04(strA0n)) != null && c41800Jnn.A00 != null) {
                    String scheme = uriA04.getScheme();
                    if ("http".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme)) {
                        uriA04 = C0C4.A04(AbstractC10760Rg.A0k(C33651cP.A1C, "faceweb/f?href=", uriA04.toString()));
                    }
                    AbstractC10200Or.A09(c41800Jnn.A00, AbstractC93734aB.A0D(uriA04));
                }
                HashMap mapA0w = AnonymousClass001.A0w();
                mapA0w.put("screen", "frx_confirmation_screen");
                mapA0w.put("url", strA0n);
                c37332Hnu.A08.A05 = "confirmation_custom_button";
                c41800Jnn.A04();
                break;
            default:
                AbstractC22352AkD.A1R(this.A01);
                break;
        }
        return null;
    }
}
