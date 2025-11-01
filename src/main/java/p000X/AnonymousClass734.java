package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.msys.thread.composer.data.datafetch.MtvComposerDataFetch;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import java.util.Arrays;
import java.util.BitSet;

/* renamed from: X.734 */
/* loaded from: classes4.dex */
public final class AnonymousClass734 extends C4N1 {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ViewerContext A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public HeterogeneousMap A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MailboxThreadSourceKey A02;

    public AnonymousClass734() {
        super("MtvComposerProps");
    }

    @Override // p000X.C4N1
    public long A04() {
        return Arrays.hashCode(new Object[]{this.A02, this.A01, this.A00});
    }

    @Override // p000X.C4N1
    public Bundle A05() {
        Bundle bundleA0G = C18N.A0G();
        MailboxThreadSourceKey mailboxThreadSourceKey = this.A02;
        if (mailboxThreadSourceKey != null) {
            bundleA0G.putParcelable("dataKey", mailboxThreadSourceKey);
        }
        HeterogeneousMap heterogeneousMap = this.A01;
        if (heterogeneousMap != null) {
            bundleA0G.putParcelable("threadInitParams", heterogeneousMap);
        }
        ViewerContext viewerContext = this.A00;
        if (viewerContext != null) {
            bundleA0G.putParcelable("viewerContext", viewerContext);
        }
        return bundleA0G;
    }

    @Override // p000X.C4N1
    public C4XT A06(C1279360w c1279360w) {
        return MtvComposerDataFetch.create(c1279360w, this);
    }

    @Override // p000X.C4N1
    public /* bridge */ /* synthetic */ C4N1 A07(Context context, Bundle bundle) {
        AnonymousClass734 anonymousClass734 = new AnonymousClass734();
        ((C4N1) anonymousClass734).A00 = context.getApplicationContext();
        String[] strArr = {"dataKey", "threadInitParams", "viewerContext"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        bitSetA1D.clear();
        if (bundle.containsKey("dataKey")) {
            anonymousClass734.A02 = (MailboxThreadSourceKey) bundle.getParcelable("dataKey");
            bitSetA1D.set(0);
        }
        if (bundle.containsKey("threadInitParams")) {
            anonymousClass734.A01 = (HeterogeneousMap) bundle.getParcelable("threadInitParams");
            bitSetA1D.set(1);
        }
        if (bundle.containsKey("viewerContext")) {
            anonymousClass734.A00 = (ViewerContext) bundle.getParcelable("viewerContext");
            bitSetA1D.set(2);
        }
        AbstractC120205lZ.A00(bitSetA1D, strArr, 3);
        return anonymousClass734;
    }

    public boolean equals(Object obj) {
        AnonymousClass734 anonymousClass734;
        MailboxThreadSourceKey mailboxThreadSourceKey;
        MailboxThreadSourceKey mailboxThreadSourceKey2;
        HeterogeneousMap heterogeneousMap;
        HeterogeneousMap heterogeneousMap2;
        if (this != obj) {
            if (!(obj instanceof AnonymousClass734) || (((mailboxThreadSourceKey = this.A02) != (mailboxThreadSourceKey2 = (anonymousClass734 = (AnonymousClass734) obj).A02) && (mailboxThreadSourceKey == null || !mailboxThreadSourceKey.equals(mailboxThreadSourceKey2))) || ((heterogeneousMap = this.A01) != (heterogeneousMap2 = anonymousClass734.A01) && (heterogeneousMap == null || !heterogeneousMap.equals(heterogeneousMap2))))) {
                return false;
            }
            ViewerContext viewerContext = this.A00;
            ViewerContext viewerContext2 = anonymousClass734.A00;
            if (viewerContext != viewerContext2 && (viewerContext == null || !viewerContext.equals(viewerContext2))) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A02, this.A01, this.A00});
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(this.A03);
        MailboxThreadSourceKey mailboxThreadSourceKey = this.A02;
        if (mailboxThreadSourceKey != null) {
            sbA0k.append(" ");
            AbstractC93764aE.A16(mailboxThreadSourceKey, "dataKey", sbA0k);
        }
        HeterogeneousMap heterogeneousMap = this.A01;
        if (heterogeneousMap != null) {
            sbA0k.append(" ");
            AbstractC93764aE.A16(heterogeneousMap, "threadInitParams", sbA0k);
        }
        ViewerContext viewerContext = this.A00;
        if (viewerContext != null) {
            sbA0k.append(" ");
            AbstractC93764aE.A16(viewerContext, "viewerContext", sbA0k);
        }
        return sbA0k.toString();
    }
}
