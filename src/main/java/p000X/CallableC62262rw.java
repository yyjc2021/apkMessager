package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.stats.ClassLoadingStats;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.fury.context.ReqContext;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.messaging.quickpromotion.plugins.threadlist.threadlistbanner.ThreadListBannerImplementation;
import com.facebook.messaging.quickpromotion.plugins.threadlistmsys.threadlistbanner.ThreadListQPMsysBannerImplementation;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.facebook.user.model.User;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: X.2rw */
/* loaded from: classes2.dex */
public final class CallableC62262rw implements Callable {

    /* renamed from: $t */
    public final int f146$t;
    public final Object A00;
    public final Object A01;

    public CallableC62262rw(Object obj, Object obj2, int i) {
        this.f146$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x00fd  */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object call() {
        boolean z;
        switch (this.f146$t) {
            case 0:
                try {
                    OperationResult operationResult = (OperationResult) C1ER.A00(C1EO.A01(C18N.A0G(), (FbUserSession) this.A01, null, (BlueServiceOperationFactory) ((C3H5) this.A00).A00.get(), "browser_to_native_sso_token_fetch", 0, 218578011), true).get();
                    if (operationResult != null) {
                        return operationResult.A09();
                    }
                } catch (Exception unused) {
                }
                return null;
            case 1:
                ReqContext reqContextA00 = AbstractC29731Ko.A00(this.A00);
                try {
                    C52292Tj c52292Tj = (C52292Tj) this.A01;
                    c52292Tj.A03.A01();
                    c52292Tj.A00.AFG();
                    return null;
                } finally {
                }
            case 2:
                ThreadListBannerImplementation threadListBannerImplementation = (ThreadListBannerImplementation) this.A01;
                C465122x c465122x = threadListBannerImplementation.A0C;
                FbUserSession fbUserSession = threadListBannerImplementation.A03;
                Context context = (Context) this.A00;
                InterstitialTrigger interstitialTrigger = AbstractC464322m.A0B;
                C24750yX.A0G(interstitialTrigger, 2);
                HashMap map = new HashMap();
                C465022w c465022w = c465122x.A00;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (((MobileConfigUnsafeContext) c465022w.A01).Ac4(2342160110207381535L)) {
                    String strBGH = ((FbSharedPreferences) ((C58302jL) C272118f.A01(67643)).A01.A00.get()).BGH(AbstractC58312jM.A00);
                    if (strBGH == null) {
                        strBGH = "";
                    }
                    if (strBGH.equals("")) {
                        strBGH = null;
                    }
                    if (strBGH != null && strBGH.length() != 0) {
                        linkedHashMap.put("local_device_phone_number", strBGH);
                    }
                }
                C58322jN c58322jN = (C58322jN) AbstractC29061Hl.A06(c465022w.A00.A03, 67979);
                linkedHashMap.put("unread_message_count", c58322jN.A01() ? String.valueOf(c58322jN.A00()) : "2");
                if (!linkedHashMap.isEmpty()) {
                    map.putAll(linkedHashMap);
                }
                HashMap map2 = new HashMap(map);
                if (!AbstractC31971Xk.A00(context)) {
                    z = AbstractC40721qH.A00(context);
                }
                map2.put("is_in_chat_head", String.valueOf(z));
                User user = (User) AbstractC272018e.A05(66265);
                if (user != null) {
                    try {
                        String str = user.A0a.firstName;
                        if (str != null) {
                            map2.put("logged_in_user_short_name", str);
                        }
                    } catch (NullPointerException e) {
                        C18960nH.A0H("QuickPromotionThreadListManager", "user object is dereferenced after null check", e);
                    }
                }
                InterstitialTrigger interstitialTrigger2 = new InterstitialTrigger(interstitialTrigger, new InterstitialTriggerContext(map2));
                InterfaceC58382jU interfaceC58382jUA0S = ((C58342jQ) C272118f.A01(131098)).A0S(fbUserSession, interstitialTrigger2);
                AbstractC120575mF abstractC120575mF = ((interfaceC58382jUA0S instanceof C61032pi) || (interfaceC58382jUA0S instanceof C61042pj)) ? (AbstractC120575mF) interfaceC58382jUA0S : null;
                if (abstractC120575mF != null) {
                    AbstractC272018e.A05(69398);
                    QuickPromotionDefinition quickPromotionDefinitionA00 = N63.A00(context, fbUserSession, abstractC120575mF);
                    if (quickPromotionDefinitionA00 != null) {
                        return new C41M(interstitialTrigger2, abstractC120575mF, quickPromotionDefinitionA00);
                    }
                }
                return null;
            case 3:
                return ((C23Q) ((ThreadListQPMsysBannerImplementation) this.A01).A05.A00.get()).A02((InterstitialTrigger) this.A00, 11155);
            case 4:
                C1U1 c1u1 = (C1U1) this.A00;
                C1U4 c1u4 = (C1U4) this.A01;
                long[] jArrA01 = AbstractC14420dZ.A01("/proc/self/stat");
                c1u4.A06 = jArrA01[0];
                c1u4.A05 = jArrA01[2];
                C14430da c14430daA00 = AbstractC14440db.A00();
                c1u4.A01 = c14430daA00.A00;
                c1u4.A03 = c14430daA00.A02;
                c1u4.A04 = c14430daA00.A04;
                long j = c14430daA00.A01;
                c1u4.A02 = j;
                c1u1.A01.compareAndSet(-1L, j);
                long jLongValue = ((Number) c1u1.A05.get()).longValue();
                AtomicLong atomicLong = c1u1.A03;
                if (atomicLong.get() != jLongValue) {
                    atomicLong.set(jLongValue);
                    c1u1.A02.set(c1u4.A02);
                }
                if (c1u1.A00 != null) {
                    c1u4.A0A = new C1U5(ClassLoadingStats.A00().A01(), new C16830j8(C20050pB.A08.size()));
                }
                c1u4.A09 = new C065206m();
                c1u4.A08 = AbstractC14320dP.A00();
                return c1u4;
            case 5:
                ((C55252dW) this.A00).A02();
                return null;
            default:
                ((Runnable) this.A01).run();
                return null;
        }
    }
}
