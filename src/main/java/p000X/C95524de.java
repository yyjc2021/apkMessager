package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Process;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.4de, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C95524de extends AbstractC23570vN {
    public final Context A00;
    public final AtomicBoolean A01;
    public final int A02;
    public final Handler A03;
    public final boolean A04;
    public final boolean A05;
    public final boolean A06;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C95524de(C0LY c0ly) {
        boolean z;
        boolean z2;
        int iA08;
        super(c0ly);
        boolean zA1Z = false;
        this.A01 = new AtomicBoolean(false);
        Context context = ((C0K2) c0ly).A01;
        this.A00 = context;
        context.getPackageName();
        C0LY c0lyA0T = AbstractC93734aB.A0T(this);
        if (c0lyA0T != null) {
            AbstractC93764aE.A0g();
            z = C18N.A1X(C1CO.A08(), 36316787464810116L);
        }
        this.A04 = z;
        if (c0lyA0T != null) {
            AbstractC93764aE.A0g();
            z2 = C18N.A1X(C1CO.A08(), 36316787464875653L);
        }
        this.A06 = z2;
        if (c0lyA0T != null) {
            AbstractC93764aE.A0g();
            iA08 = C18N.A08(C1CO.A08(), 36598262441644497L);
        } else {
            iA08 = 10;
        }
        this.A02 = iA08;
        if (c0lyA0T != null) {
            AbstractC93764aE.A0g();
            zA1Z = AbstractC93754aD.A1Z(C1CO.A08(), 36316787465006726L);
        }
        this.A05 = zA1Z;
        this.A03 = c0ly.Aav();
    }

    private void A00(Intent intent) {
        if (Process.myPid() == Process.myTid()) {
            this.A03.post(new OBB(intent, this));
        } else {
            C09a.A00().A0C().A0I(this.A00, intent);
        }
    }

    public static void A01(C95524de c95524de) {
        if (c95524de.A05) {
            Intent intentA08 = AnonymousClass001.A08(AbstractC44809L6o.A00(364));
            intentA08.putExtra("FOA_EVENT_SENDER", "com.facebook.orca");
            intentA08.putExtra("ACTION_MEMORY_BOOST", false);
            c95524de.A00(intentA08);
        }
    }

    public static void A02(C95524de c95524de) {
        if (c95524de.A06) {
            C03A.A00();
            long j = C03A.A01[23];
            int i = j <= 0 ? 100 : (int) ((r3[24] / j) * 100.0d);
            int i2 = c95524de.A02;
            if (i <= i2) {
                Intent intentA08 = AnonymousClass001.A08(AbstractC44809L6o.A00(365));
                intentA08.putExtra("FOA_EVENT_SENDER", "com.facebook.orca");
                intentA08.putExtra("ACTION_MEMORY_BOOST", true);
                intentA08.putExtra("MEMORY_SWAP_FREE_RATIO", i);
                intentA08.putExtra("MEMORY_BOOST_SWAP_FREE_THRESHOLD", i2);
                c95524de.A00(intentA08);
            }
        }
    }

    public static boolean A03(C95524de c95524de) {
        return c95524de.A01.get() || (AnonymousClass001.A1U(C70613Mg.A04.get()) && C70613Mg.A01().A03());
    }

    public static boolean A04(C95524de c95524de) {
        return (c95524de.A01.get() || !AnonymousClass001.A1U(C70613Mg.A04.get()) || C70613Mg.A01().A03()) ? false : true;
    }

    @Override // p000X.InterfaceC09380Kk
    public String getName() {
        return "AppCoordinator";
    }

    @Override // p000X.InterfaceC09380Kk
    public void init() {
        if (this.A04) {
            this.A01.set(C19510oB.A09());
            C19510oB.A04(new C49296Nlb(this), false);
            C09a.A00();
            C23940wd.A04(this.A00, new C24640yL(new C49814Nzr(this)));
            if (A03(this)) {
                A02(this);
            } else if (A04(this)) {
                A01(this);
            }
        }
    }
}
