package p000X;

import org.chromium.support_lib_boundary.ScriptHandlerBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class N1L {
    public final WebViewProviderBoundaryInterface A00;

    public N1L(WebViewProviderBoundaryInterface webViewProviderBoundaryInterface) {
        this.A00 = webViewProviderBoundaryInterface;
    }

    public C48912NdE A00(String str, String[] strArr) {
        ScriptHandlerBoundaryInterface scriptHandlerBoundaryInterface = (ScriptHandlerBoundaryInterface) N6n.A00(ScriptHandlerBoundaryInterface.class, this.A00.addDocumentStartJavaScript(str, strArr));
        C48912NdE c48912NdE = new C48912NdE();
        c48912NdE.A00 = scriptHandlerBoundaryInterface;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c48912NdE;
    }

    public void A01(InterfaceC50425OSd interfaceC50425OSd, String str, String[] strArr) {
        WebViewProviderBoundaryInterface webViewProviderBoundaryInterface = this.A00;
        C50275OJr c50275OJr = new C50275OJr();
        c50275OJr.A00 = interfaceC50425OSd;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C54997RWf c54997RWf = new C54997RWf();
        c54997RWf.A00 = c50275OJr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        webViewProviderBoundaryInterface.addWebMessageListener(str, strArr, c54997RWf);
    }
}
