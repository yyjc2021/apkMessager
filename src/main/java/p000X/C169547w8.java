package p000X;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import com.facebook.xapp.messaging.reactions.customreactions.fragment.CustomReactionFragment;
import java.util.Map;
import java.util.Set;

/* renamed from: X.7w8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C169547w8 {
    public final Context A00;
    public final InterfaceC22284Aj4 A01;
    public final Drawable A02;
    public final C165697oZ A03;
    public final InterfaceC22207Ahi A04;
    public final C169537w7 A05;
    public final C146636st A06;
    public final InterfaceC22346Ak7 A07;
    public final InterfaceC90084Ig A08;
    public final boolean A09;
    public final boolean A0A;

    public C169547w8(Context context, Drawable drawable, C165697oZ c165697oZ, InterfaceC22284Aj4 interfaceC22284Aj4, InterfaceC22207Ahi interfaceC22207Ahi, C169537w7 c169537w7, C146636st c146636st, InterfaceC22346Ak7 interfaceC22346Ak7, InterfaceC90084Ig interfaceC90084Ig, boolean z, boolean z2) {
        C24750yX.A0G(interfaceC90084Ig, 1);
        C24750yX.A0G(interfaceC22346Ak7, 2);
        C24750yX.A0G(c169537w7, 3);
        C24750yX.A0G(c146636st, 4);
        C24750yX.A0G(interfaceC22284Aj4, 5);
        C24750yX.A0G(context, 6);
        C24750yX.A0G(drawable, 8);
        C24750yX.A0G(interfaceC22207Ahi, 9);
        this.A08 = interfaceC90084Ig;
        this.A07 = interfaceC22346Ak7;
        this.A05 = c169537w7;
        this.A06 = c146636st;
        this.A01 = interfaceC22284Aj4;
        this.A00 = context;
        this.A02 = drawable;
        this.A04 = interfaceC22207Ahi;
        this.A09 = z;
        this.A0A = z2;
        this.A03 = c165697oZ;
    }

    public LayerDrawable A00() {
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        Paint paint = shapeDrawable.getPaint();
        C24750yX.A0C(paint);
        InterfaceC22207Ahi interfaceC22207Ahi = this.A04;
        Context context = this.A00;
        paint.setColor(interfaceC22207Ahi.BCm(context));
        int iA00 = C0CS.A00(context, 4.0f);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{shapeDrawable, this.A02});
        layerDrawable.setLayerInset(1, iA00, iA00, iA00, iA00);
        return layerDrawable;
    }

    public void A01(InterfaceC22056Aes interfaceC22056Aes, InterfaceC22057Aet interfaceC22057Aet, Set set) {
        C0X0 c0x0BjJ = this.A08.BjJ();
        if (c0x0BjJ == null || c0x0BjJ.A0a("CustomReactionFragment") != null) {
            return;
        }
        BTN btn = new BTN(set);
        InterfaceC22207Ahi interfaceC22207Ahi = this.A04;
        InterfaceC22346Ak7 interfaceC22346Ak7 = this.A07;
        C146636st c146636st = this.A06;
        C169537w7 c169537w7 = this.A05;
        InterfaceC22284Aj4 interfaceC22284Aj4 = this.A01;
        boolean z = this.A09;
        C165697oZ c165697oZ = this.A03;
        CustomReactionFragment customReactionFragment = new CustomReactionFragment();
        customReactionFragment.A00 = btn;
        customReactionFragment.A03 = interfaceC22207Ahi;
        customReactionFragment.A08 = interfaceC22056Aes;
        customReactionFragment.A0A = interfaceC22346Ak7;
        customReactionFragment.A07 = c146636st;
        customReactionFragment.A09 = interfaceC22057Aet;
        customReactionFragment.A06 = c169537w7;
        customReactionFragment.A02 = interfaceC22284Aj4;
        customReactionFragment.A0C = true;
        customReactionFragment.A0B = z;
        customReactionFragment.A01 = c165697oZ;
        customReactionFragment.A1G(new C0A7(c0x0BjJ), "CustomReactionFragment", true);
    }

    public void A02(InterfaceC164647mX interfaceC164647mX, String str, String str2, String str3) {
        String str4 = str3;
        String str5 = str2;
        boolean zEquals = str.equals("reaction_tray_overreact");
        InterfaceC22284Aj4 interfaceC22284Aj4 = this.A01;
        Map mapAVY = interfaceC22284Aj4.AVY(str2, str3, zEquals);
        Map mapAVX = interfaceC22284Aj4.AVX(interfaceC164647mX);
        if (this.A0A) {
            str5 = null;
            str4 = null;
        }
        interfaceC22284Aj4.Bg8(str, "reaction", str5, str4, mapAVY, mapAVX);
    }
}
