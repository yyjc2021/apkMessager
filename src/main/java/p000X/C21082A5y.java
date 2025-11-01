package p000X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.bloks.messenger.launcher.MSGBloksBottomSheetBehavior;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.A5y */
/* loaded from: classes5.dex */
public final class C21082A5y {
    public static final void A00() {
        AbstractC272018e.A05(68463);
        C201419hA c201419hAA01 = C210099zF.A00().A01("rtc_call_start_failure");
        c201419hAA01.A01("location", "BizRtcCallCTAUtil");
        c201419hAA01.A01("call_start_error", "threadKey null");
        c201419hAA01.A00();
    }

    public static final void A01(Context context, FbUserSession fbUserSession, ThreadKey threadKey, String str) {
        ((AnonymousClass463) AbstractC29061Hl.A06(fbUserSession, 66124)).A0F(context, fbUserSession, new C9UY(threadKey, null, C18O.A0e(), str, null, "cta", null, threadKey.A02, false, true, false, false));
    }

    public static final void A02(Context context, ThreadKey threadKey) {
        String strA15 = AbstractC93734aB.A15(threadKey);
        if (strA15 == null) {
            throw AnonymousClass001.A0P("otherUserId should not be null");
        }
        Map mapA0x = C18O.A0x("page_id", strA15);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        if (AbstractC165637oT.A09(linkedHashMapA10, mapA0x) < 0) {
            throw AbstractC165607oQ.A0z();
        }
        LinkedHashMap linkedHashMapA102 = C18N.A10();
        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            AbstractC165637oT.A1R(entryA13.getKey(), linkedHashMapA102, entryA13, AbstractC21109A8q.A00);
        }
        C48944Ndo c48944Ndo = new C48944Ndo(true, "com.bloks.www.screen_query.BloksBlockCallScreenQuery", null, C05A.A0A(linkedHashMapA10), linkedHashMapA102, 719983200, 0L, true);
        HYA hyaA00 = AbstractC40364JBh.A00(context, null, true);
        HXU.A00(context);
        c48944Ndo.A01(context, new C44971LEw(null, false, null, null, 50), hyaA00);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0046, code lost:
    
        if (new java.util.Date().after(new java.util.Date((long) r7.doubleValue())) != false) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A03(FbUserSession fbUserSession, Message message, Double d, String str) {
        Capabilities capabilities;
        boolean z = false;
        if (C18N.A1X(C1CO.A0B(fbUserSession, 0), 36313570534956415L)) {
            Boolean boolValueOf = (message == null || (capabilities = message.A0i) == null) ? null : Boolean.valueOf(capabilities.A00(257));
            if (str != null && !C18O.A1Y(boolValueOf, false)) {
                z = true;
                if (str.equals("page_call_prompt_xma") && d != null) {
                }
                return AbstractC061004r.A0I(str, new String[]{"admin_message", "page_incoming_missed_admin_message"});
            }
        }
        return z;
    }

    public final boolean A04(Context context, FbUserSession fbUserSession, Message message, ThreadKey threadKey, Double d, String str) {
        C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 67155);
        if (message != null) {
            ((C138236df) c29931LmA0L.get()).A02(EnumC125845w6.A0T, null, message);
        }
        FragmentActivity fragmentActivityA0K = AbstractC165627oS.A0K(context);
        if (threadKey == null) {
            A00();
            return false;
        }
        if (fragmentActivityA0K != null) {
            if (A03(fbUserSession, message, d, str)) {
                A02(context, threadKey);
            } else {
                InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                if (((C125315v5) AbstractC272018e.A05(67836)).A02(fbUserSession, threadKey)) {
                    MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
                    if (mobileConfigUnsafeContext.Ac4(36313570534759805L) && mobileConfigUnsafeContext.Ac4(36313570534432123L)) {
                        C44827L7j c44827L7jA06 = AbstractC76803hP.A06();
                        String strA0q = AbstractC165617oR.A0q(threadKey.A05);
                        if (strA0q == null) {
                            throw AnonymousClass001.A0P("viewerUserId should not be null");
                        }
                        String strA0q2 = AbstractC165617oR.A0q(threadKey.A02);
                        if (strA0q2 == null) {
                            throw AnonymousClass001.A0P("otherUserId should not be null");
                        }
                        N3I n3iA0D = AbstractC165607oQ.A0D("com.bloks.www.ctx.confirm_calling");
                        n3iA0D.A02("page_id", strA0q2);
                        n3iA0D.A02("user_id", strA0q);
                        n3iA0D.A01(new C36871Heg(new C21749AZk(context, threadKey, fbUserSession, this, strA0q, strA0q2, 0)), "on_confirm_callback");
                        C46106LqV c46106LqVA00 = n3iA0D.A00();
                        C0X0 c0x0BH4 = fragmentActivityA0K.BH4();
                        C24750yX.A0C(c0x0BH4);
                        c44827L7jA06.A0A(context, c0x0BH4, new MSGBloksBottomSheetBehavior(true, true, true), null, c46106LqVA00, 30, 30);
                        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "call_confirm_call_prompt_xma_impression");
                        if (c62112rgA0A.isSampled()) {
                            try {
                                AbstractC76803hP.A0T(c62112rgA0A, strA0q2, "page_id");
                                AbstractC76803hP.A0T(c62112rgA0A, strA0q, "user_id");
                                c62112rgA0A.Beo();
                                return true;
                            } catch (NumberFormatException e) {
                                C18960nH.A0N("BizRtcCallCTAUtil", "logCallConfirmImpressionEvent failed with exception! pageId:%s userId:%s Exception:%s", strA0q2, strA0q, e.getMessage());
                                return true;
                            }
                        }
                    }
                }
            }
            return true;
        }
        A01(context, fbUserSession, threadKey, "page_call_prompt_xma");
        return true;
    }
}
