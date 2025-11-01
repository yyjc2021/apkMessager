package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes6.dex */
public final class CXE {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public Integer A03;
    public Long A04;

    public final synchronized void A00(Integer num, long j) {
        String str;
        C24750yX.A0G(num, 1);
        Cw1 cw1 = (Cw1) C273418w.A0D(this.A02);
        switch (num.intValue()) {
            case 0:
                str = "subthread_xma";
                break;
            case 1:
                str = "subthread_row";
                break;
            case 2:
                str = "parent_message_menu";
                break;
            case 3:
                str = "creation_success_followup";
                break;
            default:
                str = "subthread_reply_notif";
                break;
        }
        Cw1.A00(EnumC25939CKl.A02, cw1).A01(C18O.A0x("entrypoint", str), j);
        this.A04 = Long.valueOf(j);
        this.A03 = num;
    }
}
