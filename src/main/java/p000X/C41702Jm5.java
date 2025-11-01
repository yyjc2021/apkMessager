package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Jm5 */
/* loaded from: classes8.dex */
public final class C41702Jm5 {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C40651JMt A05;
    public C40903JXg A06;
    public C40653JMv A07;
    public InterfaceC44289KuA A08;
    public InterfaceC44446Kwo A09;
    public InterfaceC44525Ky7 A0A;

    public static final void A00(FbUserSession fbUserSession, C41702Jm5 c41702Jm5, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C42349K4c.A0K(c41702Jm5.A07.A00, C2AA.A01(new KJ7((Function1) C43836Km8.A00, 2), ((C40346JAp) C273418w.A0D(c41702Jm5.A03)).A02(fbUserSession, ((C868442g) C273418w.A0D(c41702Jm5.A04)).A00(fbUserSession), (MediaResource) it.next(), null, false)), true);
        }
    }

    public static final boolean A01(C41702Jm5 c41702Jm5) {
        InterfaceC44525Ky7 interfaceC44525Ky7 = c41702Jm5.A0A;
        return interfaceC44525Ky7.BZO() && !interfaceC44525Ky7.B1E().isEmpty() && C6HV.A00.A08(c41702Jm5.A06.A01());
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A02(boolean z) {
        ThreadKey threadKeyA00;
        boolean z2;
        MediaResource mediaResourceAvY;
        String strName;
        C40903JXg c40903JXg = this.A06;
        if (C6HW.A03(c40903JXg.A01())) {
            C34301GHf c34301GHf = (C34301GHf) C273418w.A0D(this.A02);
            C6HZ c6hzA00 = c40903JXg.A00();
            C48c c48cA0A = C273418w.A0A(c34301GHf.A00);
            C28051Cd c28051Cd = C57782iL.A0L;
            if (c6hzA00 == null || (strName = c6hzA00.name()) == null) {
                strName = "CAMERA";
            }
            c48cA0A.CkF(c28051Cd, strName);
            c48cA0A.commit();
        }
        C40651JMt c40651JMt = this.A05;
        if (z) {
            threadKeyA00 = ((C868442g) C273418w.A0D(this.A04)).A00(this.A01);
        } else {
            C42349K4c c42349K4c = c40903JXg.A00;
            CallerContext callerContext = C42349K4c.A1j;
            threadKeyA00 = c42349K4c.A1D.A0B.A05;
        }
        if (this.A08.BYg()) {
            C40903JXg c40903JXg2 = this.A06;
            z2 = c40903JXg2.A00() == C6HZ.A04 && C6HW.A05(c40903JXg2.A01()) && (mediaResourceAvY = this.A09.AvY()) != null && mediaResourceAvY.A0D != null;
        }
        C42349K4c c42349K4c2 = c40651JMt.A00;
        CallerContext callerContext2 = C42349K4c.A1j;
        C42349K4c.A0K(this.A07.A00, c42349K4c2.A19.A03(c42349K4c2.A06, threadKeyA00, c42349K4c2.A1X, z2), z);
    }
}
