package p000X;

import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.DxK */
/* loaded from: classes6.dex */
public final class C29727DxK extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f1537$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29727DxK(int i, long j, Object obj, Object obj2, Object obj3) {
        super(1);
        this.f1537$t = i;
        this.A03 = obj;
        this.A00 = j;
        this.A01 = obj2;
        this.A02 = obj3;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Function0 function0;
        switch (this.f1537$t) {
            case 0:
                long jA07 = AnonymousClass001.A07(obj);
                MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(((C26182CWq) this.A03).A01);
                long j = this.A00;
                Object obj2 = this.A01;
                InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new C59116TiT(6, jA07, j, mailboxFutureImplA04, mailboxFeatureA0Z, obj2), false);
                function0 = (Function0) this.A02;
                function0.invoke();
                break;
            case 1:
                long jA072 = AnonymousClass001.A07(obj);
                C27358CtM c27358CtM = (C27358CtM) this.A03;
                C273418w.A0E(c27358CtM.A01).execute(new RunnableC28887DiO(c27358CtM, (Map) this.A01, (Function0) this.A02, jA072, this.A00));
                break;
            default:
                Object obj3 = this.A02;
                if (obj3 != null) {
                    C81433qH.A05(C81443qI.A00((C81443qI) this.A01), 28);
                }
                C25224Bsb c25224Bsb = (C25224Bsb) this.A03;
                c25224Bsb.A0E.invoke(c25224Bsb.A06, Long.valueOf(this.A00), obj3);
                function0 = c25224Bsb.A0B;
                function0.invoke();
                break;
        }
        return C0Es.A00;
    }
}
