package p000X;

import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Ta3 */
/* loaded from: classes11.dex */
public final class C58630Ta3 implements UAR, U99 {
    public final C2JQ A00;
    public final U99 A01;
    public final UAR A02;

    public C58630Ta3(U99 u99, UAR uar, Map map) {
        this.A02 = new C58629Ta2(map, C59831TyN.A00(uar, 20));
        this.A01 = u99;
        C2JQ c2jq = C2JP.A00;
        this.A00 = AbstractC56240Ryp.A04();
    }

    @Override // p000X.U99
    public void A3W(InterfaceC10960Sg interfaceC10960Sg, Object obj, Function2 function2, int i) {
        interfaceC10960Sg.DCg(-858296452);
        int iA07 = (i & 6) == 0 ? AbstractC56226RyZ.A07(interfaceC10960Sg, obj) | i : i;
        if ((i & 48) == 0) {
            iA07 |= AbstractC56226RyZ.A08(interfaceC10960Sg, function2);
        }
        if ((i & 384) == 0) {
            iA07 |= AbstractC56226RyZ.A09(interfaceC10960Sg, this);
        }
        if (AbstractC56225RyY.A1P(interfaceC10960Sg, iA07, AbstractC93754aD.A1U(iA07 & 147, 146))) {
            this.A01.A3W(interfaceC10960Sg, obj, function2, (iA07 & 14) | (iA07 & 112));
            boolean zAEi = interfaceC10960Sg.AEi(this) | interfaceC10960Sg.AEi(obj);
            C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
            Object objA0G = C11000Sk.A0G(c11000Sk);
            if (zAEi || objA0G == C10950Sf.A00) {
                objA0G = new C59830TyM(this, obj, 8);
                C11000Sk.A0n(c11000Sk, objA0G);
            }
            TUE.A01(interfaceC10960Sg, obj, (Function1) objA0G);
        } else {
            interfaceC10960Sg.DB8();
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C59836TyS(i, 0, this, obj, function2));
        }
    }

    @Override // p000X.UAR
    public boolean ADP(Object obj) {
        return this.A02.ADP(obj);
    }

    @Override // p000X.UAR
    public Object AHz(String str) {
        return this.A02.AHz(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x003f  */
    @Override // p000X.UAR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Map ChA() {
        C2JQ c2jq = this.A00;
        Object[] objArr = c2jq.A03;
        long[] jArr = c2jq.A02;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                    int iA06 = 8 - AbstractC56224RyX.A06(i, length);
                    for (int i2 = 0; i2 < iA06; i2++) {
                        if ((255 & j) < 128) {
                            this.A01.Cpb(AbstractC56224RyX.A0g(objArr, i, i2));
                        }
                        j >>= 8;
                    }
                    if (iA06 != 8) {
                        break;
                    }
                    if (i == length) {
                        break;
                    }
                    i++;
                }
            }
        }
        return this.A02.ChA();
    }

    @Override // p000X.UAR
    public U7Y Cmc(String str, Function0 function0) {
        return this.A02.Cmc(str, function0);
    }

    @Override // p000X.U99
    public void Cpb(Object obj) {
        this.A01.Cpb(obj);
    }
}
