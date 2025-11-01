package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.litho.ComponentTree;

/* renamed from: X.209 */
/* loaded from: classes2.dex */
public final class AnonymousClass209 {
    public Context A01;
    public LifecycleOwner A02;
    public C1GB A03;
    public C47K A04;
    public InterfaceC78153k7 A05;
    public C20H A07;
    public AnonymousClass050 A08;
    public InterfaceC873444p A0A;

    @Deprecated
    public final C45111yW A0C;
    public final C45111yW A0D;
    public Boolean A0B = null;
    public int A00 = -1;
    public C4BP A06 = null;
    public InterfaceC874245b A09 = C44131wn.A00;

    public AnonymousClass209(C41681s6 c41681s6) {
        this.A08 = c41681s6.A03.A01;
        this.A0D = c41681s6.A07;
        this.A0C = c41681s6.A06;
        this.A01 = c41681s6.A0C;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ComponentTree A00() {
        boolean z;
        if (this.A03 == null) {
            this.A03 = new C479929i();
        }
        Boolean bool = this.A0B;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : this.A08.A0O;
        AnonymousClass050 anonymousClass050 = this.A08;
        String simpleName = anonymousClass050.A09;
        C07550Bi c07550BiA00 = AnonymousClass051.A00(anonymousClass050);
        if (simpleName == null) {
            simpleName = this.A03.getSimpleName();
        }
        c07550BiA00.A06 = simpleName;
        if (zBooleanValue) {
            z = AbstractC28731Ga.A01 ? false : true;
        }
        c07550BiA00.A0F = z;
        this.A08 = c07550BiA00.A00();
        return new ComponentTree(this);
    }

    @Deprecated
    public void A01(boolean z) {
        this.A0B = Boolean.valueOf(z);
    }
}
