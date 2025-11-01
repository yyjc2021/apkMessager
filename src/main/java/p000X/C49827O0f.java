package p000X;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.O0f */
/* loaded from: classes9.dex */
public final class C49827O0f implements InterfaceC30096E8i {
    public FbSharedPreferences A00;
    public C29071Hm A01;
    public OYE A02;
    public InterfaceC50485OUx A03;
    public C47391MhM A04;
    public C47392MhN A05;
    public C1IY A06;
    public C48114Mtz A07;
    public C48148Muh A08;

    public static void A00(Context context, FbUserSession fbUserSession, C48265MyI c48265MyI, C49827O0f c49827O0f) throws NoSuchFieldException, ClassNotFoundException, SecurityException {
        OYE oye = c49827O0f.A02;
        InterfaceC50485OUx interfaceC50485OUx = c49827O0f.A03;
        C48148Muh c48148Muh = c49827O0f.A08;
        NDZ ndz = new NDZ();
        ndz.A01 = oye;
        ndz.A04 = AnonymousClass001.A0t();
        ndz.A00 = new C48325MzK();
        ndz.A02 = interfaceC50485OUx;
        ndz.A03 = c48148Muh;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C48114Mtz c48114Mtz = c49827O0f.A07;
        ArrayList arrayListA00 = new N0C().A00();
        if (arrayListA00 == null) {
            NDZ.A01(ndz, "Null roots from root resolver.");
        } else {
            Handler handlerA09 = AnonymousClass001.A09();
            Iterator it = arrayListA00.iterator();
            while (it.hasNext()) {
                View view = ((MQQ) it.next()).A00;
                OYE oye2 = ndz.A01;
                C24750yX.A0H(view, 1, oye2);
                LHZ lhz = new LHZ();
                lhz.A04 = oye2.Amo();
                C48383N1o c48383N1oB2B = oye2.B2B();
                lhz.A01 = c48383N1oB2B;
                lhz.A03 = oye2.B5D();
                lhz.A00 = new C48325MzK();
                lhz.A02 = new C46447M1v(view, c48383N1oB2B, oye2.B2A());
                lhz.A05 = AnonymousClass001.A0w();
                lhz.A06 = true;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                handlerA09.post(new OCL(lhz, ndz));
                ndz.A04.add(lhz);
            }
        }
        new Thread(new RunnableC50168OFc(context, fbUserSession, c48265MyI, ndz, c48114Mtz)).start();
    }

