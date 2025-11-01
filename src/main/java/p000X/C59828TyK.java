package p000X;

import android.os.Bundle;
import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.foundation.gestures.MouseWheelScrollingLogic;
import androidx.compose.foundation.gestures.ScrollingLogic;
import androidx.compose.runtime.MutableState;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.model.MediaUploadResult;
import java.util.Comparator;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.TyK, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59828TyK implements C0RO, Function1 {

    /* renamed from: $t */
    public final int f3441$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public C59828TyK(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f3441$t = i;
        this.A00 = obj4;
        this.A01 = obj3;
        this.A02 = obj2;
        this.A03 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f3441$t) {
            case 0:
                TLL tll = (TLL) this.A00;
                C58620TZt c58620TZt = (C58620TZt) this.A01;
                Function1 function1 = (Function1) this.A02;
                C0BN c0bn = (C0BN) this.A03;
                C58403TDi c58403TDi = (C58403TDi) obj;
                C58620TZt c58620TZt2 = tll.A02;
                SuspendAnimationKt.A04(c58403TDi, c58620TZt2);
                MutableState mutableState = c58403TDi.A06;
                Object value = mutableState.getValue();
                AbstractC57330SlU abstractC57330SlU = tll.A00;
                if (!C24750yX.areEqual(abstractC57330SlU, tll.A03) || !C24750yX.areEqual(tll.A01, tll.A04)) {
                    TYT tyt = (TYT) tll.A06;
                    AbstractC57330SlU abstractC57330SlU2 = (AbstractC57330SlU) tyt.A01.invoke(value);
                    int iA02 = abstractC57330SlU2.A02();
                    boolean z = false;
                    for (int i = 0; i < iA02; i++) {
                        if (abstractC57330SlU2.A01(i) < abstractC57330SlU.A01(i) || abstractC57330SlU2.A01(i) > tll.A01.A01(i)) {
                            abstractC57330SlU2.A04(i, AbstractC066207a.A01(abstractC57330SlU2.A01(i), abstractC57330SlU.A01(i), tll.A01.A01(i)));
                            z = true;
                        }
                    }
                    if (z) {
                        value = tyt.A00.invoke(abstractC57330SlU2);
                    }
                }
                if (C24750yX.areEqual(value, mutableState.getValue())) {
                    if (function1 != null) {
                        function1.invoke(tll);
                        break;
                    }
                } else {
                    c58620TZt2.A05.D60(value);
                    c58620TZt.A05.D60(value);
                    if (function1 != null) {
                        function1.invoke(tll);
                    }
                    MutableState.A01(c58403TDi.A05, false);
                    c58403TDi.A07.invoke();
                    c0bn.element = true;
                    break;
                }
                break;
            case 1:
                MutableState mutableState2 = (MutableState) this.A00;
                C57258Sjq c57258Sjq = (C57258Sjq) this.A01;
                C23950we c23950we = (C23950we) this.A02;
                C4D0 c4d0 = (C4D0) this.A03;
                long jA07 = AnonymousClass001.A07(obj);
                U7V u7v = (U7V) mutableState2.getValue();
                long jA072 = u7v != null ? AnonymousClass001.A07(u7v.getValue()) : jA07;
                if (c57258Sjq.A00 == Long.MIN_VALUE || c23950we.element != SuspendAnimationKt.A00(c4d0.getCoroutineContext())) {
                    c57258Sjq.A00 = jA07;
                    C59779TxW c59779TxW = c57258Sjq.A03;
                    Object[] objArr = c59779TxW.A01;
                    int i2 = c59779TxW.A00;
                    for (int i3 = 0; i3 < i2; i3++) {
                        ((C58619TZs) objArr[i3]).A06 = true;
                    }
                    c23950we.element = SuspendAnimationKt.A00(c4d0.getCoroutineContext());
                }
                float f = c23950we.element;
                if (f == 0.0f) {
                    C59779TxW c59779TxW2 = c57258Sjq.A03;
                    Object[] objArr2 = c59779TxW2.A01;
                    int i4 = c59779TxW2.A00;
                    for (int i5 = 0; i5 < i4; i5++) {
                        C58619TZs c58619TZs = (C58619TZs) objArr2[i5];
                        c58619TZs.A08.D60(c58619TZs.A02.A05);
                        c58619TZs.A06 = true;
                    }
                    break;
                } else {
                    long j = (long) ((jA072 - c57258Sjq.A00) / f);
                    C59779TxW c59779TxW3 = c57258Sjq.A03;
                    Object[] objArr3 = c59779TxW3.A01;
                    int i6 = c59779TxW3.A00;
                    boolean z2 = true;
                    for (int i7 = 0; i7 < i6; i7++) {
                        C58619TZs c58619TZs2 = (C58619TZs) objArr3[i7];
                        if (!c58619TZs2.A05) {
                            MutableState.A01(c58619TZs2.A09.A02, false);
                            if (c58619TZs2.A06) {
                                c58619TZs2.A06 = false;
                                c58619TZs2.A00 = j;
                            }
                            long j2 = j - c58619TZs2.A00;
                            c58619TZs2.A08.D60(c58619TZs2.A02.BMi(j2));
                            c58619TZs2.A05 = c58619TZs2.A02.BXd(j2);
                        }
                        if (!c58619TZs2.A05) {
                            z2 = false;
                        }
                    }
                    MutableState.A01(c57258Sjq.A01, !z2);
                    break;
                }
            case 2:
                C56417S5l c56417S5l = (C56417S5l) this.A00;
                InterfaceC880948m interfaceC880948m = (InterfaceC880948m) this.A02;
                U7K u7k = (U7K) this.A03;
                float fA00 = C18N.A00(obj);
                float f2 = c56417S5l.A08 ? 1.0f : -1.0f;
                ScrollingLogic scrollingLogic = c56417S5l.A04;
                long jA03 = scrollingLogic.A03(scrollingLogic.A02(f2 * fA00));
                ScrollingLogic scrollingLogic2 = ((C58586TYi) u7k).A00;
                float fA01 = f2 * scrollingLogic.A01(scrollingLogic.A03(ScrollingLogic.A00(scrollingLogic2.A05, scrollingLogic2, 1, jA03)));
                if (Math.abs(fA01) < Math.abs(fA00)) {
                    CancellationException cancellationException = new CancellationException(AbstractC10760Rg.A0d("Scroll animation cancelled because scroll was not consumed (", " < ", ')', fA01, fA00));
                    cancellationException.initCause(null);
                    interfaceC880948m.ADv(cancellationException);
                    break;
                }
                break;
            case 3:
                C23950we c23950we2 = (C23950we) this.A00;
                U7M u7m = (U7M) this.A01;
                C23950we c23950we3 = (C23950we) this.A02;
                C58591TYo c58591TYo = (C58591TYo) this.A03;
                C58403TDi c58403TDi2 = (C58403TDi) obj;
                MutableState mutableState3 = c58403TDi2.A06;
                float fA002 = C18N.A00(mutableState3.getValue()) - c23950we2.element;
                float fCu9 = u7m.Cu9(fA002);
                c23950we2.element = C18N.A00(mutableState3.getValue());
                c23950we3.element = C18N.A00(((TYT) c58403TDi2.A04).A00.invoke(c58403TDi2.A02));
                if (AbstractC165607oQ.A01(fA002, fCu9) > 0.5f) {
                    MutableState.A01(c58403TDi2.A05, false);
                    c58403TDi2.A07.invoke();
                }
                c58591TYo.A00++;
                break;
            case 4:
                C23950we c23950we4 = (C23950we) this.A00;
                MouseWheelScrollingLogic mouseWheelScrollingLogic = (MouseWheelScrollingLogic) this.A01;
                U7K u7k2 = (U7K) this.A02;
                Function1 function12 = (Function1) this.A03;
                C58403TDi c58403TDi3 = (C58403TDi) obj;
                float fA003 = C18N.A00(c58403TDi3.A06.getValue());
                float f3 = c23950we4.element;
                float f4 = fA003 - f3;
                if (AbstractC57354Slu.A00(f4)) {
                    if (AbstractC165627oS.A1Z(Float.valueOf(f3), function12)) {
                        MutableState.A01(c58403TDi3.A05, false);
                        c58403TDi3.A07.invoke();
                        break;
                    }
                } else {
                    if (AbstractC57354Slu.A00(f4 - MouseWheelScrollingLogic.A00(mouseWheelScrollingLogic, u7k2, f4))) {
                        f3 = c23950we4.element + f4;
                        c23950we4.element = f3;
                        if (AbstractC165627oS.A1Z(Float.valueOf(f3), function12)) {
                        }
                    }
                    MutableState.A01(c58403TDi3.A05, false);
                    c58403TDi3.A07.invoke();
                }
                break;
            case 5:
                TDQ tdq = (TDQ) this.A00;
                SkQ skQ = (SkQ) this.A01;
                TLB tlb = (TLB) this.A02;
                U7R u7r = (U7R) this.A03;
                C57156Sh9 c57156Sh9 = new C57156Sh9();
                c57156Sh9.A00 = skQ;
                c57156Sh9.A02 = tlb;
                c57156Sh9.A01 = u7r;
                c57156Sh9.A03 = true;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                tdq.A03 = c57156Sh9;
                return new C58606TZe(tdq, 1);
            case 6:
                C0BN c0bn2 = (C0BN) this.A00;
                C54076Qnv c54076Qnv = (C54076Qnv) this.A01;
                AbstractC53780Qb1 abstractC53780Qb1 = (AbstractC53780Qb1) this.A02;
                Bundle bundle = (Bundle) this.A03;
                C54193Qy1 c54193Qy1 = (C54193Qy1) obj;
                C24750yX.A0G(c54193Qy1, 4);
                c0bn2.element = true;
                C54076Qnv.A03(bundle, c54193Qy1, abstractC53780Qb1, c54076Qnv, C17700kr.A00);
                break;
            case 7:
                InterfaceC60101U7x interfaceC60101U7x = (InterfaceC60101U7x) this.A00;
                InterfaceC44543KyP interfaceC44543KyP = (InterfaceC44543KyP) this.A01;
                HTZ htz = (HTZ) this.A02;
                C118825ig c118825ig = (C118825ig) this.A03;
                C36443HSz c36443HSz = new C36443HSz();
                interfaceC60101U7x.CwG(c36443HSz, obj);
                AbstractC22353AkE.A1S(htz, c118825ig, c36443HSz, interfaceC44543KyP);
                return null;
            default:
                C30430EMt c30430EMt = (C30430EMt) this.A00;
                C6HV c6hv = (C6HV) this.A02;
                HQZ hqz = (HQZ) this.A03;
                HT4 ht4 = (HT4) obj;
                C40974Ja4 c40974Ja4 = (C40974Ja4) ((C32951Fft) c30430EMt.A00).A0B.get();
                String strA0t = ht4.A0t(-373202742);
                C62112rg c62112rgA0A = C18O.A0A((InterfaceC12540aG) C273418w.A0D(c40974Ja4.A00), ECE.A00(177));
                if (c62112rgA0A.isSampled()) {
                    c62112rgA0A.A0C();
                    C30563ESq c30563ESq = new C30563ESq();
                    c30563ESq.A01(C2KN.A0U, "major_surface");
                    c30563ESq.A01(C2KO.A11, "minor_surface");
                    c30563ESq.A01(C6HW.A00(c6hv), "entry_point");
                    c62112rgA0A.A7h(c30563ESq, "surface");
                    C30566ESt c30566ESt = new C30566ESt();
                    c30566ESt.A01(C2KS.A03, "type");
                    C30564ESr c30564ESr = new C30564ESr();
                    c30564ESr.A07("id", strA0t);
                    c30566ESt.A02(c30564ESr, "asset");
                    c62112rgA0A.A7h(c30566ESt, "target");
                    c62112rgA0A.A0D(ECE.A00(421));
                    c62112rgA0A.Beo();
                }
                if (hqz != null && ht4.A0t(1315628960) != null && ht4.A0t(-373202742) != null) {
                    Comparator comparator = MediaResource.A1H;
                    C5VS c5vs = new C5VS();
                    c5vs.A03(C0C4.A04(ht4.A0t(1315628960)));
                    c5vs.A02();
                    c5vs.A0u = ht4.A0t(-373202742);
                    C53509QKu c53509QKu = new C53509QKu();
                    c53509QKu.A05 = ht4.A0t(-373202742);
                    c5vs.A0U = new MediaUploadResult(c53509QKu);
                    MediaResource mediaResource = new MediaResource(c5vs);
                    String strA0t2 = ht4.A0t(1615269514);
                    if (strA0t2 == null) {
                        strA0t2 = "";
                    }
                    hqz.CO8(mediaResource, strA0t2);
                    break;
                }
                break;
        }
        return C0Es.A00;
    }
}
