package p000X;

import android.view.View;
import androidx.compose.p002ui.Alignment;
import androidx.compose.runtime.Recomposer;
import com.facebook.privacy.e2ee.KeyPairVersion;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.TyO */
/* loaded from: classes11.dex */
public final class C59832TyO implements C0RO, Function2 {

    /* renamed from: $t */
    public final int f3445$t;
    public final Object A00;

    public C59832TyO(Object obj, int i) {
        this.f3445$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:203:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x016d  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj, Object obj2) {
        long jA87;
        UAR uar;
        InterfaceC89104Dm interfaceC89104DmA01;
        AtomicReference atomicReference;
        Object obj3;
        Object objA0e;
        switch (this.f3445$t) {
            case 0:
                AbstractC58722TbZ abstractC58722TbZ = (AbstractC58722TbZ) this.A00;
                AbstractC42681u7.A02(null, null, new C43312Kcz(abstractC58722TbZ, null, C18N.A00(obj), C18N.A00(obj2), 0), abstractC58722TbZ.A07(), 3);
                return AnonymousClass001.A0K();
            case 1:
                jA87 = ((InterfaceC60084U7b) this.A00).A87((EnumC56738STv) obj2, 0, (int) (((TGM) obj).A00 >> 32)) << 32;
                break;
            case 2:
                jA87 = (0 << 32) | (KeyPairVersion.UINT32MAX & AbstractC36435HSq.A0A(AbstractC36435HSq.A01((int) (((TGM) obj).A00 & KeyPairVersion.UINT32MAX)), 1.0f + ((C58637TaA) ((U64) this.A00)).A00));
                break;
            case 3:
                jA87 = ((Alignment) this.A00).A88((EnumC56738STv) obj2, 0L, ((TGM) obj).A00);
                break;
            case 4:
                Recomposer recomposer = (Recomposer) this.A00;
                Set set = (Set) obj;
                C0WC c0wc = Recomposer.A0Q;
                synchronized (recomposer.A0A) {
                    if (((SUM) recomposer.A0L.getValue()).compareTo(SUM.A02) >= 0) {
                        C2JQ c2jq = recomposer.A04;
                        if (set instanceof C59780TxX) {
                            AbstractC56240Ryp abstractC56240Ryp = ((C59780TxX) set).A00;
                            Object[] objArr = abstractC56240Ryp.A03;
                            long[] jArr = abstractC56240Ryp.A02;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i = 0;
                                while (true) {
                                    long j = jArr[i];
                                    if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int iA06 = 8 - AbstractC56224RyX.A06(i, length);
                                        for (int i2 = 0; i2 < iA06; i2++) {
                                            if ((255 & j) < 128) {
                                                Object objA0g = AbstractC56224RyX.A0g(objArr, i, i2);
                                                if (!(objA0g instanceof AbstractC58634Ta7) || AnonymousClass001.A1N(((AbstractC58634Ta7) objA0g).A00.get() & 1)) {
                                                    c2jq.A0C(objA0g);
                                                }
                                            }
                                            j >>= 8;
                                        }
                                        if (iA06 == 8) {
                                            if (i != length) {
                                                i++;
                                            }
                                        }
                                    }
                                    return C0Es.A00;
                                }
                            }
                        } else {
                            for (Object obj4 : set) {
                                if (!(obj4 instanceof AbstractC58634Ta7) || AnonymousClass001.A1N(((AbstractC58634Ta7) obj4).A00.get() & 1)) {
                                    c2jq.A0C(obj4);
                                }
                            }
                        }
                        interfaceC89104DmA01 = Recomposer.A01(recomposer);
                    } else {
                        interfaceC89104DmA01 = null;
                    }
                }
                if (interfaceC89104DmA01 != null) {
                    interfaceC89104DmA01.resumeWith(C0Es.A00);
                }
                return C0Es.A00;
            case 5:
                InterfaceC89424Fb interfaceC89424Fb = (InterfaceC89424Fb) this.A00;
                Set set2 = (Set) obj;
                if (set2 instanceof C59780TxX) {
                    AbstractC56240Ryp abstractC56240Ryp2 = ((C59780TxX) set2).A00;
                    Object[] objArr2 = abstractC56240Ryp2.A03;
                    long[] jArr2 = abstractC56240Ryp2.A02;
                    int length2 = jArr2.length - 2;
                    if (length2 >= 0) {
                        int i3 = 0;
                        while (true) {
                            long j2 = jArr2[i3];
                            if ((AbstractC56224RyX.A0M(j2) & (-9187201950435737472L)) != -9187201950435737472L) {
                                int iA062 = 8 - AbstractC56224RyX.A06(i3, length2);
                                for (int i4 = 0; i4 < iA062; i4++) {
                                    if ((255 & j2) < 128) {
                                        Object objA0g2 = AbstractC56224RyX.A0g(objArr2, i3, i4);
                                        if (!(objA0g2 instanceof AbstractC58634Ta7) || (((AbstractC58634Ta7) objA0g2).A00.get() & 4) != 0) {
                                        }
                                    }
                                    j2 >>= 8;
                                }
                                if (iA062 == 8) {
                                    if (i3 != length2) {
                                        i3++;
                                    }
                                }
                            }
                        }
                    }
                } else if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                    for (Object obj5 : set2) {
                        if (!(obj5 instanceof AbstractC58634Ta7) || (((AbstractC58634Ta7) obj5).A00.get() & 4) != 0) {
                            interfaceC89424Fb.DGA(set2);
                        }
                    }
                }
                return C0Es.A00;
            case 6:
                U62 u62 = (U62) obj;
                List list = (List) ((C59839TyV) ((Function2) this.A00)).invoke(u62, obj2);
                int size = list.size();
                for (int i5 = 0; i5 < size; i5++) {
                    Object obj6 = list.get(i5);
                    if (obj6 != null && (uar = ((C58613TZm) u62).A01) != null && !uar.ADP(obj6)) {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("item at index ");
                        sbA0k.append(i5);
                        throw AnonymousClass002.A05(obj6, " can't be saved: ", sbA0k);
                    }
                }
                if (list.isEmpty()) {
                    return null;
                }
                return AnonymousClass001.A0v(list);
            case 7:
                C58537TMi c58537TMi = (C58537TMi) this.A00;
                do {
                    atomicReference = c58537TMi.A07;
                    obj3 = atomicReference.get();
                    if (obj3 == null) {
                        objA0e = obj;
                    } else if (obj3 instanceof Set) {
                        objA0e = AbstractC16250gj.A1H((Set) obj3, (Set) obj);
                    } else {
                        if (!(obj3 instanceof List)) {
                            AbstractC11020Sm.A0I("Unexpected notification");
                            throw C0RU.createAndThrow();
                        }
                        objA0e = AbstractC12100Xa.A0e(C24750yX.A07(obj), (Collection) obj3);
                    }
                } while (!C1GT.A00(atomicReference, obj3, objA0e));
                if (C58537TMi.A00(c58537TMi)) {
                    c58537TMi.A08.invoke(C59819TyB.A00(c58537TMi, 32));
                }
                return C0Es.A00;
            default:
                FQX fqx = (FQX) obj;
                View view = (View) obj2;
                boolean zA0V = C24750yX.A0V(fqx, view);
                C30316EHw c30316EHw = ((C30313EHt) this.A00).A01;
                if (c30316EHw != null) {
                    c30316EHw.A00(view, fqx, zA0V);
                }
                return C0Es.A00;
        }
        C58542TMw c58542TMw = new C58542TMw();
        c58542TMw.A00 = jA87;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c58542TMw;
    }
}
