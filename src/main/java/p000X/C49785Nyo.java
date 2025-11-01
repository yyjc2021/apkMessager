package p000X;

import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Nyo, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49785Nyo implements OWw {
    public final /* synthetic */ LT8 A00;
    public final /* synthetic */ MRM A01;
    public final /* synthetic */ MI4 A02;
    public final /* synthetic */ String A03;

    public C49785Nyo(LT8 lt8, MRM mrm, MI4 mi4, String str) {
        this.A00 = lt8;
        this.A03 = str;
        this.A01 = mrm;
        this.A02 = mi4;
    }

    @Override // p000X.OWw
    public void CXz(N2X n2x) {
        InterfaceC50565OYz interfaceC50565OYz;
        N00 n00;
        InterfaceC50565OYz interfaceC50565OYz2;
        LT8 lt8 = this.A00;
        NH0 nh0 = lt8.A0E;
        String str = nh0 != null ? nh0.A0G : null;
        String str2 = n2x.A07;
        if (str2 != null && str != null && str2.equals(str)) {
            String str3 = this.A03;
            if (str3 == null || (interfaceC50565OYz2 = lt8.A0L) == null) {
                return;
            }
            interfaceC50565OYz2.Cmi(str3, "Cannot switch into the current context again.", "SAME_CONTEXT");
            return;
        }
        C41911Jra c41911Jra = (C41911Jra) C273418w.A0D(lt8.A0u);
        if (c41911Jra != null) {
            FbUserSession fbUserSession = lt8.A02;
            if (fbUserSession == null) {
                throw AnonymousClass001.A0O();
            }
            c41911Jra.A03(fbUserSession);
        }
        NH0 nh02 = lt8.A0E;
        if (nh02 != null) {
            MRM mrm = this.A01;
            int iOrdinal = this.A02.effect.ordinal();
            if (iOrdinal == 0) {
                MJ1 mj1 = MJ1.THREAD;
                String str4 = mrm.A00;
                if (TextUtils.isEmpty(str4)) {
                    str4 = mrm.A01;
                }
                n00 = new N00();
                n00.A01 = str4;
                n00.A00(mj1);
            } else if (iOrdinal == 2) {
                n00 = new N00();
            } else if (iOrdinal != 1) {
                throw AnonymousClass001.A0L("Unhandled Play.SourceEffect");
            }
            nh02.A0B = new N36(n00);
        }
        NP2 np2 = lt8.A08;
        if (np2 != null) {
            np2.A0F(this.A02);
        }
        NH0 nh03 = lt8.A0E;
        if (nh03 != null) {
            nh03.A08(n2x.A07);
        }
        NH0 nh04 = lt8.A0E;
        if (nh04 != null) {
            NH0.A01(nh04, n2x);
        }
        String str5 = this.A03;
        if (str5 == null || (interfaceC50565OYz = lt8.A0L) == null) {
            return;
        }
        NQ6 nq6 = lt8.A0F;
        interfaceC50565OYz.CsM(str5, nq6 != null ? nq6.A0E() : null);
    }

    @Override // p000X.OWw
    public void onFailure(Throwable th) {
        InterfaceC50565OYz interfaceC50565OYz;
        String str = this.A03;
        if (str == null || (interfaceC50565OYz = this.A00.A0L) == null) {
            return;
        }
        interfaceC50565OYz.Cmi(str, "Failed to fetch context information", "NETWORK_FAILURE");
    }
}
