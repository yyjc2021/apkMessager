package p000X;

import java.util.ArrayList;

/* renamed from: X.DUh, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28313DUh implements InterfaceC44614KzY {
    public int A00;
    public int A01;
    public C49632Go A02;
    public AbstractC89014Dc A03;
    public ArrayList A04;

    public static final int A00(String str, int i, int i2) {
        if (str != null) {
            try {
                C22960AuX c22960AuXA0A = AbstractC22737Aql.A0A(str);
                float f = c22960AuXA0A.A00;
                int iIntValue = c22960AuXA0A.A01.intValue();
                if (iIntValue != 0) {
                    if (iIntValue == 1) {
                        f = (f * i) / 100.0f;
                    }
                }
                return (int) f;
            } catch (C39712Ith unused) {
                AbstractC36971HgL.A02("AvatarExpressionsInteractiveContainerLayoutResult", AbstractC10760Rg.A0Z("Error parsing size : ", str));
                return i2;
            }
        }
        return i2;
    }

    @Override // p000X.InterfaceC44614KzY
    public InterfaceC44614KzY AeS(int i) {
        return ((CT8) this.A04.get(i)).A02;
    }

    @Override // p000X.InterfaceC44614KzY
    public int Aea() {
        return this.A04.size();
    }

    @Override // p000X.InterfaceC44614KzY
    public Object Avo() {
        return null;
    }

    @Override // p000X.InterfaceC44614KzY
    public int B4A() {
        return 0;
    }

    @Override // p000X.InterfaceC44614KzY
    public int B4B() {
        return 0;
    }

    @Override // p000X.InterfaceC44614KzY
    public int B4C() {
        return 0;
    }

    @Override // p000X.InterfaceC44614KzY
    public int B4E() {
        return 0;
    }

    @Override // p000X.InterfaceC44614KzY
    public AbstractC89014Dc B9f() {
        return this.A03;
    }

    @Override // p000X.InterfaceC44614KzY
    public int BPA(int i) {
        return ((CT8) this.A04.get(i)).A00;
    }

    @Override // p000X.InterfaceC44614KzY
    public int BPY(int i) {
        return ((CT8) this.A04.get(i)).A01;
    }

    @Override // p000X.InterfaceC44614KzY
    public int getHeight() {
        return this.A00;
    }

    @Override // p000X.InterfaceC44614KzY
    public int getWidth() {
        return this.A01;
    }
}
