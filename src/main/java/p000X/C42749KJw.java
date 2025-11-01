package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Stack;

/* renamed from: X.KJw, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42749KJw implements InterfaceC44583Kz3 {
    public Integer A00;
    public Object A01;
    public String A02;
    public final Stack A03;
    public final Stack A04;
    public final C36624HaZ A05;
    public final C42750KJx A06;

    @NeverInline
    public C42749KJw(C36624HaZ c36624HaZ, Iterator it) {
        Stack stack = new Stack();
        this.A04 = stack;
        Stack stack2 = new Stack();
        this.A03 = stack2;
        this.A06 = new C42750KJx();
        this.A05 = c36624HaZ;
        stack.add(it);
        stack2.add(EnumC39806IvD.ReadObject);
    }

    @Override // p000X.InterfaceC44583Kz3
    public Integer BlV() {
        EnumC39806IvD enumC39806IvD;
        Integer num;
        this.A02 = null;
        this.A00 = null;
        Stack stack = this.A03;
        EnumC39806IvD enumC39806IvD2 = (EnumC39806IvD) stack.peek();
        Stack stack2 = this.A04;
        Iterator it = (Iterator) stack2.peek();
        int iOrdinal = enumC39806IvD2.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                if (iOrdinal == 2) {
                    stack.pop();
                    stack.push(EnumC39806IvD.ObjectReadName);
                } else if (iOrdinal == 3) {
                    this.A00 = C0RG.A00;
                    stack.pop();
                    enumC39806IvD = EnumC39806IvD.ArrayReadValue;
                } else if (iOrdinal == 4) {
                    this.A01 = null;
                    if (it.hasNext()) {
                        this.A01 = it.next();
                    } else {
                        this.A00 = C0RG.A01;
                        stack2.pop();
                        stack.pop();
                    }
                }
                Object obj = this.A01;
                if (obj == null) {
                    num = C0RG.A1O;
                } else if (obj instanceof Boolean) {
                    num = C0RG.A1G;
                } else if (obj instanceof Number) {
                    num = C0RG.A15;
                } else if (obj instanceof LDQ) {
                    num = C0RG.A0u;
                } else if (obj instanceof String) {
                    num = C0RG.A0j;
                } else if (obj instanceof List) {
                    stack2.push(((List) obj).iterator());
                    stack.push(EnumC39806IvD.ArrayReadValue);
                    num = C0RG.A00;
                } else {
                    if (!(obj instanceof Map)) {
                        throw AnonymousClass001.A0P(AnonymousClass001.A0Z(obj, "unknown value type", AnonymousClass001.A0k()));
                    }
                    stack2.push(AnonymousClass001.A12((Map) obj));
                    stack.push(EnumC39806IvD.ObjectReadName);
                    num = C0RG.A0C;
                }
                this.A00 = num;
            } else {
                this.A01 = null;
                if (it.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(it);
                    this.A02 = AnonymousClass001.A0j(entryA13);
                    this.A01 = entryA13.getValue();
                    this.A00 = C0RG.A0Y;
                    stack.pop();
                    enumC39806IvD = EnumC39806IvD.ObjectReadValue;
                } else {
                    this.A00 = C0RG.A0N;
                    stack.pop();
                    stack2.pop();
                }
            }
            return this.A00;
        }
        this.A00 = C0RG.A0C;
        stack.pop();
        enumC39806IvD = EnumC39806IvD.ObjectReadName;
        stack.push(enumC39806IvD);
        return this.A00;
    }

    @Override // p000X.InterfaceC44583Kz3
    public String Cgs() {
        return this.A02;
    }

    @Override // p000X.InterfaceC44583Kz3
    public Integer Cgt() {
        return this.A00;
    }

    @Override // p000X.InterfaceC44583Kz3
    public InterfaceC44636Kzv Cgu() {
        C42750KJx c42750KJx = this.A06;
        c42750KJx.A00 = this.A01;
        return c42750KJx;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0021 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x000b A[SYNTHETIC] */
    @Override // p000X.InterfaceC44583Kz3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void DB9() {
        Integer num = this.A00;
        Integer num2 = C0RG.A00;
        if (num != num2 && num != C0RG.A0C) {
            return;
        }
        int i = 1;
        while (true) {
            Integer numBlV = BlV();
            if (numBlV == num2 || numBlV == C0RG.A0C) {
                i++;
                if (i != 0) {
                    return;
                }
            } else if (numBlV == C0RG.A01 || numBlV == C0RG.A0N) {
                i--;
                if (i != 0) {
                }
            }
        }
    }
}
