package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.IXv, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38758IXv extends KAT {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;

    @Override // p000X.InterfaceC44611KzV
    public C119495kE AKu() {
        return ((C119475kC) C273418w.A0D(this.A02)).ALp();
    }

    @Override // p000X.InterfaceC44611KzV
    public AbstractC32131EzV AKv(String str) {
        return ((C1737589k) AbstractC29061Hl.A04(this.A00, this.A01, 82898)).A00(str);
    }

    @Override // p000X.InterfaceC44611KzV
    public AbstractC32132EzW AKw(String str) {
        return ((C1737589k) AbstractC29061Hl.A04(this.A00, this.A01, 82898)).A01(str);
    }

    @Override // p000X.InterfaceC44611KzV
    public InterfaceC44211Kst AKz() {
        return new C42333K3m((InterfaceC44211Kst) AbstractC36440HSv.A0e(), new C42334K3n(this.A01));
    }
}
