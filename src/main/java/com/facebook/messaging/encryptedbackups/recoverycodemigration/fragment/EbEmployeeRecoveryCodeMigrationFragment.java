package com.facebook.messaging.encryptedbackups.recoverycodemigration.fragment;

import android.os.Bundle;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.encryptedbackups.basefragment.BaseFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment;
import p000X.AbstractC165627oS;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22363AkO;
import p000X.AbstractC462821t;
import p000X.AbstractC93744aC;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18N;
import p000X.C1DM;
import p000X.C22F;
import p000X.C23D;
import p000X.C24750yX;
import p000X.C25675C3i;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C468824j;
import p000X.C77473il;
import p000X.CX3;
import p000X.DGL;
import p000X.DMU;
import p000X.E3Y;
import p000X.EnumC25999CMt;
import p000X.EnumC26000CMu;
import p000X.InterfaceC50462OTv;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class EbEmployeeRecoveryCodeMigrationFragment extends EncryptedBackupsBaseFragment implements InterfaceC50462OTv {
    public CX3 A00;
    public C23D A01;
    public C77473il A02;
    public C468824j A03;
    public final C273418w A04 = C273518x.A00(82191);

    public static final boolean A08(EbEmployeeRecoveryCodeMigrationFragment ebEmployeeRecoveryCodeMigrationFragment) {
        C468824j c468824j = ebEmployeeRecoveryCodeMigrationFragment.A03;
        if (c468824j == null) {
            C24750yX.A0O("touchPointProvider");
            throw C0RU.createAndThrow();
        }
        C22F c22fA00 = C468824j.A00(c468824j);
        return AbstractC22354AkF.A0t((C22F.A03(c22fA00).AxM(AbstractC462821t.A00(c22fA00, C1DM.A6K), -1L) > (-1L) ? 1 : (C22F.A03(c22fA00).AxM(AbstractC462821t.A00(c22fA00, C1DM.A6K), -1L) == (-1L) ? 0 : -1))) == C0RG.A01;
    }

    @Override // com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment, com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        FbUserSession fbUserSessionA02 = BaseFragment.A02(this, 147777);
        DMU dmuA0T = AbstractC22357AkI.A0T(this.A04);
        C24750yX.A0G(dmuA0T, 2);
        CX3 cx3 = new CX3();
        cx3.A03 = dmuA0T;
        cx3.A02 = AbstractC22354AkF.A0F();
        cx3.A01 = AbstractC22363AkO.A0G(fbUserSessionA02);
        cx3.A00 = AbstractC22352AkD.A0D(C25675C3i.A00);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = cx3;
        this.A03 = (C468824j) BaseFragment.A03(this, 82229);
        this.A02 = AbstractC22358AkJ.A0d();
        this.A01 = (C23D) C272118f.A01(67221);
        DMU.A01(A1b(), AbstractC22357AkI.A0T(this.A04), EnumC25999CMt.A07, null, null);
        AbstractC22357AkI.A0T(this.A04).A0C("ENTRY_POINT", A08(this) ? "HARD_BLOCK_NUX" : "NUX");
        AbstractC165627oS.A0L().A05(this);
        DMU dmuA0T2 = AbstractC22357AkI.A0T(this.A04);
        C23D c23d = this.A01;
        if (c23d == null) {
            C24750yX.A0O("endgameGatingUtil");
            throw C0RU.createAndThrow();
        }
        dmuA0T2.A0C("VIRTUAL_DEVICE_STATE", C18N.A1X(AbstractC93744aC.A0L(c23d.A00), 36324024481633395L) ? "IMPLICIT_ONLY" : "OFFLINE");
        AbstractC22357AkI.A0T(this.A04).A09("NUX_IMPRESSION");
    }

    @Override // p000X.InterfaceC50462OTv
    public boolean Bqr() {
        AbstractC22357AkI.A0T(this.A04).A07("BACK_BUTTON_TAP");
        C77473il c77473il = this.A02;
        if (c77473il == null) {
            C24750yX.A0O("cooldownHelper");
            throw C0RU.createAndThrow();
        }
        c77473il.A00();
        if (A08(this)) {
            return false;
        }
        AbstractC22354AkF.A1S(EnumC26000CMu.A0X, this);
        return false;
    }

    @Override // com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        CX3 cx3 = this.A00;
        if (cx3 == null) {
            AbstractC22352AkD.A11();
            throw C0RU.createAndThrow();
        }
        DGL.A00(this, cx3.A00, E3Y.A00(this, 28), 73);
    }
}
