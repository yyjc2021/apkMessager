package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.expression.effect.profilecard.api.EffectProfileCardParams;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.fbpay.w3c.CardDetails;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.AZj */
/* loaded from: classes5.dex */
public final class C21748AZj extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f846$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final String A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21748AZj(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, String str, int i) {
        super(1);
        this.f846$t = i;
        this.A00 = obj;
        this.A03 = obj2;
        this.A01 = obj3;
        this.A04 = obj4;
        this.A02 = obj5;
        this.A05 = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        int i;
        AbstractC62992t9 abstractC62992t9;
        Intent intent;
        C83493uC c83493uC;
        Bundle bundleA0G;
        Context context;
        InterfaceC55946Rsz interfaceC55946RszCjg;
        Integer num;
        switch (this.f846$t) {
            case 0:
                C27484Cvt c27484Cvt = (C27484Cvt) obj;
                C24750yX.A0G(c27484Cvt, 0);
                ((C46143Lrx) this.A04).A01.setValue(c27484Cvt.A00());
                String str = ((CardDetails) this.A01).A0A;
                String str2 = this.A05;
                boolean zA09 = NQ7.A09(NQ7.A01(null, str, str2, c27484Cvt.A00(), null, null));
                AbstractC165617oR.A1Z((Function1) this.A02, zA09);
                if (zA09 && str2.length() == 0) {
                    AnonymousClass001.A09().post(new ARD((C479229a) this.A03, (C57162hE) this.A00));
                    break;
                }
                break;
            case 1:
                String str3 = (String) obj;
                C24750yX.A0G(str3, 0);
                C6Xc c6Xc = (C6Xc) this.A02;
                InterfaceC21943Ad2 interfaceC21943Ad2 = (InterfaceC21943Ad2) this.A03;
                String str4 = this.A05;
                C8XB c8xb = (C8XB) this.A04;
                InterfaceC22081AfH interfaceC22081AfH = (InterfaceC22081AfH) this.A00;
                if (str4 != null && !str4.equals("unknown_origin") && c8xb.A06 == null) {
                    long jNow = c6Xc.A02.now();
                    c8xb.A06 = Long.valueOf(jNow);
                    if (interfaceC22081AfH != null) {
                        interfaceC55946RszCjg = interfaceC22081AfH.Cjg();
                        interfaceC55946RszCjg.D6k(str3);
                    } else {
                        interfaceC55946RszCjg = null;
                    }
                    C0CN c0cn = new C0CN();
                    AtomicInteger atomicInteger = c8xb.A09;
                    c0cn.element = atomicInteger.get();
                    C0CN c0cn2 = new C0CN();
                    AtomicInteger atomicInteger2 = c8xb.A07;
                    c0cn2.element = atomicInteger2.get();
                    AtomicInteger atomicInteger3 = c8xb.A08;
                    AtomicInteger atomicInteger4 = c8xb.A0A;
                    if (((C48522Bt) C273418w.A0D(C8X6.A0A)).A00()) {
                        c0cn.element = c8xb.A02;
                        c0cn2.element = c8xb.A00;
                        int i2 = c8xb.A01;
                        int i3 = c8xb.A03;
                        atomicInteger.set(c0cn.element);
                        atomicInteger2.set(c0cn2.element);
                        atomicInteger3.set(i2);
                        atomicInteger4.set(i3);
                    }
                    ((C135546Xa) C273418w.A0D(C8X6.A0B)).Chl(new AVT(interfaceC21943Ad2, c6Xc, interfaceC55946RszCjg, str4, c0cn, c0cn2, jNow));
                    break;
                }
                break;
            case 2:
                C207859tg c207859tg = (C207859tg) this.A04;
                C273418w.A0G(c207859tg.A02);
                FbUserSession fbUserSession = (FbUserSession) this.A03;
                if (C18N.A1X(C1CO.A05(fbUserSession), 72340211478958584L)) {
                    AbstractC30195ECn.A00().A01((Context) this.A00, (C2ON) this.A01, fbUserSession);
                }
                D9J d9j = (D9J) C273418w.A0D(c207859tg.A03);
                String str5 = this.A05;
                C2ON c2on = (C2ON) this.A01;
                CNE cne = ((Capabilities) this.A02).A00(243) ? CNE.UGC : CNE.FIRST_PARTY;
                C62112rg c62112rgA0A = C18O.A0A(D9J.A00(d9j), C18M.A00(1620));
                if (c62112rgA0A.isSampled()) {
                    c62112rgA0A.A5q(c2on, "entry_point");
                    c62112rgA0A.A7f("persona_id", str5);
                    c62112rgA0A.A5q(cne, AbstractC22351AkC.A00(440));
                    c62112rgA0A.Beo();
                    break;
                }
                break;
            case 3:
                String str6 = (String) obj;
                ((Handler) this.A00).removeCallbacks((Runnable) this.A03);
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.A01;
                if (!atomicBoolean.get()) {
                    atomicBoolean.set(true);
                    if (str6 != null) {
                        ((Uri.Builder) this.A04).appendQueryParameter(this.A05, str6);
                    }
                    Uri uriBuild = ((Uri.Builder) this.A04).build();
                    InterfaceC21956AdF interfaceC21956AdF = (InterfaceC21956AdF) this.A02;
                    C24750yX.A0F(uriBuild);
                    interfaceC21956AdF.BQP(uriBuild);
                    break;
                }
                break;
            case 4:
                EffectItem effectItem = (EffectItem) obj;
                i = 0;
                C24750yX.A0G(effectItem, 0);
                abstractC62992t9 = (AbstractC62992t9) this.A03;
                C209119wq c209119wq = (C209119wq) this.A04;
                String str7 = this.A05;
                intent = (Intent) this.A02;
                c83493uC = (C83493uC) this.A00;
                bundleA0G = C18N.A0G();
                bundleA0G.putBoolean(AbstractC76793hO.A00(291), true);
                EffectProfileCardParams effectProfileCardParams = new EffectProfileCardParams();
                effectProfileCardParams.A01 = str7;
                effectProfileCardParams.A00 = effectItem;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                bundleA0G.putParcelable(AbstractC76793hO.A00(292), effectProfileCardParams);
                context = c209119wq.A00;
                ListenableFuture listenableFutureA0A = c83493uC.A0A(context, intent, bundleA0G, i);
                C24750yX.A0C(listenableFutureA0A);
                abstractC62992t9.setFuture(listenableFutureA0A);
                break;
            case 5:
                EffectItem effectItem2 = (EffectItem) obj;
                i = 0;
                C24750yX.A0G(effectItem2, 0);
                abstractC62992t9 = (AbstractC62992t9) this.A03;
                C209119wq c209119wq2 = (C209119wq) this.A04;
                String str8 = this.A05;
                intent = (Intent) this.A02;
                c83493uC = (C83493uC) this.A00;
                bundleA0G = C18N.A0G();
                EffectProfileCardParams effectProfileCardParams2 = new EffectProfileCardParams();
                effectProfileCardParams2.A01 = str8;
                effectProfileCardParams2.A00 = effectItem2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                bundleA0G.putParcelable("EXTRA_SHOW_AR_EFFECT_PROFILE_CARD_PARAMS", effectProfileCardParams2);
                bundleA0G.putBoolean("EXTRA_SHOW_AR_EFFECT_PROFILE_CARD", true);
                context = c209119wq2.A00;
                ListenableFuture listenableFutureA0A2 = c83493uC.A0A(context, intent, bundleA0G, i);
                C24750yX.A0C(listenableFutureA0A2);
                abstractC62992t9.setFuture(listenableFutureA0A2);
                break;
            default:
                BTN btn = (BTN) obj;
                C24750yX.A0G(btn, 0);
                AbstractC1926596o abstractC1926596o = (AbstractC1926596o) this.A04;
                String str9 = this.A05;
                AbstractC1926596o.A00(null, abstractC1926596o, str9);
                if (!btn.A01) {
                    if (((C4F2) AbstractC165617oR.A0o(this.A01)).isConnected()) {
                        Number number = (Number) btn.A00;
                        num = C0RG.A00;
                        if (number != null && number.intValue() == 4443001) {
                            num = C0RG.A01;
                        }
                    } else {
                        num = C0RG.A0C;
                    }
                    ((A2F) this.A03).A03(str9, num);
                    ((InterfaceC22172Ah0) this.A00).Cbc((Integer) btn.A00);
                    break;
                } else {
                    ((A2F) this.A03).A02(str9);
                    ((InterfaceC22172Ah0) this.A00).Cbe();
                    break;
                }
                break;
        }
        return C0Es.A00;
    }
}
