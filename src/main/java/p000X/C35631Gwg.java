package p000X;

import com.facebook.messenger.plugins.incomingmessagehandler.OrcaIncomingMessageHandlerPluginPostmailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Gwg */
/* loaded from: classes7.dex */
public final class C35631Gwg implements MailboxCallback {

    /* renamed from: $t */
    public final int f1952$t;
    public final long A00;
    public final Object A01;

    public C35631Gwg(long j, Object obj, int i) {
        this.f1952$t = i;
        this.A00 = j;
        this.A01 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.AbstractCollection, java.util.HashSet] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.AbstractMap, java.util.HashMap] */
    @Override // com.facebook.msys.mca.MailboxCallback
    public final void onCompletion(Object obj) {
        AbstractC62992t9 abstractC62992t9;
        Object objA0x;
        Class<C32674FVj> cls;
        Object[] objArrA1a;
        String str;
        switch (this.f1952$t) {
            case 0:
                abstractC62992t9 = (AbstractC62992t9) this.A01;
                long j = this.A00;
                ECS ecsA0e = AbstractC22352AkD.A0e(obj);
                if (ecsA0e == null) {
                    abstractC62992t9.setException(AnonymousClass001.A0P("Failed to fetch cutover threads table"));
                    cls = C32674FVj.class;
                    objArrA1a = C18N.A1a(System.currentTimeMillis() - j);
                    str = "Cutover result is null. It took %dms";
                    C18960nH.A0B(cls, str, objArrA1a);
                    break;
                } else {
                    objA0x = AnonymousClass001.A0x();
                    int iA04 = C18N.A04(ecsA0e);
                    for (int i = 0; i < iA04; i++) {
                        objA0x.add(Long.toString(ECS.A01(ecsA0e, i)));
                    }
                    System.currentTimeMillis();
                    abstractC62992t9.set(objA0x);
                    break;
                }
            case 1:
                abstractC62992t9 = (AbstractC62992t9) this.A01;
                long j2 = this.A00;
                ECS ecsA0e2 = AbstractC22352AkD.A0e(obj);
                if (ecsA0e2 == null) {
                    abstractC62992t9.setException(AnonymousClass001.A0P("Failed to fetch ACT threads table"));
                    cls = C32674FVj.class;
                    objArrA1a = C18N.A1a(System.currentTimeMillis() - j2);
                    str = "ACT result is null. It took %dms";
                    C18960nH.A0B(cls, str, objArrA1a);
                    break;
                } else {
                    objA0x = AnonymousClass001.A0w();
                    int iA042 = C18N.A04(ecsA0e2);
                    for (int i2 = 0; i2 < iA042; i2++) {
                        objA0x.put(Long.toString(AbstractC22358AkJ.A0A(ecsA0e2, i2)), Long.toString(ECS.A01(ecsA0e2, i2)));
                    }
                    System.currentTimeMillis();
                    abstractC62992t9.set(objA0x);
                    break;
                }
            default:
                Number number = (Number) ((MailboxNullable) obj).value;
                if (number == null) {
                    C18960nH.A0E(OrcaIncomingMessageHandlerPluginPostmailbox.TAG, AbstractC10760Rg.A0W("ThreadPk is null for JID: ", this.A00));
                    break;
                } else {
                    ((Function1) this.A01).invoke(AbstractC93744aC.A0Y(number));
                    break;
                }
        }
    }
}
