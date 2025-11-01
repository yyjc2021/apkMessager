package p000X;

import com.facebook.common.network.FbNetworkManager;
import com.facebook.http.protocol.ApiErrorResult;
import com.facebook.tigon.TigonError;
import com.facebook.tigon.TigonErrorException;
import redex.C$StoreFenceHelper;

/* renamed from: X.3LB */
/* loaded from: classes2.dex */
public final class C3LB {
    public C77713jH A00;
    public FbNetworkManager A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public C0M4 A09;
    public C0M4 A0A;
    public C0M4 A0B;
    public InterfaceC76673fl A0C;
    public HRD A0D;
    public GB2 A0E;

    public static int A00(Exception exc) {
        ApiErrorResult apiErrorResultAnZ;
        Throwable cause = exc.getCause();
        if (cause instanceof TigonErrorException) {
            TigonError tigonError = ((TigonErrorException) cause).tigonError;
            if (tigonError != null) {
                return tigonError.category.value;
            }
            return -1;
        }
        if (!(cause instanceof C79183m8) || (apiErrorResultAnZ = ((C79183m8) cause).AnZ()) == null) {
            return -1;
        }
        return apiErrorResultAnZ.A00();
    }

    public static final C3LB A01(C45U c45u) {
        C3LB c3lb = new C3LB();
        c3lb.A05 = new C271918d((InterfaceC76673fl) null, 99522);
        c3lb.A06 = new C271918d((InterfaceC76673fl) null, 100907);
        c3lb.A07 = new C271918d((InterfaceC76673fl) null, 100224);
        c3lb.A0E = (GB2) C272118f.A01(100908);
        c3lb.A04 = C271818c.A00(16661);
        c3lb.A0B = C271818c.A00(65723);
        c3lb.A02 = C271818c.A00(99902);
        c3lb.A09 = C271818c.A00(99900);
        c3lb.A0A = C271818c.A00(99901);
        c3lb.A08 = C271818c.A00(98367);
        c3lb.A01 = (FbNetworkManager) C272118f.A01(65824);
        c3lb.A03 = C271818c.A00(131160);
        c3lb.A00 = (C77713jH) C272118f.A01(32774);
        c3lb.A0D = new Gn2(c3lb);
        c3lb.A0C = c45u.BBz();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3lb;
    }
}
