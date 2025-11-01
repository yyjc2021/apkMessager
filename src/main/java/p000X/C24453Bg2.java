package p000X;

import android.animation.Animator;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$drawable.C01903;

/* renamed from: X.Bg2, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24453Bg2 extends C1H4 {
    public Animator.AnimatorListener A00;
    public FbUserSession A01;
    public EnumC25993CMn A02;
    public EnumC25993CMn A03;
    public CharSequence A04;

    /* JADX WARN: Removed duplicated region for block: B:13:0x0034  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        int i;
        float f;
        C24070BZr c24070BZrA05 = C22537AnH.A05(AbstractC22352AkD.A0N(c479229a));
        EnumC25993CMn enumC25993CMn = this.A03;
        int iOrdinal = enumC25993CMn.ordinal();
        if (iOrdinal == 0) {
            i = C01903.mai_28dp_action_chip_spin_flip_kf;
        } else if (iOrdinal == 1) {
            i = C01903.mai_28dp_action_chip_spin_twist_kf;
        } else {
            if (iOrdinal != 2) {
                throw C18N.A16();
            }
            i = C01903.mai_28dp_ambient_spin_kf;
        }
        c24070BZrA05.A2O(i);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_CROP;
        C22537AnH c22537AnH = c24070BZrA05.A00;
        c22537AnH.A03 = scaleType;
        C24070BZr.A07(c24070BZrA05, 0);
        c22537AnH.A02 = this.A00;
        EnumC25993CMn enumC25993CMn2 = EnumC25993CMn.A03;
        if (enumC25993CMn != enumC25993CMn2) {
            f = this.A02 != enumC25993CMn2 ? 1.0f : 0.5f;
        }
        c22537AnH.A00 = f;
        c24070BZrA05.A2L(this.A04);
        c24070BZrA05.A0R();
        c24070BZrA05.A0z(5.0f);
        AbstractC165617oR.A1A(c24070BZrA05);
        return C24070BZr.A06(c24070BZrA05);
    }
}
