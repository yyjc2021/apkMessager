package com.facebook.messaging.encryptedbackups.recoverycodemigration.fragment;

import android.os.Bundle;
import com.facebook.messaging.encryptedbackups.basefragment.BaseFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC272018e;
import p000X.AbstractC462821t;
import p000X.AnonymousClass016;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18N;
import p000X.C1DM;
import p000X.C22452Als;
import p000X.C22F;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28061Ce;
import p000X.C468624h;
import p000X.C468824j;
import p000X.C48c;
import p000X.C77473il;
import p000X.DMU;
import p000X.EnumC25999CMt;
import p000X.EnumC26000CMu;
import p000X.InterfaceC50462OTv;

/* loaded from: classes6.dex */
public final class EbProdRecoveryCodeMigrationFragment extends EncryptedBackupsBaseFragment implements InterfaceC50462OTv {
    public C22F A00;
    public C77473il A01;
    public C468824j A02;
    public C468624h A03;
    public final C273418w A04 = C273518x.A00(82192);
    public final C0K4 A05 = AnonymousClass016.A00(C0RG.A0C, C22452Als.A00(this, 41));

    public static final boolean A08(EbProdRecoveryCodeMigrationFragment ebProdRecoveryCodeMigrationFragment) {
        C468824j c468824j = ebProdRecoveryCodeMigrationFragment.A02;
        if (c468824j != null) {
            return c468824j.A03() == C0RG.A0Y;
        }
        C24750yX.A0O("recoveryCodeMigrationProvider");
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment, com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd
    public void A1S(Bundle bundle) {
        String str;
        DMU dmuA0T;
        int iA09;
        super.A1S(bundle);
        this.A02 = (C468824j) BaseFragment.A03(this, 82229);
        this.A01 = AbstractC22358AkJ.A0d();
        this.A03 = (C468624h) C272118f.A01(67917);
        this.A00 = (C22F) AbstractC272018e.A05(67914);
        C468824j c468824j = this.A02;
        if (c468824j == null) {
            str = "recoveryCodeMigrationProvider";
        } else {
            int iIntValue = c468824j.A03().intValue();
            String str2 = iIntValue != 2 ? iIntValue != 3 ? iIntValue != 4 ? OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID : "FOUR" : "THREE" : "ONE";
            DMU.A01(A1b(), AbstractC22357AkI.A0T(this.A04), EnumC25999CMt.A0Q, null, null);
            str = "nuxFlagManager";
            if (A08(this)) {
                C468624h c468624h = this.A03;
                if (c468624h == null) {
                    str = "ebNuxStateManager";
                } else {
                    if (!c468624h.A01) {
                        c468624h.A01 = true;
                        C22F c22fA0U = AbstractC22356AkH.A0U(c468624h.A04);
                        C48c c48cA02 = C22F.A02(c22fA0U);
                        C28061Ce c28061Ce = C1DM.A6W;
                        c48cA02.Ck8(AbstractC462821t.A00(c22fA0U, c28061Ce), C18N.A05(C22F.A03(c22fA0U), AbstractC462821t.A00(c22fA0U, c28061Ce)) + 1);
                        c48cA02.commitImmediately();
                    }
                    AbstractC22357AkI.A0T(this.A04).A0C("TOUCH_POINT", "HARD_BLOCK_NUX");
                    dmuA0T = AbstractC22357AkI.A0T(this.A04);
                    C22F c22f = this.A00;
                    if (c22f != null) {
                        int iA05 = C18N.A05(C22F.A03(c22f), AbstractC462821t.A00(c22f, C1DM.A6W));
                        C22F c22f2 = this.A00;
                        if (c22f2 != null) {
                            iA09 = iA05 + c22f2.A09();
                            dmuA0T.A0B("IMPRESSION_NUMBER", iA09);
                            AbstractC22357AkI.A0T(this.A04).A0C("DAY", str2);
                            AbstractC22357AkI.A0T(this.A04).A09("NUX_IMPRESSION");
                            return;
                        }
                    }
                }
            } else {
                AbstractC22357AkI.A0T(this.A04).A0C("TOUCH_POINT", "NUX");
                dmuA0T = AbstractC22357AkI.A0T(this.A04);
                C22F c22f3 = this.A00;
                if (c22f3 != null) {
                    iA09 = c22f3.A09() + 1;
                    dmuA0T.A0B("IMPRESSION_NUMBER", iA09);
                    AbstractC22357AkI.A0T(this.A04).A0C("DAY", str2);
                    AbstractC22357AkI.A0T(this.A04).A09("NUX_IMPRESSION");
                    return;
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC50462OTv
    public boolean Bqr() {
        AbstractC22357AkI.A0T(this.A04).A07("BACK_BUTTON_TAP");
        if (!A08(this)) {
            AbstractC22354AkF.A1S(EnumC26000CMu.A0X, this);
            return false;
        }
        C77473il c77473il = this.A01;
        if (c77473il == null) {
            C24750yX.A0O("cooldownHelper");
            throw C0RU.createAndThrow();
        }
        c77473il.A00();
        return false;
    }
}
