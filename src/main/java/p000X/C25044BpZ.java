package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import java.util.ArrayList;

/* renamed from: X.BpZ */
/* loaded from: classes6.dex */
public final class C25044BpZ extends C1H4 {
    public final int A00;
    public final int A01;
    public final FbUserSession A02;
    public final C45761zk A03;
    public final C89744Gn A04;
    public final CLA A05;
    public final MigColorScheme A06;

    public C25044BpZ(FbUserSession fbUserSession, C45761zk c45761zk, C89744Gn c89744Gn, CLA cla, MigColorScheme migColorScheme, int i, int i2) {
        C18Q.A0W(fbUserSession, migColorScheme, c45761zk);
        this.A02 = fbUserSession;
        this.A06 = migColorScheme;
        this.A03 = c45761zk;
        this.A01 = i;
        this.A00 = i2;
        this.A05 = cla;
        this.A04 = c89744Gn;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        Context context = c41681s6A0N.A0C;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190091);
        float f = this.A01 + this.A00;
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6A0N, 0);
        MigColorScheme migColorScheme = this.A06;
        C45761zk c45761zk = this.A03;
        CLA cla = this.A05;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ShapeDrawable shapeDrawableA0G = AbstractC22358AkJ.A0G();
        shapeDrawableA0G.getPaint().setColor(migColorScheme.BOc());
        arrayListA0t.add(shapeDrawableA0G);
        ShapeDrawable shapeDrawableA0G2 = AbstractC22358AkJ.A0G();
        Paint paint = shapeDrawableA0G2.getPaint();
        CLA cla2 = CLA.A03;
        int i = -1;
        int i2 = -16089857;
        if (cla != cla2) {
            i2 = -1;
            i = -16777216;
        }
        paint.setColor(i2);
        arrayListA0t.add(shapeDrawableA0G2);
        arrayListA0t.add(c45761zk.A0A(EnumC34131dQ.A5n, i));
        int iA00 = C0CS.A00(context, 3.0f);
        LayerDrawable layerDrawable = new LayerDrawable((Drawable[]) arrayListA0t.toArray(new Drawable[0]));
        layerDrawable.setLayerInset(1, iA00, iA00, iA00, iA00);
        if (cla == cla2) {
            layerDrawable.setLayerInset(2, iA00, iA00, iA00, iA00);
        }
        c49312FhA05.A2S(layerDrawable);
        c49312FhA05.A2T(ImageView.ScaleType.CENTER);
        c49312FhA05.A1J(dimensionPixelSize);
        c49312FhA05.A19(dimensionPixelSize);
        if (cla == CLA.A02) {
            c49312FhA05.A0R();
            c49312FhA05.A1v(AnonymousClass277.START, f);
            c49312FhA05.A13(f);
        }
        c49312FhA05.A1a(this.A04);
        c49312FhA05.A17(2132027103);
        AbstractC165607oQ.A1M(c49312FhA05);
        return c49312FhA05.A2N();
    }
}
