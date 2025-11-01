package p000X;

import com.facebook.fbservice.service.OperationResult;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.service.model.MarkThreadFields;
import com.facebook.messaging.service.model.MarkThreadsParams;
import com.facebook.xapp.messaging.emoji.service.FetchRecentEmojiResult;
import com.google.common.collect.ImmutableList;

/* renamed from: X.9Cs, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9Cs extends AbstractC45222La6 {

    /* renamed from: $t */
    public final int f666$t = 0;
    public final Object A00;
    public final Object A01;

    public C9Cs(C117575fp c117575fp, MarkThreadsParams markThreadsParams) {
        this.A00 = c117575fp;
        this.A01 = markThreadsParams;
    }

    @Override // p000X.C45I
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        if (this.f666$t != 0) {
            OperationResult operationResult = (OperationResult) obj;
            C24750yX.A0G(operationResult, 0);
            InterfaceC22055Aer interfaceC22055Aer = (InterfaceC22055Aer) this.A00;
            Object objA09 = operationResult.A09();
            C24750yX.A0K(objA09, "null cannot be cast to non-null type com.facebook.xapp.messaging.emoji.service.FetchRecentEmojiResult");
            ImmutableList immutableListSubList = ((FetchRecentEmojiResult) objA09).A00;
            if (immutableListSubList.size() > 18) {
                immutableListSubList = immutableListSubList.subList(0, 18);
                C24750yX.A0C(immutableListSubList);
            }
            interfaceC22055Aer.C5J(immutableListSubList);
            return;
        }
        C117575fp c117575fp = (C117575fp) this.A00;
        C180528eM c180528eM = (C180528eM) c117575fp.A04.get();
        if (C18N.A1X(C1CO.A08(), 36323938585367482L)) {
            C180528eM.A01(c180528eM);
            C180528eM.A03(c180528eM, null, "operation_succeeded");
        }
        C117585fq c117585fq = (C117585fq) c117575fp.A05.get();
        MarkThreadsParams markThreadsParams = (MarkThreadsParams) this.A01;
        synchronized (c117585fq) {
            C117575fp.A04(markThreadsParams);
            C4GG it = markThreadsParams.A00.iterator();
            while (it.hasNext()) {
                MarkThreadFields markThreadFields = (MarkThreadFields) it.next();
                C0SJ c0sj = c117585fq.A01;
                ThreadKey threadKey = markThreadFields.A06;
                MarkThreadFields markThreadFields2 = (MarkThreadFields) c0sj.get(threadKey);
                if (markThreadFields2 != null && markThreadFields2.equals(markThreadFields)) {
                    c117585fq.A01.remove(threadKey);
                }
            }
            c117585fq.A00 = -1;
        }
        ((C35261ff) c117575fp.A01.get()).A01("android_messaging_mark_read_success");
    }

    @Override // p000X.AbstractC30612EWe
    public void A05(ServiceException serviceException) {
        if (this.f666$t != 0) {
            ((InterfaceC22055Aer) this.A00).C5J(C18N.A0c());
            return;
        }
        C117575fp c117575fp = (C117575fp) this.A00;
        C180528eM c180528eM = (C180528eM) c117575fp.A04.get();
        if (C18N.A1X(C1CO.A08(), 36323938585367482L)) {
            C180528eM.A01(c180528eM);
            C180528eM.A03(c180528eM, null, "operation_failed");
        }
        ((C35261ff) c117575fp.A01.get()).A01("android_messaging_mark_read_failure");
    }

    @Override // p000X.AbstractC30612EWe
    public void A06(Throwable th) {
        if (this.f666$t != 0) {
            super.A06(th);
            throw C0RU.createAndThrow();
        }
        C180528eM c180528eM = (C180528eM) ((C117575fp) this.A00).A04.get();
        if (C18N.A1X(C1CO.A08(), 36323938585367482L)) {
            C180528eM.A01(c180528eM);
            C180528eM.A03(c180528eM, null, "operation_failed");
        }
    }

    public C9Cs(InterfaceC22055Aer interfaceC22055Aer, C169537w7 c169537w7) {
        this.A00 = interfaceC22055Aer;
        this.A01 = c169537w7;
    }
}
