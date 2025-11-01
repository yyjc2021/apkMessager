package com.meta.metaai.shared.nux.data;

import java.util.Date;
import java.util.List;
import kotlinx.serialization.Serializable;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C2WP;
import p000X.C36171HHk;
import p000X.C47R;
import p000X.C5IV;

@Serializable
/* loaded from: classes7.dex */
public final class MAINuxPrivacyConfig {
    public int A00;
    public MAITextWithEntitiesModel A01;
    public String A02;
    public Date A03;
    public Date A04;
    public List A05;
    public boolean A06;
    public boolean A07;
    public static final Companion Companion = new Companion();
    public static final C47R[] A08 = {null, null, null, null, null, null, null, new C2WP(C5IV.A01)};

    public final class Companion {
        public final C47R serializer() {
            return C36171HHk.A00;
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MAINuxPrivacyConfig) {
                MAINuxPrivacyConfig mAINuxPrivacyConfig = (MAINuxPrivacyConfig) obj;
                if (!C24750yX.areEqual(this.A04, mAINuxPrivacyConfig.A04) || this.A07 != mAINuxPrivacyConfig.A07 || !C24750yX.areEqual(this.A01, mAINuxPrivacyConfig.A01) || !C24750yX.areEqual(this.A02, mAINuxPrivacyConfig.A02) || !C24750yX.areEqual(this.A03, mAINuxPrivacyConfig.A03) || this.A00 != mAINuxPrivacyConfig.A00 || this.A06 != mAINuxPrivacyConfig.A06 || !C24750yX.areEqual(this.A05, mAINuxPrivacyConfig.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A05, AbstractC56782gY.A01((AnonymousClass002.A03(this.A03, AnonymousClass001.A04(this.A02, (AbstractC56782gY.A01(AnonymousClass001.A00(this.A04) * 31, this.A07) + AbstractC93734aB.A02(this.A01)) * 31)) + this.A00) * 31, this.A06));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MAINuxPrivacyConfig(fetchedAt=");
        sbA0k.append(this.A04);
        sbA0k.append(", nuxRequired=");
        sbA0k.append(this.A07);
        sbA0k.append(", attributedText=");
        sbA0k.append(this.A01);
        sbA0k.append(", version=");
        sbA0k.append(this.A02);
        sbA0k.append(", cacheValidUntil=");
        sbA0k.append(this.A03);
        sbA0k.append(", minimumDurationMs=");
        sbA0k.append(this.A00);
        sbA0k.append(", isBlocking=");
        sbA0k.append(this.A06);
        sbA0k.append(", entryPointsNuxed=");
        return AnonymousClass001.A0a(this.A05, sbA0k);
    }
}
