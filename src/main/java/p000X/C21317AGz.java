package p000X;

import java.io.Serializable;
import java.util.Arrays;
import redex.C$StoreFenceHelper;

/* renamed from: X.AGz, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21317AGz implements InterfaceC36431HSl, Serializable, Cloneable {
    public static final C58942lE A00 = new C58942lE("threadId", (byte) 11, 1);
    public static final C58942lE A01 = new C58942lE("threadType", (byte) 8, 2);
    public String threadId;
    public EnumC198549Zl threadType;

    public static C21317AGz A00(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0o();
        String strA0l = null;
        EnumC198549Zl enumC198549Zl = null;
        while (true) {
            C58942lE c58942lEA0h = abstractC30253EFc.A0h();
            byte b = c58942lEA0h.A00;
            if (b == 0) {
                abstractC30253EFc.A0p();
                C21317AGz c21317AGz = new C21317AGz();
                c21317AGz.threadId = strA0l;
                c21317AGz.threadType = enumC198549Zl;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c21317AGz;
            }
            short s = c58942lEA0h.A03;
            if (s != 1) {
                if (s == 2 && b == 8) {
                    int iA0f = abstractC30253EFc.A0f();
                    enumC198549Zl = iA0f != 0 ? iA0f != 1 ? iA0f != 2 ? iA0f != 3 ? null : EnumC198549Zl.COMMUNITY_SUB_THREAD : EnumC198549Zl.COMMUNITY_CHANNEL : EnumC198549Zl.GROUP : EnumC198549Zl.CANONICAL;
                } else {
                    TIF.A00(abstractC30253EFc, b);
                }
            } else if (b == 11) {
                strA0l = abstractC30253EFc.A0l();
            } else {
                TIF.A00(abstractC30253EFc, b);
            }
        }
    }

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.threadId != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.threadId);
        }
        if (this.threadType != null) {
            abstractC30253EFc.A0y(A01);
            EnumC198549Zl enumC198549Zl = this.threadType;
            abstractC30253EFc.A0w(enumC198549Zl == null ? 0 : enumC198549Zl.value);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C21317AGz) {
                    C21317AGz c21317AGz = (C21317AGz) obj;
                    String str = this.threadId;
                    boolean zA1S = AnonymousClass001.A1S(str);
                    String str2 = c21317AGz.threadId;
                    if (GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                        EnumC198549Zl enumC198549Zl = this.threadType;
                        boolean zA1S2 = AnonymousClass001.A1S(enumC198549Zl);
                        EnumC198549Zl enumC198549Zl2 = c21317AGz.threadType;
                        if (!GTE.A06(enumC198549Zl, enumC198549Zl2, zA1S2, AnonymousClass001.A1S(enumC198549Zl2))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.deepHashCode(new Object[]{this.threadId, this.threadType});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
