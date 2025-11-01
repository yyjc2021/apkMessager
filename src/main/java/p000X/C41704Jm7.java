package p000X;

import android.app.Activity;
import android.app.Dialog;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.reliability.CancelReason;
import com.facebook.zero.service.ZeroInterstitialEligibilityManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.Jm7, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41704Jm7 {
    public Dialog A00;
    public C37331Hnt A01;
    public final C0M4 A04 = AbstractC36436HSr.A0d();
    public final C0M4 A07 = C271818c.A00(147462);
    public final C0M4 A05 = AbstractC93744aC.A0F();
    public final C0M4 A08 = AbstractC36436HSr.A0b();
    public final C0M4 A03 = AbstractC93744aC.A0H();
    public final C0M4 A0B = AbstractC36437HSs.A0g();
    public final C0M4 A02 = C271818c.A00(115178);
    public final C0M4 A0D = C271818c.A00(49438);
    public final C0M4 A09 = C271818c.A00(115155);
    public final C0M4 A0A = C271818c.A00(16676);
    public final C0M4 A06 = AbstractC36436HSr.A0X();
    public final AtomicBoolean A0C = AbstractC93744aC.A10();

    public static void A00(C0M4 c0m4) {
        ((C41704Jm7) c0m4.get()).A0C.set(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x010c A[Catch: all -> 0x01f2, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0011, B:7:0x0032, B:10:0x005a, B:12:0x0070, B:13:0x008a, B:15:0x0092, B:16:0x00a3, B:17:0x00a5, B:19:0x0102, B:21:0x0106, B:27:0x013d, B:29:0x0145, B:30:0x0174, B:32:0x018e, B:33:0x01a1, B:34:0x01ac, B:36:0x01dc, B:23:0x010c, B:24:0x0122, B:26:0x012a), top: B:42:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void A01(FbUserSession fbUserSession, String str, int i) {
        String str2;
        C0M4 c0m4;
        Dialog dialog;
        Activity activityA0C = AbstractC93754aD.A0C(this.A04);
        if (activityA0C == null) {
            ((C40943JYy) this.A02.get()).A01("activity missing");
            C0M4 c0m42 = this.A06;
            C18N.A0V(c0m42).markerPoint(238954909, i, "activity_is_null");
            C18N.A0V(c0m42).markerEnd(238954909, i, (short) 3);
        } else {
            this.A07.get();
            activityA0C.getApplicationContext();
            C0M4 c0m43 = this.A02;
            C40943JYy c40943JYy = (C40943JYy) c0m43.get();
            C0M4 c0m44 = this.A0B;
            String strA04 = C36881iW.A04(c0m44);
            String strA0C = C18N.A0b(c0m44).A0C(AbstractC41861sQ.A00());
            if (strA0C == null) {
                strA0C = "";
            }
            C0M4 c0m45 = this.A05;
            String str3 = C39300Ile.A00(activityA0C, C18N.A0Q(c0m45)).A0C;
            if (c40943JYy.A00 != 0) {
                AbstractC93744aC.A0O(c40943JYy.A02).flowMarkPoint(c40943JYy.A00, "cancelled_new_flow_started");
                AbstractC93744aC.A0O(c40943JYy.A02).flowEndCancel(c40943JYy.A00, CancelReason.SYSTEM_CANCELLED);
            }
            if (C24750yX.areEqual(str3, "ZeroAutoFlexOptin")) {
                c40943JYy.A00 = AbstractC93744aC.A0O(c40943JYy.A02).generateNewFlowId(238953812);
                str2 = "autoflex_optin";
            } else {
                if (C24750yX.areEqual(str3, "ZeroOlympusOptin")) {
                    c40943JYy.A00 = AbstractC93744aC.A0O(c40943JYy.A02).generateNewFlowId(238950630);
                    str2 = "freemium_optin";
                }
                C18O.A1I(AbstractC93744aC.A0O(c40943JYy.A02), c40943JYy.A01, c40943JYy.A00, true);
                AbstractC93744aC.A0O(c40943JYy.A02).flowAnnotate(c40943JYy.A00, "carrier_id", strA04);
                AbstractC93744aC.A0O(c40943JYy.A02).flowAnnotate(c40943JYy.A00, "eligibility_hash", strA0C);
                AbstractC93744aC.A0O(c40943JYy.A02).flowAnnotate(c40943JYy.A00, "optin_type_flow", str3);
                ((C40943JYy) c0m43.get()).A02("optin_flow_init");
                C39300Ile c39300IleA00 = C39300Ile.A00(activityA0C, C18N.A0Q(c0m45));
                c0m4 = this.A06;
                C18N.A0V(c0m4).markerAnnotate(238954909, i, "optin_flow_type", c39300IleA00.A0C);
                if (!this.A0C.get() || ((dialog = this.A00) != null && dialog.isShowing())) {
                    ((C40943JYy) c0m43.get()).A01("existing activity or dialog active");
                    AbstractC36440HSv.A12(c0m4, C18N.A0V(c0m4), "existing_activity_or_dialog_active", i);
                } else if (AbstractC29281Ij.A0A(c39300IleA00.A0B)) {
                    ((C40943JYy) c0m43.get()).A01("optin content missing");
                    C18N.A0V(c0m4).markerPoint(238954909, i, "optin_content_missing");
                    C18N.A0V(c0m4).markerEnd(238954909, i, (short) 3);
                    ((ZeroInterstitialEligibilityManager) this.A0D.get()).A02(activityA0C, AbstractC93724aA.A00(1075), str);
                } else {
                    if (C18N.A0Q(c0m45).Ac7(C18N.A0T(((C28991He) AbstractC272018e.A05(69206)).A0C), false)) {
                        C18P.A0V(c0m45).putBoolean(C18N.A0T(((C28991He) AbstractC272018e.A05(69206)).A0C), false);
                    } else if (C18P.A0D(this.A03) - C18N.A0Q(c0m45).AxM(C18N.A0T(((C28991He) AbstractC272018e.A05(69206)).A04), 0L) < C18N.A0B(C1CO.A08(), 36592107764974082L) * 60000) {
                        ((C40943JYy) c0m43.get()).A01("optin dialog in cooldown");
                        AbstractC36440HSv.A12(c0m4, C18N.A0V(c0m4), "optin_dialog_is_cooldown", i);
                    }
                    activityA0C.runOnUiThread(new KYA(activityA0C, fbUserSession, this, i));
                }
            }
            c40943JYy.A01 = str2;
            C18O.A1I(AbstractC93744aC.A0O(c40943JYy.A02), c40943JYy.A01, c40943JYy.A00, true);
            AbstractC93744aC.A0O(c40943JYy.A02).flowAnnotate(c40943JYy.A00, "carrier_id", strA04);
            AbstractC93744aC.A0O(c40943JYy.A02).flowAnnotate(c40943JYy.A00, "eligibility_hash", strA0C);
            AbstractC93744aC.A0O(c40943JYy.A02).flowAnnotate(c40943JYy.A00, "optin_type_flow", str3);
            ((C40943JYy) c0m43.get()).A02("optin_flow_init");
            C39300Ile c39300IleA002 = C39300Ile.A00(activityA0C, C18N.A0Q(c0m45));
            c0m4 = this.A06;
            C18N.A0V(c0m4).markerAnnotate(238954909, i, "optin_flow_type", c39300IleA002.A0C);
            if (this.A0C.get()) {
                ((C40943JYy) c0m43.get()).A01("existing activity or dialog active");
                AbstractC36440HSv.A12(c0m4, C18N.A0V(c0m4), "existing_activity_or_dialog_active", i);
            }
        }
    }
}
