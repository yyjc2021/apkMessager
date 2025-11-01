package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.2tu */
/* loaded from: classes2.dex */
public abstract class AbstractC63412tu extends AbstractC879847y implements InterfaceC880948m, InterfaceC09350Kg, C4D0 {
    public final InterfaceC09530Lf A00;

    public AbstractC63412tu(InterfaceC09530Lf interfaceC09530Lf, boolean z) {
        this._state$volatile = z ? AbstractC42461tk.A00 : AbstractC42461tk.A01;
        A0P((InterfaceC880948m) interfaceC09530Lf.get(InterfaceC880948m.A00));
        this.A00 = interfaceC09530Lf.plus(this);
    }

    @Override // p000X.AbstractC879847y
    public String A0G() {
        return AbstractC10760Rg.A0Z(AnonymousClass001.A0X(this), " was cancelled");
    }

    @Override // p000X.AbstractC879847y
    public final void A0M(Object obj) {
        if (!(obj instanceof C42821uL)) {
            A0Z(obj);
        } else {
            C42821uL c42821uL = (C42821uL) obj;
            A0a(c42821uL.A00, C42821uL.A01.get(c42821uL) != 0);
        }
    }

    @Override // p000X.AbstractC879847y
    public final void A0O(Throwable th) {
        AbstractC47458MiS.A00(this.A00, th);
    }

    public final void A0X(Integer num, Object obj, Function2 function2) {
        Object objInvoke;
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            AbstractC42721uB.A00(obj, this, function2);
            return;
        }
        if (iIntValue == 2) {
            C24750yX.A0G(function2, 0);
            C0AV.A02(C0AV.A01(obj, this, function2)).resumeWith(C0Es.A00);
            return;
        }
        if (iIntValue != 3) {
            if (iIntValue != 1) {
                throw C18N.A16();
            }
            return;
        }
        try {
            InterfaceC09530Lf interfaceC09530Lf = this.A00;
            Object objA00 = AbstractC42751uE.A00(null, interfaceC09530Lf);
            try {
                if (function2 instanceof AbstractC09620Lt) {
                    C07260Aa.A04(function2, 2);
                    objInvoke = function2.invoke(obj, this);
                } else {
                    objInvoke = C0AV.A00(obj, this, function2);
                }
                if (objA00 != AbstractC42751uE.A00) {
                }
                if (objInvoke != C0AY.A02) {
                    resumeWith(objInvoke);
                }
            } finally {
                AbstractC42751uE.A02(objA00, interfaceC09530Lf);
            }
        } catch (Throwable th) {
            resumeWith(new C0AK(th));
        }
    }

    public void A0Y(Object obj) {
        A0L(obj);
    }

    public void A0Z(Object obj) {
    }

    public void A0a(Throwable th, boolean z) {
        if (this instanceof C43151uw) {
            C43151uw c43151uw = (C43151uw) this;
            if (c43151uw.A00.AGG(th) || z) {
                return;
            }
            AbstractC47458MiS.A00(((AbstractC63412tu) c43151uw).A00, th);
        }
    }

    @Override // p000X.InterfaceC09350Kg
    public final InterfaceC09530Lf getContext() {
        return this.A00;
    }

    @Override // p000X.C4D0
    public InterfaceC09530Lf getCoroutineContext() {
        return this.A00;
    }

    @Override // p000X.InterfaceC09350Kg
    public final void resumeWith(Object obj) throws Throwable {
        Throwable thA00 = C0AW.A00(obj);
        if (thA00 != null) {
            obj = new C42821uL(thA00, false);
        }
        Object objA0E = A0E(obj);
        if (objA0E != AbstractC42461tk.A04) {
            A0Y(objA0E);
        }
    }
}
