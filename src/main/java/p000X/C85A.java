package p000X;

import android.content.Context;
import android.view.View;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* renamed from: X.85A, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C85A implements InterfaceC22181AhA {
    public final EA0 A00;
    public final int A01;

    @NeverInline
    public C85A(EA0 ea0, int i) {
        this.A00 = ea0;
        this.A01 = i;
    }

    @Override // p000X.InterfaceC22181AhA
    public int AX0(InterfaceC21908AcS interfaceC21908AcS) {
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001d  */
    @Override // p000X.InterfaceC22181AhA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
        boolean z;
        C24750yX.A0G(interfaceC21908AcS, 0);
        C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
        List list = ((C6Fb) c131016Ek.A00).A07;
        if (!list.contains(C6FS.A1u)) {
            z = list.contains(C6FS.A2B);
        }
        return (this.A00 == null || !z || c131016Ek.A01.A00.A00(223)) ? false : true;
    }

    @Override // p000X.InterfaceC22181AhA
    public void Bud(Context context, View view, InterfaceC21908AcS interfaceC21908AcS) {
        C24750yX.A0G(view, 1);
        EA0 ea0 = this.A00;
        if (ea0 != null) {
            ea0.BsJ(view, null, this.A01);
        }
    }
}
