package p000X;

import android.os.Build;
import com.facebook.proxygen.TraceFieldType;

/* renamed from: X.5eL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C116845eL {
    public final C0Js A00;
    public final InterfaceC12540aG A01;
    public final C116835eK A02;

    public C116845eL(InterfaceC12540aG interfaceC12540aG, C0Js c0Js, C116835eK c116835eK) {
        C24750yX.A0G(c116835eK, 1);
        C24750yX.A0G(interfaceC12540aG, 2);
        C24750yX.A0G(c0Js, 3);
        this.A02 = c116835eK;
        this.A01 = interfaceC12540aG;
        this.A00 = c0Js;
    }

    public static final void A00(C116845eL c116845eL, String str, long j, boolean z) {
        C62112rg c62112rgA0A = C18O.A0A(c116845eL.A01, "video_license_query");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A5N("license_status", Boolean.valueOf(z));
            c62112rgA0A.A7f(TraceFieldType.VideoId, str);
            c62112rgA0A.A6X("query_duation", Long.valueOf(j));
            c62112rgA0A.A7f(AnonymousClass000.A00(228), Build.DEVICE);
            c62112rgA0A.A7f("model", Build.MODEL);
            c62112rgA0A.A7f("manufacturer", Build.MANUFACTURER);
            c62112rgA0A.Beo();
        }
    }
}
