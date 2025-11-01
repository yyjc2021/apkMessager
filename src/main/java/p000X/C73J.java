package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.msys.thread.embodiment.datafetch.AIBotEmbodimentDataFetch;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import java.util.BitSet;

/* renamed from: X.73J */
/* loaded from: classes4.dex */
public final class C73J extends C4N1 {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ViewerContext A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public AbstractC90674Kz A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MailboxThreadSourceKey A02;

    public C73J() {
        super("AIBotEmbodimentProps");
    }

    @Override // p000X.C4N1
    public long A04() {
        return AbstractC93744aC.A03(this.A02, this.A00);
    }

    @Override // p000X.C4N1
    public Bundle A05() {
        Bundle bundleA0G = C18N.A0G();
        MailboxThreadSourceKey mailboxThreadSourceKey = this.A02;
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
        return AIBotEmbodimentDataFetch.create(c1279360w, this);
    }

    @Override // p000X.C4N1
    public /* bridge */ /* synthetic */ C4N1 A07(Context context, Bundle bundle) {
        C73J c73j = new C73J();
        ((C4N1) c73j).A00 = context.getApplicationContext();
        String[] strArr = {"dataKey", "viewerContext"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        bitSetA1D.clear();
        if (bundle.containsKey("dataKey")) {
            c73j.A02 = (MailboxThreadSourceKey) bundle.getParcelable("dataKey");
            bitSetA1D.set(0);
        }
        if (bundle.containsKey("viewerContext")) {
            c73j.A00 = (ViewerContext) bundle.getParcelable("viewerContext");
            bitSetA1D.set(1);
        }
        AbstractC120205lZ.A00(bitSetA1D, strArr, 2);
        return c73j;
    }

    @Override // p000X.C4N1
    public void A09(C4N1 c4n1) {
        this.A01 = ((C73J) c4n1).A01;
    }

    public boolean equals(Object obj) {
        C73J c73j;
        MailboxThreadSourceKey mailboxThreadSourceKey;
        MailboxThreadSourceKey mailboxThreadSourceKey2;
        ViewerContext viewerContext;
        ViewerContext viewerContext2;
        return this == obj || ((obj instanceof C73J) && (((mailboxThreadSourceKey = this.A02) == (mailboxThreadSourceKey2 = (c73j = (C73J) obj).A02) || (mailboxThreadSourceKey != null && mailboxThreadSourceKey.equals(mailboxThreadSourceKey2))) && ((viewerContext = this.A00) == (viewerContext2 = c73j.A00) || (viewerContext != null && viewerContext.equals(viewerContext2)))));
    }

    public int hashCode() {
        return AbstractC93744aC.A03(this.A02, this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(this.A03);
        MailboxThreadSourceKey mailboxThreadSourceKey = this.A02;
        if (mailboxThreadSourceKey != null) {
            sbA0k.append(" ");
            AbstractC93764aE.A16(mailboxThreadSourceKey, "dataKey", sbA0k);
        }
        AbstractC90674Kz abstractC90674Kz = this.A01;
        if (abstractC90674Kz != null) {
            sbA0k.append(" ");
            AbstractC93764aE.A16(abstractC90674Kz, "threadViewSurface", sbA0k);
        }
        ViewerContext viewerContext = this.A00;
        if (viewerContext != null) {
            sbA0k.append(" ");
            AbstractC93764aE.A16(viewerContext, "viewerContext", sbA0k);
        }
        return sbA0k.toString();
    }
}
