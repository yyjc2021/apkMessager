package p000X;

/* renamed from: X.Sm3, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57363Sm3 {
    public static final void A00(UA5 ua5, InterfaceC10960Sg interfaceC10960Sg, Object obj, Object obj2, int i, int i2) {
        interfaceC10960Sg.DCg(1439843069);
        int iA03 = (i2 & 6) == 0 ? AbstractC22364AkP.A03(interfaceC10960Sg, ua5) | i2 : i2;
        if ((i2 & 48) == 0) {
            iA03 |= AbstractC56226RyZ.A0C(interfaceC10960Sg, obj);
        }
        if ((i2 & 384) == 0) {
            iA03 |= interfaceC10960Sg.AEe(i) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            iA03 |= AbstractC56226RyZ.A0E(interfaceC10960Sg, obj2);
        }
        if (AbstractC56225RyY.A1P(interfaceC10960Sg, iA03, AbstractC93754aD.A1U(iA03 & 1171, 1170))) {
            ((U99) obj).A3W(interfaceC10960Sg, obj2, AbstractC58461THe.A00(interfaceC10960Sg, new C59834TyQ(i, 1, ua5, obj2), 980966366), 48);
        } else {
            interfaceC10960Sg.DB8();
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C59837TyT(ua5, obj, obj2, i, i2, 0));
        }
    }
}
