package p000X;

import android.content.Context;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: X.2Vs */
/* loaded from: classes2.dex */
public final class C52582Vs {
    public C4EB A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final Set A04;
    public final Context A05;
    public final C1Ae A06;
    public final InterfaceC09450Kv A07;
    public final InterfaceC09450Kv A08;

    public C52582Vs(C1Ae c1Ae) {
        this.A06 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A03 = C273318u.A03(interfaceC76673fl, 66317);
        Context context = (Context) AbstractC272018e.A08(null, interfaceC76673fl, 66026);
        this.A05 = context;
        this.A02 = C27791Ba.A00(context, 65619);
        this.A01 = C273518x.A00(67424);
        this.A04 = new LinkedHashSet();
        this.A07 = new C62222rs(this, 12);
        this.A08 = new C62222rs(this, 13);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0012  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A00(ThreadKey threadKey, C52582Vs c52582Vs) {
        boolean z;
        boolean z2;
        boolean z3;
        Set set = c52582Vs.A04;
        if (set.contains(EnumC52592Vt.A02)) {
            z = ThreadKey.A0Y(threadKey);
        }
        c52582Vs.A01.A00.get();
        if (set.contains(EnumC52592Vt.A04)) {
            z2 = ThreadKey.A0r(threadKey);
        }
        if (set.contains(EnumC52592Vt.A03)) {
            z3 = ThreadKey.A0a(threadKey);
        }
        return z || z2 || z3;
    }

    public final void A01(EnumC52592Vt enumC52592Vt) {
        C4EB c4eb;
        this.A04.add(enumC52592Vt);
        C4EB c4eb2 = this.A00;
        if (c4eb2 != null) {
            if (c4eb2.BaV() || (c4eb = this.A00) == null) {
                return;
            }
            c4eb.Cm1();
            return;
        }
        C1Dq c1Dq = new C1Dq((C4DX) ((C49Y) this.A02.A00.get()));
        c1Dq.A05(this.A07, "com.facebook.orca.ACTION_MULTIPLE_THREADS_READ_FOR_UI");
        c1Dq.A05(this.A08, "com.facebook.orca.ACTION_MULTIPLE_THREADS_REMOVED_FOR_UI");
        C28301Dr c28301DrA02 = c1Dq.A02();
        this.A00 = c28301DrA02;
        c28301DrA02.Cm1();
    }

    public final void A02(EnumC52592Vt enumC52592Vt) {
        C4EB c4eb;
        Set set = this.A04;
        set.remove(enumC52592Vt);
        if (set.isEmpty() && (c4eb = this.A00) != null && c4eb.BaV()) {
            c4eb.DGl();
        }
    }
}
