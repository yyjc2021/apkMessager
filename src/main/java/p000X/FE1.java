package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.mailbox.datafetch.surface.MessagesDataFetch;
import java.util.BitSet;

/* loaded from: classes7.dex */
public final class FE1 extends AbstractC120455m1 {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ViewerContext A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ThreadKey A01;

    public FE1() {
        super("MessagesProps");
        ((AbstractC120455m1) this).A00 = -1;
    }

    public static FE1 A01(Context context, Bundle bundle) {
        FE1 fe1 = new FE1();
        ECF.A1J(context, fe1);
        String[] strArr = {"threadKey", "viewerContext"};
        BitSet bitSetA16 = ECG.A16(2);
        if (bundle.containsKey("threadKey")) {
            fe1.A01 = AbstractC22352AkD.A0a(bundle, "threadKey");
            bitSetA16.set(0);
        }
        if (bundle.containsKey("viewerContext")) {
            fe1.A00 = (ViewerContext) bundle.getParcelable("viewerContext");
            bitSetA16.set(1);
        }
        FEP.A01(bitSetA16, strArr, 2);
        return fe1;
    }

    @Override // p000X.C4N1
    public long A04() {
        return AbstractC93744aC.A03(this.A01, this.A00);
    }

    @Override // p000X.C4N1
    public Bundle A05() {
        Bundle bundleA0G = C18N.A0G();
        ThreadKey threadKey = this.A01;
        if (threadKey != null) {
            bundleA0G.putParcelable("threadKey", threadKey);
        }
        ViewerContext viewerContext = this.A00;
        if (viewerContext != null) {
            bundleA0G.putParcelable("viewerContext", viewerContext);
        }
        return bundleA0G;
    }

    @Override // p000X.C4N1
    public C4XT A06(C1279360w c1279360w) {
        return MessagesDataFetch.create(c1279360w, this);
    }

    @Override // p000X.C4N1
    public /* bridge */ /* synthetic */ C4N1 A07(Context context, Bundle bundle) {
        return A01(context, bundle);
    }

    @Override // p000X.AbstractC120455m1
    public long A0B() {
        return ECK.A00();
    }

    @Override // p000X.AbstractC120455m1
    public AbstractC49534NqB A0C(C46135Lrp c46135Lrp) {
        C32383FDx c32383FDx = new C32383FDx();
        c32383FDx.A00 = this;
        return c32383FDx;
    }

    @Override // p000X.AbstractC120455m1
    public /* bridge */ /* synthetic */ AbstractC120455m1 A0D(Context context, Bundle bundle) {
        return A01(context, bundle);
    }

    public boolean equals(Object obj) {
        FE1 fe1;
        ThreadKey threadKey;
        ThreadKey threadKey2;
        ViewerContext viewerContext;
        ViewerContext viewerContext2;
        return this == obj || ((obj instanceof FE1) && (((threadKey = this.A01) == (threadKey2 = (fe1 = (FE1) obj).A01) || (threadKey != null && threadKey.equals(threadKey2))) && ((viewerContext = this.A00) == (viewerContext2 = fe1.A00) || (viewerContext != null && viewerContext.equals(viewerContext2)))));
    }

    public int hashCode() {
        return AbstractC93744aC.A03(this.A01, this.A00);
    }

    public String toString() {
        StringBuilder sbA1D = ECK.A1D(this);
        ThreadKey threadKey = this.A01;
        if (threadKey != null) {
            sbA1D.append(" ");
            AbstractC93764aE.A16(threadKey, "threadKey", sbA1D);
        }
        ViewerContext viewerContext = this.A00;
        if (viewerContext != null) {
            sbA1D.append(" ");
            AbstractC93764aE.A16(viewerContext, "viewerContext", sbA1D);
        }
        return sbA1D.toString();
    }
}
