package p000X;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.common.calltoaction.CallToActionContextParams;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.GTn */
/* loaded from: classes7.dex */
public final class DialogInterfaceOnClickListenerC34458GTn implements DialogInterface.OnClickListener {

    /* renamed from: $t */
    public final int f1764$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final Object A07;

    public DialogInterfaceOnClickListenerC34458GTn(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
        this.f1764$t = i;
        this.A00 = obj7;
        this.A07 = obj8;
        this.A04 = obj3;
        this.A03 = obj5;
        this.A01 = obj;
        this.A06 = obj4;
        this.A02 = obj6;
        this.A05 = obj2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0108, code lost:
    
        if (r5.equals(r4) != false) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0111, code lost:
    
        if (r5.equals("thread_settings") != false) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0113, code lost:
    
        p000X.C273418w.A0G(r1.A02);
     */
    @Override // android.content.DialogInterface.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(DialogInterface dialogInterface, int i) {
        String str;
        String str2;
        switch (this.f1764$t) {
            case 0:
                CallToAction callToAction = (CallToAction) this.A00;
                if (callToAction != null && (str = callToAction.A0G) != null && (str2 = callToAction.A0E) != null) {
                    ((C32156Ezz) this.A07).A06.A01((Uri) this.A04, str, str2, 0);
                }
                C32156Ezz c32156Ezz = (C32156Ezz) this.A07;
                C32156Ezz.A00((Context) this.A01, (Intent) this.A05, (Uri) this.A06, (FbUserSession) this.A03, (CallToActionContextParams) this.A02, c32156Ezz);
                break;
            case 1:
                C34384GKz c34384GKz = (C34384GKz) this.A07;
                FbUserSession fbUserSession = (FbUserSession) this.A02;
                ThreadKey threadKey = (ThreadKey) this.A06;
                ThreadKey threadKey2 = (ThreadKey) this.A05;
                Long l = (Long) this.A00;
                Context context = (Context) this.A01;
                C34384GKz.A00(context, threadKey, threadKey2, l, "resume_button", "resume_chat_confirmed");
                Object objA05 = C273318u.A05(context, 82694);
                C24750yX.A0G(threadKey, 1);
                MutableLiveData mutableLiveDataA0A = AbstractC22352AkD.A0A();
                MailboxFeature mailboxFeature = (MailboxFeature) C1C7.A02(null, fbUserSession, 65699);
                long jA0w = threadKey.A0w();
                C22463Am3 c22463Am3 = new C22463Am3(mutableLiveDataA0A, objA05, 28);
                InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c22463Am3);
                AbstractC22360AkL.A1J(mailboxFutureImplA04, mailboxFutureImplA06, interfaceExecutorC879147rARm, new C35646Gwv(10, jA0w, mailboxFutureImplA06, mailboxFeature, mailboxFutureImplA04), false);
                EnumC52332Tp enumC52332Tp = (EnumC52332Tp) this.A03;
                Integer num = (Integer) this.A04;
                String str3 = c34384GKz.A03;
                long j = threadKey.A04;
                if (C2TH.A03(enumC52332Tp, threadKey, num)) {
                    String str4 = "thread_details";
                    switch (str3.hashCode()) {
                        case -855114483:
                            break;
                        case -348845384:
                            break;
                        case 1930819188:
                            if (str3.equals("thread_menu")) {
                                C273418w.A0G(c34384GKz.A02);
                                str4 = "long_press_menu";
                                C30185ECc.A0A(fbUserSession, Long.valueOf(j), null, null, null, 175, 2, 107, 51, C30185ECc.A00(str4));
                                break;
                            }
                            break;
                        case 1931090874:
                            str4 = "thread_view";
                            break;
                    }
                }
                if (dialogInterface != null) {
                    dialogInterface.dismiss();
                    break;
                }
                break;
            default:
                C34384GKz c34384GKz2 = (C34384GKz) this.A07;
                FbUserSession fbUserSession2 = (FbUserSession) this.A02;
                ThreadKey threadKey3 = (ThreadKey) this.A06;
                C34384GKz.A00((Context) this.A01, threadKey3, (ThreadKey) this.A05, (Long) this.A00, "cancel_button", "resume_chat_canceled");
                if (dialogInterface != null) {
                    dialogInterface.dismiss();
                }
                EnumC52332Tp enumC52332Tp2 = (EnumC52332Tp) this.A03;
                Integer num2 = (Integer) this.A04;
                String str5 = c34384GKz2.A03;
                long j2 = threadKey3.A04;
                if (C2TH.A03(enumC52332Tp2, threadKey3, num2)) {
                    String str6 = "thread_details";
                    switch (str5.hashCode()) {
                        case -855114483:
                            if (!str5.equals(str6)) {
                            }
                            C273418w.A0G(c34384GKz2.A02);
                            C30185ECc.A0A(fbUserSession2, Long.valueOf(j2), null, null, null, 191, 2, 109, 51, C30185ECc.A00(str6));
                            break;
                        case -348845384:
                            if (!str5.equals("thread_settings")) {
                            }
                            C273418w.A0G(c34384GKz2.A02);
                            C30185ECc.A0A(fbUserSession2, Long.valueOf(j2), null, null, null, 191, 2, 109, 51, C30185ECc.A00(str6));
                            break;
                        case 1930819188:
                            if (str5.equals("thread_menu")) {
                                C273418w.A0G(c34384GKz2.A02);
                                str6 = "long_press_menu";
                                C30185ECc.A0A(fbUserSession2, Long.valueOf(j2), null, null, null, 191, 2, 109, 51, C30185ECc.A00(str6));
                                break;
                            }
                            break;
                        case 1931090874:
                            str6 = "thread_view";
                            if (!str5.equals(str6)) {
                            }
                            C273418w.A0G(c34384GKz2.A02);
                            C30185ECc.A0A(fbUserSession2, Long.valueOf(j2), null, null, null, 191, 2, 109, 51, C30185ECc.A00(str6));
                            break;
                    }
                }
                break;
        }
    }
}
