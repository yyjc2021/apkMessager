package p000X;

import java.io.Serializable;
import java.util.Arrays;

/* renamed from: X.TkS, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59224TkS implements InterfaceC36431HSl, Serializable, Cloneable {
    public Double action_confidence;
    public Double confidence;
    public C32389FEr data;
    public C59202Tk5 expiration;
    public String icon;

    /* renamed from: id */
    public String f3411id;
    public Boolean is_explored;
    public Double item_confidence;
    public String label;
    public String message_id;
    public String query_type;
    public String sub_type;
    public C59190Tjs thread_key;
    public SYO type;
    public C59211TkF view_info_v2;
    public static final C58942lE A01 = ECF.A0z("confidence", (byte) 4, 1);
    public static final C58942lE A05 = ECF.A0z("id", (byte) 11, 2);
    public static final C58942lE A08 = ECK.A0w("label", (byte) 11);
    public static final C58942lE A0D = ECF.A0z("type", (byte) 8, 4);
    public static final C58942lE A0B = ECH.A0Y("sub_type", (byte) 11);
    public static final C58942lE A02 = ECF.A0z("data", (byte) 12, 6);
    public static final C58942lE A04 = ECH.A0a("icon", (byte) 11);
    public static final C58942lE A09 = ECF.A0z("message_id", (byte) 11, 8);
    public static final C58942lE A0C = ECH.A0b("thread_key", (byte) 12);
    public static final C58942lE A03 = ECF.A0z("expiration", (byte) 12, 10);
    public static final C58942lE A0E = ECF.A0z("view_info_v2", (byte) 12, 11);
    public static final C58942lE A00 = ECF.A0z("action_confidence", (byte) 4, 12);
    public static final C58942lE A07 = ECF.A0z("item_confidence", (byte) 4, 13);
    public static final C58942lE A06 = ECF.A0z("is_explored", (byte) 2, 14);
    public static final C58942lE A0A = ECF.A0z("query_type", (byte) 11, 15);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.confidence != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A0u(this.confidence.doubleValue());
        }
        if (this.f3411id != null) {
            abstractC30253EFc.A0y(A05);
            abstractC30253EFc.A12(this.f3411id);
        }
        if (this.label != null) {
            abstractC30253EFc.A0y(A08);
            abstractC30253EFc.A12(this.label);
        }
        if (this.type != null) {
            abstractC30253EFc.A0y(A0D);
            SYO syo = this.type;
            abstractC30253EFc.A0w(syo == null ? 0 : syo.value);
        }
        if (this.sub_type != null) {
            abstractC30253EFc.A0y(A0B);
            abstractC30253EFc.A12(this.sub_type);
        }
        if (this.data != null) {
            abstractC30253EFc.A0y(A02);
            this.data.DM3(abstractC30253EFc);
        }
        if (this.icon != null) {
            abstractC30253EFc.A0y(A04);
            abstractC30253EFc.A12(this.icon);
        }
        if (this.message_id != null) {
            abstractC30253EFc.A0y(A09);
            abstractC30253EFc.A12(this.message_id);
        }
        if (this.thread_key != null) {
            abstractC30253EFc.A0y(A0C);
            this.thread_key.DM3(abstractC30253EFc);
        }
        if (this.expiration != null) {
            abstractC30253EFc.A0y(A03);
            this.expiration.DM3(abstractC30253EFc);
        }
        if (this.view_info_v2 != null) {
            abstractC30253EFc.A0y(A0E);
            this.view_info_v2.DM3(abstractC30253EFc);
        }
        if (this.action_confidence != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A0u(this.action_confidence.doubleValue());
        }
        if (this.item_confidence != null) {
            abstractC30253EFc.A0y(A07);
            abstractC30253EFc.A0u(this.item_confidence.doubleValue());
        }
        if (this.is_explored != null) {
            abstractC30253EFc.A0y(A06);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.is_explored);
        }
        if (this.query_type != null) {
            abstractC30253EFc.A0y(A0A);
            abstractC30253EFc.A12(this.query_type);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C59224TkS) {
                    C59224TkS c59224TkS = (C59224TkS) obj;
                    Double d = this.confidence;
                    boolean zA1S = AnonymousClass001.A1S(d);
                    Double d2 = c59224TkS.confidence;
                    if (GTE.A08(d, d2, zA1S, AnonymousClass001.A1S(d2))) {
                        String str = this.f3411id;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = c59224TkS.f3411id;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            String str3 = this.label;
                            boolean zA1S3 = AnonymousClass001.A1S(str3);
                            String str4 = c59224TkS.label;
                            if (GTE.A0D(str3, str4, zA1S3, AnonymousClass001.A1S(str4))) {
                                SYO syo = this.type;
                                boolean zA1S4 = AnonymousClass001.A1S(syo);
                                SYO syo2 = c59224TkS.type;
                                if (GTE.A06(syo, syo2, zA1S4, AnonymousClass001.A1S(syo2))) {
                                    String str5 = this.sub_type;
                                    boolean zA1S5 = AnonymousClass001.A1S(str5);
                                    String str6 = c59224TkS.sub_type;
                                    if (GTE.A0D(str5, str6, zA1S5, AnonymousClass001.A1S(str6))) {
                                        C32389FEr c32389FEr = this.data;
                                        boolean zA1S6 = AnonymousClass001.A1S(c32389FEr);
                                        C32389FEr c32389FEr2 = c59224TkS.data;
                                        if (GTE.A05(c32389FEr, c32389FEr2, zA1S6, AnonymousClass001.A1S(c32389FEr2))) {
                                            String str7 = this.icon;
                                            boolean zA1S7 = AnonymousClass001.A1S(str7);
                                            String str8 = c59224TkS.icon;
                                            if (GTE.A0D(str7, str8, zA1S7, AnonymousClass001.A1S(str8))) {
                                                String str9 = this.message_id;
                                                boolean zA1S8 = AnonymousClass001.A1S(str9);
                                                String str10 = c59224TkS.message_id;
                                                if (GTE.A0D(str9, str10, zA1S8, AnonymousClass001.A1S(str10))) {
                                                    C59190Tjs c59190Tjs = this.thread_key;
                                                    boolean zA1S9 = AnonymousClass001.A1S(c59190Tjs);
                                                    C59190Tjs c59190Tjs2 = c59224TkS.thread_key;
                                                    if (GTE.A05(c59190Tjs, c59190Tjs2, zA1S9, AnonymousClass001.A1S(c59190Tjs2))) {
                                                        C59202Tk5 c59202Tk5 = this.expiration;
                                                        boolean zA1S10 = AnonymousClass001.A1S(c59202Tk5);
                                                        C59202Tk5 c59202Tk52 = c59224TkS.expiration;
                                                        if (GTE.A05(c59202Tk5, c59202Tk52, zA1S10, AnonymousClass001.A1S(c59202Tk52))) {
                                                            C59211TkF c59211TkF = this.view_info_v2;
                                                            boolean zA1S11 = AnonymousClass001.A1S(c59211TkF);
                                                            C59211TkF c59211TkF2 = c59224TkS.view_info_v2;
                                                            if (GTE.A05(c59211TkF, c59211TkF2, zA1S11, AnonymousClass001.A1S(c59211TkF2))) {
                                                                Double d3 = this.action_confidence;
                                                                boolean zA1S12 = AnonymousClass001.A1S(d3);
                                                                Double d4 = c59224TkS.action_confidence;
                                                                if (GTE.A08(d3, d4, zA1S12, AnonymousClass001.A1S(d4))) {
                                                                    Double d5 = this.item_confidence;
                                                                    boolean zA1S13 = AnonymousClass001.A1S(d5);
                                                                    Double d6 = c59224TkS.item_confidence;
                                                                    if (GTE.A08(d5, d6, zA1S13, AnonymousClass001.A1S(d6))) {
                                                                        Boolean bool = this.is_explored;
                                                                        boolean zA1S14 = AnonymousClass001.A1S(bool);
                                                                        Boolean bool2 = c59224TkS.is_explored;
                                                                        if (GTE.A07(bool, bool2, zA1S14, AnonymousClass001.A1S(bool2))) {
                                                                            String str11 = this.query_type;
                                                                            boolean zA1S15 = AnonymousClass001.A1S(str11);
                                                                            String str12 = c59224TkS.query_type;
                                                                            if (!GTE.A0D(str11, str12, zA1S15, AnonymousClass001.A1S(str12))) {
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
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.deepHashCode(new Object[]{this.confidence, this.f3411id, this.label, this.type, this.sub_type, this.data, this.icon, this.message_id, this.thread_key, this.expiration, this.view_info_v2, this.action_confidence, this.item_confidence, this.is_explored, this.query_type});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
