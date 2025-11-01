package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.List;

/* renamed from: X.84h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1726084h implements InterfaceC165467o1 {
    public final InterfaceC21901AcL A00;
    public final InterfaceC875945w A01;

    public C1726084h(InterfaceC875945w interfaceC875945w) {
        C24750yX.A0G(interfaceC875945w, 1);
        this.A01 = interfaceC875945w;
        this.A00 = EnumC149266xR.A19;
    }

    @Override // p000X.InterfaceC165467o1
    public C1GB ANG(C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C24750yX.A0G(c44101wk, 0);
        C24750yX.A0G(c1gb, 2);
        C24750yX.A0G(interfaceC21908AcS, 3);
        Context context = c44101wk.A0C;
        C24750yX.A0C(context);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        return new C1726184i(C1BN.A06(interfaceC90234Iy), c1gb, this.A01, interfaceC21908AcS);
    }

    @Override // p000X.InterfaceC163077jr
    public /* bridge */ /* synthetic */ Object AoT() {
        return this.A00;
    }
}
