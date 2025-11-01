package p000X;

import android.content.Context;
import android.graphics.Rect;
import android.widget.ImageView;
import com.facebook.common.callercontext.ContextChain;

/* renamed from: X.ArP, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22772ArP extends AbstractC89014Dc implements C4E5 {
    public Rect A00;
    public C1075753k A01;
    public final ContextChain A02;
    public final InterfaceC44428KwW A03;
    public final InterfaceC60151UAv A04;
    public final C53F A05;
    public final InterfaceC162197iL A06;
    public final Object A07;
    public final String A08;
    public final boolean A09;
    public final long A0A;
    public final C4E5 A0B;
    public static final C22779ArW A0E = new C22779ArW();
    public static final C22778ArV A0C = new C22778ArV();
    public static final C22780ArX A0D = new C22780ArX();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22772ArP(ContextChain contextChain, InterfaceC44428KwW interfaceC44428KwW, InterfaceC60151UAv interfaceC60151UAv, C53F c53f, InterfaceC162197iL interfaceC162197iL, Object obj, String str, long j, boolean z) {
        super(C0RG.A01);
        C24750yX.A0G(interfaceC162197iL, 2);
        this.A0A = j;
        this.A06 = interfaceC162197iL;
        this.A04 = interfaceC60151UAv;
        this.A03 = interfaceC44428KwW;
        this.A05 = c53f;
        this.A09 = z;
        this.A07 = obj;
        this.A02 = contextChain;
        this.A08 = str;
        A0I(new C49452Fw(A0D, this));
        A0I(new C49452Fw(A0E, this));
        A0H(new C49452Fw(A0C, this));
        this.A0B = this;
    }

    public static final boolean A05(C22772ArP c22772ArP, C22772ArP c22772ArP2) {
        return (C24750yX.areEqual(c22772ArP.A06, c22772ArP2.A06) && C24750yX.areEqual(c22772ArP.A05, c22772ArP2.A05) && c22772ArP.A09 == c22772ArP2.A09 && C24750yX.areEqual(c22772ArP.A04, c22772ArP2.A04) && C24750yX.areEqual(c22772ArP.A03, c22772ArP2.A03)) ? false : true;
    }

    @Override // p000X.AbstractC89014Dc
    public long A0M() {
        return this.A0A;
    }

    @Override // p000X.AbstractC89014Dc
    public C4E5 A0N() {
        return this.A0B;
    }

    @Override // p000X.C4E5
    public /* synthetic */ boolean ADZ() {
        return false;
    }

    @Override // p000X.C4E5
    public /* bridge */ /* synthetic */ Object AJp(Context context) {
        ImageView imageViewA0E = AbstractC22359AkK.A0E(context);
        imageViewA0E.setScaleType(ImageView.ScaleType.FIT_XY);
        imageViewA0E.setImageDrawable(C1075053c.A01().AK9(this.A08));
        return imageViewA0E;
    }

    @Override // p000X.C4E5
    public /* synthetic */ Object B6a() {
        return getClass();
    }

    @Override // p000X.C4E5
    public /* synthetic */ AbstractC63052tF B6b() {
        return C49382Fo.A00;
    }

    @Override // p000X.C4E5
    public /* synthetic */ C2K3 Byd(int i) {
        return C2K4.A00(this, i);
    }

    @Override // p000X.C4E5
    public /* synthetic */ int Chd() {
        return 3;
    }
}
