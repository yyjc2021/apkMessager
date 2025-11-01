package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.4Df */
/* loaded from: classes3.dex */
public abstract class AbstractC89044Df implements C4LR {
    public final InterfaceC36387HQm A00;
    public final String A01;

    public AbstractC89044Df(InterfaceC36387HQm interfaceC36387HQm) {
        this.A01 = C30361Nh.__redex_internal_original_name;
        this.A00 = interfaceC36387HQm;
    }

    public abstract OperationResult A09(C4G0 c4g0, C1NL c1nl);

    public abstract OperationResult A0A(C4G0 c4g0, C1NL c1nl);

    public abstract OperationResult A0B(C4G0 c4g0, C1NL c1nl);

    public abstract OperationResult A0C(C4G0 c4g0, C1NL c1nl);

    public abstract OperationResult A0D(C4G0 c4g0, C1NL c1nl);

    public abstract OperationResult A0E(C4G0 c4g0, C1NL c1nl);

    public abstract OperationResult A0F(C4G0 c4g0, C1NL c1nl);

    public abstract OperationResult A0G(C4G0 c4g0, C1NL c1nl);

    public abstract OperationResult A0H(C4G0 c4g0, C1NL c1nl);

    public abstract OperationResult A0I(C4G0 c4g0, C1NL c1nl);

    public abstract OperationResult A0J(C4G0 c4g0, C1NL c1nl);

    public abstract OperationResult A0K(C4G0 c4g0, C1NL c1nl);

    public abstract OperationResult A0L(C4G0 c4g0, C1NL c1nl);

    public abstract OperationResult A0M(C4G0 c4g0, C1NL c1nl);

    public abstract OperationResult A0N(C4G0 c4g0, C1NL c1nl);

    public abstract OperationResult A0O(C4G0 c4g0, C1NL c1nl);

    public abstract OperationResult A0P(C4G0 c4g0, C1NL c1nl);

    public abstract OperationResult A0Q(C4G0 c4g0, C1NL c1nl);

    public abstract OperationResult A0R(C4G0 c4g0, C1NL c1nl);

    public abstract OperationResult A0S(C4G0 c4g0, C1NL c1nl);

    public abstract OperationResult A0T(C4G0 c4g0, C1NL c1nl);

    public abstract OperationResult A0U(C4G0 c4g0, C1NL c1nl);

    public abstract OperationResult A0V(C4G0 c4g0, C1NL c1nl);

    public abstract OperationResult A0W(C4G0 c4g0, C1NL c1nl);

    public abstract OperationResult A0X(C4G0 c4g0, C1NL c1nl);

    public abstract OperationResult A0Y(C4G0 c4g0, C1NL c1nl);

    public abstract OperationResult A0Z(C4G0 c4g0, C1NL c1nl);

    public abstract OperationResult A0a(C4G0 c4g0, C1NL c1nl);

    public abstract OperationResult A0b(C4G0 c4g0, C1NL c1nl);

    public abstract OperationResult A0c(C4G0 c4g0, C1NL c1nl);

    public abstract OperationResult A0d(C4G0 c4g0, C1NL c1nl);

    public abstract OperationResult A0e(C4G0 c4g0, C1NL c1nl);

    public abstract OperationResult A0f(C4G0 c4g0, C1NL c1nl);

    public abstract OperationResult A0g(C4G0 c4g0, C1NL c1nl);

    public abstract OperationResult A0h(C4G0 c4g0, C1NL c1nl);

    public abstract OperationResult A0i(C4G0 c4g0, C1NL c1nl);

    public abstract OperationResult A0j(C4G0 c4g0, C1NL c1nl);

    public abstract OperationResult A0k(C4G0 c4g0, C1NL c1nl);

    public abstract OperationResult A0l(C4G0 c4g0, C1NL c1nl);

    public abstract OperationResult A0m(C4G0 c4g0, C1NL c1nl);

    public abstract OperationResult A0n(C4G0 c4g0, C1NL c1nl);

    public abstract OperationResult A0o(C4G0 c4g0, C1NL c1nl);

    public abstract OperationResult A0p(C4G0 c4g0, C1NL c1nl);

    public abstract OperationResult A0q(C4G0 c4g0, C1NL c1nl);

    public abstract OperationResult A0r(C4G0 c4g0, C1NL c1nl);

    public abstract OperationResult A0s(C4G0 c4g0, C1NL c1nl);

    public abstract OperationResult A0t(C4G0 c4g0, C1NL c1nl);

    public abstract OperationResult A0u(C4G0 c4g0, C1NL c1nl);

    public abstract OperationResult A0v(C4G0 c4g0, C1NL c1nl);

    public abstract OperationResult A0w(C4G0 c4g0, C1NL c1nl);

