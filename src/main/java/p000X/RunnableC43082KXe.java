package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.facebook.common.callercontext.CallerContext;
import redex.C$StoreFenceHelper;

/* renamed from: X.KXe, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43082KXe implements Runnable {
    public static final String __redex_internal_original_name = "FDSIcon$render$$inlined$traceRender$1";
    public final /* synthetic */ C41797Jnk A00;
    public final /* synthetic */ IRE A01;
    public final /* synthetic */ C479229a A02;
    public final /* synthetic */ C03G A03;

    public RunnableC43082KXe(C41797Jnk c41797Jnk, IRE ire, C479229a c479229a, C03G c03g) {
        this.A00 = c41797Jnk;
        this.A03 = c03g;
        this.A01 = ire;
        this.A02 = c479229a;
    }

    /* JADX WARN: Not initialized variable reg: 8, insn: 0x016e: IGET (r0 I:X.Jnk) = (r8 I:X.KXe) X.KXe.A00 X.Jnk, block:B:53:0x016e */
    /* JADX WARN: Type inference failed for: r8v0, types: [X.KXe] */
    @Override // java.lang.Runnable
    public final void run() {
        ?? r8;
        EnumC39823IvU enumC39823IvU;
        C1GB c1gbA0T;
        Drawable drawableA05;
        Drawable.ConstantState constantState;
        try {
            C41797Jnk c41797Jnk = this.A00;
            int i = c41797Jnk.A00;
            c41797Jnk.A03(i);
            c41797Jnk.A05("component", "FDSIconKComponent");
            c41797Jnk.A00();
            C03G c03g = this.A03;
            IRE ire = this.A01;
            C479229a c479229a = this.A02;
            if (C18N.A1X(C41868Jqo.A00(), 72342273060381219L)) {
                C17340kF c17340kF = new C17340kF(Math.min(Math.max((int) ((Runtime.getRuntime().freeMemory() / 1048576) * 200), 1), 2000));
                K4Z k4zA0b = AbstractC36438HSt.A0b();
                JWP jwp = ire.A00;
                EnumC40081Izv enumC40081Izv = ire.A02;
                EnumC40079Izt enumC40079Izt = ire.A01;
                Context context = c479229a.A06.A0C;
                Resources resourcesA0F = C18N.A0F(context);
                EnumC41571rt enumC41571rt = ire.A03;
                EnumC39822IvT enumC39822IvT = (enumC41571rt == null || !((enumC41571rt == EnumC41571rt.A1B || enumC41571rt == EnumC41571rt.A1W || enumC41571rt == EnumC41571rt.A1z) && ire.A05 == EnumC39822IvT.A07)) ? ire.A05 : EnumC39822IvT.A03;
                C41611rx c41611rx = C41601rw.A02;
                if (enumC41571rt == null) {
                    throw AnonymousClass001.A0O();
                }
                int iA03 = c41611rx.A03(context, enumC41571rt);
                AbstractC93764aE.A0j(1, jwp, enumC40081Izv, enumC40079Izt);
                C24750yX.A0G(enumC39822IvT, 5);
                C40280J8a c40280J8a = new C40280J8a();
                c40280J8a.A01 = jwp;
                c40280J8a.A03 = enumC40081Izv;
                c40280J8a.A02 = enumC40079Izt;
                c40280J8a.A00 = iA03;
                c40280J8a.A04 = enumC39822IvT;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (jwp.A00 != null) {
                    Drawable.ConstantState constantState2 = (Drawable.ConstantState) c17340kF.A03(c40280J8a);
                    if ((constantState2 == null || (drawableA05 = constantState2.newDrawable(resourcesA0F)) == null) && (drawableA05 = IRE.A05(jwp, k4zA0b, enumC40079Izt, enumC40081Izv, c40280J8a, enumC39822IvT, c479229a, iA03)) != null && (constantState = drawableA05.getConstantState()) != null) {
                        c17340kF.A05(c40280J8a, constantState);
                    }
                } else {
                    drawableA05 = IRE.A05(jwp, k4zA0b, enumC40079Izt, enumC40081Izv, c40280J8a, enumC39822IvT, c479229a, iA03);
                }
                ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
                C29Y c29y = C29X.A02;
                C29X c29xA00 = C61672qw.A00(null, C0RG.A01, 0.0f, 1);
                Integer num = C0RG.A0C;
                C29X c29xA0O = AbstractC165637oT.A0O(C61682qx.A00(C61672qw.A00(c29xA00, num, 0.0f, 1), C0RG.A00, 0, AbstractC22352AkD.A04(enumC40079Izt.mSizeDp + 0.0f)), num, enumC40079Izt.mSizeDp + 0.0f, 0);
                HTO hto = ire.A04;
                c1gbA0T = new C49342Fk(drawableA05, scaleType, c29xA0O.A00(hto != null ? hto.A01 : null), true);
            } else {
                I1T i1tA01 = AbstractC41831JpM.A01(c479229a.A06);
                JWP jwp2 = ire.A00;
                C24750yX.A0G(jwp2, 0);
                ((I13) i1tA01).A01 = jwp2;
                i1tA01.A0u(ire.A02);
                i1tA01.A0t(ire.A01);
                i1tA01.A0v(ire.A03);
                switch (AbstractC36436HSr.A0D(ire.A05, 0)) {
                    case 0:
                        enumC39823IvU = EnumC39823IvU.A07;
                        break;
                    case 1:
                        enumC39823IvU = EnumC39823IvU.A02;
                        break;
                    case 2:
                        enumC39823IvU = EnumC39823IvU.A03;
                        break;
                    case 3:
                        enumC39823IvU = EnumC39823IvU.A04;
                        break;
                    case 4:
                        enumC39823IvU = EnumC39823IvU.A06;
                        break;
                    case 5:
                        enumC39823IvU = EnumC39823IvU.A05;
                        break;
                    default:
                        throw C18N.A16();
                }
                ((I13) i1tA01).A05 = enumC39823IvU;
                HTO hto2 = ire.A04;
                i1tA01.A0c(hto2 != null ? hto2.A01 : null);
                c1gbA0T = i1tA01.A0T(CallerContext.A08);
            }
            c03g.element = c1gbA0T;
            c41797Jnk.A02(i);
        } catch (Throwable th) {
            AbstractC36435HSq.A1U(r8.A00);
            throw th;
        }
    }
}
