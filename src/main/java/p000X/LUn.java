package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.webkit.WebView;
import androidx.webkit.WebViewCompat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import java.lang.ref.WeakReference;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LUn extends AbstractC45171LUo {
    public static LUn A05;
    public final InterfaceC90234Iy A00;
    public final NKd A01;
    public final C47901MqB A02;
    public final C45170LUm A03;
    public final InterfaceC50550OYb A04;

    public LUn(Intent intent, NKd nKd, C45170LUm c45170LUm, InterfaceC50550OYb interfaceC50550OYb) {
        super(intent, interfaceC50550OYb);
        this.A04 = interfaceC50550OYb;
        this.A03 = c45170LUm;
        InterfaceC12540aG interfaceC12540aGA0K = AbstractC93754aD.A0K();
        C48125MuD c48125MuD = C48125MuD.A05;
        String str = (c48125MuD == null || (str = c48125MuD.A02) == null) ? "" : str;
        C24750yX.A0G(interfaceC12540aGA0K, 1);
        C47901MqB c47901MqB = new C47901MqB();
        c47901MqB.A00 = interfaceC12540aGA0K;
        c47901MqB.A01 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = c47901MqB;
        this.A00 = (InterfaceC90234Iy) AbstractC93754aD.A0l(65552);
        this.A01 = nKd;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:59:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0086  */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.io.InputStreamReader, java.io.Reader] */
    @Override // p000X.InterfaceC50583Oaz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onDomLoaded(LVK lvk) throws Resources.NotFoundException {
        ?? A0f;
        int length;
        String str;
        String strA0f;
        C24750yX.A0G(lvk, 0);
        FbUserSession fbUserSession = C19p.A07;
        boolean zA1X = C18N.A1X(AbstractC76803hP.A0B(this.A00), 36324617187448575L);
        if (NC9.A00("DOCUMENT_START_SCRIPT")) {
            M1G m1gA05 = lvk.A05();
            if (m1gA05 instanceof WebView) {
                Context contextA0B = AbstractC93734aB.A0B(m1gA05);
                if (zA1X) {
                    WeakReference weakReference = AbstractC49049Nff.A00;
                    if (weakReference == null) {
                        A0f = AbstractC44813L6s.A0V(contextA0B.getResources(), R.raw.iabjs_paypal_detect_v6_button);
                        try {
                            strA0f = AbstractC44811L6q.A0f(A0f);
                            if (strA0f.length() < 2048) {
                                AbstractC49049Nff.A00 = AbstractC93734aB.A1C(strA0f);
                            }
                            WebViewCompat.A00(m1gA05, strA0f, NKd.A01);
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                C0GM.A00(A0f, th);
                                throw th2;
                            }
                        }
                    } else {
                        strA0f = AbstractC44810L6p.A0s(weakReference);
                        if (strA0f == null) {
                            AbstractC49049Nff.A00 = null;
                            A0f = AbstractC44813L6s.A0V(contextA0B.getResources(), R.raw.iabjs_paypal_detect_v6_button);
                            strA0f = AbstractC44811L6q.A0f(A0f);
                            if (strA0f.length() < 2048) {
                            }
                        }
                        WebViewCompat.A00(m1gA05, strA0f, NKd.A01);
                    }
                }
                WeakReference weakReference2 = AbstractC49046Nfc.A00;
                if (weakReference2 != null) {
                    String strA0s = AbstractC44810L6p.A0s(weakReference2);
                    str = strA0s;
                    if (strA0s == null) {
                        AbstractC49046Nfc.A00 = null;
                        A0f = AbstractC44811L6q.A0f(AbstractC44813L6s.A0V(contextA0B.getResources(), R.raw.iabjs_detect_paypal_iframe));
                        length = A0f.length();
                        str = A0f;
                        if (length < 2048) {
                            AbstractC49046Nfc.A00 = AbstractC93734aB.A1C(A0f);
                            str = A0f;
                        }
                    }
                } else {
                    A0f = AbstractC44811L6q.A0f(AbstractC44813L6s.A0V(contextA0B.getResources(), R.raw.iabjs_detect_paypal_iframe));
                    length = A0f.length();
                    str = A0f;
                    if (length < 2048) {
                    }
                }
                WebViewCompat.A00(m1gA05, str, NKd.A01);
                MWN mwn = lvk.A0B;
                Integer num = C0RG.A00;
                Integer num2 = C0RG.A01;
                C49061Nfr c49061Nfr = new C49061Nfr();
                c49061Nfr.A00 = contextA0B;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                mwn.A00(null, c49061Nfr, num, num2);
                C49053Nfj c49053Nfj = new C49053Nfj();
                c49053Nfj.A00 = contextA0B;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                mwn.A00(null, c49053Nfj, num, num2);
            }
        }
    }
}
