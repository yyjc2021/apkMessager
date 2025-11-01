package p000X;

import java.io.Serializable;
import java.util.Arrays;

/* renamed from: X.H4r, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35853H4r implements InterfaceC36431HSl, Serializable, Cloneable {
    public String clientSoundKey;
    public String description;

    /* renamed from: id */
    public String f2008id;
    public C32388FEq message;
    public String trackStartTimeMs;
    public String trackStopTimeMs;
    public String url;
    public String visual;
    public Float volumeAdjustment;
    public static final C58942lE A03 = ECF.A0z("message", (byte) 12, 1);
    public static final C58942lE A02 = ECF.A0z("id", (byte) 11, 2);
    public static final C58942lE A07 = ECK.A0w("visual", (byte) 11);
    public static final C58942lE A00 = ECH.A0X("clientSoundKey", (byte) 11);
    public static final C58942lE A01 = ECH.A0Y("description", (byte) 11);
    public static final C58942lE A06 = ECH.A0Z("url", (byte) 11);
    public static final C58942lE A04 = ECH.A0a("trackStartTimeMs", (byte) 11);
    public static final C58942lE A05 = ECK.A0x("trackStopTimeMs", (byte) 11);
    public static final C58942lE A08 = ECF.A0z("volumeAdjustment", (byte) 19, 9);

    public static void A00(C35853H4r c35853H4r) {
        if (c35853H4r.message == null) {
            throw FEj.A02(c35853H4r, "Required field 'message' was not present! Struct: ");
        }
        if (c35853H4r.f2008id == null) {
            throw FEj.A02(c35853H4r, "Required field 'id' was not present! Struct: ");
        }
        if (c35853H4r.visual == null) {
            throw FEj.A02(c35853H4r, "Required field 'visual' was not present! Struct: ");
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
        if (this.message != null) {
            abstractC30253EFc.A0y(A03);
            this.message.DM3(abstractC30253EFc);
        }
        if (this.f2008id != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.f2008id);
        }
        if (this.visual != null) {
            abstractC30253EFc.A0y(A07);
            abstractC30253EFc.A12(this.visual);
        }
        if (this.clientSoundKey != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.clientSoundKey);
        }
        if (this.description != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.description);
        }
        if (this.url != null) {
            abstractC30253EFc.A0y(A06);
            abstractC30253EFc.A12(this.url);
        }
        if (this.trackStartTimeMs != null) {
            abstractC30253EFc.A0y(A04);
            abstractC30253EFc.A12(this.trackStartTimeMs);
        }
        if (this.trackStopTimeMs != null) {
            abstractC30253EFc.A0y(A05);
            abstractC30253EFc.A12(this.trackStopTimeMs);
        }
        if (this.volumeAdjustment != null) {
            abstractC30253EFc.A0y(A08);
            AbstractC30253EFc.A0I(abstractC30253EFc, this.volumeAdjustment);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35853H4r) {
                    C35853H4r c35853H4r = (C35853H4r) obj;
                    C32388FEq c32388FEq = this.message;
                    boolean zA1S = AnonymousClass001.A1S(c32388FEq);
                    C32388FEq c32388FEq2 = c35853H4r.message;
                    if (GTE.A05(c32388FEq, c32388FEq2, zA1S, AnonymousClass001.A1S(c32388FEq2))) {
                        String str = this.f2008id;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = c35853H4r.f2008id;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            String str3 = this.visual;
                            boolean zA1S3 = AnonymousClass001.A1S(str3);
                            String str4 = c35853H4r.visual;
                            if (GTE.A0D(str3, str4, zA1S3, AnonymousClass001.A1S(str4))) {
                                String str5 = this.clientSoundKey;
                                boolean zA1S4 = AnonymousClass001.A1S(str5);
                                String str6 = c35853H4r.clientSoundKey;
                                if (GTE.A0D(str5, str6, zA1S4, AnonymousClass001.A1S(str6))) {
                                    String str7 = this.description;
                                    boolean zA1S5 = AnonymousClass001.A1S(str7);
                                    String str8 = c35853H4r.description;
                                    if (GTE.A0D(str7, str8, zA1S5, AnonymousClass001.A1S(str8))) {
                                        String str9 = this.url;
                                        boolean zA1S6 = AnonymousClass001.A1S(str9);
                                        String str10 = c35853H4r.url;
                                        if (GTE.A0D(str9, str10, zA1S6, AnonymousClass001.A1S(str10))) {
                                            String str11 = this.trackStartTimeMs;
                                            boolean zA1S7 = AnonymousClass001.A1S(str11);
                                            String str12 = c35853H4r.trackStartTimeMs;
                                            if (GTE.A0D(str11, str12, zA1S7, AnonymousClass001.A1S(str12))) {
                                                String str13 = this.trackStopTimeMs;
                                                boolean zA1S8 = AnonymousClass001.A1S(str13);
                                                String str14 = c35853H4r.trackStopTimeMs;
                                                if (GTE.A0D(str13, str14, zA1S8, AnonymousClass001.A1S(str14))) {
                                                    Float f = this.volumeAdjustment;
                                                    boolean zA1S9 = AnonymousClass001.A1S(f);
                                                    Float f2 = c35853H4r.volumeAdjustment;
                                                    if (!GTE.A09(f, f2, zA1S9, AnonymousClass001.A1S(f2))) {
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
        return Arrays.deepHashCode(new Object[]{this.message, this.f2008id, this.visual, this.clientSoundKey, this.description, this.url, this.trackStartTimeMs, this.trackStopTimeMs, this.volumeAdjustment});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
