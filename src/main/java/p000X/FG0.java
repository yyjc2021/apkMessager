package p000X;

import com.facebook.messaging.profile.ProfilePopoverFragment;

/* loaded from: classes7.dex */
public final class FG0 extends AbstractC39259Ike {
    public final /* synthetic */ ProfilePopoverFragment A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FG0(ProfilePopoverFragment profilePopoverFragment) {
        super(profilePopoverFragment);
        this.A00 = profilePopoverFragment;
    }

    @Override // p000X.AbstractC40276J7v
    public boolean A01(Integer num) {
        EVt eVt = this.A00.A00;
        if (eVt == null) {
            return true;
        }
        int iA00 = AbstractC30289EGt.A00(C0RG.A01);
        int iA002 = AbstractC30289EGt.A00(num);
        return (iA00 & iA002) == iA002 && eVt.A00 == 0;
    }
}
