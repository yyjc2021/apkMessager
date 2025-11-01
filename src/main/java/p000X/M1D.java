package p000X;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes9.dex */
public final class M1D extends C21370rX implements InterfaceC21420rc {
    public final /* synthetic */ M17 A00;

    public M1D(M17 m17) {
        this.A00 = m17;
    }

    private final boolean A00(WebView webView, boolean z) {
        M17 m17 = this.A00;
        if (m17.A01 > 0 || !webView.isShown() || m17.A00 >= 20) {
            return false;
        }
        long jA01 = C273418w.A01(m17.A0A);
        long j = m17.A02;
        if (jA01 >= j) {
            int i = z ? 100 : 2000;
            int i2 = m17.A00;
            long jMin = (long) Math.min(i * (1 << ((int) Math.min(i2, 15.0d))), z ? 5000 : 60000);
            if (!z) {
                j = jA01;
            }
            long j2 = jMin + j;
            long j3 = j2 - jA01;
            if (j3 <= 0) {
                m17.A02 = jA01;
                m17.A00 = i2 + 1;
                webView.reload();
            } else {
                m17.A02 = j2;
                Looper looperMyLooper = Looper.myLooper();
                if (looperMyLooper != null) {
                    new Handler(looperMyLooper).postDelayed(new OC9(webView, m17), j3);
                    return true;
                }
            }
        }
        return true;
    }

    @Override // p000X.C21370rX
    public void A03(WebView webView, int i, String str, String str2) {
        AbstractC93764aE.A0j(0, webView, str, str2);
        M17 m17 = this.A00;
        ((NP2) C273418w.A0D(m17.A0B)).A0H(str2, i, str);
        if (A00(webView, true)) {
            if (m17.A0G) {
                return;
            }
            m17.A0G = true;
            ((NP2) C273418w.A0D(m17.A0B)).A0A(EnumC46668MKu.A0T);
            return;
        }
        NP2 np2 = (NP2) C273418w.A0D(m17.A0B);
        np2.A0I("web_client_failing_url", str2);
        np2.A0I("web_client_error_code", String.valueOf(i));
        np2.A0I("web_client_error_description", str);
        np2.A0A(EnumC46668MKu.A0S);
        super.A03(webView, i, str, str2);
    }

    @Override // p000X.C21370rX
    public void A04(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        AbstractC93764aE.A13(webView, webResourceRequest, webResourceError);
        M17 m17 = this.A00;
        ((NP2) C273418w.A0D(m17.A0B)).A0H(AbstractC44811L6q.A0V(webResourceRequest), webResourceError.getErrorCode(), webResourceError.getDescription().toString());
        if (A00(webView, webResourceRequest.isForMainFrame())) {
            if (m17.A0G) {
                return;
            }
            m17.A0G = true;
            ((NP2) C273418w.A0D(m17.A0B)).A0A(EnumC46668MKu.A0T);
            return;
        }
        NP2 np2 = (NP2) C273418w.A0D(m17.A0B);
        String strA0V = AbstractC44811L6q.A0V(webResourceRequest);
        int errorCode = webResourceError.getErrorCode();
        String string = webResourceError.getDescription().toString();
        if (strA0V == null) {
            strA0V = "";
        }
        np2.A0I("web_client_failing_url", strA0V);
        np2.A0I("web_client_error_code", String.valueOf(errorCode));
        if (string == null) {
            string = "";
        }
        np2.A0I("web_client_error_description", string);
        np2.A0A(EnumC46668MKu.A0S);
        super.A04(webView, webResourceRequest, webResourceError);
    }

    @Override // p000X.C21370rX
    public void A05(WebView webView, String str) {
        C24750yX.A0G(webView, 0);
        C24750yX.A0G(str, 1);
        super.A05(webView, str);
        if (webView.getProgress() == 100) {
            ((NP2) C273418w.A0D(this.A00.A0B)).A0C(EnumC46668MKu.A0V, AbstractC44811L6q.A0q("url", str));
        }
    }

    @Override // p000X.C21370rX
    public void A06(WebView webView, String str, Bitmap bitmap) {
        C24750yX.A0G(webView, 0);
        C24750yX.A0G(str, 1);
        super.A06(webView, str, bitmap);
        ((NP2) C273418w.A0D(this.A00.A0B)).A0C(EnumC46668MKu.A0W, AbstractC44811L6q.A0q("url", str));
    }

