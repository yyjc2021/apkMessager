package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStoreOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.Map;

/* renamed from: X.DZu, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28409DZu implements C4EK, C4F9 {
    public static final Map A0G = C05A.A0D(C18N.A17("com.facebook.xapp.messaging.events.common.lifecycle.OnCreate", AbstractC22362AkN.A0t(AbstractC22361AkM.A1b(0, 1), 0)), C18N.A17("com.facebook.xapp.messaging.events.common.lifecycle.OnResume", AbstractC22362AkN.A0t(new C1OS[]{AbstractC22352AkD.A0i(1), AbstractC22352AkD.A0i(2), AbstractC22352AkD.A0i(4), AbstractC22352AkD.A0i(5)}, 0)), C18N.A17("com.facebook.xapp.messaging.events.common.lifecycle.OnPause", AbstractC22362AkN.A0t(new C1OS[]{AbstractC22352AkD.A0i(1), AbstractC22352AkD.A0i(2), AbstractC22352AkD.A0i(4), AbstractC22352AkD.A0i(5)}, 0)), C18N.A17("com.facebook.xapp.messaging.events.common.lifecycle.OnVisible", AbstractC22363AkO.A0e(3, 0)), C18N.A17("com.facebook.xapp.messaging.events.common.lifecycle.OnInvisible", AbstractC22363AkO.A0e(3, 0)), C18N.A17("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed", AbstractC22357AkI.A0e(AbstractC22362AkN.A0r(6, 0), AbstractC22362AkN.A0r(8, 1))), C18N.A17("com.facebook.xapp.messaging.events.common.lifecycle.OnViewCreated", AbstractC22363AkO.A0e(7, 0)), C18N.A17("com.facebook.xapp.messaging.threadview.messagelist.event.OnDataFetchRenderStart", AbstractC22363AkO.A0e(8, 1)), C18N.A17("com.facebook.messaging.msys.thread.chatheads.events.OnChatHeadContentHiddenEvent", AbstractC22363AkO.A0e(8, 1)));
    public Context A00;
    public LifecycleOwner A01;
    public ViewModelStoreOwner A02;
    public FbUserSession A03;
    public InterfaceC875145m A04;
    public C142976mM A05;
    public C142976mM A06;
    public C144206oR A07;
    public C143926nz A08;
    public C144246oV A09;
    public C143946o1 A0A;
    public ThreadKey A0B;
    public InterfaceC89624Gb A0C;
    public C143996o6 A0D;
    public C143536nK A0E;
    public C143636nW A0F;

    @Override // p000X.C4EK
    public InterfaceC90464Kc AnF(int i) {
        InterfaceC89224Eb interfaceC89224Eb;
        if (i == 0) {
            interfaceC89224Eb = this.A08;
        } else {
            if (i != 1) {
                throw C18N.A16();
            }
            interfaceC89224Eb = this.A07;
        }
        return interfaceC89224Eb.AnB();
    }

    @Override // p000X.C4EK
    public int Aqw() {
        return 9;
    }

    @Override // p000X.C4EK
    public C1OU Axs(String str) {
        C24750yX.A0G(str, 0);
        return (C1OU) A0G.get(str);
    }

    @Override // p000X.C4EK
    public int B8P() {
        return 2;
    }

    @Override // p000X.C4EK
    public InterfaceC30531Og BlK(int i) {
        InterfaceC30531Og c146466sc;
        InterfaceC30531Og c77c;
        if (i == 0) {
            C142976mM c142976mM = this.A05;
            c77c = new C145016pm(c142976mM.A02, c142976mM.A00);
        } else if (i == 1) {
            C142976mM c142976mM2 = this.A05;
            c77c = new C145026pn(c142976mM2.A00, this.A08.A00, c142976mM2.A02, c142976mM2.A03);
        } else if (i == 2) {
            C142976mM c142976mM3 = this.A05;
            c77c = new C77z(c142976mM3.A00, c142976mM3.A02, c142976mM3.A03);
        } else {
            if (i == 3) {
                C143946o1 c143946o1 = this.A0A;
                C142976mM c142976mM4 = this.A05;
                return new C77n(c142976mM4.A02, c143946o1, c142976mM4.A09);
            }
            if (i == 4) {
                return this.A0D.isEnabled() ? new C78H(this.A05.A02) : C40071ov.A00;
            }
            if (i == 5) {
                InterfaceC89624Gb interfaceC89624Gb = this.A08.A03;
                C142976mM c142976mM5 = this.A05;
                c77c = new AnonymousClass782(c142976mM5.A00, c142976mM5.A02, c142976mM5.A03, interfaceC89624Gb, c142976mM5.A0A);
            } else if (i == 6) {
                C142976mM c142976mM6 = this.A05;
                c77c = new C81v(c142976mM6.A00, this.A08.A00, c142976mM6.A02, c142976mM6.A03);
            } else {
                if (i != 7) {
                    if (i != 8) {
                        throw C18N.A16();
                    }
                    if (this.A09.isEnabled()) {
                        C142976mM c142976mM7 = this.A05;
                        c146466sc = new C146466sc(c142976mM7.A00, c142976mM7.A02, c142976mM7.A0A);
                    } else {
                        c146466sc = C40071ov.A00;
                    }
                    return c146466sc;
                }
                C142976mM c142976mM8 = this.A05;
                c77c = new C77c(c142976mM8.A02, c142976mM8.A03, c142976mM8.A07);
            }
        }
        return c77c;
    }
}
