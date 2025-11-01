package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableList;

/* renamed from: X.6W6 */
/* loaded from: classes4.dex */
public final class C6W6 extends AbstractC1518678r {
    public ThreadSummary A00;
    public String A01;
    public final Context A02;
    public final C0M4 A03;
    public final C0M4 A04 = new C271918d(69316);

    public C6W6(Context context, String str) {
        this.A02 = context;
        this.A03 = new C271918d(context, 100093);
        this.A01 = str;
    }

    public static void A00(Context context, FbUserSession fbUserSession, C58462jc c58462jc, InterfaceC162387ie interfaceC162387ie, C6W6 c6w6) {
        String strA0m;
        HT4 ht4A0J = C18N.A0J(c58462jc, C58462jc.class, 109770997, 1149545122);
        if (ht4A0J == null || (strA0m = ht4A0J.A0m()) == null) {
            return;
        }
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, "MESSENGER_BANNER", "surface");
        C06T.A00(c06tA0Q, strA0m, "story_id");
        C06T.A00(c06tA0Q, c6w6.A01, "product_availability");
        ThreadSummary threadSummary = c6w6.A00;
        if (threadSummary != null) {
            C06T.A00(c06tA0Q, C18O.A0g(threadSummary.A0i), "thread_id");
        }
        C84803wu c84803wu = new C84803wu() { // from class: X.7Gx
        };
        GraphQlQueryParamSet.A00(c06tA0Q, ((C84783ws) c84803wu).A00, "input");
        C99824lL c99824lL = new C99824lL(c84803wu);
        C64Z c64z = (C64Z) C58482jf.A00().newTreeBuilder(AbstractC56223RyW.A00(65), C64Z.class, -743233120);
        String strA0m2 = c58462jc.A0m();
        c64z.setString("id", strA0m2);
        c64z.A0A("is_sold", c6w6.A01.equals("OUT_OF_STOCK"));
        c64z.A0A("is_pending", c6w6.A01.equals("PENDING"));
        c64z.A0A("is_mark_as_pending_enabled", !c6w6.A01.equals("PENDING"));
        c64z.A0A("is_mark_as_available_enabled", !c6w6.A01.equals("IN_STOCK"));
        c64z.A0A("is_mark_as_sold_enabled", !c6w6.A01.equals("OUT_OF_STOCK"));
        c99824lL.A0A((HT4) c64z.getResult(C58462jc.class, -743233120));
        C1O9.A02(fbUserSession).A04(c99824lL);
        if (interfaceC162387ie != null) {
            interfaceC162387ie.onFinish();
            return;
        }
        if (!c6w6.A01.equals("OUT_OF_STOCK") || strA0m2 == null) {
            return;
        }
        C0M4 c0m4 = c6w6.A03;
        if (C18N.A1X(C1CO.A09(c0m4), 36311100931443452L)) {
            ((C32884Fdy) c0m4.get()).A00(context, fbUserSession, strA0m2);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void A01(Context context, FbUserSession fbUserSession, InterfaceC162387ie interfaceC162387ie) {
        HT4 ht4A0J;
        Integer num;
        C58462jc c58462jcA0K;
        ImmutableList immutableListA1K;
        HT4 ht4;
        HT4 ht42;
        C58462jc c58462jc = super.A00;
        if (c58462jc == null || (ht4A0J = C18N.A0J(c58462jc, C58462jc.class, 109770997, 1149545122)) == null || ht4A0J.A0m() == null) {
            return;
        }
        C135256Vv c135256Vv = (C135256Vv) this.A04.get();
        String str = this.A01;
        switch (str.hashCode()) {
            case 35394935:
                if (str.equals("PENDING")) {
                    num = C0RG.A15;
                    break;
                }
                throw AnonymousClass001.A0L("Not supported availability");
            case 696655999:
                if (str.equals("OUT_OF_STOCK")) {
                    num = C0RG.A0j;
                    break;
                }
                throw AnonymousClass001.A0L("Not supported availability");
            case 1680948060:
                if (str.equals("IN_STOCK")) {
                    num = C0RG.A0u;
                    break;
                }
                throw AnonymousClass001.A0L("Not supported availability");
            default:
                throw AnonymousClass001.A0L("Not supported availability");
        }
        c135256Vv.A03(num, c58462jc.A0m());
        if (this.A01.equals("OUT_OF_STOCK") && (c58462jcA0K = C18N.A0K(c58462jc, -1008770331, -262353186)) != null && (immutableListA1K = c58462jcA0K.A1K(96356950, 235697580)) != null && !immutableListA1K.isEmpty() && (ht4 = (HT4) ((HT4) C18N.A0p(immutableListA1K)).A0T(C58462jc.class, -636380383)) != null && (ht42 = (HT4) ht4.A0K(1444249443, C153897Hc.class, -1372675309)) != null) {
            String strA0v = ht42.A0v(GraphQLStringDefUtil.A00(), "GraphQLCHEXOrderState", -150902151);
            if ("FB_PROCESSING".equals(strA0v) || "AWAITING_ACKNOWLEDGEMENT".equals(strA0v)) {
                C37893Hzj c37893Hzj = new C37893Hzj(context);
                c37893Hzj.A03(2132025159);
                c37893Hzj.A02(2132025158);
                c37893Hzj.A05(new NQh(context, fbUserSession, c58462jc, interfaceC162387ie, this), 2132025160);
                c37893Hzj.A04(new A6a(this, 4), 2132025157);
                c37893Hzj.A01();
                return;
            }
        }
        A00(context, fbUserSession, c58462jc, interfaceC162387ie, this);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // p000X.InterfaceC164787ml
    public int BK5() {
        String str = this.A01;
        switch (str.hashCode()) {
            case 35394935:
                if (str.equals("PENDING")) {
                    return 2132025184;
                }
                break;
            case 696655999:
                if (str.equals("OUT_OF_STOCK")) {
                    return AbstractC42030JuA.A07(super.A00) ? 2132025193 : 2132025192;
                }
                break;
            case 1680948060:
                if (str.equals("IN_STOCK")) {
                    return 2132025175;
                }
                break;
        }
        throw AnonymousClass001.A0L("Not supported availability");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // p000X.InterfaceC164787ml
    public String BLV() {
        String str = this.A01;
        switch (str.hashCode()) {
            case 35394935:
                if (str.equals("PENDING")) {
                    return "MARK_AS_PENDING";
                }
                break;
            case 696655999:
                if (str.equals("OUT_OF_STOCK")) {
                    return "MARK_AS_SOLD";
                }
                break;
            case 1680948060:
                if (str.equals("IN_STOCK")) {
                    return "MARK_AS_AVAILABLE";
                }
                break;
        }
        throw AnonymousClass001.A0L("Not supported availability");
    }

    @Override // p000X.InterfaceC164787ml
    public void Cgy(FbUserSession fbUserSession, Context context) {
        A01(context, fbUserSession, null);
    }
}
