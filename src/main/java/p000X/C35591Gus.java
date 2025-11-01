package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.Gus, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35591Gus implements UBW {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ G7b A01;
    public final /* synthetic */ ThreadSummary A02;
    public final /* synthetic */ InterfaceC36411HRl A03;
    public final /* synthetic */ InterfaceC36322HNx A04;
    public final /* synthetic */ boolean A05;

    public C35591Gus(FbUserSession fbUserSession, G7b g7b, ThreadSummary threadSummary, InterfaceC36411HRl interfaceC36411HRl, InterfaceC36322HNx interfaceC36322HNx, boolean z) {
        this.A04 = interfaceC36322HNx;
        this.A03 = interfaceC36411HRl;
        this.A00 = fbUserSession;
        this.A05 = z;
        this.A02 = threadSummary;
        this.A01 = g7b;
    }

    @Override // p000X.UBW
    public final void onClick(View view) {
        InterfaceC36322HNx interfaceC36322HNx = this.A04;
        InterfaceC36411HRl interfaceC36411HRl = this.A03;
        C24750yX.A0F(interfaceC36411HRl);
        interfaceC36322HNx.CIh(interfaceC36411HRl);
        C24750yX.A0F(interfaceC36411HRl);
        boolean z = this.A05;
        ThreadSummary threadSummary = this.A02;
        G7b g7b = this.A01;
        if (z) {
            g7b.A00(threadSummary, AbstractC10760Rg.A0Z("tda_click_", interfaceC36411HRl.AYw()));
        }
    }
}
