package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.orca.R;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* renamed from: X.4N4 */
/* loaded from: classes3.dex */
public abstract class C4N4 extends MYR {
    public static final String __redex_internal_original_name = "FbRunJobLogic";
    public final Context A00;

    public C4N4(Context context) {
        C24750yX.A0G(context, 1);
        this.A00 = context;
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r2v0 X.4N4) */
    public static final synchronized void A00(C4N4 c4n4, int i) {
        synchronized (c4n4) {
            C0P1 c0p1 = C5HG.A00;
            String resourceEntryName = c4n4.A00.getResources().getResourceEntryName(i);
            C24750yX.A0C(resourceEntryName);
            c0p1.A06(resourceEntryName);
        }
    }

    @Override // p000X.MYR
    public boolean A01(int i) {
        try {
            return A03(i);
        } finally {
            A00(this, i);
        }
    }

    @Override // p000X.MYR
    public boolean A02(Bundle bundle, final InterfaceC50450OTf interfaceC50450OTf, final int i) {
        InterfaceC50450OTf interfaceC50450OTf2 = new InterfaceC50450OTf(interfaceC50450OTf, this, i) { // from class: X.5HF
            public final int A00;
            public final InterfaceC50450OTf A01;
            public final C4N4 A02;

            {
                this.A01 = interfaceC50450OTf;
                this.A02 = this;
                this.A00 = i;
            }

            @Override // p000X.InterfaceC50450OTf
            public void CAi(boolean z) {
                this.A01.CAi(z);
                C4N4.A00(this.A02, this.A00);
            }
        };
        synchronized (this) {
            C0P1 c0p1 = C5HG.A00;
            Integer num = C0RG.A00;
            String resourceEntryName = this.A00.getResources().getResourceEntryName(i);
            C24750yX.A0C(resourceEntryName);
            c0p1.A05(num, resourceEntryName);
        }
        boolean zA04 = A04(bundle, interfaceC50450OTf2, i);
        if (!zA04) {
            A00(this, i);
        }
        return zA04;
    }

    public boolean A03(int i) {
        AbstractC58892l4.A00();
        return false;
    }

    public boolean A04(Bundle bundle, final InterfaceC50450OTf interfaceC50450OTf, int i) {
        final C89884He c89884He = (C89884He) this;
        if (i == R.id.jobscheduler_push_negative_logging_service) {
            ((Executor) c89884He.A00.get()).execute(new Runnable() { // from class: X.4CO
                public static final String __redex_internal_original_name = "PushNegativeFeedbackJobLogic$$ExternalSyntheticLambda0";

                @Override // java.lang.Runnable
                public final void run() {
                    C89884He c89884He2 = c89884He;
                    InterfaceC50450OTf interfaceC50450OTf2 = interfaceC50450OTf;
                    Iterator it = c89884He2.A01.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC164867mt) it.next()).Cr0("jsc");
                    }
                    interfaceC50450OTf2.CAi(false);
                    AbstractC58892l4.A02();
                }
            });
            return true;
        }
        C18960nH.A0N(C89884He.__redex_internal_original_name, "unrecognized jobId: %d", Integer.valueOf(i));
        AbstractC58892l4.A01();
        return false;
    }
}
