package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.proxygen.TraceFieldType;

/* renamed from: X.GiR, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34973GiR implements HMV {
    public final C273418w A00;
    public final Context A01;
    public final FbUserSession A02;

    public C34973GiR(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A02 = fbUserSession;
        this.A01 = C18N.A0D();
        this.A00 = C273518x.A00(99828);
    }

    @Override // p000X.HMV
    public void DLp(C34075G3l c34075G3l) {
        ELL ellA00 = ((C34129G8g) C273418w.A0D(this.A00)).A00(this.A01);
        GL6 gl6 = (GL6) c34075G3l.A04;
        if (gl6 != null) {
            long j = c34075G3l.A03;
            if (ellA00.A01 != null) {
                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(ellA00.A03), "content_discovery_impression");
                if (c62112rgA0A.isSampled()) {
                    String str = ellA00.A01;
                    if (str == null) {
                        throw AnonymousClass001.A0O();
                    }
                    AbstractC93734aB.A1L(c62112rgA0A, str);
                    C62112rg.A07(c62112rgA0A, "ui_section", ECH.A00(ellA00.A02 ? 1 : 0));
                    ECK.A1R(c62112rgA0A, gl6.A00);
                    FL5 fl5 = gl6.A02;
                    C24750yX.A0C(fl5);
                    C62112rg.A07(c62112rgA0A, "surface", AbstractC34275GFy.A01(fl5));
                    C62112rg.A07(c62112rgA0A, TraceFieldType.ContentType, AbstractC34275GFy.A00(gl6.A01));
                    c62112rgA0A.A6X("dwell_time", Long.valueOf(j));
                    c62112rgA0A.A7f("content_id", gl6.A03);
                    c62112rgA0A.A7f("content_owner_id", gl6.A04);
                    c62112rgA0A.A7f("ranking_request_id", gl6.A05);
                    c62112rgA0A.Beo();
                }
            }
        }
    }
}
