package p000X;

import java.io.Serializable;
import java.util.Arrays;

/* loaded from: classes7.dex */
public final class H3M implements InterfaceC36431HSl, Serializable, Cloneable {
    public String ad_id;
    public String ad_picture_url;
    public String ad_subtitle;
    public String ad_thread_start_id;
    public String ad_title;
    public C35779H1v additional_cta;
    public EnumC32569FPt bad_ad_warning_status;
    public Boolean should_show_banner_for_page;
    public Boolean should_show_banner_for_user;
    public C35827H3r threadKey;
    public Boolean valid;
    public static final C58942lE A09 = ECF.A0z("threadKey", (byte) 12, 1);
    public static final C58942lE A05 = ECF.A0z("ad_title", (byte) 11, 2);
    public static final C58942lE A03 = ECK.A0w("ad_subtitle", (byte) 11);
    public static final C58942lE A02 = ECH.A0X("ad_picture_url", (byte) 11);
    public static final C58942lE A01 = ECH.A0Y("ad_id", (byte) 11);
    public static final C58942lE A0A = ECH.A0Z("valid", (byte) 2);
    public static final C58942lE A07 = ECH.A0a("should_show_banner_for_page", (byte) 2);
    public static final C58942lE A06 = new C58942lE("bad_ad_warning_status", (byte) 8, 8);
    public static final C58942lE A08 = ECH.A0b("should_show_banner_for_user", (byte) 2);
    public static final C58942lE A04 = ECF.A0z("ad_thread_start_id", (byte) 11, 10);
    public static final C58942lE A00 = ECF.A0z("additional_cta", (byte) 12, 11);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.threadKey == null) {
            throw FEj.A00(this);
        }
        if (this.valid == null) {
            throw FEj.A02(this, "Required field 'valid' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.threadKey != null) {
            abstractC30253EFc.A0y(A09);
            this.threadKey.DM3(abstractC30253EFc);
        }
        if (this.ad_title != null) {
            abstractC30253EFc.A0y(A05);
            abstractC30253EFc.A12(this.ad_title);
        }
        if (this.ad_subtitle != null) {
            abstractC30253EFc.A0y(A03);
            abstractC30253EFc.A12(this.ad_subtitle);
        }
        if (this.ad_picture_url != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.ad_picture_url);
        }
        if (this.ad_id != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.ad_id);
        }
        if (this.valid != null) {
            abstractC30253EFc.A0y(A0A);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.valid);
        }
        if (this.should_show_banner_for_page != null) {
            abstractC30253EFc.A0y(A07);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.should_show_banner_for_page);
        }
        if (this.bad_ad_warning_status != null) {
            abstractC30253EFc.A0y(A06);
            EnumC32569FPt enumC32569FPt = this.bad_ad_warning_status;
            abstractC30253EFc.A0w(enumC32569FPt == null ? 0 : enumC32569FPt.value);
        }
        if (this.should_show_banner_for_user != null) {
            abstractC30253EFc.A0y(A08);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.should_show_banner_for_user);
        }
        if (this.ad_thread_start_id != null) {
            abstractC30253EFc.A0y(A04);
            abstractC30253EFc.A12(this.ad_thread_start_id);
        }
        if (this.additional_cta != null) {
            abstractC30253EFc.A0y(A00);
            this.additional_cta.DM3(abstractC30253EFc);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H3M) {
                    H3M h3m = (H3M) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = h3m.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        String str = this.ad_title;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = h3m.ad_title;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            String str3 = this.ad_subtitle;
                            boolean zA1S3 = AnonymousClass001.A1S(str3);
                            String str4 = h3m.ad_subtitle;
                            if (GTE.A0D(str3, str4, zA1S3, AnonymousClass001.A1S(str4))) {
                                String str5 = this.ad_picture_url;
                                boolean zA1S4 = AnonymousClass001.A1S(str5);
                                String str6 = h3m.ad_picture_url;
                                if (GTE.A0D(str5, str6, zA1S4, AnonymousClass001.A1S(str6))) {
                                    String str7 = this.ad_id;
                                    boolean zA1S5 = AnonymousClass001.A1S(str7);
                                    String str8 = h3m.ad_id;
                                    if (GTE.A0D(str7, str8, zA1S5, AnonymousClass001.A1S(str8))) {
                                        Boolean bool = this.valid;
                                        boolean zA1S6 = AnonymousClass001.A1S(bool);
                                        Boolean bool2 = h3m.valid;
                                        if (GTE.A07(bool, bool2, zA1S6, AnonymousClass001.A1S(bool2))) {
                                            Boolean bool3 = this.should_show_banner_for_page;
                                            boolean zA1S7 = AnonymousClass001.A1S(bool3);
                                            Boolean bool4 = h3m.should_show_banner_for_page;
                                            if (GTE.A07(bool3, bool4, zA1S7, AnonymousClass001.A1S(bool4))) {
                                                EnumC32569FPt enumC32569FPt = this.bad_ad_warning_status;
                                                boolean zA1S8 = AnonymousClass001.A1S(enumC32569FPt);
                                                EnumC32569FPt enumC32569FPt2 = h3m.bad_ad_warning_status;
                                                if (GTE.A06(enumC32569FPt, enumC32569FPt2, zA1S8, AnonymousClass001.A1S(enumC32569FPt2))) {
                                                    Boolean bool5 = this.should_show_banner_for_user;
                                                    boolean zA1S9 = AnonymousClass001.A1S(bool5);
                                                    Boolean bool6 = h3m.should_show_banner_for_user;
                                                    if (GTE.A07(bool5, bool6, zA1S9, AnonymousClass001.A1S(bool6))) {
                                                        String str9 = this.ad_thread_start_id;
                                                        boolean zA1S10 = AnonymousClass001.A1S(str9);
                                                        String str10 = h3m.ad_thread_start_id;
                                                        if (GTE.A0D(str9, str10, zA1S10, AnonymousClass001.A1S(str10))) {
                                                            C35779H1v c35779H1v = this.additional_cta;
                                                            boolean zA1S11 = AnonymousClass001.A1S(c35779H1v);
                                                            C35779H1v c35779H1v2 = h3m.additional_cta;
                                                            if (!GTE.A05(c35779H1v, c35779H1v2, zA1S11, AnonymousClass001.A1S(c35779H1v2))) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.deepHashCode(new Object[]{this.threadKey, this.ad_title, this.ad_subtitle, this.ad_picture_url, this.ad_id, this.valid, this.should_show_banner_for_page, this.bad_ad_warning_status, this.should_show_banner_for_user, this.ad_thread_start_id, this.additional_cta});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
