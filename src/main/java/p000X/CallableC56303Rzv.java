package p000X;

import android.content.Context;
import android.graphics.Typeface;
import android.text.Layout;
import android.widget.TextView;
import com.facebook.rendercore.text.RCTextView;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Rzv */
/* loaded from: classes11.dex */
public final class CallableC56303Rzv implements Callable {

    /* renamed from: $t */
    public final int f3285$t;
    public final Object A00;
    public final Object A01;

    public CallableC56303Rzv(Object obj, Object obj2, int i) {
        this.f3285$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    public static C68563Bb A00(CallableC56303Rzv callableC56303Rzv) {
        C69703Gz c69703Gz = (C69703Gz) callableC56303Rzv.A01;
        return c69703Gz.A00.AW7(((SMD) callableC56303Rzv.A00).A00);
    }

    public static void A01(NFD nfd, SX7 sx7, Object obj, Object obj2, int i) {
        nfd.A01(sx7, new CallableC56303Rzv(obj, obj2, i));
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        C69613Gn c69613Gn;
        switch (this.f3285$t) {
            case 0:
                ((Function1) this.A00).invoke(this.A01);
                return C0Es.A00;
            case 1:
                Future future = (Future) this.A00;
                c69613Gn = (C69613Gn) this.A01;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                if (future.get() != null) {
                    arrayListA0t.add(future.get());
                }
                c69613Gn.A00 = arrayListA0t;
                return c69613Gn;
            case 2:
                C56280RzY c56280RzY = ((C56282Rza) this.A00).A00;
                if (!C18N.A1X((InterfaceC88924Cq) c56280RzY.A02.get(), 72342951667967306L)) {
                    return Boolean.valueOf(((U8O) this.A01).Ct5());
                }
                try {
                    return Boolean.valueOf(((U8O) this.A01).Ct5());
                } catch (Exception e) {
                    InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) c56280RzY.A03.get()).ACl(ECE.A00(122), 407182526);
                    interfaceC09250JqACl.CxF(e);
                    interfaceC09250JqACl.report();
                    return C18N.A0g();
                }
            case 3:
                C68563Bb c68563BbA00 = A00(this);
                if (c68563BbA00 == null) {
                    return null;
                }
                return c68563BbA00.A02;
            case 4:
                C68563Bb c68563BbA002 = A00(this);
                if (c68563BbA002 == null) {
                    return null;
                }
                return c68563BbA002.A00;
            case 5:
                C68563Bb c68563BbA003 = A00(this);
                if (c68563BbA003 == null) {
                    return null;
                }
                return c68563BbA003.A03;
            case 6:
                C68563Bb c68563BbA004 = A00(this);
                if (c68563BbA004 == null) {
                    return null;
                }
                return c68563BbA004.A01;
            case 7:
            case 10:
            default:
                return null;
            case 8:
                TextView textView = ((SMT) this.A00).A00;
                Typeface typeface = textView.getTypeface();
                return Integer.valueOf(typeface == null ? 400 : TRc.A00(textView.getContext(), typeface).intValue());
            case 9:
                SMT smt = (SMT) this.A00;
                TextView textView2 = smt.A00;
                Typeface typeface2 = textView2.getTypeface();
                return typeface2 == null ? smt.A01() : TRc.A01(textView2.getContext(), typeface2);
            case 11:
                SMC smc = (SMC) this.A00;
                Layout layout = smc.A00.A09;
                c69613Gn = null;
                if (layout != null) {
                    Typeface typeface3 = layout.getPaint().getTypeface();
                    Context context = ((NMM) ((NMM) smc)).A00.getContext();
                    if (typeface3 != null) {
                        return TRc.A01(context, typeface3);
                    }
                }
                return c69613Gn;
            case 12:
                SMC smc2 = (SMC) this.A00;
                Layout layout2 = smc2.A00.A09;
                c69613Gn = null;
                if (layout2 != null) {
                    Typeface typeface4 = layout2.getPaint().getTypeface();
                    Context context2 = ((NMM) ((NMM) smc2)).A00.getContext();
                    if (typeface4 != null) {
                        return TRc.A00(context2, typeface4);
                    }
                }
                return c69613Gn;
            case 13:
                SMU smu = (SMU) this.A00;
                RCTextView rCTextView = smu.A00;
                Typeface typeface5 = rCTextView.A0B.getPaint().getTypeface();
                return typeface5 == null ? smu.A02() : TRc.A00(rCTextView.getContext(), typeface5);
            case 14:
                SMU smu2 = (SMU) this.A00;
                RCTextView rCTextView2 = smu2.A00;
                Typeface typeface6 = rCTextView2.A0B.getPaint().getTypeface();
                return typeface6 == null ? smu2.A04() : TRc.A01(rCTextView2.getContext(), typeface6);
        }
    }
}
