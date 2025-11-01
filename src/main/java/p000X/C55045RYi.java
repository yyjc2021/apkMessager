package p000X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import com.meta.common.monad.railway.Result;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import kotlin.jvm.functions.Function1;

/* renamed from: X.RYi, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55045RYi implements C0RO, Function1 {

    /* renamed from: $t */
    public final int f3234$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C55045RYi(int i, Object obj, Object obj2, Object obj3) {
        this.f3234$t = i;
        this.A00 = obj3;
        this.A01 = obj;
        this.A02 = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C54049Qn5 c54049Qn5;
        C55045RYi c55045RYi;
        switch (this.f3234$t) {
            case 0:
                C51529Ouo c51529Ouo = (C51529Ouo) this.A00;
                Fragment fragment = (Fragment) this.A01;
                Object obj2 = this.A02;
                List list = c51529Ouo.A04;
                boolean z = false;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (C24750yX.areEqual(((C03R) it.next()).first, fragment.mTag)) {
                                z = true;
                            }
                        }
                    }
                }
                if (obj != null && !z) {
                    Lifecycle lifecycle = fragment.getViewLifecycleOwner().getLifecycle();
                    if (lifecycle.getCurrentState().isAtLeast(Lifecycle.State.CREATED)) {
                        lifecycle.addObserver((LifecycleObserver) c51529Ouo.A06.invoke(obj2));
                    }
                }
                return C0Es.A00;
            case 1:
                EB9 eb9 = ((C25507Bxj) this.A00).A04;
                if (eb9 != null) {
                    eb9.Cal();
                }
                return C0Es.A00;
            case 2:
                C54049Qn5 c54049Qn52 = (C54049Qn5) this.A00;
                AbstractC52734PsS abstractC52734PsS = (AbstractC52734PsS) this.A01;
                C52408Pmo c52408Pmo = (C52408Pmo) this.A02;
                C52876Puw c52876Puw = (C52876Puw) obj;
                C24750yX.A0G(c52876Puw, 3);
                C54049Qn5.A02(abstractC52734PsS, c52408Pmo, c52876Puw.A01, c54049Qn52);
                c54049Qn52.A00 = null;
                c52876Puw.A04 = C54049Qn5.A00(abstractC52734PsS);
                EnumC39776Iuj enumC39776IujA00 = abstractC52734PsS.A00();
                C24750yX.A0G(enumC39776IujA00, 0);
                c52876Puw.A02 = enumC39776IujA00;
                return C0Es.A00;
            case 3:
                Throwable th = (Throwable) this.A00;
                C54049Qn5 c54049Qn53 = (C54049Qn5) this.A01;
                AbstractC52734PsS abstractC52734PsS2 = (AbstractC52734PsS) this.A02;
                C52876Puw c52876Puw2 = (C52876Puw) obj;
                C24750yX.A0G(c52876Puw2, 3);
                CompletableFuture completableFuture = c52876Puw2.A08;
                if (completableFuture != null) {
                    completableFuture.completeExceptionally(th);
                }
                c52876Puw2.A08 = null;
                c52876Puw2.A07 = null;
                c52876Puw2.A06 = null;
                c52876Puw2.A01 = null;
                boolean z2 = abstractC52734PsS2 instanceof P70;
                C07260Aa.A02(c54049Qn53.A07).remove(z2 ? null : ((P71) abstractC52734PsS2).A07);
                C07260Aa.A02(c54049Qn53.A08).remove(z2 ? null : ((P71) abstractC52734PsS2).A08);
                return C0Es.A00;
            case 4:
                Object obj3 = this.A00;
                Object obj4 = this.A01;
                Object obj5 = this.A02;
                Result result = (Result) obj;
                C24750yX.A0G(result, 3);
                result.A06(new C55045RYi(6, obj4, obj5, obj3));
                result.A05(new C55045RYi(7, obj4, obj5, obj3));
                return C0Es.A00;
            case 5:
                AbstractC52734PsS abstractC52734PsS3 = (AbstractC52734PsS) this.A00;
                QNN qnn = (QNN) this.A01;
                CompletableFuture completableFuture2 = (CompletableFuture) this.A02;
                C52876Puw c52876Puw3 = (C52876Puw) obj;
                C24750yX.A0G(c52876Puw3, 3);
                boolean z3 = abstractC52734PsS3 instanceof P70;
                c52876Puw3.A07 = z3 ? null : ((P71) abstractC52734PsS3).A08;
                c52876Puw3.A06 = z3 ? null : ((P71) abstractC52734PsS3).A07;
                c52876Puw3.A01 = qnn;
                c52876Puw3.A08 = completableFuture2;
                return C0Es.A00;
            case 6:
                Object obj6 = this.A00;
                c54049Qn5 = (C54049Qn5) this.A01;
                AbstractC52734PsS abstractC52734PsS4 = (AbstractC52734PsS) this.A02;
                C24750yX.A0G(AnonymousClass001.A0Z(obj6, "Switching physical Tx: ", AnonymousClass001.A0k()), 1);
                Arrays.copyOf(new Object[0], 0);
                C54049Qn5.A03(abstractC52734PsS4, c54049Qn5);
                C54049Qn5.A05(c54049Qn5, new C55044RYh(abstractC52734PsS4, c54049Qn5, 2));
                if (c54049Qn5.A05.A09.compareAndSet(true, false)) {
                    C24750yX.A0G(AnonymousClass001.A0Z(obj6, "Switching physical Rx right after Tx: ", AnonymousClass001.A0k()), 1);
                    Arrays.copyOf(new Object[0], 0);
                    C52408Pmo c52408Pmo2 = c54049Qn5.A00;
                    if (c52408Pmo2 == null) {
                        throw AnonymousClass001.A0P("Link expected not null");
                    }
                    c55045RYi = new C55045RYi(2, abstractC52734PsS4, c52408Pmo2, c54049Qn5);
                    break;
                }
                return C0Es.A00;
            case 7:
                Object obj7 = this.A00;
                c54049Qn5 = (C54049Qn5) this.A01;
                Object obj8 = this.A02;
                Throwable th2 = (Throwable) obj;
                String strA0Z = AnonymousClass001.A0Z(obj7, "Error occurred while switching Tx: ", AbstractC50864Ofz.A18(th2, 3));
                C24750yX.A0G(strA0Z, 2);
                C18960nH.A0K("LinkManagerImpl", strA0Z, th2, Arrays.copyOf(new Object[0], 0));
                C24750yX.A0G(AnonymousClass001.A0Z(obj8, "setSessionFailure: readyLink=", AnonymousClass001.A0k()), 1);
                Arrays.copyOf(new Object[0], 0);
                c55045RYi = new C55045RYi(3, c54049Qn5, obj8, th2);
                break;
            case 8:
                C54038Qmm c54038Qmm = (C54038Qmm) this.A00;
                C54038Qmm.A01(c54038Qmm, new C55042RYf(0, this.A01, c54038Qmm, this.A02));
                return C53919Qis.A09;
            default:
                C52722PsF c52722PsF = (C52722PsF) this.A00;
                Object obj9 = this.A01;
                Function1 function1 = (Function1) this.A02;
                AbstractC51209Omj.A00("lam:LinkedDeviceManager", AnonymousClass001.A0Z(obj, "Link switched to ", AbstractC50864Ofz.A18(obj, 3)));
                c52722PsF.A0A.invoke(obj9);
                function1.invoke(obj);
                return C0Es.A00;
        }
        C54049Qn5.A05(c54049Qn5, c55045RYi);
        return C0Es.A00;
    }
}
