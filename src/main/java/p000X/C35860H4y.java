package p000X;

import java.io.Serializable;
import java.util.Arrays;

/* renamed from: X.H4y, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35860H4y implements InterfaceC36431HSl, Serializable, Cloneable {
    public String action_uri;
    public C35766H1i button;
    public Long completed_steps;
    public Long end_time;
    public String icon_uri;

    /* renamed from: id */
    public String f2009id;
    public String max_app_version;
    public String name;
    public C35763H1f phone_banner_data;
    public String primary_line;
    public Long total_steps;
    public static final C58942lE A05 = ECF.A0z("id", (byte) 11, 1);
    public static final C58942lE A04 = ECK.A0v("icon_uri", (byte) 11);
    public static final C58942lE A07 = ECK.A12("name", HIL.A00(48), (byte) 11);
    public static final C58942lE A00 = ECH.A0X("action_uri", (byte) 11);
    public static final C58942lE A09 = new C58942lE("primary_line", HIL.A00(49), (byte) 11, 5);
    public static final C58942lE A03 = ECF.A0z("end_time", (byte) 10, 6);
    public static final C58942lE A02 = ECH.A0a("completed_steps", (byte) 10);
    public static final C58942lE A0A = ECK.A0x("total_steps", (byte) 10);
    public static final C58942lE A01 = ECF.A0z("button", (byte) 12, 9);
    public static final C58942lE A08 = ECF.A0z("phone_banner_data", (byte) 12, 10);
    public static final C58942lE A06 = new C58942lE("max_app_version", (byte) 11, 11);

    public static void A00(C35860H4y c35860H4y) {
        if (c35860H4y.f2009id == null) {
            throw FEj.A02(c35860H4y, "Required field 'id' was not present! Struct: ");
        }
        if (c35860H4y.icon_uri == null) {
            throw FEj.A02(c35860H4y, "Required field 'icon_uri' was not present! Struct: ");
        }
        if (c35860H4y.name == null) {
            throw FEj.A02(c35860H4y, "Required field 'name' was not present! Struct: ");
        }
    }

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        A00(this);
        abstractC30253EFc.A0r();
        if (this.f2009id != null) {
            abstractC30253EFc.A0y(A05);
            abstractC30253EFc.A12(this.f2009id);
        }
        if (this.icon_uri != null) {
            abstractC30253EFc.A0y(A04);
            abstractC30253EFc.A12(this.icon_uri);
        }
        if (this.name != null) {
            abstractC30253EFc.A0y(A07);
            abstractC30253EFc.A12(this.name);
        }
        if (this.action_uri != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.action_uri);
        }
        if (this.primary_line != null) {
            abstractC30253EFc.A0y(A09);
            abstractC30253EFc.A12(this.primary_line);
        }
        if (this.end_time != null) {
            abstractC30253EFc.A0y(A03);
            C18Q.A0T(abstractC30253EFc, this.end_time);
        }
        if (this.completed_steps != null) {
            abstractC30253EFc.A0y(A02);
            C18Q.A0T(abstractC30253EFc, this.completed_steps);
        }
        if (this.total_steps != null) {
            abstractC30253EFc.A0y(A0A);
            C18Q.A0T(abstractC30253EFc, this.total_steps);
        }
        if (this.button != null) {
            abstractC30253EFc.A0y(A01);
            this.button.DM3(abstractC30253EFc);
        }
        if (this.phone_banner_data != null) {
            abstractC30253EFc.A0y(A08);
            this.phone_banner_data.DM3(abstractC30253EFc);
        }
        if (this.max_app_version != null) {
            abstractC30253EFc.A0y(A06);
            abstractC30253EFc.A12(this.max_app_version);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35860H4y) {
                    C35860H4y c35860H4y = (C35860H4y) obj;
                    String str = this.f2009id;
                    boolean zA1S = AnonymousClass001.A1S(str);
                    String str2 = c35860H4y.f2009id;
                    if (GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                        String str3 = this.icon_uri;
                        boolean zA1S2 = AnonymousClass001.A1S(str3);
                        String str4 = c35860H4y.icon_uri;
                        if (GTE.A0D(str3, str4, zA1S2, AnonymousClass001.A1S(str4))) {
                            String str5 = this.name;
                            boolean zA1S3 = AnonymousClass001.A1S(str5);
                            String str6 = c35860H4y.name;
                            if (GTE.A0D(str5, str6, zA1S3, AnonymousClass001.A1S(str6))) {
                                String str7 = this.action_uri;
                                boolean zA1S4 = AnonymousClass001.A1S(str7);
                                String str8 = c35860H4y.action_uri;
                                if (GTE.A0D(str7, str8, zA1S4, AnonymousClass001.A1S(str8))) {
                                    String str9 = this.primary_line;
                                    boolean zA1S5 = AnonymousClass001.A1S(str9);
                                    String str10 = c35860H4y.primary_line;
                                    if (GTE.A0D(str9, str10, zA1S5, AnonymousClass001.A1S(str10))) {
                                        Long l = this.end_time;
                                        boolean zA1S6 = AnonymousClass001.A1S(l);
                                        Long l2 = c35860H4y.end_time;
                                        if (GTE.A0B(l, l2, zA1S6, AnonymousClass001.A1S(l2))) {
                                            Long l3 = this.completed_steps;
                                            boolean zA1S7 = AnonymousClass001.A1S(l3);
                                            Long l4 = c35860H4y.completed_steps;
                                            if (GTE.A0B(l3, l4, zA1S7, AnonymousClass001.A1S(l4))) {
                                                Long l5 = this.total_steps;
                                                boolean zA1S8 = AnonymousClass001.A1S(l5);
                                                Long l6 = c35860H4y.total_steps;
                                                if (GTE.A0B(l5, l6, zA1S8, AnonymousClass001.A1S(l6))) {
                                                    C35766H1i c35766H1i = this.button;
                                                    boolean zA1S9 = AnonymousClass001.A1S(c35766H1i);
                                                    C35766H1i c35766H1i2 = c35860H4y.button;
                                                    if (GTE.A05(c35766H1i, c35766H1i2, zA1S9, AnonymousClass001.A1S(c35766H1i2))) {
                                                        C35763H1f c35763H1f = this.phone_banner_data;
                                                        boolean zA1S10 = AnonymousClass001.A1S(c35763H1f);
                                                        C35763H1f c35763H1f2 = c35860H4y.phone_banner_data;
                                                        if (GTE.A05(c35763H1f, c35763H1f2, zA1S10, AnonymousClass001.A1S(c35763H1f2))) {
                                                            String str11 = this.max_app_version;
                                                            boolean zA1S11 = AnonymousClass001.A1S(str11);
                                                            String str12 = c35860H4y.max_app_version;
                                                            if (!GTE.A0D(str11, str12, zA1S11, AnonymousClass001.A1S(str12))) {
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
        return Arrays.deepHashCode(new Object[]{this.f2009id, this.icon_uri, this.name, this.action_uri, this.primary_line, this.end_time, this.completed_steps, this.total_steps, this.button, this.phone_banner_data, this.max_app_version});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
