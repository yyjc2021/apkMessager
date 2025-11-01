package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Gol */
/* loaded from: classes7.dex */
public final class C35252Gol implements InterfaceC30148EAi {

    /* renamed from: $t */
    public final int f1898$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public C35252Gol(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f1898$t = i;
        this.A03 = obj3;
        this.A02 = obj2;
        this.A00 = obj;
        this.A01 = obj4;
    }

    @Override // p000X.InterfaceC30148EAi
    public /* synthetic */ void BnG() {
        View view;
        if (3 - this.f1898$t != 0 || (view = (View) this.A03) == null) {
            return;
        }
        ((C93834aM) this.A02).A03(view, (MigColorScheme) this.A01, ((C41681s6) this.A00).A0C.getString(2132020882));
    }

    @Override // p000X.InterfaceC30148EAi
    public /* synthetic */ void BtB() {
        View view;
        if (2 - this.f1898$t != 0 || (view = (View) this.A03) == null) {
            return;
        }
        ((C93834aM) this.A02).A03(view, (MigColorScheme) this.A01, ((C41681s6) this.A00).A0C.getString(2132020883));
    }

    @Override // p000X.InterfaceC30148EAi
    public /* synthetic */ void BtH() {
    }

    @Override // p000X.InterfaceC30148EAi
    public void C77() {
        switch (this.f1898$t) {
            case 0:
                GKH gkh = (GKH) this.A03;
                View view = (View) this.A02;
                Context context = (Context) this.A00;
                GKH.A00(new GaD(12, this.A01, view, gkh), view, gkh, C18N.A0t(context, 2132022894), context.getString(2132034825));
                break;
            case 1:
                View view2 = (View) this.A03;
                if (view2 != null) {
                    ((C93834aM) this.A02).A03(view2, (MigColorScheme) this.A01, ((C41681s6) this.A00).A0C.getString(2132020884));
                    break;
                }
                break;
        }
    }

    @Override // p000X.InterfaceC30148EAi
    public void CTW() {
        if (this.f1898$t == 0) {
            GKH.A00(null, (View) this.A02, (GKH) this.A03, C18N.A0t((Context) this.A00, 2132032890), null);
        }
    }
}
