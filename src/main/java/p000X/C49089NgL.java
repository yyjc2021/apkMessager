package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import com.facebook.browser.lite.bondi.lite.staticaction.BookmarkStaticAction$IsUrlSavedCallbackHandler;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;
import java.util.HashSet;
import java.util.List;

/* renamed from: X.NgL, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49089NgL implements InterfaceC44638Kzx {
    public Bundle A00;
    public BookmarkStaticAction$IsUrlSavedCallbackHandler A01;
    public NOT A02;
    public OZQ A03;
    public InterfaceC50561OYr A04;
    public InterfaceC50550OYb A05;
    public HashSet A06;

    public static final String A00(C49089NgL c49089NgL) {
        C48706NLt c48706NLt = C48706NLt.A08;
        return (c48706NLt == null || !c48706NLt.A03()) ? ((LLK) c49089NgL.A05).A0l : c48706NLt.A03.A02;
    }

    public static final void A01(C49089NgL c49089NgL, String str, boolean z) {
        C48210Mvz c48210Mvz;
        OZ4 oz4;
        HashSet hashSet = c49089NgL.A06;
        if (z) {
            hashSet.add(str);
        } else {
            hashSet.remove(str);
        }
        C45180LUy c45180LUy = ((LLK) c49089NgL.A04).A0K;
        if (c45180LUy == null || (c48210Mvz = c45180LUy.A05) == null) {
            return;
        }
        InterfaceC44638Kzx interfaceC44638Kzx = c48210Mvz.A05;
        List list = c48210Mvz.A0M;
        if (interfaceC44638Kzx == null || list == null || list.isEmpty() || (oz4 = c45180LUy.A09) == null) {
            C18960nH.A0G("IAW_BONDI", "Top header actions not set up when initializing BondiViewController!");
        } else {
            oz4.Clt();
        }
    }

    @Override // p000X.InterfaceC44638Kzx
    public String AkF(Context context) {
        C24750yX.A0G(context, 0);
        boolean z = !this.A06.contains(A00(this));
        int i = R.string._name_removed__res_0x7f140035;
        if (z) {
            i = R.string._name_removed__res_0x7f140027;
        }
        return C18N.A0t(context, i);
    }

    @Override // p000X.InterfaceC44638Kzx
    public Drawable As5(Context context) {
        C24750yX.A0G(context, 0);
        boolean z = !this.A06.contains(A00(this));
        int i = C01892.fb_ic_bookmark_filled_24;
        if (z) {
            i = C01892.fb_ic_bookmark_outline_24;
        }
        return AbstractC47016Maj.A00(context, i);
    }

    @Override // p000X.InterfaceC44638Kzx
    public View.OnClickListener B3D() {
        return ViewOnClickListenerC48818NbV.A00(this, 6);
    }

    @Override // p000X.InterfaceC44638Kzx
    public Drawable B3t(Context context) {
        C24750yX.A0G(context, 0);
        return As5(context);
    }

    @Override // p000X.InterfaceC44638Kzx
    public void CI7(String str) {
        if (str != null) {
            NOT not = this.A02;
            NOT.A01(new LUM(not, this.A01, str), not);
        }
    }

    @Override // p000X.InterfaceC44638Kzx
    public boolean isEnabled() {
        return true;
    }
}
