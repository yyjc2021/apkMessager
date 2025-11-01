package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.dialog.MenuDialogItem;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes7.dex */
public final class FDS extends C9Ue {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C0X0 A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ MenuDialogItem A03;
    public final /* synthetic */ Message A04;
    public final /* synthetic */ C35549GuC A05;
    public final /* synthetic */ InterfaceC165107nL A06;
    public final /* synthetic */ C137946dB A07;

    public FDS(Context context, C0X0 c0x0, FbUserSession fbUserSession, MenuDialogItem menuDialogItem, Message message, C35549GuC c35549GuC, InterfaceC165107nL interfaceC165107nL, C137946dB c137946dB) {
        this.A07 = c137946dB;
        this.A04 = message;
        this.A01 = c0x0;
        this.A03 = menuDialogItem;
        this.A05 = c35549GuC;
        this.A02 = fbUserSession;
        this.A00 = context;
        this.A06 = interfaceC165107nL;
    }

    @Override // p000X.C9Ue
    public void A00() {
    }

    @Override // p000X.AbstractC21295AGb, p000X.InterfaceC44533KyF
    public void onPermissionsGranted() {
        C137946dB c137946dB = this.A07;
        ThreadKey threadKey = this.A04.A0V;
        C0X0 c0x0 = this.A01;
        C35549GuC c35549GuC = this.A05;
        c137946dB.A02(c0x0, new C34943Ghw(this.A00, this.A02, c35549GuC, this.A06), threadKey, this.A03.A04, C18M.A00(53));
    }
}
