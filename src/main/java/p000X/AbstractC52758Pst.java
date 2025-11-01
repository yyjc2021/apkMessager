package p000X;

/* renamed from: X.Pst, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC52758Pst {
    public PDZ A00;
    public Class A01;

    public void A00(Object obj, Object obj2) {
        if (!(this instanceof PJe)) {
            PJf pJf = (PJf) this;
            if (!obj.equals(((AbstractC52758Pst) pJf).A00._roid.A00.key)) {
                throw C18O.A0S(AbstractC76793hO.A00(128), obj.toString(), "] that wasn't previously registered.");
            }
            pJf.A00.A03(pJf.A01, pJf.A02, obj2);
            return;
        }
        PJe pJe = (PJe) this;
        if (obj.equals(((AbstractC52758Pst) pJe).A00._roid.A00.key)) {
            pJe.A00.A0P(pJe.A01, obj2);
            return;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(AbstractC76793hO.A00(128));
        sbA0k.append(obj);
        throw AnonymousClass001.A0M(AbstractC76793hO.A00(356), sbA0k);
    }
}
