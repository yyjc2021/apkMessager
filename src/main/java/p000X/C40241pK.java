package p000X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.1pK */
/* loaded from: classes2.dex */
public final class C40241pK extends C4LP {
    public MigColorScheme A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C0K4 A03;
    public final C0K4 A04;
    public final Observer A05;
    public final InterfaceC90234Iy A06;

    public C40241pK() {
        super("InfiniteRetroactiveBackupsStatusNotification");
        this.A02 = C273518x.A00(3);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        this.A06 = interfaceC90234Iy;
        FbUserSession fbUserSession = C19p.A07;
        this.A01 = C1BN.A06(interfaceC90234Iy);
        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA002);
        this.A00 = (MigColorScheme) AbstractC272018e.A08(contextA002, null, 66203);
        Integer num = C0RG.A0C;
        this.A03 = AnonymousClass016.A00(num, new C2r6(this, 32));
        this.A05 = new Observer() { // from class: X.1pa
            public C40401pa() {
            }

            @Override // androidx.lifecycle.Observer
            public /* bridge */ /* synthetic */ void onChanged(Object obj) {
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                C40241pK c40241pK = this.A00;
                C40191pC c40191pC = ((C4LP) c40241pK).A00;
                if (zBooleanValue) {
                    c40191pC.A09(c40241pK);
                } else {
                    c40191pC.A05(c40241pK);
                }
            }
        };
        this.A04 = AnonymousClass016.A00(num, new C2r6(this, 33));
    }

    @Override // p000X.AnonymousClass482
    public View BNq(ViewGroup viewGroup) {
        Context contextA00 = FbInjector.A00();
        FbUserSession fbUserSession = this.A01;
        MigColorScheme migColorScheme = this.A00;
        C3GN c3gn = (C3GN) this.A04.getValue();
        C18Q.A0W(fbUserSession, migColorScheme, c3gn);
        C9KG c9kg = new C9KG();
        c9kg.A00 = fbUserSession;
        c9kg.A02 = migColorScheme;
        c9kg.A01 = c3gn;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return LithoView.A01(contextA00, c9kg);
    }

    @Override // p000X.C4LP, p000X.AnonymousClass482
    public void BwE(MigColorScheme migColorScheme) {
        C24750yX.A0G(migColorScheme, 0);
        if (C24750yX.areEqual(this.A00, migColorScheme)) {
            return;
        }
        this.A00 = migColorScheme;
        if (super.A00.A08(this)) {
            super.A00.A05(this);
            super.A00.A09(this);
        }
    }

    @Override // p000X.C4LP, p000X.AnonymousClass482
    public void onPause() {
        C0K4 c0k4 = this.A03;
        C471725o c471725o = (C471725o) c0k4.getValue();
        ((C23K) c471725o.A05.A00.get()).A01(c471725o.A08);
        ((C471725o) c0k4.getValue()).A00.removeObserver(this.A05);
    }

    @Override // p000X.C4LP, p000X.AnonymousClass482
    public void onResume() {
        C0K4 c0k4 = this.A03;
        C471725o c471725o = (C471725o) c0k4.getValue();
        ((C23K) c471725o.A05.A00.get()).A00(c471725o.A08);
        C471725o.A00(c471725o);
        ((C471725o) c0k4.getValue()).A00.observeForever(this.A05);
    }
}
