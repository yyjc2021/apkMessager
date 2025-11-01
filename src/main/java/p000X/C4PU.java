package p000X;

import com.facebook.proxygen.LigerSamplePolicy;
import com.google.common.collect.ImmutableList;
import java.util.LinkedList;
import java.util.List;

/* renamed from: X.4PU, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4PU extends C863940l {
    public static final String __redex_internal_original_name = "FallbackSendAnalyticLogsMethod";

    @Override // p000X.C863940l
    /* renamed from: A00 */
    public C864740u BAG(C4ZX c4zx) {
        C864740u c864740uBAG = super.BAG(c4zx);
        C864640t c864640t = new C864640t();
        c864640t.A0M = true;
        c864640t.A07 = C0RG.A00;
        c864640t.A08 = C864640t.A0a;
        c864640t.A04 = EnumC61472qa.A0D;
        c864640t.A0K = true;
        c864640t.A0D = c864740uBAG.A0H;
        c864640t.A0E = c864740uBAG.A0L;
        c864640t.A0F = c864740uBAG.A0M;
        c864640t.A0G = c864740uBAG.A0N;
        c864640t.A05 = c864740uBAG.A0B;
        C30261Mx c30261Mx = c864740uBAG.A08;
        C1GT.A00(c30261Mx.A00, null, C41D.A00());
        c864640t.A0Z = c30261Mx;
        if (c864740uBAG.A07 != null) {
            throw AnonymousClass001.A0L("Recreating a builder from poolable parameters is not allowed");
        }
        ImmutableList immutableListM410of = c864740uBAG.A0C;
        if (immutableListM410of == null) {
            immutableListM410of = ImmutableList.m410of();
        }
        LinkedList linkedList = new LinkedList();
        AbstractC53412Zr.A0C(immutableListM410of, linkedList);
        c864640t.A0J = linkedList;
        c864640t.A06 = c864740uBAG.A0D;
        List listA00 = c864740uBAG.A00();
        if (listA00 != null) {
            LinkedList linkedList2 = new LinkedList();
            AbstractC53412Zr.A0C(listA00, linkedList2);
            listA00 = linkedList2;
        }
        c864640t.A0I = listA00;
        c864640t.A09 = c864740uBAG.A0G;
        c864640t.A0T = c864740uBAG.A0U;
        c864640t.A0N = c864740uBAG.A0Q;
        c864640t.A0Y = c864740uBAG.A0X;
        c864640t.A0R = c864740uBAG.A0T;
        c864640t.A0H = c864740uBAG.A0O;
        c864640t.A0U = c864740uBAG.A0V;
        c864640t.A0X = c864740uBAG.A0W;
        c864640t.A0O = c864740uBAG.A0R;
        c864640t.A0P = c864740uBAG.A0S;
        c864640t.A0L = c864740uBAG.A00;
        c864640t.A0Q = c864740uBAG.A05;
        c864640t.A0M = c864740uBAG.A0P;
        c864640t.A07 = c864740uBAG.A0E;
        c864640t.A08 = c864740uBAG.A0F;
        c864640t.A00 = c864740uBAG.A06;
        c864640t.A04 = c864740uBAG.A0A;
        c864640t.A0W = c864740uBAG.A04;
        c864640t.A0V = c864740uBAG.A03;
        c864640t.A0C = c864740uBAG.A0K;
        c864640t.A0S = c864740uBAG.A02;
        c864640t.A0X = true;
        c864640t.A0C = "https://graph.fbpigeon.com";
        c864640t.A0D = "sendAnalyticsLogFallback";
        c864640t.A00 = LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT;
        C864640t.A00(c864640t);
        return new C864740u(c864640t);
    }
}
