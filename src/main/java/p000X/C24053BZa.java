package p000X;

import android.graphics.Typeface;
import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;

/* renamed from: X.BZa, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24053BZa extends AbstractC88894Cm {
    public C41681s6 A00;
    public C25476BxE A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O, reason: merged with bridge method [inline-methods] */
    public C25476BxE A2N() {
        AbstractC88894Cm.A04(this.A02, this.A03);
        A0D();
        return this.A01;
    }

    public void A2P(float f) {
        this.A01.A02 = super.A02.A02(f);
        this.A02.set(3);
    }

    public void A2Q(int i) {
        this.A01.A01 = i;
        this.A02.set(2);
    }

    public void A2R(Typeface typeface) {
        this.A01.A03 = typeface;
        this.A02.set(4);
    }

    public void A2S(FbUserSession fbUserSession) {
        this.A01.A06 = fbUserSession;
        this.A02.set(0);
    }

    public void A2T(CharSequence charSequence) {
        this.A01.A07 = charSequence;
        this.A02.set(1);
    }
}
