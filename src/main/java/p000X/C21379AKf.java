package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.AKf, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21379AKf implements InterfaceC22181AhA {
    public final ThreadKey A00;
    public final InterfaceC22181AhA A01;
    public final InterfaceC90084Ig A02;
    public final String A03;

    public C21379AKf(ThreadKey threadKey, InterfaceC22181AhA interfaceC22181AhA, InterfaceC90084Ig interfaceC90084Ig, String str) {
        C18Q.A0W(interfaceC90084Ig, threadKey, str);
        this.A02 = interfaceC90084Ig;
        this.A00 = threadKey;
        this.A03 = str;
        this.A01 = interfaceC22181AhA;
    }

    @Override // p000X.InterfaceC22181AhA
    public int AX0(InterfaceC21908AcS interfaceC21908AcS) {
        C24750yX.A0G(interfaceC21908AcS, 0);
        return this.A01.AX0(interfaceC21908AcS);
    }

    @Override // p000X.InterfaceC22181AhA
    public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
        C24750yX.A0G(interfaceC21908AcS, 0);
        return this.A01.BVO(interfaceC21908AcS);
    }

    @Override // p000X.InterfaceC22181AhA
    public void Bud(Context context, View view, InterfaceC21908AcS interfaceC21908AcS) {
        AbstractC93764aE.A13(context, view, interfaceC21908AcS);
        if (AbstractC169587wD.A00(interfaceC21908AcS)) {
            this.A01.Bud(context, view, interfaceC21908AcS);
            return;
        }
        AbstractC272018e.A05(68575);
        InterfaceC90084Ig interfaceC90084Ig = this.A02;
        ThreadKey threadKey = this.A00;
        String str = this.A03;
        C0X0 c0x0BjJ = interfaceC90084Ig.BjJ();
        if (c0x0BjJ != null) {
            C157627aL.A00(c0x0BjJ, threadKey, str);
        }
    }
}
