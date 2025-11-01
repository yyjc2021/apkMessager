package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes6.dex */
public final class DP3 implements InterfaceC36376HQb {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C273418w A01;
    public final /* synthetic */ EnumC28011By A02;
    public final /* synthetic */ ThreadKey A03;
    public final /* synthetic */ CZQ A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;

    public DP3(FbUserSession fbUserSession, C273418w c273418w, EnumC28011By enumC28011By, ThreadKey threadKey, CZQ czq, String str, String str2, String str3) {
        this.A04 = czq;
        this.A03 = threadKey;
        this.A02 = enumC28011By;
        this.A06 = str;
        this.A07 = str2;
        this.A05 = str3;
        this.A00 = fbUserSession;
        this.A01 = c273418w;
    }

    @Override // p000X.InterfaceC36376HQb
    public void Bzi() {
    }

    @Override // p000X.InterfaceC36376HQb
    public void Bzm() {
        ((EN0) C273418w.A0D(this.A04.A03)).A04(this.A02, this.A03, this.A06, 8);
    }

    @Override // p000X.InterfaceC36376HQb
    public void Bzo() {
        C0M4 c0m4 = this.A01.A00;
        ((C125865w9) c0m4.get()).A02(((C125865w9) c0m4.get()).A04(ServiceException.A00(new Throwable("Message request failed to delete."))));
    }

    @Override // p000X.InterfaceC36376HQb
    public void Bzu() {
        ((C1722382p) C272118f.A01(68486)).A01(C0RG.A01);
        CZQ czq = this.A04;
        GQQ gqq = (GQQ) C273418w.A0D(czq.A01);
        EnumC28011By enumC28011By = this.A02;
        ThreadKey threadKey = this.A03;
        gqq.A02(enumC28011By, threadKey, this.A07, this.A05);
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("folder_name", enumC28011By.dbName);
        bundleA0G.putSerializable("broadcast_cause", EnumC114065Wr.THREADS_REMOVE);
        ((C1OF) C273418w.A0D(czq.A02)).A07(bundleA0G, this.A00, threadKey, "MessageRequestsActionHelper");
        InterfaceC30129E9p interfaceC30129E9p = czq.A04;
        if (interfaceC30129E9p != null) {
            interfaceC30129E9p.Bzu();
        }
    }
}
