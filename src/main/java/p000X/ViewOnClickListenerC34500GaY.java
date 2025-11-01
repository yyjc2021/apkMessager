package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.GaY, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class ViewOnClickListenerC34500GaY implements View.OnClickListener {
    public final /* synthetic */ double A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C02P A02;
    public final /* synthetic */ HMQ A03;
    public final /* synthetic */ C41681s6 A04;
    public final /* synthetic */ G9Y A05;
    public final /* synthetic */ C2Pl A06;
    public final /* synthetic */ InterfaceC36408HRi A07;
    public final /* synthetic */ EKN A08;
    public final /* synthetic */ String A09;
    public final /* synthetic */ String A0A;
    public final /* synthetic */ String A0B;
    public final /* synthetic */ String A0C;
    public final /* synthetic */ String A0D;
    public final /* synthetic */ String A0E;
    public final /* synthetic */ boolean A0F;

    public ViewOnClickListenerC34500GaY(FbUserSession fbUserSession, C02P c02p, HMQ hmq, C41681s6 c41681s6, G9Y g9y, C2Pl c2Pl, InterfaceC36408HRi interfaceC36408HRi, EKN ekn, String str, String str2, String str3, String str4, String str5, String str6, double d, boolean z) {
        this.A05 = g9y;
        this.A01 = fbUserSession;
        this.A09 = str;
        this.A0E = str2;
        this.A07 = interfaceC36408HRi;
        this.A0B = str3;
        this.A08 = ekn;
        this.A04 = c41681s6;
        this.A02 = c02p;
        this.A0A = str4;
        this.A0C = str5;
        this.A0D = str6;
        this.A00 = d;
        this.A0F = z;
        this.A03 = hmq;
        this.A06 = c2Pl;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iA05 = C0DX.A05(-933433873);
        G9Y g9y = this.A05;
        FbUserSession fbUserSession = this.A01;
        String str = this.A09;
        g9y.A00(fbUserSession, "name_sticker", str);
        String str2 = this.A0E;
        InterfaceC36408HRi interfaceC36408HRi = this.A07;
        EIM eimAyG = interfaceC36408HRi.AyG();
        String str3 = eimAyG != null ? eimAyG.A05 : null;
        String strAaJ = interfaceC36408HRi.AaJ();
        String strValueOf = String.valueOf(SXW.A02);
        String strValueOf2 = String.valueOf(Pi9.A03);
        String str4 = this.A0B;
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "mention_sticker_tap");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("client_viewer_session_id", str2);
            c62112rgA0A.A7f("viewer_session_id", str2);
            c62112rgA0A.A7f("media_id", str3);
            c62112rgA0A.A7f("post_source", strValueOf2);
            c62112rgA0A.A7f("story_owner_type", strValueOf);
            ECH.A1G(c62112rgA0A, "story_owner", strAaJ, str);
            c62112rgA0A.A7f("target_id", str4);
            c62112rgA0A.A7f("pigeon_reserved_keyword_module", "snacks_actions");
            c62112rgA0A.Beo();
        }
        EKN ekn = this.A08;
        ekn.A00(true);
        C41681s6 c41681s6 = this.A04;
        C02P c02p = this.A02;
        String strA0P = this.A0A;
        String strA0P2 = this.A0C;
        String str5 = this.A0D;
        if (c02p != C02P.A0Q) {
            if (strA0P2 == null || strA0P2.length() == 0) {
                strA0P2 = c41681s6.A0P(2132028994);
                C24750yX.A0F(strA0P2);
            }
            strA0P = strA0P2;
        } else if ("PAGE".equals(str5)) {
            strA0P = c41681s6.A0P(2132028993);
            C24750yX.A0F(strA0P);
        } else if (strA0P == null) {
            strA0P = "";
        }
        C24750yX.A0F(view);
        C32059EyJ.A06(view, fbUserSession, null, new C34840GgH(ekn, 5), this.A03, c41681s6, this.A06, strA0P, null, this.A00, this.A0F);
        C0DX.A0B(-148928860, iA05);
    }
}
