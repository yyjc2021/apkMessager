package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.data.viewdata.threadsettings.groupmembers.model.GroupMembersThreadSummary;
import com.facebook.messaging.marketplace.plugins.folder.navbarmenuitem.NavBarMenuItemImplementation;
import com.google.common.collect.ImmutableList;
import java.util.Map;

/* renamed from: X.DQu, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28222DQu implements E8E {

    /* renamed from: $t */
    public final int f1277$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C28222DQu(int i, Object obj, Object obj2, Object obj3) {
        this.f1277$t = i;
        this.A00 = obj2;
        this.A01 = obj3;
        this.A02 = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00e8, code lost:
    
        if (r5 >= p000X.C18N.A08(p000X.C1CO.A0A(r0), 36594238056302686L)) goto L42;
     */
    @Override // p000X.E8E
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean CAQ(View view) throws NumberFormatException {
        String str;
        switch (this.f1277$t) {
            case 0:
                ((C34356GJr) this.A01).A01((FbUserSession) this.A02, ((C28221DQt) this.A00).A01.getContext());
                return true;
            case 1:
                C24750yX.A0G(view, 0);
                B6A b6a = (B6A) this.A02;
                GroupMembersThreadSummary groupMembersThreadSummary = (GroupMembersThreadSummary) this.A00;
                Map map = (Map) this.A01;
                ImmutableList immutableList = B6A.A0Z;
                CZR czr = b6a.A06;
                if (czr == null) {
                    str = "groupMembersViewData";
                } else {
                    FbUserSession fbUserSession = b6a.A02;
                    if (fbUserSession != null) {
                        int size = B6A.A01(b6a, czr.A03(fbUserSession, groupMembersThreadSummary, map)).size();
                        CZR czr2 = b6a.A06;
                        String str2 = "groupMembersViewData";
                        if (czr2 != null) {
                            if (!czr2.A01().A15() || size <= 256) {
                                C2BO c2bo = b6a.A09;
                                if (c2bo == null) {
                                    str2 = "omnipickerUtil";
                                } else {
                                    CZR czr3 = b6a.A06;
                                    if (czr3 != null) {
                                        str = "fbUserSession";
                                        if (c2bo.A07(czr3.A01())) {
                                            C273418w.A0G(b6a.A0T);
                                            FbUserSession fbUserSession2 = b6a.A02;
                                            if (fbUserSession2 != null) {
                                                break;
                                            }
                                        } else {
                                            B6A.A06(b6a, null);
                                            CZR czr4 = b6a.A06;
                                            if (czr4 != null) {
                                                if (czr4.A01().A1N()) {
                                                    AbstractC26359CcB.A00(AbstractC44921yC.A00(view), b6a.A08, 0L, true);
                                                    return true;
                                                }
                                                if (b6a.A02 != null) {
                                                    if (C18N.A1X(C1CO.A03(), 2378185192079958391L)) {
                                                        C27403CuQ c27403CuQ = (C27403CuQ) AbstractC272018e.A05(81938);
                                                        Context contextRequireContext = b6a.requireContext();
                                                        FbUserSession fbUserSession3 = b6a.A02;
                                                        if (fbUserSession3 != null) {
                                                            CZR czr5 = b6a.A06;
                                                            if (czr5 != null) {
                                                                c27403CuQ.A00(contextRequireContext, b6a.A01, b6a, fbUserSession3, czr5.A01());
                                                                return true;
                                                            }
                                                        }
                                                    } else {
                                                        GQC gqc = (GQC) C273418w.A0D(b6a.A0Q);
                                                        FbUserSession fbUserSession4 = b6a.A02;
                                                        if (fbUserSession4 != null) {
                                                            CZR czr6 = b6a.A06;
                                                            if (czr6 != null) {
                                                                gqc.A01(b6a.requireContext(), b6a.A01, fbUserSession4, czr6.A01(), FLD.A05);
                                                                return true;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        throw C0RU.createAndThrow();
                                    }
                                }
                            }
                            B6A.A06(b6a, "Reached group size limit");
                            ((GE4) C273418w.A0D(b6a.A0U)).A01(b6a.requireContext());
                            return false;
                        }
                        C24750yX.A0O(str2);
                        throw C0RU.createAndThrow();
                    }
                    str = "fbUserSession";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            default:
                NavBarMenuItemImplementation navBarMenuItemImplementation = (NavBarMenuItemImplementation) this.A02;
                FbUserSession fbUserSession5 = navBarMenuItemImplementation.A01;
                boolean zA1W = C18O.A1W(((C03G) this.A00).element, EnumC34131dQ.A4v);
                C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), AbstractC93724aA.A00(90));
                if (c62112rgA0A.isSampled()) {
                    c62112rgA0A.A7f("surface", "MARKETPLACE_INBOX");
                    c62112rgA0A.A7f(AbstractC93724aA.A00(10), zA1W ? "MARKETPLACE_INBOX_MARKETPLACE_ICON" : "MARKETPLACE_INBOX_FB_ICON");
                    c62112rgA0A.Beo();
                }
                ((C32846FdE) AbstractC165617oR.A0o(this.A01)).A00(navBarMenuItemImplementation.A00, fbUserSession5, ECE.A00(537));
                return true;
        }
    }
}
