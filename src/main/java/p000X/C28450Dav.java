package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.messaging.model.threadkey.ThreadKey;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Dav, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28450Dav implements InterfaceC22181AhA {
    public EnumC26007CNh A00;
    public ThreadKey A01;
    public Function1 A02;

    @Override // p000X.InterfaceC22181AhA
    public int AX0(InterfaceC21908AcS interfaceC21908AcS) {
        return 0;
    }

    @Override // p000X.InterfaceC22181AhA
    public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
        return true;
    }

    @Override // p000X.InterfaceC22181AhA
    public void Bud(Context context, View view, InterfaceC21908AcS interfaceC21908AcS) {
        C24750yX.A0G(interfaceC21908AcS, 2);
        this.A02.invoke(interfaceC21908AcS);
        C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
        ((C27621Cym) AbstractC272018e.A05(83228)).A01(this.A00, this.A01, ((AbstractC187088rA) c131016Ek.A00).A08, AbstractC22363AkO.A0o(c131016Ek));
    }
}
