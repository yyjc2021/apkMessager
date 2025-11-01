package p000X;

import android.content.Context;
import android.content.DialogInterface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.inject.FbInjector;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.BitSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.JlK */
/* loaded from: classes8.dex */
public final class C41661JlK {
    public final C0M4 A00 = C271918d.A00(163977);

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r38v0 X.JlK) */
    /* JADX WARN: Multi-variable type inference failed */
    public static synchronized void A00(Context context, L6X l6x, C41661JlK c41661JlK, String str, String str2, Function0 function0, boolean z) {
        String string;
        synchronized (c41661JlK) {
            String strA02 = ((C57422hk) AbstractC22352AkD.A0J(context, 16826).get()).A02();
            boolean zEquals = ((FbSharedPreferences) C272118f.A01(65663)).BGI(C18N.A0T(((C28991He) C271918d.A00(69206).get()).A0L), XplatRemoteAsset.UNKNOWN).equals("has_balance");
            AbstractC93744aC.A17(FbInjector.A00());
            long jA0B = C18N.A0B(C1CO.A03(), 72621201121804730L);
            C40744JQn c40744JQn = (C40744JQn) C272118f.A01(114746);
            boolean zA0Q = C24750yX.A0Q(0, context, str);
            C18O.A1N(str2, 2, function0);
            try {
                AbstractC41559Jjb.A00(EnumC40073Izn.A01, str, null);
                FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(context, 65552));
                C44971LEw c44971LEw = new C44971LEw(null, false, null, null, 50);
                if (z) {
                    C24750yX.A0G(context, 0);
                    HYA hyaA0u = AbstractC22362AkN.A0u(context);
                    String strAup = l6x != 0 ? l6x.Aup() : null;
                    AbstractC165617oR.A19(c40744JQn.A00, fbUserSessionA06, 0);
                    try {
                        Object objBMb = ((FbSharedPreferences) C272118f.A01(65663)).BMb(((C29071Hm) C1C7.A02(null, fbUserSessionA06, 131496)).A00("/cmon/cmon_redesign_component_query_cache_version"));
                        if (objBMb == null) {
                            objBMb = ConstantsKt.CAMERA_ID_FRONT;
                        }
                        string = objBMb.toString();
                    } catch (Exception unused) {
                        string = ConstantsKt.CAMERA_ID_FRONT;
                    }
                    Map mapA0D = C05A.A0D(C18N.A17("cache_version", string), C18N.A17("encrypted_subno", str2), C18N.A17("feature_key", str), C18N.A17("has_balance", Boolean.valueOf(zEquals)), C18N.A17(TraceFieldType.NetworkType, strA02), C18N.A17("on_enter", null), C18N.A17("on_exit", new C36871Heg(new C43229KbG(HUP.A00(function0, c40744JQn, 10), zA0Q ? 1 : 0))), C18N.A17("qpl_join_id", strAup));
                    LinkedHashMap linkedHashMapA10 = C18N.A10();
                    Boolean boolValueOf = Boolean.valueOf(zA0Q);
                    linkedHashMapA10.putAll(mapA0D);
                    if (AbstractC93734aB.A1D(0).nextClearBit(0) < 0) {
                        throw AnonymousClass001.A0P("Missing required params");
                    }
                    LinkedHashMap linkedHashMapA102 = C18N.A10();
                    Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
                    while (itA10.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                        AbstractC165637oT.A1R(entryA13.getKey(), linkedHashMapA102, entryA13, K3J.A03);
                    }
                    Map mapA0A = C05A.A0A(linkedHashMapA10);
                    K3J k3j = new K3J();
                    k3j.A02 = new C48944Ndo(boolValueOf, "com.bloks.www.screen_query.BloksCMonInterstitialPreloadableScreenQuery", null, mapA0A, linkedHashMapA102, 719983200, jA0B, zA0Q);
                    k3j.A00 = mapA0A;
                    k3j.A01 = linkedHashMapA102;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C0BN c0bn = new C0BN();
                    AbstractC41559Jjb.A00(EnumC40073Izn.A07, str, null);
                    C42746KJt c42746KJt = new C42746KJt(context, k3j, c44971LEw, fbUserSessionA06, c40744JQn, l6x, hyaA0u, str, c0bn);
                    C24750yX.A0G(hyaA0u, 2);
                    k3j.A02.A02(c44971LEw, hyaA0u, c42746KJt, zA0Q);
                } else {
                    synchronized (c40744JQn.A01) {
                    }
                    C24750yX.A0G(context, 0);
                    HYA hyaA0u2 = AbstractC22362AkN.A0u(context);
                    Map mapA0D2 = C05A.A0D(C18N.A17("display_mode", null), C18N.A17("encrypted_subno", str2), C18N.A17("feature_key", str), C18N.A17("has_balance", Boolean.valueOf(zEquals)), C18N.A17("infra_product", null), C18N.A17("location", null), C18N.A17(TraceFieldType.NetworkType, strA02), C18N.A17("on_exit", new C36871Heg(new C43229KbG(HUP.A00(function0, c40744JQn, 11), 2))), C18N.A17("qpl_join_id", l6x != 0 ? l6x.Aup() : null));
                    LinkedHashMap linkedHashMapA103 = C18N.A10();
                    Boolean boolValueOf2 = Boolean.valueOf(zA0Q);
                    linkedHashMapA103.putAll(mapA0D2);
                    BitSet bitSetA1D = AbstractC93734aB.A1D(0);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    if (bitSetA1D.nextClearBit(0) < 0) {
                        throw AnonymousClass001.A0P("Missing required params");
                    }
                    LinkedHashMap linkedHashMapA104 = C18N.A10();
                    Iterator itA102 = AnonymousClass001.A10(linkedHashMapA103);
                    while (itA102.hasNext()) {
                        Map.Entry entryA132 = AnonymousClass001.A13(itA102);
                        AbstractC165637oT.A1R(entryA132.getKey(), linkedHashMapA104, entryA132, K3I.A00);
                    }
                    new C48944Ndo(boolValueOf2, "com.bloks.www.screen_query.BloksCMonInterstitialScreenQuery", null, C05A.A0A(linkedHashMapA103), linkedHashMapA104, 719983200, jA0B, zA0Q).A01(context, c44971LEw, hyaA0u2);
                    C24750yX.A0G(fbUserSessionA06, 0);
                    AbstractC41559Jjb.A00(EnumC40073Izn.A04, str, null);
                    if (!str.equals("zero_fup_interstitial")) {
                        C273418w.A0G(AbstractC41559Jjb.A02);
                    }
                    if (l6x != 0) {
                        l6x.ARE(l6x.AuE());
                    }
                }
            } catch (Exception e) {
                AbstractC41559Jjb.A00(EnumC40073Izn.A02, str, e.toString());
                if (l6x != 0) {
                    ((KIL) l6x).ATB("fup_interstitial_bloks_failure", null);
                }
            }
        }
    }

    public synchronized void A01(Context context, DialogInterface.OnCancelListener onCancelListener, L0J l0j, L6X l6x, Object obj, String str, boolean z) {
        FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(context);
        C59818TyA c59818TyA = new C59818TyA(2, onCancelListener, l0j, this, obj);
        if (z) {
            if (l6x != null) {
                l6x.BiQ("dialog_bloks_prefetch_and_show_start");
            }
            ((TG1) this.A00.get()).A01(fbUserSessionA0N, new KIV(c59818TyA, l6x, context, this, str, 0, z), "upsell_dialog_flow");
        } else {
            C57261Sjt c57261SjtA09 = ((C50e) C272118f.A01(49240)).A09(fbUserSessionA0N, "upsell_dialog_flow");
            A00(context, l6x, this, str, c57261SjtA09 == null ? "" : c57261SjtA09.A02, c59818TyA, false);
        }
    }
}
