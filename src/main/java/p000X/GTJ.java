package p000X;

import android.content.DialogInterface;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;

/* loaded from: classes7.dex */
public final class GTJ implements DialogInterface.OnCancelListener {

    /* renamed from: $t */
    public final int f1750$t;
    public final Object A00;
    public final Object A01;

    public GTJ(Object obj, Object obj2, int i) {
        this.f1750$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        FbUserSession fbUserSession;
        switch (this.f1750$t) {
            case 0:
                C32828Fcv c32828Fcv = (C32828Fcv) this.A01;
                AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A00;
                c32828Fcv.A01 = null;
                ((C40601pw) AbstractC165617oR.A0m(c32828Fcv.A03, anonymousClass473, 68132)).A03(c32828Fcv.A0F);
                return;
            case 1:
                C1722782t c1722782t = (C1722782t) this.A01;
                C207949tw c207949tw = c1722782t.A01;
                if (c207949tw == null) {
                    throw AnonymousClass001.A0O();
                }
                C207949tw.A00(FOV.A02, c207949tw);
                c1722782t.A00 = null;
                return;
            case 2:
                ((C34666GdK) this.A00).A06.A00();
                return;
            case 3:
                Ff1 ff1 = (Ff1) this.A01;
                ThreadSummary threadSummary = (ThreadSummary) this.A00;
                String str = ff1.A04;
                long j = threadSummary.A0i.A04;
                if (C2TH.A08(threadSummary)) {
                    String str2 = "thread_details";
                    switch (str.hashCode()) {
                        case -855114483:
                            if (!str.equals("thread_details")) {
                                return;
                            }
                            C273418w.A0G(ff1.A03);
                            fbUserSession = ff1.A00;
                            C24750yX.A0G(fbUserSession, 0);
                            C30185ECc.A0A(fbUserSession, Long.valueOf(j), null, null, null, 189, 2, MinidumpReader.MODULE_FULL_SIZE, 50, C30185ECc.A00(str2));
                            return;
                        case -784302711:
                            if (str.equals("delete_thread_dialog")) {
                                C273418w.A0G(ff1.A03);
                                fbUserSession = ff1.A00;
                                str2 = "channel_delete_dialog";
                                C24750yX.A0G(fbUserSession, 0);
                                C30185ECc.A0A(fbUserSession, Long.valueOf(j), null, null, null, 189, 2, MinidumpReader.MODULE_FULL_SIZE, 50, C30185ECc.A00(str2));
                                return;
                            }
                            return;
                        case -348845384:
                            if (!str.equals("thread_settings")) {
                                return;
                            }
                            C273418w.A0G(ff1.A03);
                            fbUserSession = ff1.A00;
                            C24750yX.A0G(fbUserSession, 0);
                            C30185ECc.A0A(fbUserSession, Long.valueOf(j), null, null, null, 189, 2, MinidumpReader.MODULE_FULL_SIZE, 50, C30185ECc.A00(str2));
                            return;
                        case 1930819188:
                            if (str.equals("thread_menu")) {
                                C273418w.A0G(ff1.A03);
                                fbUserSession = ff1.A00;
                                str2 = "long_press_menu";
                                C24750yX.A0G(fbUserSession, 0);
                                C30185ECc.A0A(fbUserSession, Long.valueOf(j), null, null, null, 189, 2, MinidumpReader.MODULE_FULL_SIZE, 50, C30185ECc.A00(str2));
                                return;
                            }
                            return;
                        default:
                            return;
                    }
                }
                return;
            default:
                C135656Xq c135656Xq = (C135656Xq) this.A01;
                ((GDD) C273418w.A0D(c135656Xq.A06)).A00(AbstractC22358AkJ.A0B((User) this.A00), "block_dialog_cancel", c135656Xq.A01);
                return;
        }
    }
}
