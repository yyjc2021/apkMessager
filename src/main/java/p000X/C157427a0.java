package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.blocking.AdManageBlockingParam;
import com.facebook.messaging.blocking.ManageBlockingParam;
import com.facebook.messaging.dialog.MenuDialogItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.base.Preconditions;
import redex.C$StoreFenceHelper;

/* renamed from: X.7a0 */
/* loaded from: classes4.dex */
public final class C157427a0 {
    public static C6UF A00(Context context, FbUserSession fbUserSession, InterfaceC163697ks interfaceC163697ks, InterfaceC164467mE interfaceC164467mE, InterfaceC163717ku interfaceC163717ku, InterfaceC1519378y interfaceC1519378y) {
        C6UF c6uf = new C6UF();
        c6uf.A0B = new InterfaceC21950Ad9() { // from class: X.6UG
            public C6UG() {
            }

            @Override // p000X.InterfaceC21950Ad9
            public boolean CEl(MenuDialogItem menuDialogItem, Object obj) throws NumberFormatException {
                if (!(obj instanceof Bundle)) {
                    return false;
                }
                ManageBlockingParam manageBlockingParam = (ManageBlockingParam) ((Bundle) obj).getParcelable("manageBlockParam");
                C6UF c6uf2 = c6uf;
                int i = menuDialogItem.A02;
                if (i == 0) {
                    C4HN c4hn = (C4HN) c6uf2.A05.get();
                    ThreadKey threadKeyBIw = c6uf2.A0E.BIw();
                    Preconditions.checkNotNull(threadKeyBIw);
                    c4hn.AM0(threadKeyBIw, FL9.A0B, EnumC32452FKu.A03).A0x(c6uf2.A0D.getChildFragmentManager(), C18M.A00(511));
                    return true;
                }
                if (i == 1) {
                    InterfaceC1519378y interfaceC1519378y2 = c6uf2.A0E;
                    ThreadSummary threadSummaryBJ8 = interfaceC1519378y2.BJ8();
                    ((C4HN) c6uf2.A05.get()).DGi(c6uf2.A01, threadSummaryBJ8 != null ? threadSummaryBJ8.A0c : null, interfaceC1519378y2.BIw(), FL9.A0B, null, null);
                    return true;
                }
                if (i == 3) {
                    InterfaceC1519378y interfaceC1519378y3 = c6uf2.A0E;
                    if (ThreadKey.A0R(interfaceC1519378y3.BIw()) != null) {
                        AbstractC57641SsI.A00(c6uf2.A0D.getChildFragmentManager(), interfaceC1519378y3.BJ8(), interfaceC1519378y3.AiQ().A05);
                        return true;
                    }
                } else {
                    if (i == 4) {
                        C140926iV c140926iV = (C140926iV) c6uf2.A03.get();
                        FbUserSession fbUserSession2 = c6uf2.A01;
                        Context context2 = c6uf2.A0C.getContext();
                        Uri uriA04 = null;
                        try {
                            uriA04 = C0C4.A04(((AdManageBlockingParam) manageBlockingParam).A05);
                        } catch (SecurityException | UnsupportedOperationException unused) {
                        }
                        c140926iV.A0M(context2, uriA04, fbUserSession2, "ManageMessagesMenuHandlerImpl.onManageMenuItemSelected");
                        return true;
                    }
                    if (i != 5) {
                        return false;
                    }
                    InterfaceC1519378y interfaceC1519378y4 = c6uf2.A0E;
                    if (interfaceC1519378y4.BIw() != null) {
                        ((HRJ) c6uf2.A02.get()).D9z(c6uf2.A0D.getChildFragmentManager(), c6uf2.A01, EnumC113335Tj.A12, interfaceC1519378y4.BJ8());
                    }
                }
                return true;
            }
        };
        c6uf.A06 = C271918d.A00(67842);
        c6uf.A03 = C271818c.A00(100027);
        c6uf.A08 = C271818c.A00(100904);
        c6uf.A0A = (C6UH) C272118f.A01(67850);
        c6uf.A01 = fbUserSession;
        c6uf.A00 = context;
        c6uf.A09 = new C271918d(context, 68622);
        c6uf.A04 = C271918d.A00(68277);
        c6uf.A05 = new C271918d(context, 66318);
        c6uf.A02 = new C271918d(context, 65696);
        c6uf.A07 = C271918d.A00(100607);
        interfaceC163697ks.Cm5(c6uf);
        c6uf.A0C = interfaceC164467mE;
        c6uf.A0D = interfaceC163717ku;
        c6uf.A0E = interfaceC1519378y;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c6uf;
    }
}