    @Override // p000X.C21370rX
    public boolean A07(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        boolean zA0V = C24750yX.A0V(webView, renderProcessGoneDetail);
        M17 m17 = this.A00;
        LT8 lt8A00 = ((C48285Myc) C273418w.A0D(m17.A08)).A00();
        if (lt8A00 == null) {
            NP2 np2 = (NP2) C273418w.A0D(m17.A0B);
            HashMap mapA0w = AnonymousClass001.A0w();
            mapA0w.put("reason", "webview crash and QuicksilverFragment is null");
            np2.A0C(EnumC46668MKu.A12, mapA0w);
        } else {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("onRenderProcessGone priority: ");
            sbA0k.append(renderProcessGoneDetail.rendererPriorityAtExit());
            sbA0k.append(", didCrash: ");
            sbA0k.append(renderProcessGoneDetail.didCrash());
            String string = sbA0k.toString();
            InterfaceC50565OYz interfaceC50565OYz = lt8A00.A0L;
            if (webView == interfaceC50565OYz && (interfaceC50565OYz instanceof M17) && !((M17) interfaceC50565OYz).A0F) {
                NP2 np22 = lt8A00.A08;
                if (np22 != null) {
                    HashMap mapA0w2 = AnonymousClass001.A0w();
                    mapA0w2.put("reason", string);
                    np22.A0C(EnumC46668MKu.A12, mapA0w2);
                }
                ViewGroup viewGroup = lt8A00.A01;
                View rootView = viewGroup != null ? viewGroup.getRootView() : null;
                C24750yX.A0K(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) rootView).removeView((View) lt8A00.A0L);
                InterfaceC50565OYz interfaceC50565OYz2 = lt8A00.A0L;
                if (interfaceC50565OYz2 != null) {
                    interfaceC50565OYz2.destroy();
                }
                C273418w.A0G(lt8A00.A0y);
                C1BN.A09();
                LT8.A09(lt8A00, C18N.A1X(C1CO.A08(), 36320429597016433L) ? ND4.A00((ND4) C273418w.A0D(lt8A00.A0q)) : NCS.A00((NCS) C273418w.A0D(lt8A00.A0p)), zA0V);
                return zA0V;
            }
        }
        return zA0V;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0073  */
    @Override // p000X.InterfaceC21420rc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean AP7(WebView webView, String str) {
        boolean z;
        boolean z2;
        String path;
        C24750yX.A0G(str, 1);
        Uri uriA0C = AbstractC44812L6r.A0C(str);
        if (uriA0C == null) {
            return false;
        }
        M17 m17 = this.A00;
        C48215Mw4 c48215Mw4 = m17.A0E.A09;
        if (c48215Mw4 == null) {
            return false;
        }
        if (c48215Mw4.A0u) {
            C14000cq c14000cq = new C14000cq();
            c14000cq.A05("https");
            c14000cq.A02("facebook.com");
            c14000cq.A04("/games/cg/player/");
            return !c14000cq.A00().A01(uriA0C);
        }
        boolean zA1P = AnonymousClass001.A1P(c48215Mw4.A0x ? 1 : 0, 1);
        String str2 = c48215Mw4.A0h;
        if (!zA1P) {
            return false;
        }
        Uri uriA0C2 = str2 != null ? AbstractC44812L6r.A0C(str2) : null;
        C273418w.A0G(m17.A09);
        ArrayList arrayListA00 = NPR.A00();
        if (uriA0C2 == null || uriA0C2.getHost() == null) {
            z = false;
        } else {
            z = true;
            if (!C24750yX.areEqual(uriA0C2.getHost(), uriA0C.getHost())) {
            }
        }
        Iterator it = arrayListA00.iterator();
        while (it.hasNext()) {
            Uri uriA0C3 = AbstractC44812L6r.A0C(AnonymousClass001.A0h(it));
            if (uriA0C3 != null && uriA0C3.getHost() != null && C24750yX.areEqual(uriA0C3.getHost(), uriA0C.getHost()) && ((path = uriA0C3.getPath()) == null || path.length() == 0 || C24750yX.areEqual(uriA0C3.getPath(), uriA0C.getPath()))) {
                z2 = true;
                break;
            }
        }
        z2 = false;
        return (z || z2) ? false : true;
    }
}
