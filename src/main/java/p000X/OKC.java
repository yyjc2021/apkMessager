package p000X;

import java.util.List;

/* loaded from: classes9.dex */
public final class OKC extends RuntimeException {
    public List trace;

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Composition stack when thrown:");
        sbA0k.append('\n');
        List list = this.trace;
        C09H c09hA1O = AbstractC16950jO.A1O();
        C22190sv c22190svA0B = C0X7.A0B(list);
        if (0 < c22190svA0B.size()) {
            c22190svA0B.get(0);
            throw AnonymousClass001.A0R("getFunctionName");
        }
        C22190sv c22190svA0B2 = C0X7.A0B(AbstractC16950jO.A1P(c09hA1O));
        int size = c22190svA0B2.size();
        for (int i = 0; i < size; i++) {
            AbstractC93764aE.A17("\tat ", (String) c22190svA0B2.get(i), sbA0k);
            sbA0k.append('\n');
        }
        return C24750yX.A03(sbA0k);
    }
}
