package p000X;

import androidx.compose.p002ui.layout.WindowInsetsRulers;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes8.dex */
public final class K2N implements WindowInsetsRulers {
    public final InterfaceC44635Kzu A00;
    public final InterfaceC44635Kzu A01;
    public final String A02;
    public final WindowInsetsRulers[] A03;

    public K2N(String str, WindowInsetsRulers[] windowInsetsRulersArr) {
        this.A02 = str;
        this.A03 = windowInsetsRulersArr;
        ArrayList arrayListA0u = AnonymousClass001.A0u(windowInsetsRulersArr.length);
        for (WindowInsetsRulers windowInsetsRulers : windowInsetsRulersArr) {
            arrayListA0u.add(windowInsetsRulers.AhV());
        }
        InterfaceC44635Kzu[] interfaceC44635KzuArr = (InterfaceC44635Kzu[]) arrayListA0u.toArray(new InterfaceC44635Kzu[0]);
        this.A00 = new K2K((InterfaceC44635Kzu[]) Arrays.copyOf(interfaceC44635KzuArr, interfaceC44635KzuArr.length));
        WindowInsetsRulers[] windowInsetsRulersArr2 = this.A03;
        ArrayList arrayListA0u2 = AnonymousClass001.A0u(windowInsetsRulersArr2.length);
        for (WindowInsetsRulers windowInsetsRulers2 : windowInsetsRulersArr2) {
            arrayListA0u2.add(windowInsetsRulers2.AyA());
        }
        InterfaceC44635Kzu[] interfaceC44635KzuArr2 = (InterfaceC44635Kzu[]) arrayListA0u2.toArray(new InterfaceC44635Kzu[0]);
        this.A01 = new K2K((InterfaceC44635Kzu[]) Arrays.copyOf(interfaceC44635KzuArr2, interfaceC44635KzuArr2.length));
    }

    @Override // androidx.compose.p002ui.layout.WindowInsetsRulers
    public InterfaceC44635Kzu AhV() {
        return this.A00;
    }

    @Override // androidx.compose.p002ui.layout.WindowInsetsRulers
    public InterfaceC44635Kzu AyA() {
        return this.A01;
    }

    public String toString() {
        return this.A02;
    }
}
