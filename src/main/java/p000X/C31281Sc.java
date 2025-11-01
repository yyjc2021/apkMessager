package p000X;

import com.facebook.inject.FbInjector;
import com.facebook.memory.fbmemorymanager.FBMemoryManager;

/* renamed from: X.1Sc */
/* loaded from: classes2.dex */
public final class C31281Sc implements InterfaceC89954Hn {
    public final C0M4 A00 = new C271918d(32838);
    public final C0M4 A01 = new C271918d(16821);

    @Override // p000X.InterfaceC89954Hn
    public void A84(C48442Bl c48442Bl) {
        String str;
        C1BN.A0D(FbInjector.A00());
        if (!C18N.A1X(C1CO.A09(this.A01), 36312720127497794L) || (str = c48442Bl.A03) == null) {
            return;
        }
        ((FBMemoryManager) this.A00.get()).A01();
        C106724zn c106724znA05 = FBMemoryManager.A0K.A05();
        if (c106724znA05 != null) {
            C3AI c3ai = new C3AI();
            c3ai.A00 = str;
            c106724znA05.A00(4, c3ai);
        }
    }
}
