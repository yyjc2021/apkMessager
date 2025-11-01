package p000X;

import android.app.Dialog;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.dialog.MenuDialogFragment;
import com.facebook.messaging.dialog.MenuDialogParams;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.GaZ, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class ViewOnClickListenerC34501GaZ implements View.OnClickListener {
    public C0X0 A00;
    public FbUserSession A01;
    public FbTextView A02;
    public C7ZB A03;
    public L6Q A04;
    public MenuDialogFragment A05;

    /* JADX WARN: Removed duplicated region for block: B:6:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A00(C1518378o c1518378o, String str) {
        boolean z;
        String string = this.A02.getText().toString();
        if (!C24750yX.areEqual(str, string)) {
            z = C24750yX.areEqual(AbstractC10760Rg.A0Z("\u2713 ", str), string);
        }
        GSX gsxA01 = GSX.A01();
        gsxA01.A05 = str;
        if (z) {
            gsxA01.A05 = AbstractC10760Rg.A0Z("\u2713 ", str);
        }
        ECI.A1P(gsxA01, c1518378o);
    }

    public final void A01() {
        Dialog dialog;
        MenuDialogFragment menuDialogFragment = this.A05;
        if (menuDialogFragment == null || (dialog = menuDialogFragment.mDialog) == null || !dialog.isShowing()) {
            return;
        }
        try {
            MenuDialogFragment menuDialogFragment2 = this.A05;
            C24750yX.A0F(menuDialogFragment2);
            menuDialogFragment2.A10();
        } catch (Exception e) {
            e.getMessage();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0058  */
    /* JADX WARN: Type inference failed for: r6v11, types: [int] */
    /* JADX WARN: Type inference failed for: r6v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v9, types: [int] */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onClick(View view) throws NumberFormatException {
        List list;
        Integer num;
        String str;
        int iA05 = C0DX.A05(1985367050);
        if (this.A04 == null) {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A0B(-208087070, iA05);
            throw illegalStateExceptionA0O;
        }
        C7ZB c7zb = this.A03;
        FbUserSession fbUserSession = this.A01;
        C24750yX.A0G(fbUserSession, 0);
        C115545c3 c115545c3 = c7zb.A05;
        VideoPlayerParams videoPlayerParams = c7zb.A04;
        String str2 = videoPlayerParams.A0u;
        C77173i9 c77173i9 = videoPlayerParams.A0d;
        L6Q l6q = c7zb.A08;
        PlayerOrigin playerOriginB6J = l6q.B6J();
        C6I3 c6i3B6N = l6q.B6N();
        l6q.Ahp();
        c115545c3.A0k(fbUserSession, c6i3B6N, playerOriginB6J, c77173i9, str2, c7zb.A0A, videoPlayerParams.A1i);
        C1518378o c1518378o = new C1518378o();
        c1518378o.A02 = "";
        A00(c1518378o, AbstractC93744aC.A0k(c7zb.A00.getResources(), 2132035223));
        L6Q l6q2 = c7zb.A08;
        List listAah = l6q2.Aah();
        if (listAah != null) {
            boolean zIsEmpty = listAah.isEmpty();
            list = listAah;
            if (zIsEmpty) {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                int iMin = Math.min(l6q2.BNm(), l6q2.BNG());
                list = arrayListA0t;
                if (iMin > 0) {
                    arrayListA0t.add(AbstractC10760Rg.A09('p', iMin));
                    list = arrayListA0t;
                }
            }
        }
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            C155837Qv c155837Qv = c7zb.A07;
            C24750yX.A0G(strA0h, 0);
            int i = c155837Qv.A00;
            String strA18 = strA0h;
            if (!AbstractC18130li.A0Q(strA0h)) {
                ?? A1W = AbstractC93744aC.A1W("\u2713 ");
                if (strA0h.startsWith("\u2713 ")) {
                    strA18 = AbstractC93734aB.A18(strA0h, "\u2713 ".length());
                }
                int iA08 = AbstractC18130li.A08(strA18, "(", 0, false);
                for (int i2 = iA08 >= 0 ? iA08 + 1 : 0; i2 < strA18.length() && Character.isDigit(strA18.charAt(i2)); i2++) {
                    A1W = (A1W * 10) + (strA18.charAt(i2) - '0');
                }
                num = A1W > 0 ? A1W < i ? C0RG.A01 : C0RG.A00 : C0RG.A0C;
            }
            if (num != C0RG.A0C) {
                switch (num.intValue()) {
                    case 0:
                        str = "HD";
                        break;
                    case 1:
                        str = "SD";
                        break;
                    default:
                        str = "AUTO";
                        break;
                }
                strA0h = AbstractC10760Rg.A0l(str, " (", strA0h, ')');
            }
            arrayListA0t2.add(strA0h);
        }
        Iterator it2 = arrayListA0t2.iterator();
        while (it2.hasNext()) {
            A00(c1518378o, AnonymousClass001.A0h(it2));
        }
        MenuDialogFragment menuDialogFragmentA06 = MenuDialogFragment.A06(new MenuDialogParams(c1518378o));
        this.A05 = menuDialogFragmentA06;
        C24750yX.A0F(menuDialogFragmentA06);
        menuDialogFragmentA06.A02 = new C35099GkZ(this, 2);
        try {
            MenuDialogFragment menuDialogFragment = this.A05;
            C24750yX.A0F(menuDialogFragment);
            menuDialogFragment.A0x(this.A00, "video_resolution_menu");
        } catch (IllegalStateException e) {
            e.getMessage();
        }
        C0DX.A0B(222518870, iA05);
    }
}
