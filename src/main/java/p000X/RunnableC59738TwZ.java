package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.TwZ */
/* loaded from: classes11.dex */
public final class RunnableC59738TwZ implements Runnable {
    public static final String __redex_internal_original_name = "HeadersRequestProviderImpl$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ OWG A01;
    public final /* synthetic */ C110745Hh A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ String A09;
    public final /* synthetic */ boolean A0A;
    public final /* synthetic */ boolean A0B;
    public final /* synthetic */ boolean A0C;

    public RunnableC59738TwZ(FbUserSession fbUserSession, OWG owg, C110745Hh c110745Hh, String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z, boolean z2, boolean z3) {
        this.A02 = c110745Hh;
        this.A00 = fbUserSession;
        this.A07 = str;
        this.A04 = str2;
        this.A08 = str3;
        this.A01 = owg;
        this.A05 = str4;
        this.A09 = str5;
        this.A0C = z;
        this.A0A = z2;
        this.A0B = z3;
        this.A03 = str6;
        this.A06 = str7;
    }

    @Override // java.lang.Runnable
    public void run() {
        C110745Hh c110745Hh = this.A02;
        FbUserSession fbUserSession = this.A00;
        String str = this.A07;
        String str2 = this.A04;
        String str3 = this.A08;
        C110745Hh.A00(fbUserSession, this.A01, c110745Hh, str, str2, str3, this.A05, this.A09, this.A03, this.A06, this.A0C, this.A0A, this.A0B);
    }
}
