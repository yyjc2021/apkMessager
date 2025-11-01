package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.NLb */
/* loaded from: classes9.dex */
public final class C48697NLb {
    public static final C48229MwU A0M = new C48229MwU();
    public C58472je A00;
    public ImmutableList A01;
    public Boolean A02;
    public Boolean A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public String A0I;
    public String A0J;
    public List A0K;
    public final C273418w A0L = C273518x.A00(82092);
    public String A08 = "";

    public C48697NLb(String str, String str2) {
        this.A05 = str;
        this.A0F = str2;
    }

    public final C58472je A00(FbUserSession fbUserSession, InterfaceC17960lN interfaceC17960lN) {
        C24750yX.A0I(fbUserSession, interfaceC17960lN);
        C58472je c58472jeA0H = AbstractC22352AkD.A0H(73);
        String str = this.A0G;
        if (str != null) {
            c58472jeA0H.A0A(AbstractC22351AkC.A00(28), str);
        }
        String str2 = this.A09;
        if (str2 != null) {
            C58472je c58472jeA0H2 = AbstractC22352AkD.A0H(72);
            c58472jeA0H2.A0A("type", "GROUP");
            c58472jeA0H2.A0A("id", str2);
            c58472jeA0H.A06(c58472jeA0H2, "constraint");
        }
        String str3 = this.A0H;
        if (str3 != null) {
            C58472je c58472jeA0H3 = AbstractC22352AkD.A0H(72);
            c58472jeA0H3.A0A("type", "TAG");
            c58472jeA0H3.A0A("id", str3);
            c58472jeA0H.A06(c58472jeA0H3, "constraint");
        }
        C58472je c58472jeA0H4 = this.A00;
        if (c58472jeA0H4 != null) {
            c58472jeA0H.A06(c58472jeA0H4, "category_params");
        } else {
            String str4 = this.A07;
            if (str4 != null) {
                c58472jeA0H4 = AbstractC22352AkD.A0H(2);
                String strValueOf = String.valueOf(str4);
                C24750yX.A0G(strValueOf, 0);
                c58472jeA0H4.A0A("category_type", strValueOf);
                c58472jeA0H.A06(c58472jeA0H4, "category_params");
            }
        }
        Boolean bool = this.A03;
        if (bool != null) {
            c58472jeA0H.A07("show_artist_banner", bool);
        }
        Boolean bool2 = this.A02;
        if (bool2 != null) {
            c58472jeA0H.A07("exclude_original_audio", bool2);
        }
        String str5 = this.A0C;
        if (str5 != null) {
            c58472jeA0H.A0A(C18M.A00(510), str5);
        }
        String str6 = this.A0E;
        if (str6 != null) {
            c58472jeA0H.A0A("order_by", str6);
        }
        String str7 = this.A04;
        if (str7 != null) {
            C58472je c58472jeA0H5 = AbstractC22352AkD.A0H(72);
            c58472jeA0H5.A0A("type", "ARTIST");
            c58472jeA0H5.A0A("id", str7);
            c58472jeA0H.A06(c58472jeA0H5, "constraint");
            c58472jeA0H.A09("event_time", Integer.valueOf((int) AbstractC93734aB.A07(interfaceC17960lN.now())));
        }
        List list = this.A0K;
        if (list != null) {
            c58472jeA0H.A0B("client_containers", list);
        }
        String str8 = this.A0F;
        if (str8 != null) {
            c58472jeA0H.A0A("product", str8);
        }
        ImmutableList immutableList = this.A01;
        if (immutableList != null && !immutableList.isEmpty() && this.A0A != null) {
            C0M4 c0m4 = this.A0L.A00;
            if (C18N.A1X(C1CO.A09(c0m4), 36318891995249354L)) {
                C58472je c58472jeA0H6 = AbstractC22352AkD.A0H(3);
                c58472jeA0H6.A0A("image_id_str", this.A0A);
                C53880Qhr c53880Qhr = C53880Qhr.A00;
                String strBGE = ((MobileConfigUnsafeContext) C1CO.A03()).BGE(72903767020208416L, "embed,xray");
                c58472jeA0H6.A0B("image_features", c53880Qhr.A01(immutableList, C53880Qhr.A00(strBGE != null ? strBGE : "embed,xray")));
                C58472je c58472jeA0H7 = AbstractC22352AkD.A0H(4);
                c58472jeA0H7.A07("include_contextual_music_recs", C18P.A0b(C1CO.A09(c0m4), 36318891995183817L));
                c58472jeA0H7.A0B("contextual_rec_image_info", ImmutableList.m411of((Object) c58472jeA0H6));
                c58472jeA0H.A06(c58472jeA0H7, "contextual_recs_visual_context");
            }
        }
        String str9 = this.A0D;
        if (str9 != null) {
            c58472jeA0H.A0A("oncall", str9);
        }
        return c58472jeA0H;
    }

    public C48697NLb() {
    }
}
