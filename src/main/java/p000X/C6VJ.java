package p000X;

import android.os.Handler;
import android.os.Looper;
import com.google.common.collect.ImmutableList;
import java.util.Set;

/* renamed from: X.6VJ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6VJ extends C79Z implements InterfaceC22217Ahu {
    public final InterfaceC164587mR A00;
    public final Set A01 = new C0SN(0);
    public final Set A03 = new C0SN(0);
    public final Handler A02 = new Handler(Looper.getMainLooper());

    public C6VJ(InterfaceC163697ks interfaceC163697ks, InterfaceC164587mR interfaceC164587mR) {
        interfaceC163697ks.Cm5(this);
        this.A00 = interfaceC164587mR;
    }

    public static final ImmutableList A00(C6VJ c6vj) {
        ImmutableList.Builder builder = ImmutableList.builder();
        builder.addAll(c6vj.A03);
        ImmutableList immutableListBuild = builder.build();
        C24750yX.A0C(immutableListBuild);
        return immutableListBuild;
    }

    @Override // p000X.InterfaceC22217Ahu
    public void Ce1(C208919wN c208919wN) {
        C24750yX.A0G(c208919wN, 0);
        this.A03.remove(c208919wN);
    }

    @Override // p000X.InterfaceC22217Ahu
    public void Ce2(C208919wN c208919wN) {
        C24750yX.A0G(c208919wN, 0);
        this.A03.add(c208919wN);
    }

    @Override // p000X.InterfaceC22217Ahu
    public void Ce3(String str) {
        this.A01.remove(str);
    }

    @Override // p000X.InterfaceC22217Ahu
    public void Ce4(String str) {
        this.A02.post(new ASW(this, str));
    }

    @Override // p000X.InterfaceC22217Ahu
    public void Ce6(String str) {
        this.A01.add(str);
    }
}
