package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.service.model.UpdateFolderCountsParams;
import java.lang.reflect.InvocationTargetException;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class F53 extends AbstractC35722Gzq {
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        boolean z;
        C34644Gcw c34644Gcw;
        H3O h3o = (H3O) C32394FEw.A00((C32394FEw) c34199GCc.A02, 27);
        if (h3o.counts == null) {
            C18N.A0I(this.A01).DBI("DeltaFolderCountHandler", StringFormatUtil.formatStrLocaleSafe("Received deltaFolderCount for folder %s with incomplete count information", h3o.threadFolder));
            z = false;
        } else {
            z = true;
        }
        EnumC32573FPx enumC32573FPx = h3o.threadFolder;
        if (z) {
            if (enumC32573FPx == null || enumC32573FPx != EnumC32573FPx.FOLDER_PENDING) {
                return;
            }
            C35769H1l c35769H1l = (C35769H1l) h3o.counts.get(FPT.UNREAD);
            C35769H1l c35769H1l2 = (C35769H1l) h3o.counts.get(FPT.UNSEEN);
            c34644Gcw = (C34644Gcw) this.A02.get();
            FbUserSession fbUserSession = this.A00;
            Integer num = c35769H1l != null ? c35769H1l.count : null;
            Integer num2 = c35769H1l2 != null ? c35769H1l2.count : null;
            C24750yX.A0G(fbUserSession, 0);
            C101144ns c101144ns = (C101144ns) C1C7.A05(fbUserSession, 100319);
            C4GG c4ggA0e = C18N.A0e(EnumC28011By.A01);
            while (c4ggA0e.hasNext()) {
                c101144ns.A01((EnumC28011By) c4ggA0e.next());
            }
            int iA03 = C18P.A03(num);
            int iIntValue = num2 != null ? num2.intValue() : 0;
            Bundle bundleA0G = C18N.A0G();
            EnumC28011By enumC28011By = EnumC28011By.A0V;
            UpdateFolderCountsParams updateFolderCountsParams = new UpdateFolderCountsParams();
            updateFolderCountsParams.A02 = enumC28011By;
            updateFolderCountsParams.A00 = iA03;
            updateFolderCountsParams.A01 = iIntValue;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            bundleA0G.putParcelable("updateFolderCountsParams", updateFolderCountsParams);
            C1ER c1erA01 = C1EO.A01(bundleA0G, fbUserSession, AbstractC93744aC.A0C(c34644Gcw), ECH.A0A(c34644Gcw.A00), C18M.A00(251), 0, -2074958524);
            c1erA01.A0A = true;
            C1ER.A00(c1erA01, false);
        } else {
            if (enumC32573FPx == null || enumC32573FPx != EnumC32573FPx.FOLDER_PENDING) {
                return;
            }
            c34644Gcw = (C34644Gcw) this.A02.get();
            FbUserSession fbUserSession2 = this.A00;
            C24750yX.A0G(fbUserSession2, 0);
            C101144ns c101144ns2 = (C101144ns) C1C7.A05(fbUserSession2, 100319);
            C4GG c4ggA0e2 = C18N.A0e(EnumC28011By.A01);
            while (c4ggA0e2.hasNext()) {
                c101144ns2.A01((EnumC28011By) c4ggA0e2.next());
            }
        }
        ((C49Y) C273418w.A0D(c34644Gcw.A01)).Cus(AbstractC93724aA.A00(1053));
    }
}
