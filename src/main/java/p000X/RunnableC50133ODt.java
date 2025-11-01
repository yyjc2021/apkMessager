package p000X;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.push.fbnslite.FbnsLiteCallbackReceiver;
import com.facebook.pushlite.model.PushInfraMetaData;
import com.facebook.rti.orca.FbnsLiteInitializer;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.ODt */
/* loaded from: classes9.dex */
public final class RunnableC50133ODt implements Runnable {
    public static final String __redex_internal_original_name = "FbnsLiteCallbackReceiver$processOnReceive$1";
    public final /* synthetic */ Intent A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ FbnsLiteCallbackReceiver A02;

    public RunnableC50133ODt(Intent intent, FbUserSession fbUserSession, FbnsLiteCallbackReceiver fbnsLiteCallbackReceiver) {
        this.A02 = fbnsLiteCallbackReceiver;
        this.A01 = fbUserSession;
        this.A00 = intent;
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x01f5  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        Integer numValueOf;
        String str2;
        C48195Mvk c48195Mvk = (C48195Mvk) C273418w.A0D(this.A02.A00);
        FbUserSession fbUserSession = this.A01;
        Intent intent = this.A00;
        C24750yX.A0G(fbUserSession, 0);
        intent.toString();
        String action = intent.getAction();
        if (AnonymousClass000.A00(223).equals(action) || "com.facebook.rti.fbns.intent.RECEIVE_RTC".equals(action) || "com.facebook.rti.fbns.intent.RECEIVE_VR".equals(action)) {
            C07890Cs c07890Cs = (C07890Cs) AbstractC07800Ch.A00;
            C0K4 c0k4 = c48195Mvk.A07;
            if (c07890Cs.A00(intent, (C072109v) c0k4.getValue()).BcY()) {
                String stringExtra = intent.getStringExtra(AnonymousClass000.A00(230));
                String stringExtra2 = intent.getStringExtra("receive_type");
                if ("message".equals(stringExtra2)) {
                    String stringExtra3 = intent.getStringExtra("token");
                    String string = ((C11T) c48195Mvk.A08.getValue()).getString("token_key", "");
                    if (string.length() == 0 || string.equals(stringExtra3)) {
                        C82873sr c82873sr = (C82873sr) C273418w.A0D(c48195Mvk.A06);
                        EnumC110885Ia enumC110885Ia = EnumC110885Ia.A06;
                        c82873sr.A04(null, enumC110885Ia.toString(), stringExtra, null, null);
                        String stringExtra4 = intent.getStringExtra("data");
                        if (stringExtra4 != null) {
                            PushInfraMetaData pushInfraMetaDataA01 = PushInfraMetaData.Companion.A01(intent);
                            String stringExtra5 = intent.getStringExtra(AnonymousClass000.A00(231));
                            String stringExtra6 = intent.getStringExtra("job_id");
                            if (C18N.A1X(C1CO.A08(), 36322130400594517L)) {
                                int iA00 = AbstractC110895Ib.A00(enumC110885Ia, pushInfraMetaDataA01.A02, pushInfraMetaDataA01.A04);
                                numValueOf = Integer.valueOf(iA00);
                                ((C110905Ic) C273418w.A0D(c48195Mvk.A04)).A0A(enumC110885Ia, pushInfraMetaDataA01, iA00);
                            } else {
                                numValueOf = null;
                            }
                            C5G2 c5g2 = (C5G2) C273418w.A0D(c48195Mvk.A01);
                            Context contextA0D = C18N.A0D();
                            C24750yX.A0G(pushInfraMetaDataA01, 2);
                            c5g2.A00(contextA0D, AbstractC156357Uv.A00((C0Js) C273418w.A0D(c5g2.A01), enumC110885Ia, pushInfraMetaDataA01, numValueOf, stringExtra4, stringExtra5, stringExtra, stringExtra6), fbUserSession);
                        }
                    } else {
                        C18960nH.A0F("FbnsLiteProcessor", "Dropping unintended message.");
                        str2 = "TOKEN_MISMATCH";
                        ((C82873sr) C273418w.A0D(c48195Mvk.A06)).A05("FBNS_LITE", stringExtra, "TOKEN_MISMATCH", "", "", null);
                    }
                } else {
                    if (!"registered".equals(stringExtra2)) {
                        if ("reg_error".equals(stringExtra2)) {
                            String stringExtra7 = intent.getStringExtra("data");
                            str = stringExtra7 != null ? stringExtra7 : "";
                            C0M4 c0m4 = c48195Mvk.A03.A00;
                            ((C5J8) c0m4.get()).A04(str, "");
                            C5J8 c5j8 = (C5J8) c0m4.get();
                            AbstractC93764aE.A0g();
                            C61612qq c61612qq = c5j8.A01;
                            Context context = c5j8.A00;
                            EnumC32161Yh enumC32161Yh = EnumC32161Yh.FBNS_LITE;
                            c61612qq.A05(context, ((C32151Yg) c5j8.A02.get()).A00(enumC32161Yh), enumC32161Yh, c5j8.A04).A07();
                        } else if (!"deleted".equals(stringExtra2)) {
                            if (!"unregistered".equals(stringExtra2)) {
                                C18960nH.A0E("FbnsLiteProcessor", "Unknown message type");
                            }
                        }
                        AbstractC58892l4.A01();
                        return;
                    }
                    String stringExtra8 = intent.getStringExtra("data");
                    str = stringExtra8 != null ? stringExtra8 : "";
                    C11S c11sAQE = ((C11T) c48195Mvk.A08.getValue()).AQE();
                    c11sAQE.CkG("token_key", str);
                    c11sAQE.commit();
                    c0k4.getValue();
                    String strA00 = C072109v.A00(intent);
                    if (strA00 != null) {
                        int i = C0G4.A02(strA00) ? 3 : 2;
                        C32141Yf c32141Yf = (C32141Yf) C273418w.A0D(c48195Mvk.A05);
                        EnumC32161Yh enumC32161Yh2 = EnumC32161Yh.FBNS_LITE;
                        c32141Yf.A00(enumC32161Yh2).A0A(fbUserSession, str, i);
                        C0M4 c0m42 = c48195Mvk.A03.A00;
                        ((C5J8) c0m42.get()).A04("SUCCESS", String.valueOf(i));
                        ((C5JA) C273418w.A0D(c48195Mvk.A00)).A09(fbUserSession, ((C5J8) c0m42.get()).A03, enumC32161Yh2);
                        ((C5J8) c0m42.get()).A02();
                        ((FbnsLiteInitializer) C273418w.A0D(c48195Mvk.A02)).A08(fbUserSession);
                    }
                }
                AbstractC58892l4.A02();
                return;
            }
            str2 = "INVALID_SENDER";
            ((C82873sr) C273418w.A0D(c48195Mvk.A06)).A05("FBNS_LITE", null, "INVALID_SENDER", "", "", null);
            AbstractC58892l4.A01();
            Context contextA00 = FbInjector.A00();
            String stringExtra9 = intent.getStringExtra(AnonymousClass000.A00(231));
            String strA002 = AnonymousClass000.A00(230);
            String stringExtra10 = intent.getStringExtra(strA002);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C11L c11lA00 = C11L.A00(intent.getStringExtra("job_id"));
            if (TextUtils.isEmpty(stringExtra10) || TextUtils.isEmpty(stringExtra9)) {
                return;
            }
            Intent intentA08 = AnonymousClass001.A08("com.facebook.rti.intent.ACTION_NOTIFICATION_ACK");
            intentA08.setPackage(stringExtra9);
            intentA08.putExtra(strA002, stringExtra10);
            intentA08.putExtra("extra_processor_completed", false);
            intentA08.putExtra("processor_failed_reason", str2);
            if (c11lA00.A04()) {
                intentA08.putExtra("job_id", (String) c11lA00.A03());
            }
            C072009u c072009u = C072009u.A00;
            if (contextA00 == null) {
                C11M.A01(contextA00);
                throw C0RU.createAndThrow();
            }
            C072109v c072109v = new C072109v(contextA00, null, c072009u, null);
            c072109v.A02(intentA08);
            if (stringExtra9 != null) {
                AbstractC072209w.A01(intentA08, c072109v, stringExtra9);
                return;
            }
            Iterator it = AnonymousClass001.A0v(c07890Cs.A09).iterator();
            while (it.hasNext()) {
                AbstractC072209w.A01(intentA08, c072109v, AnonymousClass001.A0h(it));
            }
            return;
        }
        AbstractC58892l4.A00();
    }
}