    public abstract OperationResult A0x(C4G0 c4g0, C1NL c1nl);

    public abstract OperationResult A0y(C4G0 c4g0, C1NL c1nl);

    @Override // p000X.C4LR
    public OperationResult BQg(C4G0 c4g0, C1NL c1nl) {
        OperationResult operationResultBQf;
        int i;
        String str = c1nl.A06;
        CallerContext callerContext = c1nl.A02;
        C02M.A03(this.A01, str, callerContext == null ? StrictModeDI.empty : callerContext.A0G(), "%s.handleOperation(%s) [%s]", 77051540);
        boolean zDGf = false;
        try {
            try {
                InterfaceC36387HQm interfaceC36387HQm = this.A00;
                if (interfaceC36387HQm != null && (this instanceof C30361Nh)) {
                    zDGf = interfaceC36387HQm.DGf(AbstractC10760Rg.A0Z("Web.", str));
                }
                try {
                    if ("fetch_thread_list".equals(str)) {
                        operationResultBQf = A0b(c4g0, c1nl);
                        i = 670391235;
                    } else if ("fetch_more_threads".equals(str)) {
                        operationResultBQf = A0U(c4g0, c1nl);
                        i = 1606344992;
                    } else if ("fetch_more_threads_v2".equals(str)) {
                        operationResultBQf = A0V(c4g0, c1nl);
                        i = -125261649;
                    } else if ("fetch_thread".equals(str)) {
                        operationResultBQf = A0Z(c4g0, c1nl);
                        i = 525262151;
                    } else if ("fetch_thread_v2".equals(str)) {
                        operationResultBQf = A0d(c4g0, c1nl);
                        i = -102759756;
                    } else if ("fetch_threads".equals(str)) {
                        operationResultBQf = A0e(c4g0, c1nl);
                        i = 1598095765;
                    } else if ("fetch_threads_metadata".equals(str)) {
                        operationResultBQf = A0c(c4g0, c1nl);
                        i = -1846013328;
                    } else if ("fetch_thread_by_participants".equals(str)) {
                        operationResultBQf = A0a(c4g0, c1nl);
                        i = -206099852;
                    } else if ("add_members".equals(str)) {
                        operationResultBQf = A0A(c4g0, c1nl);
                        i = -874417816;
                    } else if ("create_thread".equals(str)) {
                        operationResultBQf = A0G(c4g0, c1nl);
                        i = 1529519622;
                    } else if ("create_group".equals(str)) {
                        operationResultBQf = A0C(c4g0, c1nl);
                        i = -2092010992;
                    } else if ("create_optimistic_group_thread".equals(str)) {
                        operationResultBQf = A0E(c4g0, c1nl);
                        i = -2038193837;
                    } else if ("update_optimistic_group_thread_state".equals(str)) {
                        operationResultBQf = A0v(c4g0, c1nl);
                        i = -1529616166;
                    } else if ("fetch_more_messages".equals(str)) {
                        operationResultBQf = A0S(c4g0, c1nl);
                        i = -1736783666;
                    } else if ("fetch_more_recent_messages".equals(str)) {
                        operationResultBQf = A0T(c4g0, c1nl);
                        i = -20087907;
                    } else if ("fetch_messages_context".equals(str)) {
                        operationResultBQf = A0O(c4g0, c1nl);
                        i = 1318031027;
                    } else if ("remove_member".equals(str)) {
                        operationResultBQf = A0q(c4g0, c1nl);
                        i = -1109386699;
                    } else if ("mark_threads".equals(str)) {
                        operationResultBQf = A0m(c4g0, c1nl);
                        i = -1661880816;
                    } else if ("delete_threads".equals(str)) {
                        operationResultBQf = A0I(c4g0, c1nl);
                        i = -1345711513;
                    } else if ("delete_messages".equals(str)) {
                        operationResultBQf = A0H(c4g0, c1nl);
                        i = -297388690;
                    } else if ("modify_thread".equals(str)) {
                        operationResultBQf = A0n(c4g0, c1nl);
                        i = 2049686872;
                    } else if ("mark_folder_seen".equals(str)) {
                        operationResultBQf = A0l(c4g0, c1nl);
                        i = -4752056;
                    } else if ("save_draft".equals(str)) {
                        operationResultBQf = A0r(c4g0, c1nl);
                        i = -1996324423;
                    } else if ("pushed_message".equals(str)) {
                        operationResultBQf = A0o(c4g0, c1nl);
                        i = 1880048145;
                    } else if ("update_user_settings".equals(str)) {
                        operationResultBQf = A0x(c4g0, c1nl);
                        i = 1929876468;
                    } else if ("get_authenticated_attachment_url".equals(str)) {
                        operationResultBQf = A0j(c4g0, c1nl);
                        i = 280850020;
                    } else if ("update_montage_interactive_feedback_overlays".equals(str)) {
                        operationResultBQf = A0u(c4g0, c1nl);
                        i = 1108340939;
                    } else if (C18M.A00(478).equals(str)) {
                        operationResultBQf = A0k(c4g0, c1nl);
                        i = 302245552;
                    } else if (C18M.A00(1194).equals(str)) {
                        operationResultBQf = A0D(c4g0, c1nl);
                        i = -160920139;
                    } else if (C18M.A00(251).equals(str)) {
                        operationResultBQf = A0t(c4g0, c1nl);
                        i = -1078364106;
                    } else if (C18M.A00(916).equals(str)) {
                        operationResultBQf = A09(c4g0, c1nl);
                        i = -886138277;
                    } else if (C18M.A00(2064).equals(str)) {
                        operationResultBQf = A0p(c4g0, c1nl);
                        i = -1490531997;
                    } else if (C18M.A00(240).equals(str)) {
                        operationResultBQf = A0L(c4g0, c1nl);
                        i = 2048816751;
                    } else if (C18M.A00(178).equals(str)) {
                        operationResultBQf = A0K(c4g0, c1nl);
                        i = 103255229;
                    } else if (C18M.A00(566).equals(str)) {
                        operationResultBQf = A0J(c4g0, c1nl);
                        i = -1071646335;
                    } else if (C18M.A00(1306).equals(str)) {
                        operationResultBQf = A0Q(c4g0, c1nl);
                        i = -1320771702;
                    } else if (C18M.A00(1307).equals(str)) {
                        operationResultBQf = A0R(c4g0, c1nl);
                        i = 479793745;
                    } else if (C18M.A00(1320).equals(str)) {
                        operationResultBQf = A0h(c4g0, c1nl);
                        i = -2104507511;
                    } else if (C18M.A00(1310).equals(str)) {
                        operationResultBQf = A0X(c4g0, c1nl);
                        i = 922012728;
                    } else if (C18M.A00(1318).equals(str)) {
                        operationResultBQf = A0f(c4g0, c1nl);
                        i = 1042190866;
                    } else if (C18M.A00(1308).equals(str)) {
                        operationResultBQf = A0W(c4g0, c1nl);
                        i = 1099523964;
                    } else if (C18M.A00(2205).equals(str)) {
                        operationResultBQf = A0w(c4g0, c1nl);
                        i = -2026204075;
                    } else if (C18M.A00(1303).equals(str)) {
                        operationResultBQf = A0N(c4g0, c1nl);
                        i = -2081641117;
                    } else if (C18M.A00(1305).equals(str)) {
                        operationResultBQf = A0P(c4g0, c1nl);
                        i = 145722601;
                    } else if (C18M.A00(605).equals(str)) {
                        operationResultBQf = A0s(c4g0, c1nl);
                        i = 1153088025;
                    } else if (C18M.A00(2206).equals(str)) {
                        operationResultBQf = A0y(c4g0, c1nl);
                        i = -1858279873;
                    } else if (C18M.A00(427).equals(str)) {
                        operationResultBQf = A0g(c4g0, c1nl);
                        i = -2118171320;
                    } else if (C18M.A00(428).equals(str)) {
                        operationResultBQf = A0i(c4g0, c1nl);
                        i = 591583262;
                    } else if (C18M.A00(423).equals(str)) {
                        operationResultBQf = A0Y(c4g0, c1nl);
                        i = 2022942882;
                    } else if (C18M.A00(390).equals(str)) {
                        operationResultBQf = A0B(c4g0, c1nl);
                        i = -753849550;
                    } else if (C18M.A00(421).equals(str)) {
                        operationResultBQf = A0M(c4g0, c1nl);
                        i = -1839285533;
                    } else if (C18M.A00(392).equals(str)) {
                        operationResultBQf = A0F(c4g0, c1nl);
                        i = -1674652802;
                    } else {
                        operationResultBQf = c4g0.BQf(c1nl);
                        i = -1912973245;
                    }
                    C02M.A01(i);
                    if (zDGf) {
                        interfaceC36387HQm.Bei(AbstractC10760Rg.A0Z("Web.", str));
                    }
                    return operationResultBQf;
                } catch (Exception e) {
                    e = e;
                    C18960nH.A0K("AbstractBlueServiceHandlerFilter", "Error in BlueService on operation %s", e, str);
                    throw e;
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th) {
            C02M.A01(-839703512);
            if (0 != 0) {
                this.A00.Bei(AbstractC10760Rg.A0Z("Web.", str));
            }
            throw th;
        }
    }

    public AbstractC89044Df(String str) {
        this.A01 = str;
        this.A00 = null;
    }
}
