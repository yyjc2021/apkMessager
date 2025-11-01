package p000X;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.5qT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C122895qT implements InterfaceC164237lo {
    public C122905qU A00;
    public boolean A01;

    /*  JADX ERROR: ConcurrentModificationException in pass: ConstructorVisitor
        java.util.ConcurrentModificationException
        	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1095)
        	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1049)
        	at jadx.core.dex.visitors.ConstructorVisitor.insertPhiInsn(ConstructorVisitor.java:139)
        	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:91)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    private final java.util.Set A00(
    /*  JADX ERROR: ConcurrentModificationException in pass: ConstructorVisitor
        java.util.ConcurrentModificationException
        	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1095)
        	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1049)
        	at jadx.core.dex.visitors.ConstructorVisitor.insertPhiInsn(ConstructorVisitor.java:139)
        	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:91)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r5v0 ??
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

    private final void A01(C122905qU c122905qU, Set set) {
        set.addAll(c122905qU.A01);
        Iterator itA0u = C18O.A0u(c122905qU.A00);
        while (itA0u.hasNext()) {
            A01((C122905qU) itA0u.next(), set);
        }
    }

    @Override // p000X.InterfaceC164237lo
    public void A54(String str, Object obj) {
        C24750yX.A0G(str, 0);
        C122905qU c122905qU = this.A00;
        C122905qU c122905qU2 = c122905qU;
        char[] charArray = str.toCharArray();
        C24750yX.A0C(charArray);
        for (char c : charArray) {
            Map map = c122905qU.A00;
            Character chValueOf = Character.valueOf(c);
            c122905qU = (C122905qU) map.get(chValueOf);
            if (c122905qU == null) {
                c122905qU = new C122905qU();
                c122905qU2.A00.put(chValueOf, c122905qU);
            }
            c122905qU2 = c122905qU;
        }
        c122905qU.A01.add(obj);
    }

    @Override // p000X.InterfaceC164237lo
    public List CuH(String str) {
        return AbstractC12100Xa.A0m(A00(this.A00, str, 0));
    }

    @Override // p000X.InterfaceC164237lo
    public void clear() {
        C122905qU c122905qU = this.A00;
        c122905qU.A00.clear();
        c122905qU.A01.clear();
    }
}
