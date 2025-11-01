package p000X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.IEg, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38273IEg extends AbstractC37058Hhr {
    public final Context A00;
    public final GradientDrawable A01;
    public final FbUserSession A02;
    public final boolean A03;
    public final boolean A04;

    @NeverInline
    public C38273IEg(Context context, FbUserSession fbUserSession, boolean z, boolean z2) {
        C18P.A1J(context, fbUserSession);
        this.A00 = context;
        this.A04 = z;
        this.A02 = fbUserSession;
        this.A03 = z2;
        this.A01 = AbstractC36435HSq.A0c();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Context context;
        int i;
        C24750yX.A0G(canvas, 0);
        if (this.A04) {
            GradientDrawable gradientDrawable = this.A01;
            gradientDrawable.draw(canvas);
            int iA04 = (AbstractC81593qX.A04(C18N.A0F(this.A00), 300.0f) - AbstractC81593qX.A04(C18N.A0F(this.A00), 35.0f)) / 2;
            float fA04 = AbstractC81593qX.A04(C18N.A0F(this.A00), 10.0f);
            float fA042 = AbstractC81593qX.A04(C18N.A0F(this.A00), 58.0f) + iA04;
            boolean zA1X = C18N.A1X(C1CO.A03(), 72342681082274837L);
            if (this.A03) {
                context = this.A00;
                i = 2132024404;
            } else {
                boolean zA1X2 = C18N.A1X(C1CO.A03(), 72342681082209300L);
                context = this.A00;
                if (zA1X2) {
                    i = 2132024406;
                } else {
                    i = 2132024405;
                    if (zA1X) {
                        i = 2132018778;
                    }
                }
            }
            String strA0v = AbstractC22353AkE.A0v(context, i);
            C50122Iq c50122Iq = new C50122Iq();
            c50122Iq.A0G(strA0v);
            c50122Iq.A0A(AbstractC81593qX.A04(C18N.A0F(context), 15.0f));
            C41611rx c41611rx = C41601rw.A02;
            c50122Iq.A09(c41611rx.A01(context));
            int iA042 = AbstractC81593qX.A04(C18N.A0F(context), 280.0f);
            c50122Iq.A0B(iA042, iA042 <= 0 ? 0 : 1);
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            c50122Iq.A0E(alignment);
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            c50122Iq.A0F(truncateAt);
            Layout layoutA00 = c50122Iq.A00();
            if (layoutA00 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (!C18N.A1X(C1CO.A03(), 72342681082209300L)) {
                if (!zA1X) {
                    canvas.translate(fA04, fA042);
                    layoutA00.draw(canvas);
                    return;
                }
                C50122Iq c50122Iq2 = new C50122Iq();
                c50122Iq2.A0G(strA0v);
                c50122Iq2.A0A(AbstractC81593qX.A04(C18N.A0F(context), 19.0f));
                c50122Iq2.A09(c41611rx.A01(context));
                c50122Iq2.A0D(Typeface.DEFAULT_BOLD);
                int iA043 = AbstractC81593qX.A04(C18N.A0F(context), 280.0f);
                c50122Iq2.A0B(iA043, iA043 <= 0 ? 0 : 1);
                c50122Iq2.A0E(alignment);
                c50122Iq2.A0F(truncateAt);
                Layout layoutA002 = c50122Iq2.A00();
                if (layoutA002 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                canvas.translate(fA04, fA042);
                layoutA002.draw(canvas);
                return;
            }
            gradientDrawable.draw(canvas);
            int iA044 = iA04 + AbstractC81593qX.A04(C18N.A0F(this.A00), 24.0f);
            float fA043 = AbstractC81593qX.A04(C18N.A0F(this.A00), 100.0f);
            float fA044 = iA044 + AbstractC81593qX.A04(C18N.A0F(this.A00), 10.0f);
            float fA045 = AbstractC81593qX.A04(C18N.A0F(this.A00), 22.0f) + fA044;
            C50122Iq c50122Iq3 = new C50122Iq();
            c50122Iq3.A0G(context.getString(2132018778));
            c50122Iq3.A0A(AbstractC81593qX.A03(C18N.A0F(context)));
            c50122Iq3.A09(c41611rx.A03(context, EnumC41571rt.A1Z));
            c50122Iq3.A0D(Typeface.DEFAULT_BOLD);
            int iA045 = AbstractC81593qX.A04(C18N.A0F(context), 100.0f);
            c50122Iq3.A0B(iA045, iA045 <= 0 ? 0 : 1);
            c50122Iq3.A0E(alignment);
            c50122Iq3.A0F(truncateAt);
            Layout layoutA003 = c50122Iq3.A00();
            if (layoutA003 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            canvas.save();
            AbstractC36440HSv.A0p(canvas, layoutA003, fA043, fA044);
            canvas.save();
            AbstractC36440HSv.A0p(canvas, layoutA00, fA04, fA045);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.A04) {
            return AbstractC81593qX.A04(C18N.A0F(this.A00), 300.0f);
        }
        return 1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.A04) {
            return AbstractC81593qX.A04(C18N.A0F(this.A00), 300.0f);
        }
        return 1;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        C24750yX.A0G(rect, 0);
        this.A01.setBounds(rect);
    }
}
