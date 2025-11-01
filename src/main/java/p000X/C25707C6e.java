package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.messengerprefs.advancedcrypto.securityalerts.SecurityAlertsActivity;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.C6e, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25707C6e extends AbstractC25831CFz {
    public static final String __redex_internal_original_name = "SecurityAlertsAndLoginsFragment";
    public int A00;
    public FbUserSession A01;
    public E9Z A02;
    public CRK A03;
    public C23150Ay2 A04;
    public C27357CtL A05;
    public String A06;
    public List A07;
    public List A08;
    public C4GJ A09;
    public final C22497Amb A0C;
    public final C26931Clu A0B = new C26931Clu(this);
    public final C273418w A0A = C273318u.A00(82961);

    public C25707C6e() {
        C17700kr c17700kr = C17700kr.A00;
        this.A08 = c17700kr;
        this.A07 = c17700kr;
        this.A06 = "";
        this.A0C = new C22497Amb(this, 12);
    }

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        String strA0i;
        super.A1S(bundle);
        this.A01 = C18P.A0L(this);
        C273418w.A0G(this.A0A);
        CRK crk = new CRK();
        crk.A00 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = crk;
        FbUserSession fbUserSession = this.A01;
        String str = "fbUserSession";
        if (fbUserSession != null) {
            C4GJ c4gj = (C4GJ) C1C7.A05(fbUserSession, 16585);
            this.A09 = c4gj;
            if (c4gj == null) {
                str = "mailbox";
            } else {
                AbstractC45281yp.A00(this.A0C, c4gj);
                Context contextA02 = AbstractC22354AkF.A02(this, 82962);
                FbUserSession fbUserSession2 = this.A01;
                if (fbUserSession2 != null) {
                    C23150Ay2 c23150Ay2 = new C23150Ay2();
                    c23150Ay2.A00 = contextA02;
                    c23150Ay2.A01 = fbUserSession2;
                    Integer num = C0RG.A0C;
                    c23150Ay2.A08 = C29674DwT.A00(num, c23150Ay2, 2);
                    c23150Ay2.A07 = C29674DwT.A00(num, c23150Ay2, 1);
                    c23150Ay2.A09 = C29674DwT.A00(num, c23150Ay2, 3);
                    c23150Ay2.A02 = AbstractC93734aB.A0d();
                    c23150Ay2.A03 = AbstractC22354AkF.A0F();
                    c23150Ay2.A05 = AbstractC29061Hl.A00(contextA02, fbUserSession2, 65548);
                    c23150Ay2.A04 = AbstractC22354AkF.A0A();
                    c23150Ay2.A06 = C28534DcO.A00(c23150Ay2, 52);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A04 = c23150Ay2;
                    str = "viewModel";
                    DGL.A00(this, AbstractC22353AkE.A0I(c23150Ay2.A08), C29965E3g.A00(this, 21), 90);
                    C23150Ay2 c23150Ay22 = this.A04;
                    if (c23150Ay22 != null) {
                        DGL.A00(this, AbstractC22353AkE.A0I(c23150Ay22.A07), C29965E3g.A00(this, 22), 90);
                        C23150Ay2 c23150Ay23 = this.A04;
                        if (c23150Ay23 != null) {
                            DGL.A00(this, AbstractC22353AkE.A0I(c23150Ay23.A09), C29965E3g.A00(this, 23), 90);
                            if (bundle == null || (strA0i = bundle.getString("SecurityAlertsLoggerFlowId")) == null) {
                                strA0i = C18P.A0i();
                            }
                            this.A06 = strA0i;
                            return;
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, 1896940263);
        LithoView lithoViewA08 = AbstractC25831CFz.A08(layoutInflater, viewGroup, this);
        C0DX.A08(-986754102, iA05);
        return lithoViewA08;
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public void onDestroyView() {
        String str;
        int iA02 = C0DX.A02(635703076);
        C4GJ c4gj = this.A09;
        if (c4gj == null) {
            str = "mailbox";
        } else {
            AbstractC45281yp.A01(this.A0C, c4gj);
            C23150Ay2 c23150Ay2 = this.A04;
            if (c23150Ay2 != null) {
                C1XT c1xtA00 = C23150Ay2.A00(c23150Ay2);
                long jA00 = C273418w.A00(c23150Ay2.A02);
                long jA002 = C273418w.A00(c23150Ay2.A02) - (AbstractC22360AkL.A08() * C1XP.A00(c23150Ay2.A01));
                C1XD c1xd = c1xtA00.A00.A06;
                Long lValueOf = Long.valueOf(jA00);
                InterfaceExecutorC879147r interfaceExecutorC879147rARm = c1xd.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new C59113TiQ(0, jA002, c1xd, mailboxFutureImplA04, lValueOf), false);
                super.onDestroyView();
                C0DX.A08(131521856, iA02);
                return;
            }
            str = "viewModel";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(1596320329);
        super.onStart();
        C66D.A00(SecurityAlertsActivity.A02, null, this.A06, 0L);
        C0DX.A08(273080866, iA02);
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public void onStop() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int iA02 = C0DX.A02(-2104694345);
        super.onStop();
        C66D.A00(SecurityAlertsActivity.A02, null, this.A06, 1L);
        C0DX.A08(-868983965, iA02);
    }
}
