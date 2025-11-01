package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.base.Platform;
import java.util.HashMap;
import java.util.List;
import org.json.JSONException;

/* renamed from: X.NlG */
/* loaded from: classes9.dex */
public final class C49280NlG implements InterfaceC162087iA {
    public C0M4 A00;
    public C0M4 A01;
    public C0M4 A02;
    public InterfaceC76673fl A03;
    public C3MX A04;
    public C49Q A05;
    public C49Q A06;

    /* JADX WARN: Removed duplicated region for block: B:29:0x0057  */
    @Override // p000X.InterfaceC162087iA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean CtB(C51K c51k) throws JSONException {
        boolean z;
        String strA01;
        C49Q c49q = this.A05;
        InterfaceC90144Im interfaceC90144ImAxm = c49q.Axm();
        MF6 mf6 = MF6.A00;
        if (interfaceC90144ImAxm.isConsistencyLoggingNeeded(mf6)) {
            if (AbstractC98824jb.A01((MobileConfigUnsafeContext) C272118f.A01(16391)) != null) {
                List list = ((C3LT) this.A00.get()).A03;
                C0M4 c0m4 = this.A01;
                if (!((String) c0m4.get()).isEmpty()) {
                    boolean zA00 = AbstractC57752iI.A00(c0m4.get(), c49q.BBv());
                    z = true;
                    if (!zA00) {
                    }
                    strA01 = C3MX.A01(new C49630Nrq(this.A04), list, z);
                    if (!Platform.stringIsNullOrEmpty(strA01)) {
                        HashMap mapA0w = AnonymousClass001.A0w();
                        ((InterfaceC164287lt) this.A02.get()).D5t(interfaceC90144ImAxm, 2);
                        interfaceC90144ImAxm.logConfigs(strA01, mf6, mapA0w);
                        this.A06.Axm().logConfigs(strA01, mf6, mapA0w);
                    }
                }
                z = false;
                strA01 = C3MX.A01(new C49630Nrq(this.A04), list, z);
                if (!Platform.stringIsNullOrEmpty(strA01)) {
                }
            }
            return false;
        }
        return true;
    }
}
