package p000X;

import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EbRestoreOptionsFragment;

/* renamed from: X.CvE, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27445CvE {
    public final /* synthetic */ EbRestoreOptionsFragment A00;

    public C27445CvE(EbRestoreOptionsFragment ebRestoreOptionsFragment) {
        this.A00 = ebRestoreOptionsFragment;
    }

    public void A00(CKL ckl) {
        CZK czk = this.A00.A02;
        if (czk == null) {
            AbstractC22352AkD.A11();
            throw C0RU.createAndThrow();
        }
        AbstractC22357AkI.A0G(czk.A04).A01(czk.A01, ckl);
    }
}
