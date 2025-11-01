package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.facebook.inject.FbInjector;
import com.facebook.user.model.User;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.5oA */
/* loaded from: classes4.dex */
public final class C121685oA {
    public InterfaceC76673fl A00;
    public final Context A01;
    public final C0M4 A02;
    public final C31351Sk A03;

    public C121685oA(C45U c45u) {
        this.A01 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A03 = (C31351Sk) C272118f.A01(68201);
        this.A02 = new C271818c(16437);
        this.A00 = c45u.BBz();
    }

    public static C120275lg A00(final C121685oA c121685oA, User user) {
        final SettableFuture settableFuture = new SettableFuture();
        InterfaceC76673fl interfaceC76673fl = c121685oA.A00;
        final C121695oB c121695oB = (C121695oB) AbstractC272018e.A09(interfaceC76673fl, 49448);
        final C53472Zx c53472Zx = (C53472Zx) AbstractC272018e.A09(interfaceC76673fl, 16802);
        c53472Zx.A08(c121685oA.A01);
        c53472Zx.A0C(true);
        c53472Zx.A07(c121695oB.A02());
        c53472Zx.A0B(C53512a1.A01(user, null));
        c53472Zx.A0D = new InterfaceC75973eI() { // from class: X.5oE
            @Override // p000X.InterfaceC75973eI
            public void CdA() {
                settableFuture.set(c121695oB.A04((Drawable) c53472Zx.A0C));
            }
        };
        return new C120275lg(settableFuture);
    }
}
