package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import androidx.fragment.app.Fragment;
import com.facebook.fixie.fixes.memory.leak.MemoryLeakFixer;
import com.facebook.messaging.business.inboxads.postclick.fragment.InboxAdsPostClickFragment;
import redex.C$StoreFenceHelper;

/* renamed from: X.2wC */
/* loaded from: classes2.dex */
public final class C64562wC extends AbstractC12040Wu {

    /* renamed from: $t */
    public final int f275$t;
    public final Object A00;

    public C64562wC(Object obj, int i) {
        this.f275$t = i;
        this.A00 = obj;
    }

    @Override // p000X.AbstractC12040Wu
    public void A02(Context context, Fragment fragment, C0X0 c0x0) {
        if (2 - this.f275$t == 0) {
            AbstractC93764aE.A13(c0x0, fragment, context);
            if (fragment instanceof InboxAdsPostClickFragment) {
                ((InboxAdsPostClickFragment) fragment).A04 = ((C120355lp) this.A00).A08;
            }
        }
    }

    @Override // p000X.AbstractC12040Wu
    public void A03(Bundle bundle, Fragment fragment) {
        if (1 - this.f275$t == 0) {
            C5FU.A04.A00(fragment.getClass());
        }
    }

    @Override // p000X.AbstractC12040Wu
    public void A07(Fragment fragment) {
        if (2 - this.f275$t != 0 || fragment.getContext() == null) {
            return;
        }
        C120355lp c120355lp = (C120355lp) this.A00;
        if (C18N.A1X(C1CO.A08(), 36310731572708641L)) {
            ((C465523b) ((AnonymousClass280) AbstractC29061Hl.A06(c120355lp.A03, 16752)).A06.get()).A01 = true;
        }
    }

    @Override // p000X.AbstractC12040Wu
    public void A0C(Fragment fragment, C0X0 c0x0) {
        if (this.f275$t == 0) {
            MemoryLeakFixer memoryLeakFixer = (MemoryLeakFixer) this.A00;
            if (memoryLeakFixer.A06) {
                Handler handler = memoryLeakFixer.A01;
                boolean z = memoryLeakFixer.A05;
                boolean z2 = memoryLeakFixer.A04;
                C95644dr c95644dr = memoryLeakFixer.A03;
                C3W3 c3w3 = new C3W3();
                c3w3.A01 = AbstractC93734aB.A1C(fragment);
                c3w3.A00 = c95644dr;
                c3w3.A03 = z;
                c3w3.A02 = z2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                handler.postDelayed(c3w3, memoryLeakFixer.A00);
            }
        }
    }
}
