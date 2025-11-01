package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbavatar.config.AvatarConfigRepository;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.Set;

/* renamed from: X.JaI, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40988JaI {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public String A04;
    public Set A05;

    private final String A00() {
        Integer num;
        C141366jS c141366jS = ((AvatarConfigRepository) C273418w.A0D(this.A01)).A00;
        if (c141366jS == null || (num = c141366jS.A03) == null) {
            return null;
        }
        return num == C0RG.A01 ? "2" : ConstantsKt.CAMERA_ID_BACK;
    }

    public final String A01() {
        String str = this.A04;
        if (str != null) {
            return str;
        }
        C24750yX.A0O("sessionId");
        throw C0RU.createAndThrow();
    }

    public final void A02(EnumC39761IuU enumC39761IuU, C22641Ap3 c22641Ap3, int i, long j, boolean z, boolean z2) {
        C62112rg c62112rgA0A;
        C24750yX.A0G(c22641Ap3, 0);
        C40208J4w c40208J4w = c22641Ap3.A04.A00;
        if (c40208J4w != null) {
            Integer num = z ? C0RG.A00 : C0RG.A01;
            if (z2) {
                C40973Ja3 c40973Ja3 = (C40973Ja3) C273418w.A0D(this.A03);
                FbUserSession fbUserSession = this.A00;
                Integer num2 = C0RG.A00;
                String strA01 = A01();
                int i2 = c40208J4w.A00;
                int i3 = c40208J4w.A01;
                C46118Lqn c46118Lqn = c22641Ap3.A05;
                Long lA0g = AbstractC18180ln.A0g(c46118Lqn.A02);
                if (lA0g == null) {
                    return;
                }
                int i4 = c40208J4w.A03;
                Integer num3 = C0RG.A01;
                int i5 = c40208J4w.A02;
                String str = c46118Lqn.A03;
                boolean z3 = c22641Ap3.A00 > 1;
                boolean z4 = c22641Ap3.A09;
                Boolean boolValueOf = Boolean.valueOf(z3);
                C24750yX.A0G(fbUserSession, 0);
                AbstractC22360AkL.A1N(num2, num);
                C24750yX.A0G(num3, 13);
                c62112rgA0A = C18O.A0A(C273418w.A03(c40973Ja3.A00), C18M.A00(987));
                C37660HuZ c37660HuZ = new C37660HuZ();
                c37660HuZ.A06("sticker_template_id", lA0g);
                AbstractC42029Ju9.A06(c37660HuZ, num, i, i3);
                AbstractC36441HSw.A0V(c37660HuZ, i2, i4);
                AbstractC42029Ju9.A04(c37660HuZ, enumC39761IuU);
                c37660HuZ.A07("sticker_usage_type", num3.intValue() != 1 ? "story" : "message_thread");
                c37660HuZ.A06("sticker_usage_id", Long.valueOf(j));
                AbstractC36439HSu.A1J(c37660HuZ, "", str, i5);
                c37660HuZ.A07("sticker_usage_id_extra", null);
                c37660HuZ.A03("is_social_sticker", boolValueOf);
                AbstractC36437HSs.A1N(c37660HuZ, z4);
                if (!c62112rgA0A.isSampled()) {
                    return;
                } else {
                    AbstractC42029Ju9.A03(c37660HuZ, c62112rgA0A, num2, strA01);
                }
            } else {
                C273418w.A0G(this.A02);
                FbUserSession fbUserSession2 = this.A00;
                Integer num4 = C0RG.A0C;
                String strA012 = A01();
                int i6 = c40208J4w.A00;
                int i7 = c40208J4w.A02;
                boolean z5 = c22641Ap3.A00 > 1;
                boolean zA1W = C18O.A1W(c22641Ap3.A06.A0A, EnumC143496nE.AVATAR_AI_GENERATED);
                boolean z6 = c22641Ap3.A09;
                String strA00 = A00();
                C141366jS c141366jS = ((AvatarConfigRepository) C273418w.A0D(this.A01)).A00;
                String strA0r = c141366jS != null ? AbstractC165617oR.A0r(c141366jS.A02) : null;
                C24750yX.A0G(fbUserSession2, 0);
                C18O.A1M(num4, 2, num);
                C1BN.A0A();
                if (!C18N.A1X(C1CO.A08(), 36319798233743025L)) {
                    return;
                }
                c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(990));
                C37663Huc c37663Huc = new C37663Huc();
                Long lA00 = AbstractC42029Ju9.A00(c37663Huc, num4, strA012, i7);
                c37663Huc.A06("avatar_results_size", lA00);
                AbstractC42029Ju9.A04(c37663Huc, enumC39761IuU);
                AbstractC42029Ju9.A09(c37663Huc, num, true, z5, zA1W);
                AbstractC36437HSs.A1N(c37663Huc, z6);
                c37663Huc.A06("page_number", C18N.A0l(i6));
                c37663Huc.A06("result_size", lA00);
                C1BN.A0A();
                AbstractC36438HSt.A1H(c37663Huc, strA00, strA0r, C18N.A1X(C1CO.A08(), 36319798233808562L) ? 1 : 0);
                if (!c62112rgA0A.isSampled()) {
                    return;
                } else {
                    c62112rgA0A.A7h(c37663Huc, "event_data");
                }
            }
            c62112rgA0A.Beo();
        }
    }

    public final synchronized void A03(C22641Ap3 c22641Ap3, int i, boolean z, boolean z2) {
        C24750yX.A0G(c22641Ap3, 0);
        C40208J4w c40208J4w = c22641Ap3.A04.A00;
        if (c40208J4w != null) {
            Set set = this.A05;
            String str = c22641Ap3.A07;
            if (!set.contains(str)) {
                set.add(str);
                Integer num = z ? C0RG.A00 : C0RG.A01;
                if (z2) {
                    C40973Ja3 c40973Ja3 = (C40973Ja3) C273418w.A0D(this.A03);
                    FbUserSession fbUserSession = this.A00;
                    Integer num2 = C0RG.A00;
                    String strA01 = A01();
                    int i2 = c40208J4w.A00;
                    int i3 = c40208J4w.A01;
                    int i4 = c40208J4w.A02;
                    C46118Lqn c46118Lqn = c22641Ap3.A05;
                    Long lA0g = AbstractC18180ln.A0g(c46118Lqn.A02);
                    if (lA0g != null) {
                        c40973Ja3.A00(fbUserSession, EnumC39761IuU.A02, EnumC39821IvS.A04, Boolean.valueOf(c22641Ap3.A00 > 1), num2, num, C0RG.A01, strA01, c46118Lqn.A03, str, i2, i, i3, i4, c40208J4w.A03, lA0g.longValue(), c22641Ap3.A09);
                    }
                } else {
                    C273418w.A0G(this.A02);
                    FbUserSession fbUserSession2 = this.A00;
                    Integer num3 = C0RG.A0C;
                    String strA012 = A01();
                    int i5 = c40208J4w.A00;
                    int i6 = c40208J4w.A02;
                    long j = i;
                    boolean z3 = c22641Ap3.A00 > 1;
                    boolean zA1W = C18O.A1W(c22641Ap3.A06.A0A, EnumC143496nE.AVATAR_AI_GENERATED);
                    boolean z4 = c22641Ap3.A09;
                    Long lA0g2 = AbstractC18180ln.A0g(c22641Ap3.A08);
                    long jLongValue = lA0g2 != null ? lA0g2.longValue() : -1L;
                    String str2 = c22641Ap3.A05.A03;
                    String strA00 = A00();
                    C141366jS c141366jS = ((AvatarConfigRepository) C273418w.A0D(this.A01)).A00;
                    String strA0r = c141366jS != null ? AbstractC165617oR.A0r(c141366jS.A02) : null;
                    C24750yX.A0G(fbUserSession2, 0);
                    C18O.A1L(num3, 1, num);
                    C24750yX.A0G(str2, 11);
                    C1BN.A0A();
                    if (C18N.A1X(C1CO.A08(), 36319798233743025L)) {
                        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(988));
                        C37661Hua c37661Hua = new C37661Hua();
                        Long lA00 = AbstractC42029Ju9.A00(c37661Hua, num3, strA012, i6);
                        c37661Hua.A06("avatar_results_size", lA00);
                        c37661Hua.A07("referrer_surface", "message_thread");
                        c37661Hua.A06("sticker_rank", Long.valueOf(j));
                        AbstractC42029Ju9.A09(c37661Hua, num, true, z3, zA1W);
                        AbstractC36437HSs.A1N(c37661Hua, z4);
                        c37661Hua.A06("page_number", C18N.A0l(i5));
                        c37661Hua.A06("result_size", lA00);
                        c37661Hua.A06("media_template_id", Long.valueOf(jLongValue));
                        c37661Hua.A07("media_template_name", str2);
                        C1BN.A0A();
                        if (C18N.A1X(C1CO.A08(), 36319798233808562L)) {
                            c37661Hua.A07("avatar_style_id", strA00);
                            c37661Hua.A07("avatar_revision_id", strA0r);
                        }
                        if (c62112rgA0A.isSampled()) {
                            c62112rgA0A.A7h(c37661Hua, "event_data");
                            c62112rgA0A.Beo();
                        }
                    }
                }
            }
        }
    }

    public final void A04(boolean z) {
        if (z) {
            C40973Ja3 c40973Ja3 = (C40973Ja3) C273418w.A0D(this.A03);
            String strA01 = A01();
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c40973Ja3.A00), C18M.A00(983));
            C37655HuU c37655HuU = new C37655HuU();
            if (AbstractC36436HSr.A1Y(c37655HuU, c62112rgA0A, "search_query", "")) {
                AbstractC36439HSu.A1I(c37655HuU, c62112rgA0A, strA01);
                c62112rgA0A.Beo();
            }
        }
        this.A04 = C18O.A0e();
    }

    public final void A05(boolean z) {
        if (z) {
            ((C40973Ja3) C273418w.A0D(this.A03)).A02(EnumC39761IuU.A02, EnumC39821IvS.A04, A01());
            return;
        }
        C273418w.A0G(this.A02);
        FbUserSession fbUserSession = this.A00;
        String strA01 = A01();
        EnumC39761IuU enumC39761IuU = EnumC39761IuU.A02;
        String strA00 = A00();
        C141366jS c141366jS = ((AvatarConfigRepository) C273418w.A0D(this.A01)).A00;
        String strA0r = c141366jS != null ? AbstractC165617oR.A0r(c141366jS.A02) : null;
        C24750yX.A0G(fbUserSession, 0);
        C1BN.A0A();
        if (C18N.A1X(C1CO.A08(), 36319798233743025L)) {
            C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(989));
            C37662Hub c37662Hub = new C37662Hub();
            c37662Hub.A07("avatar_session_id", strA01);
            c37662Hub.A07("product", "e2ee_ranking");
            c37662Hub.A06("avatar_results_size", C18O.A0Z());
            AbstractC42029Ju9.A04(c37662Hub, enumC39761IuU);
            C1BN.A0A();
            AbstractC36438HSt.A1H(c37662Hub, strA00, strA0r, C18N.A1X(C1CO.A08(), 36319798233808562L) ? 1 : 0);
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7h(c37662Hub, "event_data");
                c62112rgA0A.Beo();
            }
        }
    }
}
