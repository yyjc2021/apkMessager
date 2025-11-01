package p000X;

/* renamed from: X.SkI, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57284SkI {
    public Object A00(C57099Sdq c57099Sdq) {
        if (this instanceof C56448S6x) {
            C56448S6x c56448S6x = (C56448S6x) this;
            if (c57099Sdq == c56448S6x.A01) {
                Object value = c56448S6x.A00.getValue();
                if (value == null) {
                    return null;
                }
                return value;
            }
        } else {
            if (this instanceof C56449S6y) {
                throw AnonymousClass001.A0P("");
            }
            UC7 uc7 = ((C56447S6w) this).A00;
            if (c57099Sdq == AbstractC57743SuR.A00) {
                return ((C58689Tb1) uc7).A00.getValue();
            }
        }
        AbstractC58463THh.A01("Check failed.");
        throw C0RU.createAndThrow();
    }

    public boolean A01(C57099Sdq c57099Sdq) {
        if (this instanceof C56448S6x) {
            return C18O.A1W(c57099Sdq, ((C56448S6x) this).A01);
        }
        if (this instanceof C56449S6y) {
            return false;
        }
        return C18O.A1W(c57099Sdq, AbstractC57743SuR.A00);
    }
}
