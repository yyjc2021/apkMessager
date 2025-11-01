package p000X;

/* renamed from: X.7xz */
/* loaded from: classes5.dex */
public abstract class AbstractC170677xz {
    public static final CharSequence A00(InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(interfaceC164647mX, 0);
        if (interfaceC164647mX instanceof C5W2) {
            CharSequence charSequence = ((C5W2) interfaceC164647mX).A02;
            if (charSequence != null) {
                return AbstractC18130li.A0A(charSequence);
            }
            return null;
        }
        if (interfaceC164647mX instanceof C113955Wf) {
            C113955Wf c113955Wf = (C113955Wf) interfaceC164647mX;
            String strA00 = C83s.A00(c113955Wf);
            return strA00 == null ? AbstractC18130li.A0A(c113955Wf.A0C).toString() : strA00;
        }
        C186288pk c186288pkA0U = AbstractC165607oQ.A0U(interfaceC164647mX, C1298569k.A00);
        if (c186288pkA0U != null) {
            return (CharSequence) c186288pkA0U.A00;
        }
        return null;
    }
}
