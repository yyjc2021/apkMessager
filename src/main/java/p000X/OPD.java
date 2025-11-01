package p000X;

import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.fbpay.w3c.W3CCardDetail;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes9.dex */
public final class OPD extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f3057$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final Object A07;
    public final Object A08;
    public final String A09;
    public final String A0A;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OPD(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, String str, String str2, int i, long j) {
        super(1);
        this.f3057$t = i;
        this.A02 = obj;
        this.A04 = obj2;
        this.A08 = obj3;
        this.A01 = obj4;
        this.A09 = str;
        this.A07 = obj5;
        this.A0A = str2;
        this.A05 = obj6;
        this.A03 = obj7;
        this.A00 = j;
        this.A06 = obj8;
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x00ea  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Object next;
        boolean z;
        if (this.f3057$t != 0) {
            AbstractC200849fx abstractC200849fx = (AbstractC200849fx) this.A08;
            String str = this.A09;
            String str2 = this.A0A;
            C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "call_confirm_call_record_click");
            if (c62112rgA0A.isSampled()) {
                try {
                    c62112rgA0A.A6X("page_id", C18O.A0c(str));
                    c62112rgA0A.A6X("user_id", C18O.A0c(str2));
                    c62112rgA0A.Beo();
                } catch (NumberFormatException e) {
                    C18960nH.A0N(AbstractC165597oP.A00(282), AbstractC165597oP.A00(203), str, str2, e.getMessage());
                }
            }
            FbUserSession fbUserSession = (FbUserSession) this.A03;
            C1CI c1ciA07 = C273418w.A07((C273418w) this.A01);
            AnonymousClass463 anonymousClass463 = (AnonymousClass463) AbstractC165617oR.A0o(this.A05);
            View view = (View) this.A07;
            C125315v5 c125315v5 = (C125315v5) this.A02;
            ThreadKey threadKey = (ThreadKey) this.A06;
            long j = this.A00;
            Message message = (Message) this.A04;
            if (threadKey != null) {
                c1ciA07.A06(new RunnableC21655AVb(view, fbUserSession, c125315v5, message, threadKey, abstractC200849fx, anonymousClass463, j));
            }
        } else {
            MX4 mx4 = (MX4) obj;
            if (mx4 != null) {
                LiveData liveData = (LiveData) this.A02;
                LifecycleOwner lifecycleOwner = (LifecycleOwner) this.A04;
                liveData.removeObservers(lifecycleOwner);
                Throwable th = mx4.A01;
                if (AnonymousClass001.A1T(th)) {
                    C48357Mzv c48357Mzv = (C48357Mzv) this.A08;
                    String strA01 = c48357Mzv.A01();
                    NG9 ng9 = (NG9) this.A01;
                    Integer num = C0RG.A00;
                    String str3 = this.A09;
                    N4Y.A01(ng9, (BTK) this.A07, num, str3);
                    NMR.A01(ng9, str3);
                    C48213Mw2 c48213Mw2 = ng9.A07;
                    Iterator itA10 = AbstractC22353AkE.A10(c48213Mw2.A0F.A00);
                    while (true) {
                        if (!itA10.hasNext()) {
                            next = null;
                            break;
                        }
                        next = itA10.next();
                        if (C24750yX.areEqual(((W3CCardDetail) next).A00.A0B, str3)) {
                            break;
                        }
                    }
                    W3CCardDetail w3CCardDetail = (W3CCardDetail) next;
                    String str4 = this.A0A;
                    String str5 = w3CCardDetail != null ? w3CCardDetail.A05 : null;
                    if (!c48213Mw2.A0N.A01 || w3CCardDetail == null) {
                        z = false;
                        C45033LLb c45033LLbA00 = C48357Mzv.A00(c48357Mzv, str3, str4, strA01, str5, z);
                        c45033LLbA00.observe(lifecycleOwner, new HUD(new OPB(lifecycleOwner, c45033LLbA00, ng9, (InterfaceC17960lN) this.A03, str3, (Function1) this.A05, (Function2) this.A06, 0, this.A00), 3));
                    } else {
                        z = true;
                        if (w3CCardDetail.A05 == null) {
                        }
                        C45033LLb c45033LLbA002 = C48357Mzv.A00(c48357Mzv, str3, str4, strA01, str5, z);
                        c45033LLbA002.observe(lifecycleOwner, new HUD(new OPB(lifecycleOwner, c45033LLbA002, ng9, (InterfaceC17960lN) this.A03, str3, (Function1) this.A05, (Function2) this.A06, 0, this.A00), 3));
                    }
                } else {
                    if (th == null) {
                        th = new Throwable();
                    }
                    AbstractC22352AkD.A1V(this.A05, th);
                }
            }
        }
        return C0Es.A00;
    }
}
