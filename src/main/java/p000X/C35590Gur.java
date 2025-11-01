package p000X;

import android.view.View;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharing.broadcastflow.model.SendState;

/* renamed from: X.Gur, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35590Gur implements UBW {
    public final /* synthetic */ ThreadKey A00;
    public final /* synthetic */ GsP A01;
    public final /* synthetic */ SendState A02;
    public final /* synthetic */ InterfaceC36405HRf A03;
    public final /* synthetic */ HR3 A04;
    public final /* synthetic */ String A05;

    public C35590Gur(ThreadKey threadKey, GsP gsP, SendState sendState, InterfaceC36405HRf interfaceC36405HRf, HR3 hr3, String str) {
        this.A04 = hr3;
        this.A03 = interfaceC36405HRf;
        this.A02 = sendState;
        this.A05 = str;
        this.A00 = threadKey;
        this.A01 = gsP;
    }

    @Override // p000X.UBW
    public final void onClick(View view) {
        HR3 hr3 = this.A04;
        InterfaceC36405HRf interfaceC36405HRf = this.A03;
        SendState sendState = this.A02;
        SendState sendState2 = SendState.CHECKED;
        if (sendState == sendState2) {
            sendState2 = SendState.UNCHECKED;
        }
        String str = this.A05;
        ThreadKey threadKey = this.A00;
        GsP gsP = this.A01;
        C24750yX.A0I(hr3, interfaceC36405HRf);
        InterfaceC36405HRf.A00(null, gsP, interfaceC36405HRf, hr3, str);
        hr3.DIZ(threadKey, sendState2, str);
    }
}
