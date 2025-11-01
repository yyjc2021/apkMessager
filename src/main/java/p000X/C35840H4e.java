package p000X;

import java.io.Serializable;
import java.util.Arrays;

/* renamed from: X.H4e, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35840H4e implements InterfaceC36431HSl, Serializable, Cloneable {
    public String suggestionContent;
    public String suggestionTitle;
    public String suggestionType;
    public C35827H3r threadkey;
    public String triggerId;
    public Long triggeredTimestamp;
    public static final C58942lE A03 = ECF.A0z("threadkey", (byte) 12, 1);
    public static final C58942lE A02 = ECF.A0z("suggestionType", (byte) 11, 2);
    public static final C58942lE A00 = ECK.A0w("suggestionContent", (byte) 11);
    public static final C58942lE A04 = ECF.A0z("triggeredTimestamp", (byte) 10, 4);
    public static final C58942lE A05 = ECH.A0Y("triggerId", (byte) 11);
    public static final C58942lE A01 = ECH.A0Z("suggestionTitle", (byte) 11);

    public static void A00(C35840H4e c35840H4e) {
        if (c35840H4e.threadkey == null) {
            throw FEj.A02(c35840H4e, "Required field 'threadkey' was not present! Struct: ");
        }
        if (c35840H4e.suggestionType == null) {
            throw FEj.A02(c35840H4e, "Required field 'suggestionType' was not present! Struct: ");
        }
        if (c35840H4e.suggestionContent == null) {
            throw FEj.A02(c35840H4e, "Required field 'suggestionContent' was not present! Struct: ");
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
        if (this.threadkey != null) {
            abstractC30253EFc.A0y(A03);
            this.threadkey.DM3(abstractC30253EFc);
        }
        if (this.suggestionType != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.suggestionType);
        }
        if (this.suggestionContent != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.suggestionContent);
        }
        if (this.triggeredTimestamp != null) {
            abstractC30253EFc.A0y(A04);
            C18Q.A0T(abstractC30253EFc, this.triggeredTimestamp);
        }
        if (this.triggerId != null) {
            abstractC30253EFc.A0y(A05);
            abstractC30253EFc.A12(this.triggerId);
        }
        if (this.suggestionTitle != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.suggestionTitle);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35840H4e) {
                    C35840H4e c35840H4e = (C35840H4e) obj;
                    C35827H3r c35827H3r = this.threadkey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = c35840H4e.threadkey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        String str = this.suggestionType;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = c35840H4e.suggestionType;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            String str3 = this.suggestionContent;
                            boolean zA1S3 = AnonymousClass001.A1S(str3);
                            String str4 = c35840H4e.suggestionContent;
                            if (GTE.A0D(str3, str4, zA1S3, AnonymousClass001.A1S(str4))) {
                                Long l = this.triggeredTimestamp;
                                boolean zA1S4 = AnonymousClass001.A1S(l);
                                Long l2 = c35840H4e.triggeredTimestamp;
                                if (GTE.A0B(l, l2, zA1S4, AnonymousClass001.A1S(l2))) {
                                    String str5 = this.triggerId;
                                    boolean zA1S5 = AnonymousClass001.A1S(str5);
                                    String str6 = c35840H4e.triggerId;
                                    if (GTE.A0D(str5, str6, zA1S5, AnonymousClass001.A1S(str6))) {
                                        String str7 = this.suggestionTitle;
                                        boolean zA1S6 = AnonymousClass001.A1S(str7);
                                        String str8 = c35840H4e.suggestionTitle;
                                        if (!GTE.A0D(str7, str8, zA1S6, AnonymousClass001.A1S(str8))) {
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
        return Arrays.deepHashCode(new Object[]{this.threadkey, this.suggestionType, this.suggestionContent, this.triggeredTimestamp, this.triggerId, this.suggestionTitle});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
