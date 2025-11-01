package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.montage.archive.MontageArchiveFragment;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.orca.R$drawable.C01903;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class G9X {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ MontageArchiveFragment A01;

    public G9X(FbUserSession fbUserSession, MontageArchiveFragment montageArchiveFragment) {
        this.A01 = montageArchiveFragment;
        this.A00 = fbUserSession;
    }

    public void A00(C58462jc c58462jc) throws Resources.NotFoundException {
        String str;
        MontageArchiveFragment montageArchiveFragment = this.A01;
        montageArchiveFragment.A05 = c58462jc;
        if (c58462jc != null && !c58462jc.A0E("archived_montage_messages_pagination", C58462jc.class, 133079778).list.isEmpty()) {
            if (montageArchiveFragment.getContext() != null) {
                C0M4 c0m4 = montageArchiveFragment.A0F.A00;
                C131226Fj c131226Fj = (C131226Fj) c0m4.get();
                C23K c23k = montageArchiveFragment.A0B;
                C06D.A02(c23k);
                if (c131226Fj.A02 == null) {
                    c131226Fj.A02 = c23k;
                }
                C131226Fj c131226Fj2 = (C131226Fj) c0m4.get();
                MailboxCallback mailboxCallback = montageArchiveFragment.A0J;
                if (c131226Fj2.A01 == null) {
                    c131226Fj2.A01 = mailboxCallback;
                }
                ((C131226Fj) c0m4.get()).A00();
                return;
            }
            return;
        }
        LithoView lithoView = montageArchiveFragment.A07;
        if (lithoView == null) {
            str = "lithoView";
        } else {
            C41681s6 c41681s6 = montageArchiveFragment.A06;
            str = "componentContext";
            if (c41681s6 != null) {
                C31999ExL c31999ExL = null;
                C26u c26uA01 = C26D.A01(c41681s6, null, 0);
                C41681s6 c41681s62 = montageArchiveFragment.A06;
                if (c41681s62 != null) {
                    if (montageArchiveFragment.isAdded()) {
                        int i = 2132018716;
                        Context context = montageArchiveFragment.getContext();
                        if (context != null) {
                            Resources resourcesA09 = AbstractC165607oQ.A09(c41681s62);
                            C02P c02p = montageArchiveFragment.A03;
                            C06D.A02(c02p);
                            String strA11 = AbstractC22359AkK.A11(resourcesA09, AbstractC65092x8.A00(context, c02p, montageArchiveFragment.A0E), 2132018714);
                            String string = resourcesA09.getString(2132027113);
                            if (montageArchiveFragment.A0C) {
                                i = 2132018717;
                                strA11 = AbstractC93744aC.A05(montageArchiveFragment).getString(2132018715);
                                string = null;
                            }
                            C31999ExL c31999ExL2 = new C31999ExL();
                            C31820Etv c31820Etv = new C31820Etv(c31999ExL2, c41681s62, 0, 0);
                            str = "fbUserSession";
                            c31820Etv.A03 = new String[]{"dismissListener", "fbUserSession", "glyph", "listener", "migColorScheme", "title"};
                            BitSet bitSetA1D = AbstractC93734aB.A1D(6);
                            c31820Etv.A02 = bitSetA1D;
                            c31820Etv.A01 = c31999ExL2;
                            c31820Etv.A00 = c41681s62;
                            bitSetA1D.clear();
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            FbUserSession fbUserSession = montageArchiveFragment.A02;
                            if (fbUserSession != null) {
                                c31999ExL2.A02 = fbUserSession;
                                bitSetA1D.set(1);
                                c31820Etv.A0K();
                                C41731sB c41731sB = ((AbstractC88894Cm) c31820Etv).A02;
                                c31999ExL2.A06 = c41731sB.A0C(i);
                                c31820Etv.A02.set(5);
                                C31999ExL c31999ExL3 = c31820Etv.A01;
                                c31999ExL3.A05 = strA11;
                                c31999ExL3.A00 = c41731sB.A00.getDrawable(C01903.montage_archive_null_state_icon);
                                BitSet bitSet = c31820Etv.A02;
                                bitSet.set(2);
                                boolean z = montageArchiveFragment.A0C;
                                C31999ExL c31999ExL4 = c31820Etv.A01;
                                c31999ExL4.A07 = z;
                                c31999ExL4.A03 = new C33812Fw8(montageArchiveFragment);
                                bitSet.set(3);
                                c31999ExL4.A04 = string;
                                c31999ExL4.A01 = ViewOnClickListenerC34510Gai.A00(montageArchiveFragment, 57);
                                bitSet.set(0);
                                AbstractC88894Cm.A05(bitSet, c31820Etv.A03, 6);
                                c31820Etv.A0D();
                                c31999ExL = c31820Etv.A01;
                            }
                        }
                    }
                    lithoView.A11(AbstractC165607oQ.A0X(c26uA01, c31999ExL));
                    return;
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
