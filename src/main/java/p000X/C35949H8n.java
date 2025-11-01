package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.notify.generic.GenericNotificationWorker;
import com.facebook.messaging.notify.type.NewMessageNotification;
import com.facebook.messaging.push.flags.ServerMessageAlertFlags;
import com.facebook.push.constants.PushProperty;
import com.facebook.user.model.User;

/* renamed from: X.H8n */
/* loaded from: classes7.dex */
public final class C35949H8n implements C4LW {
    public final /* synthetic */ long A00;
    public final /* synthetic */ C273418w A01;
    public final /* synthetic */ C273418w A02;
    public final /* synthetic */ GenericNotificationWorker A03;
    public final /* synthetic */ User A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ String A09;

    public C35949H8n(C273418w c273418w, C273418w c273418w2, GenericNotificationWorker genericNotificationWorker, User user, String str, String str2, String str3, String str4, String str5, long j) {
        this.A03 = genericNotificationWorker;
        this.A07 = str;
        this.A08 = str2;
        this.A09 = str3;
        this.A05 = str4;
        this.A06 = str5;
        this.A00 = j;
        this.A04 = user;
        this.A02 = c273418w;
        this.A01 = c273418w2;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        C24750yX.A0G(th, 0);
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        ThreadKey threadKey = (ThreadKey) obj;
        GenericNotificationWorker genericNotificationWorker = this.A03;
        String str = this.A07;
        String str2 = this.A08;
        String str3 = this.A09;
        String str4 = this.A05;
        String str5 = this.A06;
        long j = this.A00;
        C90254Jb c90254Jb = (C90254Jb) C273418w.A0D(this.A02);
        C45E c45e = (C45E) C273418w.A0D(this.A01);
        User user = this.A04;
        C24750yX.A0F(user);
        AbstractC22362AkN.A1U(c90254Jb, c45e, user);
        if (threadKey != null) {
            threadKey.toString();
            User userA0Y = C18P.A0Y();
            C5QF c5qf = new C5QF();
            C79113lz c79113lzA0l = ECF.A0l();
            c79113lzA0l.A0A = user.A0n;
            c79113lzA0l.A0C = userA0Y.A0s;
            c5qf.A0L = c79113lzA0l.A00();
            c5qf.A0V = threadKey;
            c5qf.A0D(str);
            c5qf.A1q = str2;
            c5qf.A2E = true;
            C5QF.A00(c5qf, str5);
            c5qf.A05 = j;
            NewMessageNotification newMessageNotificationA02 = c90254Jb.A02(AbstractC93734aB.A0g(c5qf), ThreadCustomization.A03, ServerMessageAlertFlags.A04, new PushProperty(EnumC110885Ia.A03, null, null, null, str, str2, AbstractC76793hO.A00(498), str3, null, null, null, null, null, null, null, 0, j, 0L, 0L, false));
            newMessageNotificationA02.A02 = 24L;
            newMessageNotificationA02.A08.put("envelope_type", str4);
            AbstractC872243y.A00().CHu(str);
            C1ZI c1zi = genericNotificationWorker.A00;
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Generic notification rendering, wa_push_id:");
            sbA0k.append(str);
            sbA0k.append(", otid:");
            sbA0k.append(str2);
            sbA0k.append(", senderId:");
            sbA0k.append(str3);
            c1zi.Bet("notif_processing", AnonymousClass001.A0Z(threadKey, ", threadKey:", sbA0k));
            c45e.BmW(newMessageNotificationA02);
        }
    }
}
