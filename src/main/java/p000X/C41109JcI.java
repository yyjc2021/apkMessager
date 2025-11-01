package p000X;

import android.app.Activity;
import android.content.DialogInterface;
import android.util.SparseArray;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import redex.C$StoreFenceHelper;

/* renamed from: X.JcI */
/* loaded from: classes8.dex */
public final class C41109JcI {
    public static final void A00(Activity activity, DialogInterface.OnShowListener onShowListener, SparseArray sparseArray, FbUserSession fbUserSession, InterfaceC121625o4 interfaceC121625o4, EnumC39855Iw0 enumC39855Iw0, InterstitialTrigger interstitialTrigger, C41681s6 c41681s6, QuickPromotionDefinition quickPromotionDefinition, String str) {
        C24750yX.A0G(fbUserSession, 0);
        AbstractC93764aE.A0j(1, str, activity, c41681s6);
        C24750yX.A0G(interstitialTrigger, 5);
        NM5 nm5A1H = AbstractC22355AkG.A0H(448).A1H(c41681s6.A0C, fbUserSession, interstitialTrigger, quickPromotionDefinition.A05(), quickPromotionDefinition, str);
        String str2 = (String) quickPromotionDefinition.templateParameters.get("native_bottomsheet_render_top_handle");
        boolean zEquals = str2 != null ? str2.equals("off") : false;
        C40817JTs c40817JTs = new C40817JTs();
        c40817JTs.A01 = fbUserSession;
        c40817JTs.A03 = enumC39855Iw0;
        c40817JTs.A00 = onShowListener;
        c40817JTs.A02 = interfaceC121625o4;
        c40817JTs.A05 = zEquals;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C38389IJm c38389IJmA05 = C38678IUt.A05(c41681s6);
        c38389IJmA05.A2P(fbUserSession);
        c38389IJmA05.A2T(str);
        c38389IJmA05.A2R(quickPromotionDefinition);
        c38389IJmA05.A2Q(interstitialTrigger);
        c38389IJmA05.A2S(new KV5(c40817JTs, nm5A1H));
        C38678IUt c38678IUt = c38389IJmA05.A01;
        c38678IUt.A07 = true;
        c38678IUt.A00 = sparseArray;
        C38678IUt c38678IUtA2N = c38389IJmA05.A2N();
        C24750yX.A0C(c38678IUtA2N);
        JYR jyrA00 = AbstractC41811Jo4.A00(c41681s6);
        jyrA00.A01 = activity;
        jyrA00.A0E = c38678IUtA2N;
        jyrA00.A02 = c40817JTs.A00;
        jyrA00.A06 = c40817JTs.A02;
        EnumC39855Iw0 enumC39855Iw02 = c40817JTs.A03;
        C24750yX.A0G(enumC39855Iw02, 0);
        jyrA00.A08 = enumC39855Iw02;
        boolean zA1N = AnonymousClass001.A1N(c40817JTs.A05 ? 1 : 0);
        C40119J1i c40119J1i = new C40119J1i();
        c40119J1i.A00 = zA1N;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        jyrA00.A0D = c40119J1i;
        JB9 jb9A01 = jyrA00.A01(C40817JTs.A06);
        c40817JTs.A04 = jb9A01;
        jb9A01.A02();
    }
}
