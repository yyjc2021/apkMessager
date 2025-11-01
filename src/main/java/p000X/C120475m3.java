package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.inject.FbInjector;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.msys.thread.titlebar.datafetch.TitlebarDataFetch;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.5m3 */
/* loaded from: classes4.dex */
public final class C120475m3 extends C4N1 {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ViewerContext A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MailboxThreadSourceKey A01;

    public C120475m3() {
        super("TitlebarProps");
    }

    @Override // p000X.C4N1
    public long A04() {
        return Arrays.hashCode(new Object[]{this.A01, this.A00});
    }

    @Override // p000X.C4N1
    public Bundle A05() {
        Bundle bundleA0G = C18N.A0G();
        MailboxThreadSourceKey mailboxThreadSourceKey = this.A01;
        if (mailboxThreadSourceKey != null) {
            bundleA0G.putParcelable("dataKey", mailboxThreadSourceKey);
        }
        ViewerContext viewerContext = this.A00;
        if (viewerContext != null) {
            bundleA0G.putParcelable("viewerContext", viewerContext);
        }
        return bundleA0G;
    }

    @Override // p000X.C4N1
    public C4XT A06(C1279360w c1279360w) {
        return TitlebarDataFetch.create(c1279360w, this);
    }

    @Override // p000X.C4N1
    public /* bridge */ /* synthetic */ C4N1 A07(Context context, Bundle bundle) {
        C120475m3 c120475m3 = new C120475m3();
        ((C4N1) c120475m3).A00 = context.getApplicationContext();
        String[] strArr = {"dataKey", "viewerContext"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        bitSetA1D.clear();
        if (bundle.containsKey("dataKey")) {
            c120475m3.A01 = (MailboxThreadSourceKey) bundle.getParcelable("dataKey");
            bitSetA1D.set(0);
        }
        if (bundle.containsKey("viewerContext")) {
            c120475m3.A00 = (ViewerContext) bundle.getParcelable("viewerContext");
            bitSetA1D.set(1);
        }
        AbstractC120205lZ.A00(bitSetA1D, strArr, 2);
        return c120475m3;
    }

    @Override // p000X.C4N1
    public Map A08(Context context) {
        HashMap map = new HashMap();
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        long jAxI = mobileConfigUnsafeContext.AxI(36602153679853707L);
        long jAxI2 = mobileConfigUnsafeContext.AxI(36602153679919244L);
        if (jAxI > 0) {
            map.put("PRENAV_DATA_TTL_MIILLI", Long.valueOf(jAxI * 1000));
        }
        if (jAxI2 > 0) {
            map.put("POSTNAV_DATA_TTL_MIILLI", Long.valueOf(jAxI2 * 1000));
        }
        return map;
    }

    public boolean equals(Object obj) {
        C120475m3 c120475m3;
        MailboxThreadSourceKey mailboxThreadSourceKey;
        MailboxThreadSourceKey mailboxThreadSourceKey2;
        ViewerContext viewerContext;
        ViewerContext viewerContext2;
        return this == obj || ((obj instanceof C120475m3) && (((mailboxThreadSourceKey = this.A01) == (mailboxThreadSourceKey2 = (c120475m3 = (C120475m3) obj).A01) || (mailboxThreadSourceKey != null && mailboxThreadSourceKey.equals(mailboxThreadSourceKey2))) && ((viewerContext = this.A00) == (viewerContext2 = c120475m3.A00) || (viewerContext != null && viewerContext.equals(viewerContext2)))));
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A01, this.A00});
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(this.A03);
        MailboxThreadSourceKey mailboxThreadSourceKey = this.A01;
        if (mailboxThreadSourceKey != null) {
            sbA0k.append(" ");
            AbstractC93764aE.A16(mailboxThreadSourceKey, "dataKey", sbA0k);
        }
        ViewerContext viewerContext = this.A00;
        if (viewerContext != null) {
            sbA0k.append(" ");
            AbstractC93764aE.A16(viewerContext, "viewerContext", sbA0k);
        }
        return sbA0k.toString();
    }
}
