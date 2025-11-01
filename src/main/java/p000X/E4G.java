package p000X;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes6.dex */
public final class E4G extends C0RQ implements Function2 {

    /* renamed from: $t */
    public final int f1584$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final boolean A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E4G(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, boolean z) {
        super(2);
        this.f1584$t = i;
        this.A04 = obj;
        this.A00 = obj2;
        this.A01 = obj3;
        this.A02 = obj4;
        this.A03 = obj5;
        this.A05 = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x00bd  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        NEj nEj;
        switch (this.f1584$t) {
            case 0:
                InterfaceC10960Sg interfaceC10960Sg = (InterfaceC10960Sg) obj;
                if ((AnonymousClass001.A01(obj2) & 3) != 2 || !interfaceC10960Sg.BEM()) {
                    EnumC25918CJq enumC25918CJq = (EnumC25918CJq) this.A04;
                    Function0 function0 = (Function0) this.A00;
                    Function0 function02 = (Function0) this.A01;
                    Function0 function03 = (Function0) this.A02;
                    BQG bqg = (BQG) this.A03;
                    TI5.A00(interfaceC10960Sg, enumC25918CJq, bqg.A03, function0, function02, function03, bqg.A05, 0, bqg.A06, this.A05);
                    break;
                } else {
                    interfaceC10960Sg.DB8();
                    break;
                }
                break;
            case 1:
                InterfaceC50513OWf interfaceC50513OWf = (InterfaceC50513OWf) obj;
                boolean zA0V = C24750yX.A0V(interfaceC50513OWf, obj2);
                if (interfaceC50513OWf.BAn() == MGn.A0A) {
                    List list = (List) this.A03;
                    if (!list.isEmpty()) {
                        NGU ngu = (NGU) this.A04;
                        C48736NPk c48736NPk = ngu.A01;
                        C24750yX.A0G(c48736NPk, zA0V ? 1 : 0);
                        if (c48736NPk.A08()) {
                            nEj = c48736NPk.A0E ? AbstractC47632Mlb.A0D : AbstractC47632Mlb.A0K;
                            C48736NPk.A05(c48736NPk, nEj);
                        } else {
                            nEj = AbstractC47632Mlb.A0E;
                            if (nEj.A00 != 0) {
                                C48736NPk.A06(c48736NPk, nEj, 2, 5);
                            } else {
                                C48736NPk.A07(c48736NPk, NH8.A01(5));
                            }
                        }
                        C24750yX.A0C(nEj);
                        (nEj.A00 == 0 ? new OMY(ngu, zA0V ? 1 : 0) : new OMY(ngu, 2)).invoke(list, this.A02, ((NDJ) this.A01).A00, Boolean.valueOf(this.A05), new C22449Alp(17, this.A00, obj2));
                        break;
                    } else {
                        Function2 function2 = (Function2) ((C06E) this.A00).A0T();
                        if (function2 != null) {
                            function2.invoke(interfaceC50513OWf, obj2);
                            break;
                        }
                    }
                }
                break;
            default:
                C24750yX.A0I(obj, obj2);
                ViewOnAttachStateChangeListenerC54165QxU viewOnAttachStateChangeListenerC54165QxU = (ViewOnAttachStateChangeListenerC54165QxU) this.A00;
                String str = viewOnAttachStateChangeListenerC54165QxU.A04;
                IF8 if8 = (IF8) this.A01;
                C38284IEt c38284IEt = if8.A06;
                String str2 = if8.A08;
                String str3 = if8.A09;
                String str4 = if8.A0A;
                String str5 = if8.A07;
                ViewOnAttachStateChangeListenerC54165QxU.A00(if8.A03, viewOnAttachStateChangeListenerC54165QxU, if8.A05, c38284IEt, str2, str3, str4, str5, if8.A02, if8.A0E, this.A05);
                AbstractC22352AkD.A1R(this.A03);
                if (!C24750yX.areEqual(str, str2)) {
                    ((Function2) this.A02).invoke(str, str2);
                }
                return new C2K7(new C22688Apo(11, viewOnAttachStateChangeListenerC54165QxU, this.A04));
        }
        return C0Es.A00;
    }
}
