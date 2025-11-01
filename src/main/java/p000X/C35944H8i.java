package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.replyreminder.plugins.replyreminderdigest.pushdatahandler.ReplyReminderDigestPushDataHandlerImpl;
import com.facebook.push.constants.PushProperty;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.H8i */
/* loaded from: classes7.dex */
public final class C35944H8i implements C4LW {
    public final /* synthetic */ ThreadKey A00;
    public final /* synthetic */ ReplyReminderDigestPushDataHandlerImpl A01;
    public final /* synthetic */ PushProperty A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ List A07;

    public C35944H8i(ThreadKey threadKey, ReplyReminderDigestPushDataHandlerImpl replyReminderDigestPushDataHandlerImpl, PushProperty pushProperty, String str, String str2, String str3, String str4, List list) {
        this.A07 = list;
        this.A01 = replyReminderDigestPushDataHandlerImpl;
        this.A06 = str;
        this.A03 = str2;
        this.A00 = threadKey;
        this.A02 = pushProperty;
        this.A05 = str3;
        this.A04 = str4;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        ReplyReminderDigestPushDataHandlerImpl replyReminderDigestPushDataHandlerImpl = this.A01;
        C70103Jh c70103Jh = (C70103Jh) C273418w.A0D(replyReminderDigestPushDataHandlerImpl.A08);
        List list = this.A07;
        c70103Jh.A01(list);
        ReplyReminderDigestPushDataHandlerImpl.A02(this.A00, replyReminderDigestPushDataHandlerImpl, this.A02, this.A06, this.A03, this.A05, this.A04, list);
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        List list = (List) obj;
        C24750yX.A0G(list, 0);
        List list2 = this.A07;
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(C24750yX.A03(it.next()));
        }
        list2.addAll(arrayListA1R);
        ReplyReminderDigestPushDataHandlerImpl replyReminderDigestPushDataHandlerImpl = this.A01;
        ((C70103Jh) C273418w.A0D(replyReminderDigestPushDataHandlerImpl.A08)).A01(list2);
        ReplyReminderDigestPushDataHandlerImpl.A02(this.A00, replyReminderDigestPushDataHandlerImpl, this.A02, this.A06, this.A03, this.A05, this.A04, list2);
    }
}
