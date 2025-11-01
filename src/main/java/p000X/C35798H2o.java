package p000X;

import java.io.Serializable;
import java.util.Arrays;

/* renamed from: X.H2o, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35798H2o implements InterfaceC36431HSl, Serializable, Cloneable {
    public String negative_option_text;
    public String positive_option_text;
    public String prompt_description;
    public String prompt_text;
    public String thumbsdown_response;
    public String thumbsup_response;
    public EnumC32542FOs type;
    public static final C58942lE A06 = ECF.A0z("type", (byte) 8, 1);
    public static final C58942lE A03 = ECF.A0z("prompt_text", (byte) 11, 2);
    public static final C58942lE A05 = ECK.A0w("thumbsup_response", (byte) 11);
    public static final C58942lE A04 = ECH.A0X("thumbsdown_response", (byte) 11);
    public static final C58942lE A02 = ECH.A0Y("prompt_description", (byte) 11);
    public static final C58942lE A01 = ECH.A0Z("positive_option_text", (byte) 11);
    public static final C58942lE A00 = ECH.A0a("negative_option_text", (byte) 11);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.type != null) {
            abstractC30253EFc.A0y(A06);
            EnumC32542FOs enumC32542FOs = this.type;
            abstractC30253EFc.A0w(enumC32542FOs == null ? 0 : enumC32542FOs.value);
        }
        if (this.prompt_text != null) {
            abstractC30253EFc.A0y(A03);
            abstractC30253EFc.A12(this.prompt_text);
        }
        if (this.thumbsup_response != null) {
            abstractC30253EFc.A0y(A05);
            abstractC30253EFc.A12(this.thumbsup_response);
        }
        if (this.thumbsdown_response != null) {
            abstractC30253EFc.A0y(A04);
            abstractC30253EFc.A12(this.thumbsdown_response);
        }
        if (this.prompt_description != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.prompt_description);
        }
        if (this.positive_option_text != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.positive_option_text);
        }
        if (this.negative_option_text != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.negative_option_text);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35798H2o) {
                    C35798H2o c35798H2o = (C35798H2o) obj;
                    EnumC32542FOs enumC32542FOs = this.type;
                    boolean zA1S = AnonymousClass001.A1S(enumC32542FOs);
                    EnumC32542FOs enumC32542FOs2 = c35798H2o.type;
                    if (GTE.A06(enumC32542FOs, enumC32542FOs2, zA1S, AnonymousClass001.A1S(enumC32542FOs2))) {
                        String str = this.prompt_text;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = c35798H2o.prompt_text;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            String str3 = this.thumbsup_response;
                            boolean zA1S3 = AnonymousClass001.A1S(str3);
                            String str4 = c35798H2o.thumbsup_response;
                            if (GTE.A0D(str3, str4, zA1S3, AnonymousClass001.A1S(str4))) {
                                String str5 = this.thumbsdown_response;
                                boolean zA1S4 = AnonymousClass001.A1S(str5);
                                String str6 = c35798H2o.thumbsdown_response;
                                if (GTE.A0D(str5, str6, zA1S4, AnonymousClass001.A1S(str6))) {
                                    String str7 = this.prompt_description;
                                    boolean zA1S5 = AnonymousClass001.A1S(str7);
                                    String str8 = c35798H2o.prompt_description;
                                    if (GTE.A0D(str7, str8, zA1S5, AnonymousClass001.A1S(str8))) {
                                        String str9 = this.positive_option_text;
                                        boolean zA1S6 = AnonymousClass001.A1S(str9);
                                        String str10 = c35798H2o.positive_option_text;
                                        if (GTE.A0D(str9, str10, zA1S6, AnonymousClass001.A1S(str10))) {
                                            String str11 = this.negative_option_text;
                                            boolean zA1S7 = AnonymousClass001.A1S(str11);
                                            String str12 = c35798H2o.negative_option_text;
                                            if (!GTE.A0D(str11, str12, zA1S7, AnonymousClass001.A1S(str12))) {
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
        return Arrays.deepHashCode(new Object[]{this.type, this.prompt_text, this.thumbsup_response, this.thumbsdown_response, this.prompt_description, this.positive_option_text, this.negative_option_text});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
