package p000X;

import java.io.Serializable;
import java.util.Arrays;

/* renamed from: X.H2l, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35795H2l implements InterfaceC36431HSl, Serializable, Cloneable {
    public Integer roomExpirationTimestampSec;
    public EnumC32561FPl roomState;
    public String roomThreadUseCase;
    public String roomUrl;
    public Integer showCtaUntilTimestampSec;
    public C35827H3r threadKey;
    public static final C58942lE A05 = ECK.A0l();
    public static final C58942lE A01 = ECF.A0z("roomState", (byte) 8, 2);
    public static final C58942lE A03 = ECF.A0z("roomUrl", (byte) 11, 3);
    public static final C58942lE A04 = ECH.A0Y("showCtaUntilTimestampSec", (byte) 8);
    public static final C58942lE A02 = ECH.A0Z("roomThreadUseCase", (byte) 11);
    public static final C58942lE A00 = ECH.A0a("roomExpirationTimestampSec", (byte) 8);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.threadKey == null) {
            throw FEj.A01(this, "Required field 'threadKey' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.threadKey != null) {
            abstractC30253EFc.A0y(A05);
            this.threadKey.DM3(abstractC30253EFc);
        }
        if (this.roomState != null) {
            abstractC30253EFc.A0y(A01);
            EnumC32561FPl enumC32561FPl = this.roomState;
            abstractC30253EFc.A0w(enumC32561FPl == null ? 0 : enumC32561FPl.value);
        }
        if (this.roomUrl != null) {
            abstractC30253EFc.A0y(A03);
            abstractC30253EFc.A12(this.roomUrl);
        }
        if (this.showCtaUntilTimestampSec != null) {
            abstractC30253EFc.A0y(A04);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.showCtaUntilTimestampSec);
        }
        if (this.roomThreadUseCase != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.roomThreadUseCase);
        }
        if (this.roomExpirationTimestampSec != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.roomExpirationTimestampSec);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35795H2l) {
                    C35795H2l c35795H2l = (C35795H2l) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = c35795H2l.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        EnumC32561FPl enumC32561FPl = this.roomState;
                        boolean zA1S2 = AnonymousClass001.A1S(enumC32561FPl);
                        EnumC32561FPl enumC32561FPl2 = c35795H2l.roomState;
                        if (GTE.A06(enumC32561FPl, enumC32561FPl2, zA1S2, AnonymousClass001.A1S(enumC32561FPl2))) {
                            String str = this.roomUrl;
                            boolean zA1S3 = AnonymousClass001.A1S(str);
                            String str2 = c35795H2l.roomUrl;
                            if (GTE.A0D(str, str2, zA1S3, AnonymousClass001.A1S(str2))) {
                                Integer num = this.showCtaUntilTimestampSec;
                                boolean zA1S4 = AnonymousClass001.A1S(num);
                                Integer num2 = c35795H2l.showCtaUntilTimestampSec;
                                if (GTE.A0A(num, num2, zA1S4, AnonymousClass001.A1S(num2))) {
                                    String str3 = this.roomThreadUseCase;
                                    boolean zA1S5 = AnonymousClass001.A1S(str3);
                                    String str4 = c35795H2l.roomThreadUseCase;
                                    if (GTE.A0D(str3, str4, zA1S5, AnonymousClass001.A1S(str4))) {
                                        Integer num3 = this.roomExpirationTimestampSec;
                                        boolean zA1S6 = AnonymousClass001.A1S(num3);
                                        Integer num4 = c35795H2l.roomExpirationTimestampSec;
                                        if (!GTE.A0A(num3, num4, zA1S6, AnonymousClass001.A1S(num4))) {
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
        return Arrays.deepHashCode(new Object[]{this.threadKey, this.roomState, this.roomUrl, this.showCtaUntilTimestampSec, this.roomThreadUseCase, this.roomExpirationTimestampSec});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
