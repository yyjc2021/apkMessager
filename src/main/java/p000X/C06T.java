package p000X;

import java.util.ArrayList;

/* renamed from: X.06T */
/* loaded from: classes.dex */
public final class C06T extends C0n4 {
    public int A00;
    public final ArrayList A01 = new ArrayList(32);

    @Override // p000X.C0n4
    public void A08() {
        for (int i = 0; i < this.A00; i++) {
            Object objA0E = A0E(i);
            if (objA0E instanceof C0n4) {
                ((C0n4) objA0E).A04();
            }
        }
    }

    public Object A0F(String str) {
        for (int i = 0; i < this.A00; i++) {
            if (A0G(i).equals(str)) {
                return A0E(i);
            }
        }
        return null;
    }

    public static void A00(C06T c06t, Object obj, String str) {
        if (!c06t.A05) {
            throw AnonymousClass001.A0P("Expected object to be mutable");
        }
        if (str == null || str.isEmpty()) {
            throw AbstractC10760Rg.A04("key=", str);
        }
        ArrayList arrayList = c06t.A01;
        arrayList.add(str);
        arrayList.add(obj);
        c06t.A00++;
    }

    @Override // p000X.C0n4
    public void A05() {
        this.A01.clear();
        this.A00 = 0;
    }

    @Override // p000X.C0n4
    public void A06() {
        int i = this.A00 - 32;
        while (true) {
            int i2 = i - 1;
            if (i <= 0) {
                this.A01.trimToSize();
                return;
            }
            ArrayList arrayList = this.A01;
            arrayList.remove(arrayList.size() - 1);
            arrayList.remove(arrayList.size() - 1);
            i = i2;
        }
    }

    @Override // p000X.C0n4
    public void A07() {
        super.A01.A01.Cmm(this);
    }

    public C066006y A0C(String str) {
        C066006y c066006yA01 = super.A01.A01();
        A0I(c066006yA01, str);
        return c066006yA01;
    }

    public C06T A0D(String str) {
        C06T c06tA02 = super.A01.A02();
        A0I(c06tA02, str);
        return c06tA02;
    }

    public Object A0E(int i) {
        if (i < 0 || i >= this.A00) {
            throw new ArrayIndexOutOfBoundsException(i);
        }
        return this.A01.get((i * 2) + 1);
    }

    public String A0G(int i) {
        if (i < 0 || i >= this.A00) {
            throw new ArrayIndexOutOfBoundsException(i);
        }
        return (String) this.A01.get(i * 2);
    }

    public void A0H() {
        for (int i = 0; i < this.A00; i++) {
            if (A0G(i).equals("%options")) {
                ArrayList arrayList = this.A01;
                int i2 = i * 2;
                arrayList.remove(i2 + 1);
                arrayList.remove(i2);
                this.A00--;
                return;
            }
        }
    }

    public void A0I(C0n4 c0n4, String str) {
        if (c0n4 == null) {
            throw AnonymousClass001.A0J("subParams cannot be null!");
        }
        if (!this.A05) {
            throw AnonymousClass001.A0P("Expected object to be mutable");
        }
        if (str == null || str.isEmpty()) {
            throw AbstractC10760Rg.A04("key=", str);
        }
        if (c0n4.A04 || c0n4.A00 != null) {
            c0n4.A03();
        }
        A00(this, c0n4, str);
        if (c0n4.A04 || c0n4.A00 != null) {
            c0n4.A03();
        }
        c0n4.A00 = this;
    }
}
