package p000X;

import android.graphics.Color;
import android.graphics.Paint;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.memories.model.MemoryViewModel;
import redex.C$StoreFenceHelper;

/* renamed from: X.9NU, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9NU extends C1H4 {
    public static final int A06 = Color.parseColor("#F5F6F1");
    public float A00;
    public float A01;
    public FbUserSession A02;
    public CallerContext A03;
    public MemoryViewModel A04;
    public EnumC198219Yb A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61672qw.A00(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(C0RG.A00, 100.0f, zA1b ? 1 : 0)), C0RG.A01, 100.0f, zA1b ? 1 : 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        MemoryViewModel memoryViewModel = this.A04;
        C1076953w c1076953wA03 = C5LL.A03(C5LL.A02(memoryViewModel.A0F, null), C5LL.A02(memoryViewModel.A0B, null));
        C53G c53gA0E = AbstractC165607oQ.A0E();
        EnumC198219Yb enumC198219Yb = this.A05;
        c53gA0E.A01(enumC198219Yb.imageConfig.A03);
        AbstractC165607oQ.A1J(c53gA0E, AbstractC165637oT.A05(c2h4A0V, r1.A00));
        float f = this.A00;
        if (f != 0.0f || this.A01 != 0.0f) {
            float f2 = this.A01;
            C194779Gr c194779Gr = new C194779Gr();
            c194779Gr.A00 = f;
            c194779Gr.A01 = f2;
            c194779Gr.A02 = new Paint(1);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ((HTF) c53gA0E).A0A = c194779Gr;
        }
        C53F c53f = new C53F(c53gA0E);
        C53E c53eA06 = C53C.A06(c2h4A0V.A00);
        c53eA06.A2S(c1076953wA03);
        boolean z = memoryViewModel.A0N;
        C200399eH c200399eH = enumC198219Yb.imageConfig;
        c53eA06.A0q(z ? c200399eH.A01 : c200399eH.A02);
        c53eA06.A0V(memoryViewModel.A00);
        c53eA06.A0j(0.0f);
        c53eA06.A2R(c53f);
        c53eA06.A2T(this.A03);
        c53eA06.A2A("memory-image-view");
        c53eA06.A2Q(new C193809Cx(zA1b ? 1 : 0));
        if (enumC198219Yb == EnumC198219Yb.A03) {
            c53eA06.A10(12.0f);
            c53eA06.A0y(12.0f);
            c53eA06.A0x(64.0f);
            c53eA06.A15(A06);
            c53eA06.A0l(AbstractC165607oQ.A02(EnumC45451zD.A07));
        }
        AbstractC165627oS.A1E(c53eA06, c2h4A0V);
        return C2H5.A0B(c41681s6, c2h4A0V, c29xA00);
    }
}
