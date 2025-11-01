package p000X;

import android.content.res.Resources;
import android.net.Uri;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.forker.Process;
import java.util.List;

/* renamed from: X.KaD */
/* loaded from: classes8.dex */
public final class RunnableC43169KaD implements Runnable {
    public static final String __redex_internal_original_name = "FrescoVitoSlideshowComponentSpec$onMount$animation$1";
    public int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ ContextChain A02;
    public final /* synthetic */ Hz3 A03;
    public final /* synthetic */ C53F A04;
    public final /* synthetic */ C41681s6 A05;
    public final /* synthetic */ Object A06;
    public final /* synthetic */ List A07;
    public final /* synthetic */ C0CN A08;

    public RunnableC43169KaD(ContextChain contextChain, Hz3 hz3, C53F c53f, C41681s6 c41681s6, Object obj, List list, C0CN c0cn, int i, int i2) {
        this.A08 = c0cn;
        this.A01 = i2;
        this.A05 = c41681s6;
        this.A03 = hz3;
        this.A07 = list;
        this.A04 = c53f;
        this.A06 = obj;
        this.A02 = contextChain;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i = (this.A00 + 1) % this.A01;
        C41681s6 c41681s6 = this.A05;
        Resources resourcesA0E = AbstractC22358AkJ.A0E(c41681s6);
        Hz3 hz3 = this.A03;
        List list = this.A07;
        C53F c53f = this.A04;
        Object obj = this.A06;
        ContextChain contextChain = this.A02;
        C7n7 c7n7 = (C7n7) hz3.A02(hz3.A00);
        if (c7n7 == null) {
            throw AnonymousClass001.A0O();
        }
        if (!c7n7.BXZ() || c7n7.BRS()) {
            C7n7 c7n7A07 = hz3.A07();
            if (!c7n7A07.BXZ() || c7n7A07.BRS()) {
                hz3.A08();
                IV6.A05(resourcesA0E, (Uri) list.get(AbstractC36435HSq.A0P(list, i)), contextChain, hz3, c53f, obj);
            }
        }
        this.A00 = i;
        if (c41681s6.A02 != null) {
            AbstractC165617oR.A1M(c41681s6, AnonymousClass001.A1Z(i), Process.WAIT_RESULT_STOPPED);
        }
    }
}
