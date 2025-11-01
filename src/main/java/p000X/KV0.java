package p000X;

import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import java.util.Collections;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KV0 implements Runnable {
    public static final String __redex_internal_original_name = "NTModelMutationAction$1";
    public final /* synthetic */ C38883Ibp A00;
    public final /* synthetic */ C118825ig A01;

    public KV0(C38883Ibp c38883Ibp, C118825ig c118825ig) {
        this.A00 = c38883Ibp;
        this.A01 = c118825ig;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0197  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        List listAeZ;
        String str;
        C118825ig c118825ig;
        Integer num;
        HYP hypA04;
        C36941Hfr c36941Hfr;
        int i;
        JWX jwx;
        C42613KEi c42613KEi;
        JWX jwx2;
        List listAeZ2;
        String str2;
        C118825ig c118825ig2;
        Integer num2;
        JWX jwx3;
        boolean z;
        C118825ig c118825ig3;
        AbstractC36708Hbw abstractC36708HbwA0x;
        boolean z2;
        C38883Ibp c38883Ibp = this.A00;
        L02 l02 = c38883Ibp.A00;
        int iBGX = l02.BGX();
        if (iBGX != 34) {
            if (iBGX == 41) {
                C118825ig c118825ig4 = this.A01;
                AbstractC36708Hbw abstractC36708HbwA0x2 = AbstractC36435HSq.A0x(c118825ig4);
                listAeZ2 = l02.AeZ(32);
                str2 = c38883Ibp.A02;
                boolean z3 = abstractC36708HbwA0x2 instanceof C36709Hbx;
                JQL jqlA01 = abstractC36708HbwA0x2.A01(c118825ig4, str2, c38883Ibp.A01);
                if (z3) {
                    if (jqlA01 != null) {
                        HYP hypA042 = HYL.A04(jqlA01.A01);
                        abstractC36708HbwA0x2.A07(hypA042, "nt_action_insert_templates_after");
                        AbstractC36910HfK.A03(hypA042, str2, listAeZ2);
                        return;
                    }
                    return;
                }
                if (jqlA01 == null) {
                    return;
                }
                c118825ig2 = jqlA01.A01;
                AbstractC36436HSr.A1T(c118825ig2);
                abstractC36708HbwA0x2.A07(AbstractC42032JuC.A02(c118825ig2), "nt_action_insert_after");
                JWX jwx4 = AbstractC42032JuC.A02(c118825ig2).A04;
                num2 = C0RG.A0C;
                jwx3 = jwx4;
            } else if (iBGX != 42) {
                switch (iBGX) {
                    case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                        C118825ig c118825ig5 = this.A01;
                        AbstractC36708Hbw abstractC36708HbwA0x3 = AbstractC36435HSq.A0x(c118825ig5);
                        listAeZ = l02.AeZ(32);
                        str = c38883Ibp.A02;
                        boolean z4 = abstractC36708HbwA0x3 instanceof C36709Hbx;
                        JQL jqlA012 = abstractC36708HbwA0x3.A01(c118825ig5, str, c38883Ibp.A01);
                        if (z4) {
                            if (jqlA012 != null) {
                                hypA04 = HYL.A04(jqlA012.A01);
                                abstractC36708HbwA0x3.A07(hypA04, "nt_action_prepend_children");
                                c36941Hfr = new C36941Hfr(str);
                                i = 0;
                                hypA04.A0E(c36941Hfr, new C39377Iny(listAeZ, i));
                                return;
                            }
                            return;
                        }
                        if (jqlA012 != null) {
                            c118825ig = jqlA012.A01;
                            AbstractC36436HSr.A1T(c118825ig);
                            abstractC36708HbwA0x3.A07(AbstractC42032JuC.A02(c118825ig), "nt_action_prepend_children");
                            JWX jwx5 = AbstractC42032JuC.A02(c118825ig).A04;
                            num = C0RG.A01;
                            jwx2 = jwx5;
                            c42613KEi = new C42613KEi(c118825ig, num, str, listAeZ);
                            jwx = jwx2;
                            break;
                        } else {
                            return;
                        }
                    case 49:
                        c118825ig3 = this.A01;
                        abstractC36708HbwA0x = AbstractC36435HSq.A0x(c118825ig3);
                        listAeZ2 = Collections.emptyList();
                        str2 = c38883Ibp.A02;
                        z2 = abstractC36708HbwA0x instanceof C36709Hbx;
                        JQL jqlA013 = abstractC36708HbwA0x.A01(c118825ig3, str2, c38883Ibp.A01);
                        if (!z2) {
                            if (jqlA013 != null) {
                                HYP hypA043 = HYL.A04(jqlA013.A01);
                                abstractC36708HbwA0x.A07(hypA043, "nt_action_replace_templates");
                                AbstractC36910HfK.A05(hypA043, str2, listAeZ2);
                                return;
                            }
                            return;
                        }
                        if (jqlA013 != null) {
                            c118825ig2 = jqlA013.A01;
                            AbstractC36436HSr.A1T(c118825ig2);
                            abstractC36708HbwA0x.A07(AbstractC42032JuC.A02(c118825ig2), listAeZ2.isEmpty() ? "nt_action_remove" : "nt_action_replace");
                            JWX jwx6 = AbstractC42032JuC.A02(c118825ig2).A04;
                            num2 = C0RG.A0Y;
                            jwx3 = jwx6;
                            break;
                        } else {
                            return;
                        }
                    case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                        c118825ig3 = this.A01;
                        abstractC36708HbwA0x = AbstractC36435HSq.A0x(c118825ig3);
                        listAeZ2 = l02.AeZ(32);
                        str2 = c38883Ibp.A02;
                        z2 = abstractC36708HbwA0x instanceof C36709Hbx;
                        JQL jqlA0132 = abstractC36708HbwA0x.A01(c118825ig3, str2, c38883Ibp.A01);
                        if (!z2) {
                        }
                        break;
                    default:
                        return;
                }
            } else {
                C118825ig c118825ig6 = this.A01;
                AbstractC36708Hbw abstractC36708HbwA0x4 = AbstractC36435HSq.A0x(c118825ig6);
                listAeZ2 = l02.AeZ(32);
                str2 = c38883Ibp.A02;
                boolean z5 = abstractC36708HbwA0x4 instanceof C36709Hbx;
                JQL jqlA014 = abstractC36708HbwA0x4.A01(c118825ig6, str2, c38883Ibp.A01);
                if (z5) {
                    if (jqlA014 != null) {
                        HYP hypA044 = HYL.A04(jqlA014.A01);
                        abstractC36708HbwA0x4.A07(hypA044, "nt_action_insert_templates_before");
                        AbstractC36910HfK.A04(hypA044, str2, listAeZ2);
                        return;
                    }
                    return;
                }
                if (jqlA014 == null) {
                    return;
                }
                c118825ig2 = jqlA014.A01;
                AbstractC36436HSr.A1T(c118825ig2);
                abstractC36708HbwA0x4.A07(AbstractC42032JuC.A02(c118825ig2), "nt_action_insert_before");
                JWX jwx7 = AbstractC42032JuC.A02(c118825ig2).A04;
                num2 = C0RG.A0N;
                jwx3 = jwx7;
            }
            C42612KEh c42612KEh = new C42612KEh();
            if (num2 == C0RG.A0C || num2 == C0RG.A0N) {
                z = true;
                C42033JuD.A08(z);
                c42612KEh.A01 = num2;
                c42612KEh.A02 = str2;
                c42612KEh.A00 = c118825ig2;
                c42612KEh.A03 = listAeZ2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c42613KEi = c42612KEh;
                jwx = jwx3;
            } else {
                z = false;
                if (num2 == C0RG.A0Y) {
                }
                C42033JuD.A08(z);
                c42612KEh.A01 = num2;
                c42612KEh.A02 = str2;
                c42612KEh.A00 = c118825ig2;
                c42612KEh.A03 = listAeZ2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c42613KEi = c42612KEh;
                jwx = jwx3;
            }
        } else {
            C118825ig c118825ig7 = this.A01;
            AbstractC36708Hbw abstractC36708HbwA0x5 = AbstractC36435HSq.A0x(c118825ig7);
            listAeZ = l02.AeZ(32);
            str = c38883Ibp.A02;
            boolean z6 = abstractC36708HbwA0x5 instanceof C36709Hbx;
            JQL jqlA015 = abstractC36708HbwA0x5.A01(c118825ig7, str, c38883Ibp.A01);
            if (z6) {
                if (jqlA015 != null) {
                    hypA04 = HYL.A04(jqlA015.A01);
                    abstractC36708HbwA0x5.A07(hypA04, "nt_action_append_children");
                    c36941Hfr = new C36941Hfr(str);
                    i = 1;
                    hypA04.A0E(c36941Hfr, new C39377Iny(listAeZ, i));
                    return;
                }
                return;
            }
            if (jqlA015 == null) {
                return;
            }
            c118825ig = jqlA015.A01;
            AbstractC36436HSr.A1T(c118825ig);
            abstractC36708HbwA0x5.A07(AbstractC42032JuC.A02(c118825ig), "nt_action_append_children");
            KK2 kk2A02 = AbstractC42032JuC.A02(c118825ig);
            if (str == null) {
                throw AnonymousClass001.A0q("Only implemented in LtRModelMutator.");
            }
            JWX jwx8 = kk2A02.A04;
            num = C0RG.A00;
            jwx2 = jwx8;
            c42613KEi = new C42613KEi(c118825ig, num, str, listAeZ);
            jwx = jwx2;
        }
        jwx.A00(c42613KEi);
    }
}
