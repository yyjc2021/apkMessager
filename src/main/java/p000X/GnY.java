package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.groups.plugins.core.threadsettingsclickhandler.deletethread.ThreadSettingsDeleteThreadClickHandler;
import com.facebook.messaging.model.threads.ThreadSummary;

/* loaded from: classes7.dex */
public final class GnY implements InterfaceC36376HQb {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ ThreadSettingsDeleteThreadClickHandler A02;
    public final /* synthetic */ ThreadSummary A03;
    public final /* synthetic */ HPU A04;

    public GnY(Context context, FbUserSession fbUserSession, ThreadSettingsDeleteThreadClickHandler threadSettingsDeleteThreadClickHandler, ThreadSummary threadSummary, HPU hpu) {
        this.A04 = hpu;
        this.A02 = threadSettingsDeleteThreadClickHandler;
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A03 = threadSummary;
    }

    @Override // p000X.InterfaceC36376HQb
    public void Bzi() {
    }

    @Override // p000X.InterfaceC36376HQb
    public void Bzm() {
        this.A04.CZq();
    }

    @Override // p000X.InterfaceC36376HQb
    public void Bzo() {
        ThreadSettingsDeleteThreadClickHandler.A00(this.A01, this.A03, false);
    }

    @Override // p000X.InterfaceC36376HQb
    public void Bzu() {
        ThreadSettingsDeleteThreadClickHandler.A00(this.A01, this.A03, true);
    }
}
