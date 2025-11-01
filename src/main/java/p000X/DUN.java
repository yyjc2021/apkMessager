package p000X;

import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.presence.note.p096ui.creation.prompts.C0227x7e217960;
import java.util.List;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* loaded from: classes6.dex */
public final class DUN implements EBA {
    public final /* synthetic */ C27368CtZ A00;

    public DUN(C27368CtZ c27368CtZ) {
        this.A00 = c27368CtZ;
    }

    @Override // p000X.EBA
    public /* synthetic */ void Btz() {
    }

    @Override // p000X.EBA
    public /* synthetic */ void BuT() {
    }

    @Override // p000X.EBA
    public void Bvr() {
        C27368CtZ.A00(null, this.A00);
    }

    @Override // p000X.EBA
    public /* synthetic */ void Bys(E8Y e8y) {
    }

    @Override // p000X.EBA
    public /* synthetic */ void C2K(BT2 bt2) {
    }

    @Override // p000X.EBA
    public /* synthetic */ void C2g(String str) {
    }

    @Override // p000X.EBA
    public /* synthetic */ void C7E() {
    }

    @Override // p000X.EBA
    public /* synthetic */ void CFs() {
    }

    @Override // p000X.EBA
    public /* synthetic */ void CGR() {
    }

    @Override // p000X.EBA
    public /* synthetic */ void CN4() {
    }

    @Override // p000X.EBA
    public /* synthetic */ void CT2(List list) {
    }

    @Override // p000X.EBA
    public /* synthetic */ void CT4() {
    }

    @Override // p000X.EBA
    public void CU7() {
        C27368CtZ c27368CtZ = this.A00;
        String str = c27368CtZ.A09;
        if (str != null) {
            BT1 bt1 = new BT1(String.valueOf(c27368CtZ.A07.A03), str, 16);
            AbstractC42681u7.A02(null, new C0227x7e217960(CoroutineExceptionHandler.Key), new C22416AlG(bt1, c27368CtZ, null, 11), LifecycleOwnerKt.getLifecycleScope(c27368CtZ.A02), 2);
        }
    }

    @Override // p000X.EBA
    public void CZH(String str) {
        this.A00.A09 = str;
    }

    @Override // p000X.EBA
    public /* synthetic */ void CZR(int i, int i2) {
    }

    @Override // p000X.EBA
    public /* synthetic */ void Cd6(String str, String str2) {
    }
}
