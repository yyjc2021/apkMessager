package p000X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.1zk */
/* loaded from: classes2.dex */
public final class C45761zk {
    public final C0M4 A00 = new C271818c(65880);

    public final int A00() {
        return A05(EnumC34131dQ.A2J, EnumC45771zl.SIZE_32);
    }

    public final int A01() {
        return A05(EnumC34131dQ.A7h, EnumC45771zl.SIZE_32);
    }

    public final int A02(EnumC34141dR enumC34141dR) {
        return A03(enumC34141dR, C2JK.SIZE_36);
    }

    public int A03(EnumC34141dR enumC34141dR, C2JK c2jk) {
        C45791zn c45791zn = (C45791zn) this.A00.get();
        C24750yX.A0G(enumC34141dR, 0);
        C24750yX.A0G(c2jk, 1);
        return ((C2JL) c45791zn.A01.get()).A03(enumC34141dR, c2jk);
    }

    public final int A04(EnumC34131dQ enumC34131dQ) {
        return A05(enumC34131dQ, EnumC45771zl.SIZE_32);
    }

    public int A05(EnumC34131dQ enumC34131dQ, EnumC45771zl enumC45771zl) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        C45791zn c45791zn = (C45791zn) this.A00.get();
        C24750yX.A0G(enumC34131dQ, 1);
        C24750yX.A0G(enumC45771zl, 2);
        return ((C45851zt) c45791zn.A02.get()).A03(enumC34131dQ, enumC45771zl);
    }

    public int A06(EnumC34131dQ enumC34131dQ, EnumC45771zl enumC45771zl) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return ((C45851zt) ((C45791zn) this.A00.get()).A02.get()).A03(enumC34131dQ, enumC45771zl);
    }

    public Drawable A07(EnumC34141dR enumC34141dR, C2JK c2jk) throws Resources.NotFoundException {
        C45791zn c45791zn = (C45791zn) this.A00.get();
        C24750yX.A0G(enumC34141dR, 1);
        Drawable drawable = (FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02).getResources().getDrawable(((C2JL) c45791zn.A01.get()).A03(enumC34141dR, c2jk));
        C24750yX.A0C(drawable);
        return drawable;
    }

    public Drawable A08(EnumC34141dR enumC34141dR, C2JK c2jk, int i) {
        C45791zn c45791zn = (C45791zn) this.A00.get();
        C24750yX.A0G(enumC34141dR, 1);
        Drawable drawableA01 = ((C45801zo) c45791zn.A00.get()).A01(((C2JL) c45791zn.A01.get()).A03(enumC34141dR, c2jk), i);
        if (drawableA01 != null) {
            return drawableA01;
        }
        throw AnonymousClass001.A0O();
    }

    @NeverInline
    public final Drawable A09(EnumC34131dQ enumC34131dQ) {
        return A0B(enumC34131dQ, EnumC45771zl.SIZE_32, -1);
    }

    public final Drawable A0A(EnumC34131dQ enumC34131dQ, int i) {
        return A0B(enumC34131dQ, EnumC45771zl.SIZE_32, i);
    }

    public Drawable A0B(EnumC34131dQ enumC34131dQ, EnumC45771zl enumC45771zl, int i) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        C45791zn c45791zn = (C45791zn) this.A00.get();
        C24750yX.A0G(enumC34131dQ, 1);
        C24750yX.A0G(enumC45771zl, 2);
        Drawable drawableA01 = ((C45801zo) c45791zn.A00.get()).A01(((C45851zt) c45791zn.A02.get()).A03(enumC34131dQ, enumC45771zl), i);
        if (drawableA01 != null) {
            return drawableA01;
        }
        throw AnonymousClass001.A0O();
    }
}
