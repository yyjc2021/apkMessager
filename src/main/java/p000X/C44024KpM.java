package p000X;

import android.graphics.PointF;
import kotlin.jvm.functions.Function2;

/* renamed from: X.KpM, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C44024KpM extends C0RQ implements Function2 {
    public static final C44024KpM A00 = new C44024KpM();

    public C44024KpM() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        HTF htf = (HTF) obj;
        C03R c03r = (C03R) obj2;
        C24750yX.A0I(htf, c03r);
        htf.A01((InterfaceC84623wX) c03r.first);
        htf.A00 = (PointF) c03r.second;
        return htf;
    }
}
