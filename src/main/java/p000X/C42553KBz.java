package p000X;

import android.R;
import android.content.Context;
import android.view.View;
import android.view.Window;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;

/* renamed from: X.KBz */
/* loaded from: classes8.dex */
public final class C42553KBz implements InterfaceC44604KzO {
    public int A00;
    public View A01;
    public RecyclerView A02;
    public FbUserSession A03;
    public DialogC39082Ift A04;
    public HTL A05;
    public InterfaceC44574Kyu A06;
    public C37510Hs5 A07;
    public MigColorScheme A08;

    private void A00() {
        RecyclerView recyclerView = this.A02;
        if (recyclerView == null || this.A04 == null) {
            return;
        }
        recyclerView.getLayoutParams().height = this.A00;
        this.A02.requestLayout();
        this.A04.A09(new I0F(this, 1));
    }

    private void A01(FbUserSession fbUserSession) {
        if (this.A07 == null) {
            C37510Hs5 c37510Hs5A0e = this.A05.A0e(this.A01.getContext(), fbUserSession, this.A08, null);
            this.A07 = c37510Hs5A0e;
            c37510Hs5A0e.A07 = new KC3(this);
        }
    }

    public void A02(int i) {
        DialogC39082Ift dialogC39082Ift = this.A04;
        if (dialogC39082Ift == null || !dialogC39082Ift.isShowing()) {
            A01(this.A03);
            if (this.A04 != null) {
                C18P.A11(this.A02, this.A08);
                C37510Hs5 c37510Hs5 = this.A07;
                Preconditions.checkNotNull(c37510Hs5);
                c37510Hs5.A08 = this.A08;
                c37510Hs5.A07();
            } else {
                Context context = this.A01.getContext();
                C24750yX.A0G(context, 0);
                DialogC39082Ift dialogC39082Ift2 = new DialogC39082Ift(context, i);
                this.A04 = dialogC39082Ift2;
                dialogC39082Ift2.A0B(false);
                this.A04.A05(0.0f);
                LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context, 1, false);
                linearLayoutManager.A0j();
                RecyclerView recyclerView = new RecyclerView(context);
                this.A02 = recyclerView;
                AbstractC22359AkK.A19(recyclerView);
                this.A02.A1G(linearLayoutManager);
                C18P.A11(this.A02, this.A08);
                C37510Hs5 c37510Hs52 = this.A07;
                if (c37510Hs52 != null) {
                    c37510Hs52.A08 = this.A08;
                    c37510Hs52.A07();
                }
                this.A02.A19(this.A07);
                A00();
                this.A04.setContentView(this.A02);
            }
            Preconditions.checkNotNull(this.A04);
            if (this.A04.getWindow() != null) {
                Window window = this.A04.getWindow();
                C24750yX.A0G(window, 0);
                AbstractC43371vR.A00(window, 4357);
                this.A04.setOnDismissListener(new DialogInterfaceOnDismissListenerC42101JvU(this));
                this.A04.setOnCancelListener(new DialogInterfaceOnCancelListenerC42075Jv3(this));
                this.A04.setOnShowListener(new DialogInterfaceOnShowListenerC42110Jvd(this));
                DialogC39082Ift dialogC39082Ift3 = this.A04;
                dialogC39082Ift3.A0H = false;
                JFP.A00(dialogC39082Ift3);
            }
        }
    }

    @Override // p000X.InterfaceC44604KzO
    public void BjH() {
        DialogC39082Ift dialogC39082Ift = this.A04;
        if (dialogC39082Ift == null || !dialogC39082Ift.isShowing()) {
            return;
        }
        this.A04.dismiss();
    }

    @Override // p000X.InterfaceC44604KzO
    public void Bws() {
        DialogC39082Ift dialogC39082Ift = this.A04;
        if (dialogC39082Ift == null || !dialogC39082Ift.isShowing()) {
            return;
        }
        this.A04.dismiss();
    }

    @Override // p000X.InterfaceC44604KzO
    public void Cxj(int i) {
        this.A00 = i;
        A00();
    }

    @Override // p000X.InterfaceC44604KzO
    public void Cyv(List list) {
        A01(this.A03);
        C37510Hs5 c37510Hs5 = this.A07;
        Preconditions.checkNotNull(c37510Hs5);
        c37510Hs5.A0A = ImmutableList.copyOf((Collection) list);
        c37510Hs5.A07();
    }

    @Override // p000X.InterfaceC44604KzO
    public void CzC(FbUserSession fbUserSession, List list) {
        A01(fbUserSession);
        C37510Hs5 c37510Hs5 = this.A07;
        Preconditions.checkNotNull(c37510Hs5);
        c37510Hs5.A0B = ImmutableList.copyOf((Collection) list);
        c37510Hs5.A07();
    }

    @Override // p000X.InterfaceC44604KzO
    public void D0i(InterfaceC44574Kyu interfaceC44574Kyu) {
        this.A06 = interfaceC44574Kyu;
    }

    @Override // p000X.InterfaceC44604KzO
    public void D1N(MigColorScheme migColorScheme) {
        this.A08 = migColorScheme;
    }

    @Override // p000X.InterfaceC44604KzO
    public void D9M() {
        A02(R.style.Theme.Translucent.NoTitleBar.Fullscreen);
    }
}
