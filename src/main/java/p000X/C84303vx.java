package p000X;

import java.util.ArrayList;

/* renamed from: X.3vx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C84303vx {
    public C84273vu A00;
    public final ArrayList A02 = new ArrayList();
    public C84313vy A01 = new C84313vy();

    public C84303vx(C84273vu c84273vu) {
        this.A00 = c84273vu;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(C91044Mv c91044Mv, InterfaceC93214Yh interfaceC93214Yh, C84303vx c84303vx, int i) {
        boolean z;
        boolean z2;
        C84313vy c84313vy = c84303vx.A01;
        Integer[] numArr = c91044Mv.A11;
        Integer num = numArr[0];
        c84313vy.A06 = num;
        Integer num2 = numArr[1];
        c84313vy.A07 = num2;
        c84313vy.A00 = c91044Mv.A07();
        c84313vy.A05 = c91044Mv.A06();
        c84313vy.A09 = false;
        c84313vy.A01 = i;
        Integer num3 = C0RG.A0C;
        boolean z3 = num == num3;
        boolean z4 = num2 == num3;
        if (z3) {
            z = c91044Mv.A01 > 0.0f;
        }
        if (z4) {
            z2 = c91044Mv.A01 > 0.0f;
        }
        if (z && c91044Mv.A0x[0] == 4) {
            c84313vy.A06 = C0RG.A00;
        }
        if (z2 && c91044Mv.A0x[1] == 4) {
            c84313vy.A07 = C0RG.A00;
        }
        interfaceC93214Yh.Bjq(c91044Mv, c84313vy);
        c91044Mv.A0F(c84313vy.A04);
        c91044Mv.A0E(c84313vy.A03);
        c91044Mv.A0p = c84313vy.A08;
        int i2 = c84313vy.A02;
        c91044Mv.A08 = i2;
        c91044Mv.A0p = i2 > 0;
        c84313vy.A01 = 0;
        return c84313vy.A09;
    }

    public void A01(C84273vu c84273vu) {
        ArrayList arrayList = this.A02;
        arrayList.clear();
        ArrayList arrayList2 = ((AbstractC91034Mu) c84273vu).A00;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            C91044Mv c91044Mv = (C91044Mv) arrayList2.get(i);
            Integer num = c91044Mv.A11[0];
            Integer num2 = C0RG.A0C;
            if (num == num2 || c91044Mv.A11[1] == num2) {
                arrayList.add(c91044Mv);
            }
        }
        c84273vu.A0A.A07 = true;
    }
}
