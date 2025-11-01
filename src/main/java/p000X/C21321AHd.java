package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.AHd, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21321AHd implements InterfaceC53942ai {
    public final /* synthetic */ int A00;
    public final /* synthetic */ MigColorScheme A01;

    @NeverInline
    public C21321AHd(MigColorScheme migColorScheme, int i) {
        this.A01 = migColorScheme;
        this.A00 = i;
    }

    @Override // p000X.InterfaceC53942ai
    public Drawable AJZ(Context context, C53612aB c53612aB) {
        C24750yX.A0G(context, 0);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setCornerRadii(new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f});
        MigColorScheme migColorScheme = this.A01;
        gradientDrawable.setColor(migColorScheme.B98());
        return new LayerDrawable(new Drawable[]{gradientDrawable, C45801zo.A03.A03(C18N.A0F(context), context.getDrawable(this.A00), migColorScheme.AYk())});
    }

    @Override // p000X.InterfaceC53942ai
    public int Ab1() {
        return 0;
    }

    @Override // p000X.InterfaceC53942ai
    public float Ab2() {
        return 0.0f;
    }
}
