package p000X;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.privacyflowtrigger.messenger.MessengerPrivacyFlowActivity;
import com.google.common.base.Preconditions;

/* renamed from: X.4gu */
/* loaded from: classes4.dex */
public final class C97244gu {
    public final C0M4 A03 = new C271818c(65725);
    public final C0M4 A05 = new C271818c(131550);
    public final C0M4 A04 = new C271818c(16518);
    public final C0M4 A06 = new C271918d(49453);
    public final C0M4 A07 = new C271818c(65750);
    public int A02 = 250;
    public int A01 = 50;
    public int A00 = 0;

    public static long A00(C97244gu c97244gu) {
        return C18P.A0E(c97244gu.A07) - AbstractC93734aB.A0O(c97244gu.A03).A0b;
    }

    public static void A01(C97244gu c97244gu, InterfaceC165307ni interfaceC165307ni, String str) {
        C0M4 c0m4 = AbstractC93734aB.A0b().A00;
        if (C18N.A1X((InterfaceC88924Cq) c0m4.get(), 36315009345267025L)) {
            c97244gu.A01 = C18N.A08((InterfaceC88924Cq) c0m4.get(), 36596484322102632L);
            c97244gu.A02 = C18N.A08((InterfaceC88924Cq) c0m4.get(), 36596484322037095L);
            int i = c97244gu.A00;
            if (i <= c97244gu.A01) {
                c97244gu.A00 = i + 1;
                ((Handler) AbstractC93744aC.A0a(16396)).postDelayed(new RunnableC50131ODr(c97244gu, interfaceC165307ni, str), c97244gu.A02);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x0108 A[Catch: all -> 0x012b, TryCatch #0 {all -> 0x012b, blocks: (B:65:0x0089, B:67:0x00ab, B:69:0x00b8, B:71:0x00be, B:74:0x00c7, B:84:0x00e4, B:85:0x00f2, B:79:0x00d2, B:80:0x00d6, B:82:0x00de, B:87:0x0108, B:86:0x00f5), top: B:92:0x0089 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A02(InterfaceC165307ni interfaceC165307ni, String str) {
        C0M4 c0m4 = this.A06;
        if (((C97284gy) c0m4.get()).A02(interfaceC165307ni, str)) {
            C0M4 c0m42 = this.A03;
            AbstractC93744aC.A17(AbstractC93754aD.A0B(c0m42));
            Activity activityA0B = AbstractC93754aD.A0B(c0m42);
            if (!((C97284gy) c0m4.get()).A00(activityA0B, interfaceC165307ni, str)) {
                boolean zA1X = C18N.A1X((InterfaceC88924Cq) C273418w.A0D(AbstractC93734aB.A0b()), 36315009345463634L);
                if (activityA0B == null || zA1X) {
                    AbstractC97294h0.A02(AbstractC93734aB.A0J(this.A04), null, str, "Retry handling invoked");
                    C96474fV.A03 = true;
                    this.A00 = 0;
                    A01(this, interfaceC165307ni, str);
                    return;
                }
                return;
            }
            EnumC97304h1 enumC97304h1BL7 = interfaceC165307ni.BL7();
            Preconditions.checkNotNull(enumC97304h1BL7, "was checked in validateResponse");
            int iOrdinal = enumC97304h1BL7.ordinal();
            if (iOrdinal != 2 && iOrdinal != 4) {
                AbstractC97294h0.A01((InterfaceC12540aG) this.A04.get(), EnumC96704fv.CLIENT_ERROR, interfaceC165307ni, str, StringFormatUtil.formatStrLocaleSafe("Client does not support the behavior: %s", enumC97304h1BL7.toString()), A00(this));
                return;
            }
            try {
                C47966MrH c47966MrH = (C47966MrH) this.A05.get();
                AbstractC93754aD.A1K(activityA0B, str);
                C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(activityA0B, 65552));
                if (((C97284gy) C273418w.A0D(c47966MrH.A00)).A01(activityA0B, interfaceC165307ni, str)) {
                    Intent intentA0E = C18N.A0E(activityA0B, MessengerPrivacyFlowActivity.class);
                    String strB0j = interfaceC165307ni.B0j();
                    if (strB0j == null) {
                        intentA0E.putExtra(AbstractC44809L6o.A00(149), strB0j);
                        intentA0E.putExtra(AbstractC44809L6o.A00(356), str);
                        intentA0E.putExtra("flow_name", interfaceC165307ni.ApB());
                        intentA0E.addFlags(268435456);
                        AbstractC10200Or.A09(activityA0B, intentA0E);
                    } else {
                        Uri uriA04 = C0C4.A04(strB0j);
                        String scheme = uriA04 != null ? uriA04.getScheme() : null;
                        if (scheme == null || !scheme.equalsIgnoreCase("fb-messenger")) {
                            String scheme2 = uriA04 != null ? uriA04.getScheme() : null;
                            String strA00 = AnonymousClass000.A00(301);
                            if (scheme2 == null || !scheme2.equalsIgnoreCase(strA00)) {
                            }
                            AbstractC10200Or.A09(activityA0B, intentA0E);
                        }
                        intentA0E = AbstractC93734aB.A0D(uriA04).addFlags(Constants.LOAD_RESULT_PGO);
                        C24750yX.A0C(intentA0E);
                        AbstractC10200Or.A09(activityA0B, intentA0E);
                    }
                }
                AbstractC97294h0.A01((InterfaceC12540aG) this.A04.get(), EnumC96704fv.CLIENT_FLOW_LAUNCH, interfaceC165307ni, str, null, A00(this));
            } catch (Throwable th) {
                AbstractC97294h0.A01((InterfaceC12540aG) this.A04.get(), EnumC96704fv.CLIENT_ERROR, interfaceC165307ni, str, AbstractC10760Rg.A1C(AbstractC44809L6o.A00(241), th), A00(this));
                throw th;
            }
        }
    }
}
