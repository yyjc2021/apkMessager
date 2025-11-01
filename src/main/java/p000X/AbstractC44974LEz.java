package p000X;

/* renamed from: X.LEz, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC44974LEz {
    public final int A00;
    public final AbstractC44974LEz A01;

    public AbstractC44974LEz(AbstractC44974LEz abstractC44974LEz, int i) {
        this.A00 = i;
        this.A01 = abstractC44974LEz;
    }

    /*  JADX ERROR: ConcurrentModificationException in pass: ConstructorVisitor
        java.util.ConcurrentModificationException
        	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1095)
        	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1049)
        	at jadx.core.dex.visitors.ConstructorVisitor.insertPhiInsn(ConstructorVisitor.java:139)
        	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:91)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    private p000X.C679637x A00(
    /*  JADX ERROR: ConcurrentModificationException in pass: ConstructorVisitor
        java.util.ConcurrentModificationException
        	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1095)
        	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1049)
        	at jadx.core.dex.visitors.ConstructorVisitor.insertPhiInsn(ConstructorVisitor.java:139)
        	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:91)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r6v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:224)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:169)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:405)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */

    /* JADX WARN: Removed duplicated region for block: B:31:0x0063  */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.ECQ, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C679637x A01(C679637x c679637x) {
        ?? r1;
        C679637x c679637x2;
        if (c679637x == null) {
            return null;
        }
        C679637x c679637xA00 = A00(c679637x);
        if (c679637xA00 != null) {
            return c679637xA00;
        }
        boolean z = this instanceof C44973LEy;
        if (z ? AnonymousClass001.A1P(this.A00, 5) : this instanceof C46053Log ? AnonymousClass001.A1O(this.A00) : AnonymousClass001.A1P(this.A00, 3)) {
            return c679637xA00;
        }
        if (z) {
            C679637x c679637x3 = new C679637x();
            int iA07 = c679637x.A07();
            if (iA07 != 0) {
                AbstractC165647oU.A1G(c679637x, c679637x3, iA07);
                c679637x2 = c679637x3;
            } else {
                c679637x2 = null;
            }
        } else if (this instanceof C46053Log) {
            C679637x c679637x4 = new C679637x();
            int iA08 = c679637x.A08(6);
            if (iA08 != 0) {
                AbstractC165647oU.A1G(c679637x, c679637x4, iA08);
                c679637x2 = c679637x4;
            }
        } else if (this instanceof C46052Lof) {
            C679637x c679637x5 = new C679637x();
            int iA082 = c679637x.A08(26);
            if (iA082 != 0) {
                AbstractC165647oU.A1G(c679637x, r1, iA082);
                c679637x2 = r1;
                r1 = c679637x5;
            }
        } else {
            Object obj = new Object();
            int iA083 = c679637x.A08(6);
            if (iA083 != 0) {
                AbstractC165647oU.A1G(c679637x, r1, iA083);
                c679637x2 = r1;
                r1 = obj;
            }
        }
        AbstractC44974LEz abstractC44974LEz = this.A01;
        return abstractC44974LEz == null ? c679637x2 : abstractC44974LEz.A01(c679637x2);
    }
}
