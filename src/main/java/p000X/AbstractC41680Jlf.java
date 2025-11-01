package p000X;

/* renamed from: X.Jlf, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41680Jlf {
    public final int A00;
    public final EnumC39870IwF A01;
    public final CharSequence A02;
    public final boolean A03;

    public AbstractC41680Jlf(EnumC39870IwF enumC39870IwF, CharSequence charSequence, boolean z) {
        this.A02 = charSequence;
        this.A01 = enumC39870IwF;
        this.A00 = Integer.MAX_VALUE;
        this.A03 = z;
    }

    public AbstractC41680Jlf(JSV jsv) {
        this.A02 = jsv.A02;
        this.A01 = jsv.A01;
        this.A00 = jsv.A00;
        this.A03 = jsv.A03;
    }

    public final void A00(C41921Jrm c41921Jrm) {
        C24750yX.A0G(c41921Jrm, 0);
        c41921Jrm.A01 = this.A00;
        c41921Jrm.A0F = this.A03;
        c41921Jrm.A05 = this.A01.locale;
    }
}
