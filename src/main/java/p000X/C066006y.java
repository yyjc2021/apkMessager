package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;

/* renamed from: X.06y */
/* loaded from: classes.dex */
public final class C066006y extends C0n4 {
    public final ArrayList A00 = new ArrayList(16);

    public static void A00(C066006y c066006y, Object obj) {
        if (!c066006y.A05) {
            throw AnonymousClass001.A0P("Expected object to be mutable");
        }
        c066006y.A00.add(obj);
    }

    @Override // p000X.C0n4
    public void A05() {
        this.A00.clear();
    }

    @Override // p000X.C0n4
    public void A06() {
        ArrayList arrayList = this.A00;
        int size = arrayList.size() - 32;
        while (true) {
            int i = size - 1;
            if (size <= 0) {
                arrayList.trimToSize();
                return;
            } else {
                arrayList.remove(arrayList.size() - 1);
                size = i;
            }
        }
    }

    @Override // p000X.C0n4
    public void A07() {
        this.A01.A00.Cmm(this);
    }

    @Override // p000X.C0n4
    public void A08() {
        ArrayList arrayList = this.A00;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof C0n4) {
                ((C0n4) obj).A04();
            }
        }
    }

    @NeverInline
    public C066006y A0C() {
        C066006y c066006yA01 = this.A01.A01();
        A0E(c066006yA01);
        return c066006yA01;
    }

    public C06T A0D() {
        C06T c06tA02 = this.A01.A02();
        A0E(c06tA02);
        return c06tA02;
    }

    public void A0E(C0n4 c0n4) {
        if (!this.A05) {
            throw AnonymousClass001.A0P("Expected object to be mutable");
        }
        if (c0n4.A04 || c0n4.A00 != null) {
            c0n4.A03();
        }
        A00(this, c0n4);
        if (c0n4.A04 || c0n4.A00 != null) {
            c0n4.A03();
        }
        c0n4.A00 = this;
    }
}
