package p000X;

import android.app.Application;
import android.content.Context;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.dsp.core.ColorData;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import com.meta.foa.cds.CdsBottomSheetTopSpan;
import com.meta.foa.cds.CdsOpenScreenConfig$BottomSheetMargins;
import dalvik.annotation.optimization.NeverInline;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

@Deprecated(message = "Use MetaAIIntentFragment instead and FoaFragment")
/* renamed from: X.Jt9 */
/* loaded from: classes8.dex */
public abstract class AbstractC41978Jt9 {
    public final Context A00;
    public final AnonymousClass473 A01;
    public final C0WC A02 = AbstractC22352AkD.A10(new C42023Ju0(null, null, null, null, null, null, null, null, "", null, null, 16777214, false, false, false, false, false));
    public final C0K4 A03 = AnonymousClass016.A00(C0RG.A0C, C43762Kkk.A01(this, 21));

    public AbstractC41978Jt9(Context context, AnonymousClass473 anonymousClass473) {
        this.A00 = context;
        this.A01 = anonymousClass473;
    }

    public static ViewModelProvider A05(AbstractC41978Jt9 abstractC41978Jt9, int i) {
        return new ViewModelProvider(abstractC41978Jt9.A09().A04(), (ViewModelProvider.Factory) new C43750KkY(abstractC41978Jt9, i).invoke());
    }

    public static final void A06(J66 j66, AbstractC41978Jt9 abstractC41978Jt9, C41781JnR c41781JnR, String str, Function1 function1) {
        C41969Jsg c41969JsgA09;
        KP3 kp3;
        C24750yX.A0G(c41781JnR, 1);
        if (!C41969Jsg.A03(abstractC41978Jt9)) {
            A07(j66, abstractC41978Jt9, c41781JnR, str, function1);
            return;
        }
        if (C24750yX.areEqual(abstractC41978Jt9.A09().A05(), str) || (kp3 = (c41969JsgA09 = abstractC41978Jt9.A09()).A03) == null) {
            return;
        }
        kp3.A03(new C43402Keo(C43987Koe.A00(C43987Koe.A00(function1, c41969JsgA09, 37), kp3, 36), C43984Kob.A00(kp3, 13), kp3, c41781JnR, null, C43754Kkc.A00(c41781JnR, kp3, 31), c41969JsgA09.A04, str, 1));
        AbstractC165617oR.A1Z(kp3.A06, true);
    }

