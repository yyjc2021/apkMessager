package p000X;

import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.drawable.Animatable;
import android.view.ViewOutlineProvider;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Hb8 */
/* loaded from: classes8.dex */
public final class C36659Hb8 extends AbstractC36634Haj {
    public final C118825ig A00;
    public final HZy A01;
    public final boolean A02;

    @NeverInline
    public C36659Hb8(C118825ig c118825ig, HZy hZy) {
        super(c118825ig);
        this.A02 = !HYL.A0A(c118825ig);
        this.A00 = c118825ig;
        this.A01 = hZy;
    }

    public static final void A00(C118825ig c118825ig, HTZ htz, C36584HZu c36584HZu, C40751JQv c40751JQv) {
        if (htz.B0l(68) != null) {
            int iA00 = c40751JQv.A00;
            HTZ htzB0l = htz.B0l(68);
            if (htzB0l != null) {
                iA00 = AbstractC36660Hb9.A00(c118825ig, htzB0l, iA00);
            }
            c36584HZu.setOutlineAmbientShadowColor(iA00);
        }
        if (htz.B0l(69) != null) {
            int iA002 = c40751JQv.A01;
            HTZ htzB0l2 = htz.B0l(69);
            if (htzB0l2 != null) {
                iA002 = AbstractC36660Hb9.A00(c118825ig, htzB0l2, iA002);
            }
            c36584HZu.setOutlineSpotShadowColor(iA002);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(C118825ig c118825ig, HTZ htz, C36584HZu c36584HZu, HZy hZy) throws C39712Ith {
        int iA04 = AbstractC93754aD.A04(c36584HZu, htz, 1);
        C40751JQv c40751JQv = hZy.A05;
        C24750yX.A0B(c40751JQv);
        A02(c36584HZu, c40751JQv);
        float fA00 = AbstractC36540HXt.A00(htz, 0.0f, 48);
        if (fA00 != 0.0f) {
            c36584HZu.setElevation(fA00);
            c36584HZu.setOutlineProvider(new C37258Hlz(htz, 3));
            A00(c118825ig, htz, c36584HZu, c40751JQv);
        }
        float fA002 = AbstractC36540HXt.A00(htz, 0.0f, 46);
        if (!htz.getBoolean(43, false)) {
            if (fA002 != 0.0f) {
                c36584HZu.setOutlineProvider(new C37258Hlz(htz, 4));
                return;
            }
            return;
        }
        if (fA002 != 0.0f) {
            c36584HZu.setOutlineProvider(new C37259Hm0(htz, fA002, 1));
            float fA003 = AbstractC36540HXt.A00(htz, 0.0f, 40);
            int iA00 = AbstractC36583HZt.A00(htz.AwH(56), 0);
            if (fA003 == 0.0f && AbstractC36583HZt.A02(iA00)) {
                c36584HZu.setClipToOutline(true);
                return;
            }
            C36669HbI c36669HbI = c36584HZu.A00;
            c36669HbI.A04 = true;
            c36669HbI.A0B.setLayerType(iA04, null);
            HTZ htzB0l = htz.B0l(45);
            String string = htz.getString(44);
            int iA042 = string != null ? AbstractC22737Aql.A04(string) : 0;
            if (htzB0l != null) {
                try {
                } catch (C39712Ith unused) {
                    AbstractC36971HgL.A02("ThemedColorUtils", "Error parsing themed color");
                }
                if (AbstractC22737Aql.A08(htzB0l.A0E(), 0) == 0) {
                    if (AbstractC22737Aql.A08(htzB0l.A0G(), 0) != 0) {
                        iA042 = AbstractC36660Hb9.A00(c118825ig, htzB0l, 0);
                    }
                }
            }
            int iA002 = AbstractC36657Hb6.A00(c118825ig, htz);
            float[] fArrA02 = AbstractC36657Hb6.A02(htz.AwH(62));
            float fA004 = AbstractC36540HXt.A00(htz, 0.0f, 63);
            c36669HbI.A03 = iA00;
            c36669HbI.A02 = fA002;
            Paint paint = c36669HbI.A06;
            paint.setColor(iA042);
            if (iA042 == 0) {
                AbstractC36437HSs.A1E(paint, PorterDuff.Mode.CLEAR);
            }
            Paint paint2 = c36669HbI.A05;
            if (fA003 != 0.0f) {
                paint2.setColor(iA002);
            } else {
                paint2.setColor(0);
            }
            AbstractC36435HSq.A1Q(paint2);
            paint2.setStrokeWidth(fA003);
            if (fA003 > 0.0f && fArrA02 != null) {
                paint2.setPathEffect(new DashPathEffect(fArrA02, fA004));
            }
            Path path = c36669HbI.A08;
            path.setFillType(Path.FillType.EVEN_ODD);
            float f = fA003 / 2.0f;
            c36669HbI.A00 = f;
            c36669HbI.A01 = c36669HbI.A02 - f;
            path.reset();
        }
    }

    public static final void A02(C36584HZu c36584HZu, C40751JQv c40751JQv) {
        c40751JQv.A00 = c36584HZu.getOutlineAmbientShadowColor();
        c40751JQv.A01 = c36584HZu.getOutlineSpotShadowColor();
    }

    public static final void A03(C36584HZu c36584HZu, C40751JQv c40751JQv) {
        c36584HZu.setOutlineAmbientShadowColor(c40751JQv.A00);
        c36584HZu.setOutlineSpotShadowColor(c40751JQv.A01);
    }

    public static final void A04(C36584HZu c36584HZu, HZy hZy) {
        c36584HZu.setElevation(0.0f);
        c36584HZu.setClipToOutline(false);
        c36584HZu.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
        C40751JQv c40751JQv = hZy.A05;
        C24750yX.A0B(c40751JQv);
        A03(c36584HZu, c40751JQv);
    }

    @Override // p000X.InterfaceC89214Ea
    public /* bridge */ /* synthetic */ void DGL(Object obj, Object obj2, Object obj3, Object obj4) {
        C36584HZu c36584HZu = (C36584HZu) ((C36585HZv) obj);
        C36669HbI c36669HbI = c36584HZu.A00;
        c36669HbI.A04 = false;
        c36669HbI.A0B.setLayerType(0, null);
        HZy hZy = this.A01;
        A04(c36584HZu, hZy);
        Object obj5 = hZy.A03;
        Object obj6 = hZy.A02;
        if (obj5 instanceof Animatable) {
            ((Animatable) obj5).stop();
        }
        if (obj6 instanceof Animatable) {
            ((Animatable) obj6).stop();
        }
    }
}
