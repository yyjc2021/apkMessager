package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.2vT */
/* loaded from: classes2.dex */
public abstract class AbstractC64162vT implements Cloneable {
    /* renamed from: A01 */
    public AbstractC64162vT clone() {
        try {
            Object objClone = super.clone();
            if (objClone != null) {
                return (AbstractC64162vT) objClone;
            }
            C24750yX.A0K(objClone, "null cannot be cast to non-null type com.facebook.litho.StateContainer");
            throw C0RU.createAndThrow();
        } catch (CloneNotSupportedException e) {
            throw AnonymousClass001.A0U(e);
        }
    }

    public void A02(C52122Sr c52122Sr) {
        Object obj;
        if (this instanceof C52062Sk) {
            C52062Sk c52062Sk = (C52062Sk) this;
            Object[] objArr = c52122Sr.A01;
            int i = c52122Sr.A00;
            if (i == Integer.MIN_VALUE) {
                c52062Sk.A08 = AnonymousClass001.A1U(objArr[0]);
                return;
            } else {
                if (i == 0) {
                    c52062Sk.A02 = (EnumC52112Sq) objArr[0];
                    return;
                }
                return;
            }
        }
        if (this instanceof C52032Sh) {
            C52032Sh c52032Sh = (C52032Sh) this;
            Object[] objArr2 = c52122Sr.A01;
            int i2 = c52122Sr.A00;
            if (i2 == Integer.MIN_VALUE) {
                obj = objArr2[0];
            } else if (i2 != 0) {
                return;
            } else {
                obj = (ImmutableList) objArr2[0];
            }
            c52032Sh.A00 = (ImmutableList) obj;
            return;
        }
        if ((this instanceof C33V) || (this instanceof C53642aE)) {
            return;
        }
        if (!(this instanceof C2S6)) {
            if (!(this instanceof C45161yc)) {
                throw AnonymousClass001.A0q("Kotlin states should not be updated through applyStateUpdate calls");
            }
            return;
        }
        C2S6 c2s6 = (C2S6) this;
        if (c52122Sr.A00 == 0) {
            boolean z = c2s6.A02;
            Boolean boolValueOf = Boolean.valueOf(z);
            if (boolValueOf != null) {
                boolValueOf = Boolean.valueOf(!z);
            }
            c2s6.A02 = boolValueOf.booleanValue();
        }
    }
}
