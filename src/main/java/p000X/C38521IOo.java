package p000X;

import android.app.Activity;
import android.content.Context;
import java.util.BitSet;
import java.util.HashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.IOo */
/* loaded from: classes8.dex */
public final class C38521IOo extends C1H4 {
    public C36894Hf4 A00;
    public String A01;
    public boolean A02;

    public static final void A05(InterfaceC881248q interfaceC881248q, C38521IOo c38521IOo, C41968Jsf c41968Jsf, String str, String str2) {
        Context contextA08 = AbstractC22356AkH.A08(interfaceC881248q);
        L9D l9d = new L9D(c41968Jsf, c38521IOo, interfaceC881248q, str, 13);
        c41968Jsf.A03.invoke();
        Activity activityA00 = C41968Jsf.A00(contextA08);
        HashMap mapA0w = AnonymousClass001.A0w();
        HashMap mapA0w2 = AnonymousClass001.A0w();
        new BitSet(0);
        AbstractC36439HSu.A11(activityA00, mapA0w);
        mapA0w.put("contact_point", str);
        mapA0w.put(AbstractC44809L6o.A00(488), "caa_iteration_v6_perf_fb_2");
        mapA0w.put("layered_homepage_experiment_group", str2);
        AbstractC93734aB.A1U("should_expand_layered_bottom_sheet", mapA0w, true);
        mapA0w.put("redirect_action", "ACCOUNT_RECOVERY");
        C273418w.A0G(AbstractC48598NBo.A00);
        mapA0w.put("waterfall_id", C41599JkF.A00());
        AbstractC165637oT.A0s(new C42739KJm(c41968Jsf, l9d, 1), "com.bloks.www.bloks.caa.login.fallback_redirect", mapA0w, mapA0w2).A00(activityA00, AbstractC48598NBo.A00(activityA00));
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        Object objA0M = c41681s6A0N.A0M(C41968Jsf.class);
        if (objA0M == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        Object objA0M2 = c41681s6A0N.A0M(C41870Jqq.class);
        if (objA0M2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C29Y c29y = C29X.A02;
        C29X c29xA01 = C61692qy.A01(AbstractC22361AkM.A0Q(C0RG.A1O, 0, AbstractC165627oS.A0G()), C0RG.A08, "ar_btn", 2);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132022820);
        boolean z = this.A02;
        Integer num = C0RG.A01;
        C22687Apn c22687Apn = new C22687Apn(40, objA0M2, this, objA0M, c2h4A0V);
        Integer num2 = C0RG.A00;
        C41835JqF c41835JqF = C41835JqF.A00;
        C18O.A1L(num, 2, num2);
        C24750yX.A0G(c41835JqF, 5);
        IN4 in4 = new IN4();
        in4.A01 = strA08;
        in4.A03 = num;
        in4.A02 = num2;
        in4.A04 = c22687Apn;
        in4.A00 = c41835JqF;
        in4.A05 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC165607oQ.A0a(in4, c41681s6A0N, c2h4A0V, c29xA01);
    }
}
