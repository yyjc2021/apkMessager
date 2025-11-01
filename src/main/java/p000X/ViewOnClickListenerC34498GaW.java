package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: X.GaW, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class ViewOnClickListenerC34498GaW implements View.OnClickListener {
    public final /* synthetic */ View A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ InterfaceC881248q A02;
    public final /* synthetic */ C185128nE A03;
    public final /* synthetic */ G6C A04;
    public final /* synthetic */ C35465Gsm A05;
    public final /* synthetic */ C31979Ewj A06;
    public final /* synthetic */ G8e A07;
    public final /* synthetic */ MigColorScheme A08;
    public final /* synthetic */ ImmutableList A09;
    public final /* synthetic */ ScheduledExecutorService A0A;

    public ViewOnClickListenerC34498GaW(View view, FbUserSession fbUserSession, InterfaceC881248q interfaceC881248q, C185128nE c185128nE, G6C g6c, C35465Gsm c35465Gsm, C31979Ewj c31979Ewj, G8e g8e, MigColorScheme migColorScheme, ImmutableList immutableList, ScheduledExecutorService scheduledExecutorService) {
        this.A03 = c185128nE;
        this.A04 = g6c;
        this.A05 = c35465Gsm;
        this.A02 = interfaceC881248q;
        this.A01 = fbUserSession;
        this.A06 = c31979Ewj;
        this.A09 = immutableList;
        this.A0A = scheduledExecutorService;
        this.A07 = g8e;
        this.A08 = migColorScheme;
        this.A00 = view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iA05 = C0DX.A05(-162471216);
        C185128nE c185128nE = this.A03;
        C209149wt c209149wt = new C209149wt();
        c209149wt.A00 = FOS.A09;
        c209149wt.A02 = FOQ.A03;
        C34416GQh c34416GQh = this.A04.A0G;
        C34416GQh.A00(c209149wt, c185128nE, c34416GQh, c34416GQh.A08);
        C35465Gsm c35465Gsm = this.A05;
        AbstractC480329m.A00(this.A02);
        C24750yX.A0F(view);
        C18P.A1I(view, this.A01);
        Gt5 gt5 = c35465Gsm.A0H;
        InterfaceC36310HNl interfaceC36310HNl = gt5.A09.B0k().A09;
        C0X0 c0x0Apn = gt5.A07.Apn();
        if (interfaceC36310HNl != null && (interfaceC36310HNl instanceof C35449GsT) && c0x0Apn != null && ((C35449GsT) interfaceC36310HNl).A00.A02 == null) {
            throw AnonymousClass001.A0O();
        }
        C0DX.A0B(1579677310, iA05);
    }
}
