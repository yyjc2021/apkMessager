package p000X;

import android.view.View;

/* renamed from: X.At7, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22875At7 extends AbstractC36634Haj {
    public final /* synthetic */ LDW A00;
    public final /* synthetic */ C118825ig A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22875At7(LDW ldw, C118825ig c118825ig, C118825ig c118825ig2) {
        super(c118825ig);
        this.A00 = ldw;
        this.A01 = c118825ig2;
    }

    @Override // p000X.AbstractC36634Haj
    public /* bridge */ /* synthetic */ Object A05(View view, Object obj, Object obj2) {
        LDW ldw;
        HTZ htzB0l = ((HTZ) obj).B0l(36);
        if (htzB0l == null || (ldw = this.A00) == null) {
            return null;
        }
        ldw.A1X(this.A01, htzB0l);
        return null;
    }

    @Override // p000X.AbstractC36634Haj
    public /* bridge */ /* synthetic */ boolean A06(Object obj, Object obj2, Object obj3, Object obj4) {
        HTZ htzB0l = ((HTZ) obj).B0l(36);
        if (htzB0l == ((HTZ) obj2).B0l(36)) {
            return false;
        }
        if (htzB0l != null) {
            return !htzB0l.equals(r0);
        }
        return true;
    }

    @Override // p000X.InterfaceC89214Ea
    public /* bridge */ /* synthetic */ void DGL(Object obj, Object obj2, Object obj3, Object obj4) {
    }
}
