package p000X;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.photos.service.MediaMessageItem;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01903;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class E48 extends C0RQ implements Function2 {

    /* renamed from: $t */
    public final int f1577$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E48(int i, int i2, Object obj, Object obj2, Object obj3) {
        super(2);
        this.f1577$t = i2;
        this.A00 = i;
        this.A02 = obj;
        this.A03 = obj2;
        this.A01 = obj3;
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x0065  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        int i;
        switch (this.f1577$t) {
            case 0:
                AbstractC22352AkD.A1P(obj2);
                TRj.A00((InterfaceC10960Sg) obj, (UCE) this.A02, (U6D) this.A03, (Function2) this.A01, AbstractC58458THb.A01(this.A00 | 1));
                break;
            case 1:
                AbstractC22352AkD.A1P(obj2);
                AbstractC57508Spb.A00((InterfaceC10960Sg) obj, (Function0) this.A02, (Function1) this.A03, (InterfaceC60216UDy) this.A01, AbstractC58458THb.A01(this.A00 | 1));
                break;
            case 2:
                C120955my c120955my = (C120955my) obj;
                C0BU c0bu = (C0BU) obj2;
                boolean zA0V = C24750yX.A0V(c120955my, c0bu);
                int i2 = c0bu.A00;
                BQP bqp = (BQP) c0bu.A01;
                C29X c29x = (C29X) this.A02;
                C24844BmL c24844BmL = (C24844BmL) this.A03;
                int i3 = this.A00;
                BQO bqo = (BQO) this.A01;
                C41681s6 c41681s6 = c120955my.A00;
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
                FbUserSession fbUserSession = c24844BmL.A01;
                MigColorScheme migColorScheme = c24844BmL.A05;
                List list = c24844BmL.A0B;
                MediaMessageItem mediaMessageItem = list != null ? (MediaMessageItem) AbstractC12100Xa.A0a(list, i2) : null;
                float f = i3;
                float f2 = bqo.A00;
                float f3 = bqo.A06;
                InterfaceC44277Kty interfaceC44277Kty = c24844BmL.A04;
                boolean z = c24844BmL.A0C;
                InterfaceC147926v3 interfaceC147926v3 = c24844BmL.A06;
                AbstractC188088tg abstractC188088tg = c24844BmL.A08;
                C1727985d c1727985d = c24844BmL.A07;
                InterfaceC22192AhL interfaceC22192AhL = c24844BmL.A09;
                Long l = c24844BmL.A0A;
                AbstractC93764aE.A0k(zA0V ? 1 : 0, fbUserSession, migColorScheme, bqp);
                C24848BmP c24848BmP = new C24848BmP();
                c24848BmP.A04 = fbUserSession;
                c24848BmP.A03 = i2;
                c24848BmP.A08 = migColorScheme;
                c24848BmP.A06 = bqp;
                c24848BmP.A07 = mediaMessageItem;
                c24848BmP.A02 = f;
                c24848BmP.A00 = f2;
                c24848BmP.A01 = f3;
                c24848BmP.A05 = interfaceC44277Kty;
                c24848BmP.A0E = z;
                c24848BmP.A09 = interfaceC147926v3;
                c24848BmP.A0B = abstractC188088tg;
                c24848BmP.A0A = c1727985d;
                c24848BmP.A0C = interfaceC22192AhL;
                c24848BmP.A0D = l;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return AbstractC22354AkF.A0b(c24848BmP, c41681s6, c2h4A0V, c29x);
            case 3:
                C479229a c479229a = (C479229a) obj;
                long j = ((C49502Gb) obj2).A00;
                C24750yX.A0G(c479229a, 0);
                long jA07 = AbstractC165617oR.A07((C49502Gb.A01(j) / 2) - AbstractC22356AkH.A02(c479229a, AbstractC165627oS.A0D()));
                EnumC44251wz enumC44251wz = EnumC44251wz.A03;
                int i4 = 0;
                C2H6 c2h6A0f = AbstractC22352AkD.A0f(jA07);
                C2H6 c2h6A0f2 = AbstractC22352AkD.A0f(jA07);
                C120855mo c120855mo = (C120855mo) this.A01;
                ILW ilw = (ILW) this.A03;
                int i5 = this.A00;
                Object obj3 = this.A02;
                long jA04 = AbstractC165617oR.A04();
                C4FK c4fk = C120885mr.A0S;
                C41681s6 c41681s6AgU = c479229a.AgU();
                AnonymousClass050 anonymousClass050 = c41681s6AgU.A03.A01;
                C77983jn c77983jn = anonymousClass050.A02;
                boolean z2 = anonymousClass050.A0Y;
                C120905mt c120905mt = new C120905mt();
                for (Object obj4 : ilw.A02) {
                    int i6 = i4 + 1;
                    if (i4 < 0) {
                        AbstractC16250gj.A1L();
                        throw C0RU.createAndThrow();
                    }
                    C03R c03r = (C03R) obj4;
                    String str = ((J60) c03r.first).A06;
                    Typeface typeface = (Typeface) c03r.second;
                    boolean zA1P = AnonymousClass001.A1P(i4, i5);
                    C28u c28u = C28u.CENTER;
                    C29Y c29y = C29X.A02;
                    long jDoubleToRawLongBits = Double.doubleToRawLongBits(64.0d);
                    Integer num = C0RG.A00;
                    C29X c29xA00 = C61682qx.A00(null, num, 0, jDoubleToRawLongBits);
                    Integer num2 = C0RG.A0C;
                    C29X c29xA0W = AbstractC22360AkL.A0W(C61692qy.A01(C61682qx.A00(c29xA00, num2, 0, jDoubleToRawLongBits), C0RG.A06, Boolean.valueOf(zA1P), 2), new C22691Apr(i4, 10, obj3), 2);
                    C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6AgU);
                    long jA072 = AbstractC22357AkI.A07();
                    C29X c29xA002 = C61682qx.A00(C61682qx.A00(null, num, 0, jA072), num2, 0, jA072);
                    C41681s6 c41681s62 = c2h4A0V2.A00;
                    Context context = c41681s62.A0C;
                    int i7 = C01903.msgr_editor_tools_main_icon_background;
                    if (zA1P) {
                        i7 = C01903.msgr_editor_tools_main_icon_background_selected;
                    }
                    Drawable drawable = context.getDrawable(i7);
                    if (drawable == null) {
                        throw AnonymousClass001.A0O();
                    }
                    AbstractC22363AkO.A0w(drawable, c41681s62, c2h4A0V2, c29xA002, 0);
                    int i8 = -1;
                    if (zA1P) {
                        i8 = -16777216;
                    }
                    long jA05 = AbstractC22356AkH.A05();
                    C29X c29xA0N = AbstractC165637oT.A0N(null, AbstractC22357AkI.A0c(), num, c28u, 1);
                    C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s62, "Aa", 0, i8);
                    AbstractC165637oT.A1D(c2h4A0V2, c2imA0Y, 0, jA05);
                    AbstractC165647oU.A0r(typeface, c2h4A0V2, c2imA0Y, jA04);
                    c2imA0Y.A2Q();
                    AbstractC165647oU.A16(c2imA0Y, 1, false);
                    AbstractC165647oU.A17(c2imA0Y, AbstractC165627oS.A07(c2h4A0V2, c2imA0Y, jA04), true, false);
                    AbstractC165637oT.A14(null, c2h4A0V2, c29xA0N, c2imA0Y);
                    c120905mt.A02(C2H5.A0B(c41681s6AgU, c2h4A0V2, c29xA0W), str);
                    i4 = i6;
                }
                return new C120995n2(c4fk, null, null, null, null, null, null, AnonymousClass657.A09(c41681s6AgU, c77983jn, enumC44251wz, 0, 2147483646, AbstractC165617oR.A02(c479229a, jA04), z2), c120905mt, c120855mo, null, c2h6A0f, c2h6A0f2, null, null, null, false, false, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false);
            case 4:
                C23019AvY c23019AvY = (C23019AvY) obj2;
                C24750yX.A0G(c23019AvY, 1);
                Layout layout = (Layout) this.A01;
                if (layout != null) {
                    BtY btY = (BtY) this.A03;
                    long j2 = btY.A02;
                    int i9 = btY.A01;
                    boolean z3 = btY.A05;
                    C23903BQg c23903BQg = new C23903BQg();
                    c23903BQg.A02 = j2;
                    c23903BQg.A01 = i9;
                    c23903BQg.A04 = z3;
                    c23903BQg.A03 = 1000L;
                    c23903BQg.A00 = 8.0f;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C41681s6 c41681s63 = ((C479229a) this.A02).A06;
                    String str2 = btY.A04;
                    int i10 = this.A00;
                    C24750yX.A0G(str2, 1);
                    c23019AvY.A07 = c41681s63;
                    int color = layout.getPaint().getColor();
                    C2KV c2kv = c23019AvY.A0A;
                    c2kv.A08(null, layout, null, null, str2, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, color, color, 0, -1, false);
                    c23019AvY.A09 = c23903BQg.A04;
                    c23019AvY.A02 = layout.getWidth();
                    c23019AvY.A01 = layout.getHeight();
                    if (layout.getWidth() <= i10 || (i = c23903BQg.A01) == 0) {
                        ValueAnimator valueAnimator = c23019AvY.A04;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        c23019AvY.A04 = null;
                        c23019AvY.A00 = 0;
                        c23019AvY.A06 = null;
                        c23019AvY.A05 = null;
                        c23019AvY.invalidateSelf();
                    } else {
                        C41731sB c41731sB = c41681s63.A0E;
                        int iA01 = c41731sB.A01(3.0f);
                        float f4 = c23903BQg.A00;
                        c23019AvY.A00 = Math.max(0, layout.getWidth() - ((i10 - (iA01 * 2)) - (c41731sB.A01(f4) * 2)));
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, -1.0f, 0.0f);
                        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
                        valueAnimatorOfFloat.setDuration(c23903BQg.A02);
                        valueAnimatorOfFloat.setStartDelay(c23903BQg.A03);
                        C22808As2.A01(valueAnimatorOfFloat, c23019AvY, 13);
                        valueAnimatorOfFloat.setRepeatCount(i - 1);
                        valueAnimatorOfFloat.setRepeatMode(1);
                        valueAnimatorOfFloat.addListener(new C23008AvM(c23903BQg, c23019AvY, 1));
                        c23019AvY.A08 = false;
                        ValueAnimator valueAnimator2 = c23019AvY.A04;
                        if (valueAnimator2 != null) {
                            valueAnimator2.cancel();
                        }
                        c23019AvY.A04 = valueAnimatorOfFloat;
                        int i11 = 0;
                        if (c23019AvY.A06 == null) {
                            Paint paint = new Paint();
                            int i12 = 0;
                            if (Color.alpha(0) < 255) {
                                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.MULTIPLY));
                                i12 = -1;
                                i11 = 16777215;
                            }
                            int iA012 = c41731sB.A01(f4);
                            c23019AvY.A03 = iA012;
                            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, iA012, 0.0f, new int[]{i11, i12}, (float[]) null, Shader.TileMode.CLAMP);
                            Matrix matrix = new Matrix();
                            c23019AvY.A05 = matrix;
                            linearGradient.setLocalMatrix(matrix);
                            paint.setShader(linearGradient);
                            c23019AvY.A06 = paint;
                        }
                    }
                    ValueAnimator valueAnimator3 = c23019AvY.A04;
                    Layout layout2 = c2kv.A09;
                    if ((layout2 != null ? layout2.getWidth() : 0) > AbstractC22355AkG.A01(c23019AvY) && valueAnimator3 != null) {
                        if (valueAnimator3.isPaused()) {
                            valueAnimator3.resume();
                        } else if (!valueAnimator3.isStarted()) {
                            C0ID.A00(valueAnimator3);
                        } else if (c23019AvY.A08 && c23019AvY.A09) {
                            c23019AvY.A08 = false;
                            C0ID.A00(valueAnimator3);
                        }
                    }
                } else {
                    ValueAnimator valueAnimator4 = c23019AvY.A04;
                    if (valueAnimator4 != null) {
                        valueAnimator4.cancel();
                    }
                    c23019AvY.A04 = null;
                    c23019AvY.A0A.A07();
                    c23019AvY.A06 = null;
                    c23019AvY.A05 = null;
                    c23019AvY.A08 = false;
                }
                return new C2K7(new C22443Alj(c23019AvY, 35));
            case 5:
                AbstractC22352AkD.A1P(obj2);
                TUA.A03((InterfaceC10960Sg) obj, (C58441TFw) this.A03, (Function0) this.A02, (Function2) this.A01, AbstractC58458THb.A01(this.A00 | 1));
                break;
            default:
                View view = (View) obj;
                boolean zA1U = AnonymousClass001.A1U(obj2);
                C24750yX.A0G(view, 0);
                C141626jv c141626jvA00 = AbstractC41826JoJ.A00(IQ1.A07);
                int i13 = this.A00;
                AbstractC41143Jcs.A00(c141626jvA00, i13);
                c141626jvA00.A05((JPD) this.A02);
                c141626jvA00.A03();
                IQ1 iq1 = (IQ1) this.A03;
                AbstractC189058vW abstractC189058vW = iq1.A03;
                if (abstractC189058vW != null) {
                    abstractC189058vW.A00(0, 61, zA1U ? "rich_response_media_overflow" : AbstractC10760Rg.A0V("rich_response_media_", i13));
                }
                InterfaceC44640Kzz interfaceC44640Kzz = iq1.A02;
                Boolean boolValueOf = interfaceC44640Kzz != null ? Boolean.valueOf(interfaceC44640Kzz.D90()) : null;
                Boolean boolA0K = AnonymousClass001.A0K();
                if (C24750yX.areEqual(boolValueOf, boolA0K)) {
                    C2JG c2jg = (C2JG) this.A01;
                    c2jg.A03(boolA0K);
                    List list2 = iq1.A05;
                    if (i13 == 3) {
                        boolean z4 = list2.size() > 4;
                        interfaceC44640Kzz.APJ(list2, new C43984Kob(c2jg, 29), i13, z4);
                        break;
                    }
                } else if (interfaceC44640Kzz != null) {
                    interfaceC44640Kzz.CEE(view, iq1.A01, iq1.A05, i13, zA1U);
                    break;
                }
                break;
        }
        return C0Es.A00;
    }
}
