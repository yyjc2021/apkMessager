package p000X;

import java.io.IOException;
import java.io.Writer;

/* renamed from: X.0JL, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0JL implements InterfaceC09200Jj {
    public static C0JL A00;

    public static synchronized C0JL A00() {
        C0JL c0jl;
        c0jl = A00;
        if (c0jl == null) {
            c0jl = new C0JL();
            A00 = c0jl;
        }
        return c0jl;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0Jj] */
    @Override // p000X.InterfaceC09200Jj
    public void AQq(C0n4 c0n4, Writer writer) throws IOException {
        C08360Ew c08360Ew = new C08360Ew(writer);
        C06T c06t = (C06T) c0n4;
        int i = c06t.A00;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                writer.write(38);
            }
            c08360Ew.write(c06t.A0G(i2));
            Object objA0E = c06t.A0E(i2);
            writer.write(61);
            if (objA0E != null) {
                if (objA0E instanceof String) {
                    c08360Ew.write((String) objA0E);
                } else if (objA0E instanceof Number) {
                    ((C0IA) C0IA.A01.get()).A00(c08360Ew, (Number) objA0E);
                } else {
                    if (!(objA0E instanceof C0n4)) {
                        throw AnonymousClass001.A0L(AbstractC10760Rg.A12("The type of '", c06t.A0G(i2), " is ", objA0E.getClass().toString(), " is not allowed"));
                    }
                    C0n4 c0n42 = (C0n4) objA0E;
                    C0JL c0jl = this;
                    ?? r0 = c0n42.A02;
                    if (r0 != 0) {
                        c0jl = r0;
                    }
                    c0jl.AQq(c0n42, c08360Ew);
                }
            }
        }
    }
}
