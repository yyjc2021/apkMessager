package p000X;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.widget.PopupWindow;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.fbui.widget.glyph.GlyphView;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hxp */
/* loaded from: classes8.dex */
public final class C37807Hxp extends AbstractC36456HTr {
    public Context A00;
    public ContentObserver A01;
    public PopupWindow A02;
    public C0U5 A03;
    public FbUserSession A04;
    public C4EB A05;
    public GlyphView A06;
    public C0M4 A07;
    public C0M4 A08;
    public C0M4 A09;
    public C0M4 A0A;
    public C0M4 A0B;
    public C40856JVi A0C;
    public C6IC A0D;

    @Deprecated
    public L6R A0E;
    public AnonymousClass899 A0F;
    public C37345HoM A0G;
    public List A0H;
    public ScheduledFuture A0I;
    public boolean A0J;

    public static void A00(C37807Hxp c37807Hxp) {
        PopupWindow popupWindow = c37807Hxp.A02;
        if (popupWindow == null || !popupWindow.isShowing()) {
            return;
        }
        c37807Hxp.A02.dismiss();
        A01(c37807Hxp);
        C6IC c6ic = c37807Hxp.A0D;
        if (c6ic != null) {
            C39121Igt c39121Igt = new C39121Igt();
            c39121Igt.A00 = true;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c6ic.A0A(c39121Igt);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A01(C37807Hxp c37807Hxp) {
        GlyphView glyphView;
        Context context;
        int i;
        PopupWindow popupWindow = c37807Hxp.A02;
        if (popupWindow == null || popupWindow.isShowing()) {
            AudioManager audioManager = ((J22) c37807Hxp.A09.get()).A00.A00;
            if (!audioManager.isStreamMute(3)) {
                boolean z = audioManager.getStreamVolume(3) == 0;
                glyphView = c37807Hxp.A06;
                context = glyphView.getContext();
                i = 2132021089;
                if (z) {
                    i = 2132021103;
                }
            }
        } else {
            glyphView = c37807Hxp.A06;
            context = glyphView.getContext();
            i = 2132021099;
        }
        C0AH.A0B(glyphView, new C37402Hpu(context.getString(i)));
    }

    public static void A02(C37807Hxp c37807Hxp) {
        Context context;
        if (c37807Hxp.A02 == null || c37807Hxp.A0G == null || (context = c37807Hxp.A00) == null) {
            return;
        }
        int width = c37807Hxp.A06.getWidth();
        int iA00 = C0CS.A00(context, 100.0f);
        int height = c37807Hxp.A06.getHeight() + iA00;
        c37807Hxp.A02.setWidth(width);
        c37807Hxp.A02.setHeight(iA00);
        c37807Hxp.A02.showAsDropDown(c37807Hxp.A06, 0, -height, 0);
        A04(c37807Hxp);
        A03(c37807Hxp);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A03(C37807Hxp c37807Hxp) {
        if (c37807Hxp.A0F != null || c37807Hxp.A0E != null) {
            GlyphView glyphView = c37807Hxp.A06;
            AudioManager audioManager = ((J22) c37807Hxp.A09.get()).A00.A00;
            if (!audioManager.isStreamMute(3)) {
                boolean z = audioManager.getStreamVolume(3) == 0;
                glyphView.setSelected(z);
            }
        }
        A01(c37807Hxp);
    }

    public static void A04(C37807Hxp c37807Hxp) {
        C37345HoM c37345HoM;
        if ((c37807Hxp.A0F == null && c37807Hxp.A0E == null) || (c37345HoM = c37807Hxp.A0G) == null) {
            return;
        }
        c37345HoM.setProgress(((AudioManager) c37807Hxp.A08.get()).getStreamVolume(3));
    }

    public void A05() {
        A00(this);
        this.A0E = null;
        this.A0F = null;
        Context context = this.A00;
        if (context instanceof FbFragmentActivity) {
            ((FbFragmentActivity) context).Co8(this);
        }
        this.A0J = false;
    }

    public void A06(L6R l6r, AnonymousClass899 anonymousClass899) {
        this.A0F = anonymousClass899;
        this.A0E = l6r;
        Context context = this.A00;
        if (context instanceof FbFragmentActivity) {
            ((FbFragmentActivity) context).A5G(this);
        }
        this.A0J = true;
    }
}
