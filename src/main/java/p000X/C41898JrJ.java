package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.JrJ */
/* loaded from: classes8.dex */
public final class C41898JrJ {
    public float A00;
    public int A01;
    public String A02;
    public boolean A03;
    public float A04;
    public J76 A05;
    public final Context A06;
    public final Path A07;
    public final C0M4 A08;
    public final C273418w A09;
    public final InterfaceC44314KuZ A0A;
    public final J76 A0B;
    public final J76 A0C;
    public final InterfaceC164477mF A0D;
    public final Rect A0E;
    public final RectF A0F;
    public final C0M4 A0G;
    public final C0M4 A0H;
    public final C0M4 A0I;
    public final J76 A0J;
    public final J76 A0K;
    public final J76 A0L;
    public final J76 A0M;
    public final int[] A0N;

    public C41898JrJ(Context context, InterfaceC44314KuZ interfaceC44314KuZ, Integer num) {
        C24750yX.A0G(num, 3);
        this.A06 = context;
        this.A0A = interfaceC44314KuZ;
        this.A09 = AbstractC36436HSr.A0f(context);
        this.A0N = new int[2];
        this.A0E = AbstractC36435HSq.A0Y();
        this.A0F = AbstractC36435HSq.A0a();
        this.A07 = AbstractC36435HSq.A0W();
        this.A0D = new C39039IfB(this);
        this.A0B = A00(context, C01882._name_removed__res_0x7f19000d);
        this.A0C = A00(context, C01882._name_removed__res_0x7f1900fe);
        this.A0M = A00(context, 2132344837);
        this.A0L = A00(context, C01882._name_removed__res_0x7f190037);
        this.A0G = C43226KbD.A00(this, 15);
        this.A0H = C43226KbD.A00(this, 17);
        this.A08 = C43226KbD.A00(this, 16);
        this.A02 = "num";
        this.A0I = C43226KbD.A00(this, 18);
        this.A05 = A00(context, C01882._name_removed__res_0x7f1900ef);
        this.A0J = A00(context, C01882._name_removed__res_0x7f190037);
        this.A0K = A00(context, C01882._name_removed__res_0x7f19000d);
    }

    public static J76 A00(Context context, int i) {
        C43223KbA c43223KbA = new C43223KbA(context, i);
        J76 j76 = new J76();
        j76.A00 = c43223KbA;
        return j76;
    }

    private final String A01() {
        J5E j5e = (J5E) AbstractC165627oS.A12(this.A06, 114856);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA04 = C273418w.A04(this.A09);
        if (this.A01 <= 0 || C24750yX.areEqual(this.A02, "dot")) {
            return null;
        }
        int i = this.A01;
        boolean z = this.A03;
        C24750yX.A0G(fbUserSessionA04, 0);
        C02M.A05("CaspianTabViewUtil.getBadgeNumberAsString", -455456364);
        int iA08 = z ? 99 : 9;
        try {
            String strValueOf = (String) (z ? j5e.A02.get() : j5e.A01.get());
            if (C18N.A1X(C273418w.A09(j5e.A03), 36310813178791420L)) {
                C273418w.A0G(j5e.A03);
                AbstractC93764aE.A0h();
                iA08 = C18N.A08(C1CO.A08(), 36592288159630068L);
                strValueOf = j5e.A00.getResources().getString(2132033853, Integer.valueOf(iA08));
                C24750yX.A0C(strValueOf);
            }
            if (i > iA08) {
                C24750yX.A0F(strValueOf);
            } else {
                strValueOf = String.valueOf(i);
            }
            C02M.A00(-376968141);
            return strValueOf;
        } catch (Throwable th) {
            C02M.A00(893987111);
            throw th;
        }
    }

    public final void A02(Canvas canvas) {
        GradientDrawable gradientDrawable;
        if (this.A01 > 0 && !C24750yX.areEqual(this.A02, "num")) {
            ((Drawable) this.A0I.get()).draw(canvas);
            return;
        }
        String strA01 = A01();
        float f = this.A00;
        if (f <= 0.0f || strA01 == null || strA01.length() == 0) {
            return;
        }
        canvas.save();
        float f2 = this.A00;
        int[] iArr = this.A0N;
        canvas.scale(f2, f2, iArr[0], iArr[1]);
        canvas.rotate(40.0f - (f * 40.0f), iArr[0], iArr[1]);
        C0M4 c0m4 = this.A0G;
        Drawable drawable = (Drawable) c0m4.get();
        Rect rect = this.A0E;
        drawable.setBounds(rect);
        Object obj = c0m4.get();
        if ((obj instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) obj) != null) {
            gradientDrawable.setCornerRadius(AbstractC36435HSq.A01(rect.height()));
        }
        ((Drawable) c0m4.get()).draw(canvas);
        canvas.drawText(strA01, iArr[0], this.A04, (Paint) this.A08.get());
        canvas.restore();
    }

    public final void A03(Rect rect) throws Resources.NotFoundException {
        if (this.A01 > 0) {
            int i = (rect.right + rect.left) / 2;
            int i2 = (rect.bottom + rect.top) / 2;
            if (C24750yX.areEqual(this.A02, "dot")) {
                int iA00 = this.A05.A00() + this.A06.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190129);
                C0M4 c0m4 = this.A0I;
                Drawable drawable = (Drawable) c0m4.get();
                J76 j76 = this.A0J;
                int iA002 = (j76.A00() + i) - iA00;
                J76 j762 = this.A0K;
                drawable.setBounds(iA002, (i2 - j762.A00()) - iA00, i + j76.A00() + iA00, (i2 - j762.A00()) + iA00);
                RectF rectF = this.A0F;
                AbstractC36436HSr.A15(rectF, (Drawable) c0m4.get());
                Path path = this.A07;
                path.reset();
                path.addOval(new RectF(rectF), Path.Direction.CW);
                return;
            }
            String strA01 = A01();
            if (strA01 == null || strA01.length() == 0) {
                return;
            }
            int iA04 = AbstractC81593qX.A04(C18N.A0F(this.A06), 0.0f);
            J76 j763 = this.A0M;
            int iA0E = AbstractC36435HSq.A0E((int) ((Paint) this.A08.get()).measureText(strA01), this.A0L.A00(), j763.A00() * 2) / 2;
            int[] iArr = this.A0N;
            iArr[0] = i + this.A0B.A00();
            int iA003 = i2 + this.A0C.A00();
            iArr[1] = iA003;
            Rect rect2 = this.A0E;
            rect2.left = iArr[0] - iA0E;
            rect2.top = iA003 - j763.A00();
            rect2.right = iArr[0] + iA0E;
            rect2.bottom = iArr[1] + j763.A00();
            int i3 = -iA04;
            rect2.inset(i3, i3);
            this.A04 = iArr[1] + C18N.A00(ECG.A0s(this.A0H));
        }
    }
}
