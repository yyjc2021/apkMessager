package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.media.viewer.fragment.mediaview.MediaViewFragment;
import com.facebook.messaging.media.viewer.gridview.MediaGridViewFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.visibility.dialog.events.OnDialogNoLongerShowing;
import com.facebook.xapp.messaging.visibility.dialog.events.OnDialogShowing;
import dalvik.annotation.optimization.NeverInline;
import java.util.Set;

/* loaded from: classes5.dex */
public final class AKT implements InterfaceC30531Og {
    public static final Set A04 = AbstractC23750vr.A07(new C08O(MediaGridViewFragment.class), new C08O(MediaViewFragment.class));
    public int A00;
    public final C273418w A01;
    public final ThreadKey A02;
    public final FbUserSession A03;

    @NeverInline
    public AKT(FbUserSession fbUserSession, ThreadKey threadKey) {
        C18P.A1I(threadKey, fbUserSession);
        this.A02 = threadKey;
        this.A03 = fbUserSession;
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 67021);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    @Override // p000X.InterfaceC30531Og
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        int iMax;
        A5v a5v;
        boolean zA0Q = C24750yX.A0Q(0, interfaceC872644c, str);
        switch (str.hashCode()) {
            case -946455801:
                if (str.equals("com.facebook.xapp.messaging.visibility.dialog.events.OnDialogShowing")) {
                    OnDialogShowing onDialogShowing = (OnDialogShowing) interfaceC872644c;
                    C24750yX.A0G(onDialogShowing, 0);
                    if (A04.contains(onDialogShowing.A00)) {
                        int i = this.A00 + 1;
                        this.A00 = i;
                        if (i != zA0Q) {
                            return;
                        }
                        a5v = (A5v) C273418w.A0D(this.A01);
                        long jA0x = this.A02.A0x();
                        synchronized (a5v) {
                            Long lA01 = A5v.A01(a5v);
                            if (lA01 != null && jA0x == lA01.longValue()) {
                                a5v.A07 = false;
                            }
                            return;
                        }
                    }
                    return;
                }
                throw C18P.A0c(str);
            case 120335550:
                if (str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadVisible")) {
                    iMax = this.A00;
                    if (iMax != 0) {
                        A5v a5v2 = (A5v) C273418w.A0D(this.A01);
                        long jA0x2 = this.A02.A0x();
                        synchronized (a5v2) {
                            Long lA012 = A5v.A01(a5v2);
                            if (lA012 != null && jA0x2 == lA012.longValue()) {
                                a5v2.A07 = zA0Q;
                                C195009Hp c195009Hp = a5v2.A03;
                                if (c195009Hp != null) {
                                    A5v.A02(c195009Hp, a5v2);
                                    a5v2.A03 = null;
                                }
                            }
                        }
                        return;
                    }
                    return;
                }
                throw C18P.A0c(str);
            case 875530260:
                if (str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadNoLongerVisible")) {
                    if (this.A00 != 0) {
                        return;
                    }
                    a5v = (A5v) C273418w.A0D(this.A01);
                    long jA0x3 = this.A02.A0x();
                    synchronized (a5v) {
                    }
                }
                throw C18P.A0c(str);
            case 1778270301:
                if (str.equals("com.facebook.xapp.messaging.visibility.dialog.events.OnDialogNoLongerShowing")) {
                    OnDialogNoLongerShowing onDialogNoLongerShowing = (OnDialogNoLongerShowing) interfaceC872644c;
                    C24750yX.A0G(onDialogNoLongerShowing, 0);
                    if (!A04.contains(onDialogNoLongerShowing.A00)) {
                        return;
                    }
                    iMax = Math.max(this.A00 - 1, 0);
                    this.A00 = iMax;
                    if (iMax != 0) {
                    }
                }
                throw C18P.A0c(str);
            case 1956440992:
                if (str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed")) {
                    a5v = (A5v) C273418w.A0D(this.A01);
                    long jA0x4 = this.A02.A0x();
                    synchronized (a5v) {
                        Long lA013 = A5v.A01(a5v);
                        if (lA013 != null && jA0x4 == lA013.longValue()) {
                            a5v.A06 = false;
                        }
                        return;
                    }
                }
                throw C18P.A0c(str);
            default:
                throw C18P.A0c(str);
        }
    }
}
