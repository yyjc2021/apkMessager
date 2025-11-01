package p000X;

import com.facebook.messaging.mentions.plugins.globalrows.theme.ThemeRowSupplier;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.ABa, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21170ABa implements InterfaceC162337iZ {
    public final /* synthetic */ C0X0 A00;
    public final /* synthetic */ C273418w A01;
    public final /* synthetic */ InterfaceC187048r6 A02;
    public final /* synthetic */ ThemeRowSupplier A03;
    public final /* synthetic */ ThreadKey A04;

    public C21170ABa(C0X0 c0x0, C273418w c273418w, InterfaceC187048r6 interfaceC187048r6, ThemeRowSupplier themeRowSupplier, ThreadKey threadKey) {
        this.A03 = themeRowSupplier;
        this.A00 = c0x0;
        this.A04 = threadKey;
        this.A02 = interfaceC187048r6;
        this.A01 = c273418w;
    }

    @Override // p000X.InterfaceC162337iZ
    public void Buj(C137756cn c137756cn) {
        C24750yX.A0G(c137756cn, 0);
        C273418w.A0G(this.A03.A01);
        C0X0 c0x0 = this.A00;
        ThreadKey threadKey = this.A04;
        InterfaceC187048r6 interfaceC187048r6 = this.A02;
        C157397Zw.A00(c0x0, EnumC680338f.A03, threadKey, interfaceC187048r6.AiP(), interfaceC187048r6.B0P(), interfaceC187048r6.BIk(), "command");
        ((GSY) C273418w.A0D(this.A01)).A06(threadKey, "command");
        c137756cn.A00();
    }
}
