package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import java.util.Map;

/* renamed from: X.9MJ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9MJ extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public C29X A02;
    public InterfaceC164647mX A03;
    public Photo A04;
    public InterfaceC147926v3 A05;
    public C0K4 A06;
    public C0K4 A07;
    public boolean A08;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C29X c29x = this.A02;
        FbUserSession fbUserSession = this.A01;
        Photo photo = this.A04;
        int i = this.A00;
        Map mapAyZ = this.A05.AyZ(fbUserSession, this.A03, photo);
        String strA08 = AbstractC480029j.A08(new C479229a(c479229a.A06), 2132035631);
        InterfaceC84623wX interfaceC84623wX = InterfaceC84623wX.A05;
        C24750yX.A0D(interfaceC84623wX);
        boolean z = this.A08;
        ContextChain contextChain = new ContextChain((ContextChain) null, MDo.__redex_internal_original_name, "SingleImageReplySummaryComponent");
        C0K4 c0k4 = this.A06;
        InterfaceC22189AhI interfaceC22189AhI = c0k4 != null ? (InterfaceC22189AhI) c0k4.getValue() : null;
        C0K4 c0k42 = this.A07;
        return new C1728385h(fbUserSession, contextChain, interfaceC84623wX, null, null, null, c29x, C6BA.A01, null, null, AbstractC148466w3.A00, new C148026vD(), C2ZY.A05, photo, interfaceC22189AhI, null, c0k42 != null ? (C1727985d) c0k42.getValue() : null, null, AnonymousClass277.RIGHT, null, null, strA08, null, null, null, null, null, mapAyZ, null, null, null, -1, i, false, z, false, false, false, false, true, false, true);
    }
}