    public static final void A07(J66 j66, AbstractC41978Jt9 abstractC41978Jt9, C41781JnR c41781JnR, String str, Function1 function1) {
        Map map;
        J66 j662;
        C41969Jsg c41969JsgA09 = abstractC41978Jt9.A09();
        KP3 kp3 = c41969JsgA09.A03;
        if (kp3 != null && kp3.A00 != null) {
            throw AnonymousClass001.A0P("Bottom sheet already launched! Use push to add new screen to bottom sheet or dismiss existing bottom sheet");
        }
        KKI kki = new KKI(c41969JsgA09);
        C43754Kkc c43754KkcA00 = C43754Kkc.A00(c41781JnR, c41969JsgA09, 33);
        C43786Kl8 c43786Kl8 = new C43786Kl8(function1, null, c41969JsgA09, c41781JnR, str, 6);
        OYW oyw = c41781JnR.A06;
        LFq lFq = LFq.A05;
        EnumC39955Ixc enumC39955Ixc = c41781JnR.A07;
        int i = c41781JnR.A01;
        Integer num = c41781JnR.A08;
        LEA lea = LEA.A04;
        CdsBottomSheetTopSpan.C0493Dp c0493Dp = new CdsBottomSheetTopSpan.C0493Dp();
        c0493Dp.A00 = 16;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        CdsOpenScreenConfig$BottomSheetMargins cdsOpenScreenConfig$BottomSheetMargins = new CdsOpenScreenConfig$BottomSheetMargins(0, 0, 0, 0);
        CdsBottomSheetDimmingBehaviour cdsBottomSheetDimmingBehaviour = c41781JnR.A05;
        boolean z = c41781JnR.A0C;
        ColorData colorData = c41781JnR.A04;
        ColorData colorData2 = c41781JnR.A03;
        boolean z2 = c41781JnR.A0B;
        MU6 mu6A00 = AbstractC44828L7k.A00(c41781JnR.A02, colorData, colorData2, cdsBottomSheetDimmingBehaviour, c0493Dp, LG4.A0Y, cdsOpenScreenConfig$BottomSheetMargins, lea, LG4.A0a, lFq, oyw, kki, enumC39955Ixc, null, null, Float.valueOf(16.0f), null, Integer.valueOf(i), num, true, z, z2);
        Context context = c41969JsgA09.A00;
        AnonymousClass473 anonymousClass473 = c41969JsgA09.A02;
        C43984Kob c43984KobA00 = C43984Kob.A00(c41969JsgA09, 14);
        C24750yX.A0G(c43984KobA00, 5);
        C42777KKy c42777KKy = new C42777KKy();
        c42777KKy.A01 = str;
        c42777KKy.A00 = enumC39955Ixc;
        c42777KKy.A02 = c43754KkcA00;
        c42777KKy.A03 = c43786Kl8;
        c42777KKy.A04 = c43984KobA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        JPE jpe = j66 != null ? new JPE(j66) : null;
        C43663Kj7 c43663Kj7 = C43663Kj7.A00;
        C24750yX.A0G(context, 0);
        C24750yX.A0G(anonymousClass473, 1);
        C24750yX.A0G(c43663Kj7, 5);
        if (jpe != null) {
            JR1 jr1A00 = JGL.A00(anonymousClass473);
            J9B j9b = new J9B();
            j9b.A00 = c42777KKy;
            j9b.A01 = jpe;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            JP7 jp7 = jr1A00.A00;
            HUP hupA00 = HUP.A00(c42777KKy, jpe, 20);
            synchronized (jp7) {
                map = jp7.A00;
                j662 = (J66) map.get(j9b);
            }
            if (j662 == null) {
                j662 = (J66) hupA00.invoke();
                synchronized (jp7) {
                    map.put(j9b, j662);
                }
            }
            synchronized (j662.A04) {
                InterfaceC44248KtU interfaceC44248KtU = j662.A02;
                if (interfaceC44248KtU != null) {
                    interfaceC44248KtU.cancel();
                }
                j662.A02 = null;
                j662.A02 = new K8M();
                C4JT c4jt = j662.A00;
                InterfaceC89604Fx interfaceC89604FxACR = j662.A01.ACR();
                Function1 function12 = j662.A05;
                C24750yX.A0F(interfaceC89604FxACR);
                function12.invoke(interfaceC89604FxACR);
                c4jt.ASb(new C28014DIl(j662, 25), new C42441K7r(j662, 1), interfaceC89604FxACR);
            }
        }
        AbstractC47449MiJ.A00(context, mu6A00, c42777KKy, anonymousClass473, c43663Kj7);
    }

    public final Application A08() {
        Context applicationContext = A09().A00.getApplicationContext();
        C24750yX.A0K(applicationContext, AnonymousClass000.A00(2));
        return (Application) applicationContext;
    }

    public final C41969Jsg A09() {
        return (C41969Jsg) this.A03.getValue();
    }

    public final void A0A() {
        C41969Jsg c41969JsgA09 = A09();
        try {
            if (c41969JsgA09.A04 != null) {
                c41969JsgA09.A06.invoke(EnumC39836Ivh.A05);
            }
            KP3 kp3 = c41969JsgA09.A03;
            if (kp3 != null) {
                kp3.A03(C43762Kkk.A01(kp3, 36));
            }
            c41969JsgA09.A04 = null;
        } catch (IllegalStateException unused) {
        } catch (Throwable th) {
            c41969JsgA09.A03 = null;
            throw th;
        }
        c41969JsgA09.A03 = null;
    }

    @NeverInline
    public final void A0B() {
        if (C41969Jsg.A03(this)) {
            C41969Jsg.A01(A09()).A02();
        }
    }

    public final void A0C(C42023Ju0 c42023Ju0) {
        C24750yX.A0G(c42023Ju0, 0);
        this.A02.D60(c42023Ju0);
    }

    @NeverInline
    public final void A0D(Function1 function1) {
        KP3 kp3 = A09().A03;
        if (kp3 != null) {
            KP3.A01(kp3, function1);
        }
    }

    public final void A0E(Function2 function2) {
        if (C41969Jsg.A03(this)) {
            LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(C41969Jsg.A00(this));
            AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
            AbstractC42681u7.A02(null, AbstractC42631u1.A00, new C36564HYr(function2, (InterfaceC09350Kg) null, 23, 42), lifecycleScope, 2);
        }
    }

    public final void A0F(Function2 function2) {
        if (C41969Jsg.A03(this)) {
            C36564HYr.A00(function2, this, LifecycleOwnerKt.getLifecycleScope(C41969Jsg.A00(this)), 25);
        }
    }
}
