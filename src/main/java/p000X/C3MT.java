package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.io.PrintStream;

/* renamed from: X.3MT, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C3MT {
    public static final Integer A00;
    public static final String[] A01 = {"System.out", "stdout", "sysout"};
    public static final Integer A02;

    /* JADX WARN: Removed duplicated region for block: B:25:0x005b  */
    static {
        Integer num;
        Integer num2;
        String property = System.getProperty("slf4j.internal.report.stream");
        if (property == null || property.isEmpty()) {
            num = C0RG.A00;
            break;
        }
        String[] strArr = A01;
        int i = 0;
        while (!strArr[i].equalsIgnoreCase(property)) {
            i++;
            if (i >= 3) {
                num = C0RG.A00;
                break;
            }
        }
        num = C0RG.A01;
        A02 = num;
        String property2 = System.getProperty("slf4j.internal.verbosity");
        if (property2 == null || property2.isEmpty()) {
            num2 = C0RG.A01;
        } else if (property2.equalsIgnoreCase("DEBUG")) {
            num2 = C0RG.A00;
        } else if (property2.equalsIgnoreCase("ERROR")) {
            num2 = C0RG.A0N;
        } else if (property2.equalsIgnoreCase("WARN")) {
            num2 = C0RG.A0C;
        }
        A00 = num2;
    }

    public static PrintStream A00() {
        return A02.intValue() != 1 ? System.err : System.out;
    }

    @NeverInline
    public static final void A01(String str) {
        if (AbstractC69203Et.A00(C0RG.A0C) >= AbstractC69203Et.A00(A00)) {
            A00().println(AbstractC10760Rg.A0Z("SLF4J(W): ", str));
        }
    }

    @NeverInline
    public static final void A02(String str, Throwable th) {
        A00().println(AbstractC10760Rg.A0Z("SLF4J(E): ", str));
        A00().println("SLF4J(E): Reported exception:");
        th.printStackTrace(A00());
    }
}