    public static void A01(Context context, FbUserSession fbUserSession, C48265MyI c48265MyI, C49827O0f c49827O0f) {
        if (Boolean.getBoolean("is_uiqr_adb_triggered") || !C18N.A1X(C1CO.A08(), 36324505517315712L)) {
            A00(context, fbUserSession, c48265MyI, c49827O0f);
            return;
        }
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        EditText editText = new EditText(context);
        editText.setHint("Enter your unixname");
        editText.setText(c49827O0f.A00.BGI(c49827O0f.A01.A00("UIQR_SEMI_AUTOMATION_UNIXNAME"), ""));
        linearLayout.addView(editText);
        EditText editText2 = new EditText(context);
        editText2.setHint("Enter a test case run ID");
        editText2.setInputType(2);
        editText2.setText(c49827O0f.A00.BGI(c49827O0f.A01.A00("UIQR_SEMI_AUTOMATION_TEST_CASE_RUN_ID"), ""));
        linearLayout.addView(editText2);
        HT8 ht8 = new HT8(context);
        ht8.A0P("Link unixname to UIQR report?");
        ht8.A0J("If there is a failure, a task will be assigned to the following unixname and you will also be notified via workplace chat.");
        ht8.A0I(linearLayout);
        ht8.A0G(new DialogInterfaceOnClickListenerC34456GTl(4, context, editText, editText2, fbUserSession, c48265MyI, c49827O0f), "Send");
        ht8.A0E(new NQZ(c48265MyI, c49827O0f, 14), "Don't Send");
        ht8.A03();
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0101  */
    @Override // p000X.InterfaceC30096E8i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void DDs(Context context, C48265MyI c48265MyI) {
        boolean z;
        HT8 ht8;
        DialogInterface.OnClickListener nQk;
        String str;
        List<AccessibilityServiceInfo> installedAccessibilityServiceList;
        FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(context);
        C1IY c1iy = this.A06;
        if (!c1iy.A01) {
            ht8 = new HT8(context);
            ht8.A0P("App needs to be configured for UIQR");
            ht8.A0J("Tap OK to turn on this setting, then restart the app.");
            ht8.A0G(new DialogInterfaceOnClickListenerC48741NQe(8, context, fbUserSessionA0N, this), "OK");
            nQk = DialogInterfaceOnClickListenerC48749NQv.A01(this, 69);
            str = "Cancel";
        } else {
            if (c1iy.A00) {
                AbstractC165607oQ.A1G(context, "Please restart the app to submit a screen", 1);
                return;
            }
            if (!C18N.A1W(this.A00, AbstractC29191Ia.A1N)) {
                ht8 = new HT8(context);
                ht8.A0P("Send screen to UI Quality Review?");
                ht8.A0J("Screens will be stored in the UI Quality Review tool for 1 year and may be viewed by other employees.");
                ht8.A0G(new NQi(4, c48265MyI, fbUserSessionA0N, this, context), "Send");
                nQk = new NQZ(c48265MyI, this, 13);
                str = "Don't Send";
            } else {
                if (AbstractC879047q.A01(context, true)) {
                    A01(context, fbUserSessionA0N, c48265MyI, this);
                    return;
                }
                N1b n1bB5D = this.A02.B5D();
                n1bB5D.A01("ax_not_enabled_show_warning");
                AccessibilityManager accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
                AccessibilityServiceInfo accessibilityServiceInfo = null;
                if (accessibilityManager == null || (installedAccessibilityServiceList = accessibilityManager.getInstalledAccessibilityServiceList()) == null) {
                    z = false;
                    String strA0k = AbstractC10760Rg.A0k("The Accessibility Label heuristic will not be reviewable on this screen. To review labels, ", !z ? "" : "download Accessibility Suite and ", "turn on Select To Speak in your device's settings.");
                    String str2 = !z ? "Open Accessibility Settings" : "Download Accessibility Suite";
                    ht8 = new HT8(context);
                    ht8.A0P("Submit screen without accessibility enabled?");
                    ht8.A0J(strA0k);
                    ht8.A0G(new DialogInterfaceOnClickListenerC48742NQj(1, context, c48265MyI, n1bB5D, this, z), str2);
                    ht8.A0F(new DialogInterfaceOnClickListenerC48741NQe(9, c48265MyI, n1bB5D, this), "Cancel");
                    nQk = new NQk(4, this, c48265MyI, n1bB5D, fbUserSessionA0N, context);
                    str = "Submit without labels";
                } else {
                    for (AccessibilityServiceInfo accessibilityServiceInfo2 : installedAccessibilityServiceList) {
                        if ("com.google.android.marvin.talkback/com.google.android.accessibility.selecttospeak.SelectToSpeakService".equals(accessibilityServiceInfo2.getId())) {
                            accessibilityServiceInfo = accessibilityServiceInfo2;
                        }
                    }
                    z = true;
                    if (accessibilityServiceInfo == null) {
                    }
                    String strA0k2 = AbstractC10760Rg.A0k("The Accessibility Label heuristic will not be reviewable on this screen. To review labels, ", !z ? "" : "download Accessibility Suite and ", "turn on Select To Speak in your device's settings.");
                    if (!z) {
                    }
                    ht8 = new HT8(context);
                    ht8.A0P("Submit screen without accessibility enabled?");
                    ht8.A0J(strA0k2);
                    ht8.A0G(new DialogInterfaceOnClickListenerC48742NQj(1, context, c48265MyI, n1bB5D, this, z), str2);
                    ht8.A0F(new DialogInterfaceOnClickListenerC48741NQe(9, c48265MyI, n1bB5D, this), "Cancel");
                    nQk = new NQk(4, this, c48265MyI, n1bB5D, fbUserSessionA0N, context);
                    str = "Submit without labels";
                }
            }
        }
        ht8.A0E(nQk, str);
        ht8.A03();
    }
}
