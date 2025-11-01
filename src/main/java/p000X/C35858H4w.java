package p000X;

import java.io.Serializable;
import java.util.Arrays;

/* renamed from: X.H4w, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35858H4w implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long actorFbid;
    public Boolean canViewerReply;
    public Boolean isBannedByPageViewer;
    public Boolean isFBBlockedByViewer;
    public Long isFBBlockedTimestamp;
    public Boolean isMsgBlockedByViewer;
    public Long isMsgBlockedTimestamp;
    public Boolean isPseudoBlockedByViewer;
    public EnumC32559FPj legacyReason;
    public EnumC32559FPj reason;
    public C35827H3r threadKey;
    public static final C58942lE A0A = ECK.A0l();
    public static final C58942lE A01 = new C58942lE("canViewerReply", (byte) 2, 2);
    public static final C58942lE A09 = ECF.A0z("reason", (byte) 8, 3);
    public static final C58942lE A00 = ECF.A0z("actorFbid", (byte) 10, 4);
    public static final C58942lE A08 = ECH.A0Y("legacyReason", (byte) 8);
    public static final C58942lE A03 = ECH.A0Z("isFBBlockedByViewer", (byte) 2);
    public static final C58942lE A05 = ECH.A0a("isMsgBlockedByViewer", (byte) 2);
    public static final C58942lE A02 = ECF.A0z("isBannedByPageViewer", (byte) 2, 8);
    public static final C58942lE A07 = ECH.A0b("isPseudoBlockedByViewer", (byte) 2);
    public static final C58942lE A04 = new C58942lE("isFBBlockedTimestamp", (byte) 10, 10);
    public static final C58942lE A06 = ECF.A0z("isMsgBlockedTimestamp", (byte) 10, 11);

    public static void A00(C35858H4w c35858H4w) {
        if (c35858H4w.threadKey == null) {
            throw FEj.A00(c35858H4w);
        }
        if (c35858H4w.canViewerReply == null) {
            throw FEj.A02(c35858H4w, "Required field 'canViewerReply' was not present! Struct: ");
        }
        if (c35858H4w.actorFbid == null) {
            throw FEj.A02(c35858H4w, "Required field 'actorFbid' was not present! Struct: ");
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
        if (this.threadKey != null) {
            abstractC30253EFc.A0y(A0A);
            this.threadKey.DM3(abstractC30253EFc);
        }
        if (this.canViewerReply != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.canViewerReply);
        }
        if (this.reason != null) {
            abstractC30253EFc.A0y(A09);
            EnumC32559FPj enumC32559FPj = this.reason;
            abstractC30253EFc.A0w(enumC32559FPj == null ? 0 : enumC32559FPj.value);
        }
        if (this.actorFbid != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.actorFbid);
        }
        if (this.legacyReason != null) {
            abstractC30253EFc.A0y(A08);
            EnumC32559FPj enumC32559FPj2 = this.legacyReason;
            abstractC30253EFc.A0w(enumC32559FPj2 != null ? enumC32559FPj2.value : 0);
        }
        if (this.isFBBlockedByViewer != null) {
            abstractC30253EFc.A0y(A03);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.isFBBlockedByViewer);
        }
        if (this.isMsgBlockedByViewer != null) {
            abstractC30253EFc.A0y(A05);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.isMsgBlockedByViewer);
        }
        if (this.isBannedByPageViewer != null) {
            abstractC30253EFc.A0y(A02);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.isBannedByPageViewer);
        }
        if (this.isPseudoBlockedByViewer != null) {
            abstractC30253EFc.A0y(A07);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.isPseudoBlockedByViewer);
        }
        if (this.isFBBlockedTimestamp != null) {
            abstractC30253EFc.A0y(A04);
            C18Q.A0T(abstractC30253EFc, this.isFBBlockedTimestamp);
        }
        if (this.isMsgBlockedTimestamp != null) {
            abstractC30253EFc.A0y(A06);
            C18Q.A0T(abstractC30253EFc, this.isMsgBlockedTimestamp);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35858H4w) {
                    C35858H4w c35858H4w = (C35858H4w) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = c35858H4w.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        Boolean bool = this.canViewerReply;
                        boolean zA1S2 = AnonymousClass001.A1S(bool);
                        Boolean bool2 = c35858H4w.canViewerReply;
                        if (GTE.A07(bool, bool2, zA1S2, AnonymousClass001.A1S(bool2))) {
                            EnumC32559FPj enumC32559FPj = this.reason;
                            boolean zA1S3 = AnonymousClass001.A1S(enumC32559FPj);
                            EnumC32559FPj enumC32559FPj2 = c35858H4w.reason;
                            if (GTE.A06(enumC32559FPj, enumC32559FPj2, zA1S3, AnonymousClass001.A1S(enumC32559FPj2))) {
                                Long l = this.actorFbid;
                                boolean zA1S4 = AnonymousClass001.A1S(l);
                                Long l2 = c35858H4w.actorFbid;
                                if (GTE.A0B(l, l2, zA1S4, AnonymousClass001.A1S(l2))) {
                                    EnumC32559FPj enumC32559FPj3 = this.legacyReason;
                                    boolean zA1S5 = AnonymousClass001.A1S(enumC32559FPj3);
                                    EnumC32559FPj enumC32559FPj4 = c35858H4w.legacyReason;
                                    if (GTE.A06(enumC32559FPj3, enumC32559FPj4, zA1S5, AnonymousClass001.A1S(enumC32559FPj4))) {
                                        Boolean bool3 = this.isFBBlockedByViewer;
                                        boolean zA1S6 = AnonymousClass001.A1S(bool3);
                                        Boolean bool4 = c35858H4w.isFBBlockedByViewer;
                                        if (GTE.A07(bool3, bool4, zA1S6, AnonymousClass001.A1S(bool4))) {
                                            Boolean bool5 = this.isMsgBlockedByViewer;
                                            boolean zA1S7 = AnonymousClass001.A1S(bool5);
                                            Boolean bool6 = c35858H4w.isMsgBlockedByViewer;
                                            if (GTE.A07(bool5, bool6, zA1S7, AnonymousClass001.A1S(bool6))) {
                                                Boolean bool7 = this.isBannedByPageViewer;
                                                boolean zA1S8 = AnonymousClass001.A1S(bool7);
                                                Boolean bool8 = c35858H4w.isBannedByPageViewer;
                                                if (GTE.A07(bool7, bool8, zA1S8, AnonymousClass001.A1S(bool8))) {
                                                    Boolean bool9 = this.isPseudoBlockedByViewer;
                                                    boolean zA1S9 = AnonymousClass001.A1S(bool9);
                                                    Boolean bool10 = c35858H4w.isPseudoBlockedByViewer;
                                                    if (GTE.A07(bool9, bool10, zA1S9, AnonymousClass001.A1S(bool10))) {
                                                        Long l3 = this.isFBBlockedTimestamp;
                                                        boolean zA1S10 = AnonymousClass001.A1S(l3);
                                                        Long l4 = c35858H4w.isFBBlockedTimestamp;
                                                        if (GTE.A0B(l3, l4, zA1S10, AnonymousClass001.A1S(l4))) {
                                                            Long l5 = this.isMsgBlockedTimestamp;
                                                            boolean zA1S11 = AnonymousClass001.A1S(l5);
                                                            Long l6 = c35858H4w.isMsgBlockedTimestamp;
                                                            if (!GTE.A0B(l5, l6, zA1S11, AnonymousClass001.A1S(l6))) {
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
        return Arrays.deepHashCode(new Object[]{this.threadKey, this.canViewerReply, this.reason, this.actorFbid, this.legacyReason, this.isFBBlockedByViewer, this.isMsgBlockedByViewer, this.isBannedByPageViewer, this.isPseudoBlockedByViewer, this.isFBBlockedTimestamp, this.isMsgBlockedTimestamp});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
