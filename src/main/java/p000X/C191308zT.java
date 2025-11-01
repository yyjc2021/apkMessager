package p000X;

import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.snippet.model.MessageRequestsSnippet;
import com.facebook.msys.mca.MailboxNullable;
import com.google.common.base.Function;
import java.util.concurrent.ExecutionException;

/* renamed from: X.8zT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C191308zT implements Function {

    /* renamed from: $t */
    public final int f600$t;
    public final Object A00;
    public final boolean A01;

    public C191308zT(int i, Object obj, boolean z) {
        this.f600$t = i;
        this.A00 = obj;
        this.A01 = z;
    }

    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        int iA01;
        if (this.f600$t == 0) {
            InterfaceC22266Aim interfaceC22266Aim = (InterfaceC22266Aim) obj;
            if (interfaceC22266Aim != null) {
                ((C8LA) interfaceC22266Aim).A00.AQY(this.A01);
                C24750yX.A0C(C1FJ.A01);
            }
            return AnonymousClass001.A0K();
        }
        MessageRequestsSnippet messageRequestsSnippet = (MessageRequestsSnippet) obj;
        if (this.A01) {
            iA01 = 0;
            try {
                Object obj2 = ((MailboxNullable) C5Q4.A01((C5Q4) ((C124105sr) this.A00).A04.get()).A00().get()).value;
                if (obj2 != null) {
                    iA01 = AnonymousClass001.A01(obj2);
                }
            } catch (InterruptedException | ExecutionException e) {
                C18960nH.A0H(ECE.A00(24), "Error running TamClientPendingThreadCount", e);
            }
        } else {
            iA01 = 0;
        }
        if (messageRequestsSnippet == null) {
            return null;
        }
        return Integer.valueOf(messageRequestsSnippet.A04 + iA01);
    }
}
