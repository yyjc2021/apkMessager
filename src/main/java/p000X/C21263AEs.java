package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.AEs */
/* loaded from: classes5.dex */
public final class C21263AEs implements InterfaceC22008Ae5 {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C120015lE A01;
    public final /* synthetic */ C125315v5 A02;
    public final /* synthetic */ ThreadKey A03;
    public final /* synthetic */ C208089uI A04;
    public final /* synthetic */ C1930098s A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ boolean A07;

    public C21263AEs(FbUserSession fbUserSession, C120015lE c120015lE, C125315v5 c125315v5, ThreadKey threadKey, C208089uI c208089uI, C1930098s c1930098s, String str, boolean z) {
        this.A00 = fbUserSession;
        this.A01 = c120015lE;
        this.A02 = c125315v5;
        this.A03 = threadKey;
        this.A04 = c208089uI;
        this.A05 = c1930098s;
        this.A07 = z;
        this.A06 = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    @Override // p000X.InterfaceC22008Ae5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Bus(View view, C41681s6 c41681s6, InterfaceC22121Ag3 interfaceC22121Ag3, AnonymousClass834 anonymousClass834) {
        boolean z;
        C24750yX.A0G(c41681s6, 0);
        C1SJ c1sj = (C1SJ) C273418w.A0D(C196829Pb.A05);
        FbUserSession fbUserSession = this.A00;
        c1sj.A0C(fbUserSession, "tap_one_to_one_call_in_thread_view");
        ((C35221fa) C273418w.A0D(C196829Pb.A06)).A07(C18M.A00(77), "tap_one_to_one_call_in_thread_view");
        C1BN.A0A();
        if (C18N.A1X(C1CO.A08(), 36313570532203882L) || !this.A02.A01(fbUserSession, this.A03)) {
            z = this.A04.A07;
        }
        C1930098s c1930098s = this.A05;
        Context contextA00 = C41681s6.A00(c41681s6);
        boolean z2 = this.A07;
        C208089uI c208089uI = this.A04;
        String str = this.A06;
        ThreadKey threadKey = this.A03;
        C273418w.A0G(c1930098s.A03);
        if (threadKey != null) {
            ((AnonymousClass463) C1C7.A02(null, fbUserSession, 66124)).A0F(contextA00, fbUserSession, new C9UY(threadKey, null, C18O.A0e(), str, null, "admin_message", null, Long.parseLong(z2 ? c208089uI.A04 : c208089uI.A03), z, true, false, false));
            return;
        }
        AbstractC272018e.A05(68463);
        C201419hA c201419hAA01 = C210099zF.A00().A01("rtc_call_start_failure");
        c201419hAA01.A01("location", "DefaultRtcAdminMsgActionHandler");
        c201419hAA01.A01("thread_key_invalid", StrictModeDI.empty);
        c201419hAA01.A00();
    }
}
