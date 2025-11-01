package p000X;

import android.content.DialogInterface;
import com.facebook.messaging.customthreads.themepreview.ThemePreviewFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;

/* loaded from: classes5.dex */
public final class A6l implements DialogInterface.OnClickListener {

    /* renamed from: $t */
    public final int f715$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;
    public final boolean A05;

    public A6l(Object obj, Object obj2, Object obj3, Object obj4, String str, int i, boolean z) {
        this.f715$t = i;
        this.A02 = obj4;
        this.A03 = obj3;
        this.A00 = obj;
        this.A01 = obj2;
        this.A04 = str;
        this.A05 = z;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        if (this.f715$t != 0) {
            C8JM c8jm = (C8JM) this.A02;
            C209349xP c209349xP = (C209349xP) this.A03;
            String strA09 = ((C40611px) AbstractC165617oR.A0m(c209349xP.A00, (AnonymousClass473) this.A00, 66479)).A09();
            C8JM.A07(c8jm, "meetup_creator_end_room_leave_chosen", strA09);
            AbstractC165627oS.A1P(C78343kV.A03, "meetup_creator_end_room_leave_chosen", strA09);
            ((C176318La) ((C0M4) this.A01).get()).A05(this.A04, this.A05);
            return;
        }
        C24750yX.A0G(dialogInterface, 0);
        dialogInterface.dismiss();
        ThemePreviewFragment themePreviewFragment = (ThemePreviewFragment) this.A03;
        ThreadThemeInfo threadThemeInfo = (ThreadThemeInfo) this.A02;
        ThemePreviewFragment.A06(themePreviewFragment, (ThreadKey) this.A00, threadThemeInfo, this.A04, "no_longer_available_dialog", this.A05);
    }
}
