package p000X;

import androidx.compose.p002ui.layout.WindowInsetsRulers;

/* loaded from: classes8.dex */
public final class K2M implements WindowInsetsRulers {
    public final InterfaceC44635Kzu A00;
    public final InterfaceC44635Kzu A01;
    public final String A02;

    public K2M(String str) {
        this.A02 = str;
        this.A00 = new K2L(str);
        this.A01 = new K2L(AbstractC10760Rg.A0Z(str, " maximum"));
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
