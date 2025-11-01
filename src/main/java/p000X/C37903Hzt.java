package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.fbui.widget.glyph.GlyphView;

/* renamed from: X.Hzt, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public class C37903Hzt extends AbstractMenuC37525HsK {
    public int A00;
    public int A01;
    public int A02;
    public String A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;

    public C37903Hzt(Context context) {
        super(context);
        this.A01 = 0;
        this.A04 = false;
        this.A02 = 0;
        this.A05 = true;
        this.A00 = AbstractC165627oS.A03(context);
    }

    public static void A00(MenuItemC42184Jz3 menuItemC42184Jz3, C37602Htb c37602Htb, C37903Hzt c37903Hzt) {
        CharSequence contentDescription;
        boolean z = c37903Hzt.A05;
        GlyphView glyphView = c37602Htb.A01;
        if (z) {
            glyphView.setVisibility(0);
            Drawable icon = menuItemC42184Jz3.getIcon();
            if (icon != null) {
                glyphView.setImageDrawable(icon);
            }
        } else {
            glyphView.setVisibility(8);
        }
        GlyphView glyphView2 = c37602Htb.A00;
        if (glyphView2 != null) {
            ViewGroup.LayoutParams layoutParams = glyphView2.getLayoutParams();
            int i = c37903Hzt.A00;
            layoutParams.width = i;
            layoutParams.height = i;
            if (menuItemC42184Jz3.A00 != null) {
                glyphView2.setVisibility(0);
                glyphView2.setImageDrawable(menuItemC42184Jz3.A00);
                glyphView2.setBackgroundDrawable(menuItemC42184Jz3.A01);
            } else {
                glyphView2.setVisibility(8);
            }
        }
        if (!TextUtils.isEmpty(menuItemC42184Jz3.getTitle())) {
            c37602Htb.A02.setText(menuItemC42184Jz3.getTitle());
        }
        View view = c37602Htb.A0I;
        K0A.A02(view, menuItemC42184Jz3, c37903Hzt, 81);
        Integer num = menuItemC42184Jz3.A09;
        if (num == null) {
            num = C0RG.A01;
        }
        C2KC.A01(view, num);
        if (TextUtils.isEmpty(menuItemC42184Jz3.getContentDescription())) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            if (!TextUtils.isEmpty(menuItemC42184Jz3.getTitle())) {
                AbstractC49542Gf.A08(menuItemC42184Jz3.getTitle(), sbA0k, true);
            }
            if (!TextUtils.isEmpty(menuItemC42184Jz3.A07)) {
                AbstractC49542Gf.A08(menuItemC42184Jz3.A07, sbA0k, true);
            }
            contentDescription = sbA0k;
            if (!TextUtils.isEmpty(null)) {
                AbstractC49542Gf.A08(null, sbA0k, true);
                contentDescription = sbA0k;
            }
        } else {
            contentDescription = menuItemC42184Jz3.getContentDescription();
        }
        view.setContentDescription(contentDescription);
    }

    public void A0S(int i) {
        this.A04 = true;
        this.A03 = ECG.A0v(super.A03, i);
    }

    @Override // p000X.C4K7
    public int getItemViewType(int i) {
        if (this.A04 && i == 0) {
            return this.A06 ? 5 : 2;
        }
        getItem(i);
        MenuItemC42184Jz3 menuItemC42184Jz3 = (MenuItemC42184Jz3) getItem(i);
        if (menuItemC42184Jz3 != null && TextUtils.isEmpty(menuItemC42184Jz3.getTitle()) && menuItemC42184Jz3.getIcon() == null) {
            return 6;
        }
        getItem(i);
        AbstractC93764aE.A0i();
        if (this.A01 != 1) {
            return !C18N.A1X(C1CO.A08(), 36313561940696409L) ? 0 : 4;
        }
        return 1;
    }
}
