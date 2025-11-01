package p000X;

import android.content.Context;
import android.text.format.DateFormat;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbui.widget.pagerindicator.TabbedViewPagerIndicator;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomViewPager;
import com.google.common.base.Preconditions;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ifr, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class DialogC39080Ifr extends AbstractDialogC37895Hzl {
    public C39209IjF A00;
    public InterfaceC44343Kv4 A01;
    public String A02;
    public final FbUserSession A03;

    /* JADX WARN: Finally extract failed */
    public DialogC39080Ifr(Context context, FbUserSession fbUserSession, InterfaceC44343Kv4 interfaceC44343Kv4, String str, Calendar calendar) {
        C5ER c5er = new C5ER(context);
        super(c5er, DialogC37024HhJ.A00(c5er, 0));
        this.A03 = fbUserSession;
        this.A01 = interfaceC44343Kv4;
        this.A02 = str;
        C39209IjF c39209IjF = new C39209IjF(getContext());
        c39209IjF.A02 = AbstractC36435HSq.A0s(630);
        c39209IjF.A0E(C01932._name_removed__res_0x7f1e0178);
        c39209IjF.setOrientation(1);
        CustomViewPager customViewPager = (CustomViewPager) AbstractC07540Bh.A02(c39209IjF, R.id._name_removed__res_0x7f0b0649);
        c39209IjF.A04 = customViewPager;
        ViewGroup.LayoutParams layoutParams = customViewPager.getLayoutParams();
        C24750yX.A0C(layoutParams);
        layoutParams.height = 0;
        customViewPager.A01 = true;
        customViewPager.setLayoutParams(layoutParams);
        c39209IjF.A01 = (TabbedViewPagerIndicator) AbstractC07540Bh.A02(c39209IjF, R.id._name_removed__res_0x7f0b0648);
        c39209IjF.A00 = 1;
        HTL htl = c39209IjF.A02;
        Preconditions.checkNotNull(htl);
        Context context2 = c39209IjF.getContext();
        Calendar calendar2 = calendar == null ? null : (Calendar) calendar.clone();
        int i = c39209IjF.A00;
        AbstractC272018e.A0F(htl);
        try {
            C37624Htx c37624Htx = new C37624Htx();
            c37624Htx.A0C = new FrameLayout[C37624Htx.A0D.size()];
            c37624Htx.A02 = Long.MIN_VALUE;
            c37624Htx.A01 = Long.MAX_VALUE;
            c37624Htx.A04 = context2;
            c37624Htx.A03 = context2;
            boolean zIs24HourFormat = DateFormat.is24HourFormat(context2);
            c37624Htx.A0B = zIs24HourFormat;
            c37624Htx.A09 = new SimpleDateFormat(zIs24HourFormat ? "HH:mm" : "hh:mm a", (Locale) AbstractC272018e.A05(98392));
            c37624Htx.A08 = new SimpleDateFormat("EEE MMM d", (Locale) AbstractC272018e.A05(98392));
            c37624Htx.A0A = calendar2 == null ? Calendar.getInstance((TimeZone) AbstractC272018e.A05(81931), (Locale) AbstractC272018e.A05(98392)) : calendar2;
            c37624Htx.A00 = i;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            c39209IjF.A03 = c37624Htx;
            c37624Htx.A07 = (TabbedViewPagerIndicator.TabsContainer) c39209IjF.A01.getChildAt(0);
            c39209IjF.A04.A0T(c39209IjF.A03);
            c39209IjF.A01.A07(c39209IjF.A04);
            this.A00 = c39209IjF;
            C41642Jky c41642Jky = super.A00;
            c41642Jky.A0F = c39209IjF;
            c41642Jky.A0V = true;
            A03(-1, this.A02, DialogInterfaceOnClickListenerC42096JvP.A00(this, 38));
            A03(-2, getContext().getString(2132021593), new GTN());
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }
}
