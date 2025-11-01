package p000X;

import android.graphics.drawable.Animatable;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.ContextChain;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* renamed from: X.546 */
/* loaded from: classes4.dex */
public final class AnonymousClass546 implements InterfaceC44586Kz6 {
    public final AnonymousClass061 A00 = new AnonymousClass061();

    @NeverInline
    public AnonymousClass546() {
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A00(String str, boolean z) {
        AnonymousClass061 anonymousClass061 = this.A00;
        List<C22488AmS> listA00 = anonymousClass061.A00();
        C24750yX.A0C(listA00);
        try {
            for (C22488AmS c22488AmS : listA00) {
                if (c22488AmS.A06) {
                    synchronized (c22488AmS) {
                        C0SJ c0sj = c22488AmS.A03;
                        C7BE c7be = (C7BE) c0sj.get(str);
                        if (c7be != null && !c7be.A07) {
                            String str2 = c7be.A03;
                            String str3 = c7be.A02;
                            String str4 = c7be.A01;
                            ContextChain contextChain = c7be.A00;
                            Throwable th = c7be.A04;
                            boolean z2 = c7be.A05;
                            c0sj.put(str, new C7BE(contextChain, str2, str3, str4, th, true, z2, z));
                            if (!z2) {
                                c22488AmS.A00--;
                            }
                            boolean z3 = c22488AmS.A01;
                            if (c22488AmS.A00 == 0) {
                                boolean z4 = c22488AmS.A07 ? false : true;
                                if (z4) {
                                    C22488AmS.A00(c22488AmS, z3);
                                }
                            }
                        }
                    }
                }
            }
        } finally {
            anonymousClass061.A01();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x005e  */
    @Override // p000X.InterfaceC44586Kz6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void C4d(String str, Throwable th) {
        boolean z;
        boolean zA0Q = C24750yX.A0Q(0, str, th);
        AnonymousClass061 anonymousClass061 = this.A00;
        List<C22488AmS> listA00 = anonymousClass061.A00();
        C24750yX.A0C(listA00);
        try {
            for (C22488AmS c22488AmS : listA00) {
                if (c22488AmS.A06) {
                    synchronized (c22488AmS) {
                        C0SJ c0sj = c22488AmS.A03;
                        C7BE c7be = (C7BE) c0sj.get(str);
                        if (c7be != null && !(z = c7be.A07) && !c7be.A05) {
                            c0sj.put(str, new C7BE(c7be.A00, c7be.A03, c7be.A02, c7be.A01, th, z, zA0Q, c7be.A06));
                            int i = c22488AmS.A00 - 1;
                            c22488AmS.A00 = i;
                            c22488AmS.A01 = false;
                            if (i == 0) {
                                boolean z2 = c22488AmS.A07 ? false : true;
                                if (z2) {
                                    C22488AmS.A00(c22488AmS, false);
                                }
                            }
                        }
                    }
                }
            }
        } finally {
            anonymousClass061.A01();
        }
    }

    @Override // p000X.InterfaceC44586Kz6
    public /* bridge */ /* synthetic */ void C5i(Animatable animatable, Object obj, String str) {
        C24750yX.A0G(str, 0);
        A00(str, false);
    }

    @Override // p000X.InterfaceC44586Kz6
    public void C9t(String str, Throwable th) {
    }

    @Override // p000X.InterfaceC44586Kz6
    public /* bridge */ /* synthetic */ void C9v(String str, Object obj) {
    }

    @Override // p000X.InterfaceC44586Kz6
    public void COm(String str) {
        C24750yX.A0G(str, 0);
        A00(str, true);
    }

    @Override // p000X.InterfaceC44586Kz6
    public void CXT(String str, Object obj) {
        String str2;
        boolean zEqualsIgnoreCase;
        C24750yX.A0G(str, 0);
        AnonymousClass061 anonymousClass061 = this.A00;
        List<C22488AmS> listA00 = anonymousClass061.A00();
        C24750yX.A0C(listA00);
        try {
            for (C22488AmS c22488AmS : listA00) {
                AnonymousClass643 anonymousClass643 = (AnonymousClass643) c22488AmS.A04.get();
                if (c22488AmS.A06 && anonymousClass643 != null && c22488AmS.A07 && (obj instanceof CallerContext)) {
                    CallerContext callerContext = (CallerContext) obj;
                    synchronized (anonymousClass643) {
                        try {
                            C24750yX.A0G(callerContext, 1);
                            String str3 = callerContext.A04;
                            str2 = str3;
                            if (str3 == null) {
                                str3 = XplatRemoteAsset.UNKNOWN;
                            }
                            zEqualsIgnoreCase = str3.equalsIgnoreCase("messenger_montage_thumbnail");
                        } finally {
                        }
                    }
                    if (zEqualsIgnoreCase) {
                        String str4 = callerContext.A05;
                        if (str4 == null) {
                            str4 = XplatRemoteAsset.UNKNOWN;
                        }
                        if (str2 == null) {
                            str2 = XplatRemoteAsset.UNKNOWN;
                        }
                        C7BE c7be = new C7BE(callerContext.A01, str4, str2, callerContext.A0G(), null, false, false, false);
                        synchronized (c22488AmS) {
                            try {
                                C0SJ c0sj = c22488AmS.A03;
                                if (c0sj.size() < c22488AmS.A02 && !c0sj.containsKey(str)) {
                                    c0sj.put(str, c7be);
                                    c22488AmS.A00++;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    } else {
                        continue;
                    }
                }
            }
        } finally {
            anonymousClass061.A01();
        }
    }
}
