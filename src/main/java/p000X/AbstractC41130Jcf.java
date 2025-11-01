package p000X;

import android.content.Context;
import com.facebook.account.login.helper.credentialmanager.CredentialManagerFetchHelper;
import com.facebook.quicklog.QuickPerformanceLogger;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Jcf, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41130Jcf {
    public static final void A00(InterfaceC881248q interfaceC881248q, C41870Jqq c41870Jqq, C41968Jsf c41968Jsf, String str, Function0 function0, Function0 function02) {
        C24750yX.A0G(interfaceC881248q, 0);
        AbstractC93764aE.A0j(1, c41968Jsf, function0, function02);
        C24750yX.A0G(c41870Jqq, 5);
        Context context = interfaceC881248q.AgU().A0C;
        C44004Koz c44004Koz = new C44004Koz(function02, c41968Jsf, function0, interfaceC881248q, c41870Jqq, str, 1);
        C273418w c273418w = AbstractC48598NBo.A00;
        C24750yX.A0G(context, 0);
        C273418w.A0G(c273418w);
        ((CredentialManagerFetchHelper) C28231Dh.A01(context, 132397)).initCredentialManagerFetch(context, new K3T(c44004Koz), C24750yX.A07("password"), false);
    }

    public static final void A01(String str) {
        QuickPerformanceLogger quickPerformanceLoggerA00 = JGR.A00();
        quickPerformanceLoggerA00.markerAnnotate(896612552, "landing_page", str);
        quickPerformanceLoggerA00.markerPoint(896612552, "launching_native_login_screen_end");
        quickPerformanceLoggerA00.markerEnd(896612552, (short) 2);
    }
}
