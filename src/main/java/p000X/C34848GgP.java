package p000X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.montage.logging.storyevent.MessengerStoryViewerLoggerData;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.GgP, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34848GgP implements HMQ {
    public final /* synthetic */ C31671EqY A00;
    public final /* synthetic */ EJK A01;
    public final /* synthetic */ C30281EGj A02;
    public final /* synthetic */ FZM A03;
    public final /* synthetic */ C27501CwE A04;
    public final /* synthetic */ InterfaceC36408HRi A05;
    public final /* synthetic */ C4H4 A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ boolean A09;

    public C34848GgP(C31671EqY c31671EqY, EJK ejk, C30281EGj c30281EGj, FZM fzm, C27501CwE c27501CwE, InterfaceC36408HRi interfaceC36408HRi, C4H4 c4h4, String str, String str2, boolean z) {
        this.A03 = fzm;
        this.A05 = interfaceC36408HRi;
        this.A08 = str;
        this.A04 = c27501CwE;
        this.A02 = c30281EGj;
        this.A07 = str2;
        this.A06 = c4h4;
        this.A09 = z;
        this.A01 = ejk;
        this.A00 = c31671EqY;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x010c  */
    @Override // p000X.HMQ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CaN(I04 i04) throws NumberFormatException {
        String str;
        String strA0m;
        Context context;
        PackageManager packageManager;
        HT4 ht4;
        FZM fzm = this.A03;
        InterfaceC36408HRi interfaceC36408HRi = this.A05;
        String strAaJ = interfaceC36408HRi.AaJ();
        if (strAaJ == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        EIM eimAyG = interfaceC36408HRi.AyG();
        if (eimAyG == null || (str = eimAyG.A05) == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        String str2 = this.A08;
        String str3 = ((EIG) interfaceC36408HRi).A01.A0G;
        if (str3 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        FXF fxf = fzm.A03;
        if (fxf == null) {
            GmS gmS = new GmS(fzm);
            fxf = new FXF();
            fxf.A01 = "reshared_story_view_story_tap";
            fxf.A02 = "snacks_actions";
            fxf.A00 = gmS;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            fzm.A03 = fxf;
        }
        G91 g91 = new G91();
        g91.A00("thread_id", str3);
        g91.A00("media_id", str);
        g91.A00("viewer_session_id", str2);
        g91.A00("story_owner", strAaJ);
        String queryParameter = null;
        GIB.A00(g91, fzm.A00, fxf, (GIB) C273418w.A0D(fzm.A01));
        C27501CwE c27501CwE = this.A04;
        String strLocaleSafe = this.A07;
        boolean z = this.A09;
        this.A01.A0t(-1602699443);
        C31671EqY c31671EqY = this.A00;
        if (c31671EqY != null) {
            ImmutableList immutableListA0x = c31671EqY.A0x();
            strA0m = (immutableListA0x.isEmpty() || (ht4 = (HT4) C18N.A0p(immutableListA0x)) == null) ? null : ht4.A0m();
        }
        if (z) {
            MontageViewerFragment montageViewerFragment = c27501CwE.A01;
            MessengerStoryViewerLoggerData messengerStoryViewerLoggerDataA0A = MontageViewerFragment.A0A(null, montageViewerFragment);
            if (messengerStoryViewerLoggerDataA0A != null) {
                FwR fwR = (FwR) montageViewerFragment.A1S.get();
                Preconditions.checkNotNull(montageViewerFragment.A06);
                ((C34351GJl) C273418w.A0D(fwR.A00)).A01(EnumC81693qi.A1W, C2KN.A05, C2KO.A04, C2KS.A0t, messengerStoryViewerLoggerDataA0A);
            }
            if (strA0m != null) {
                MontageViewerFragment.A0X(montageViewerFragment, C18N.A0a(strA0m));
                return;
            }
            return;
        }
        if (strLocaleSafe == null || (context = c27501CwE.A01.getContext()) == null || (packageManager = context.getPackageManager()) == null) {
            return;
        }
        boolean zA04 = C0Nt.A04(packageManager, "com.facebook.katana");
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(strLocaleSafe);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        String queryParameter2 = null;
        if (uriA04 != null) {
            queryParameter = uriA04.getQueryParameter("storyID");
            queryParameter2 = uriA04.getQueryParameter("bucketID");
        }
        if (!zA04 && strLocaleSafe.contains("storyviewer") && queryParameter != null && queryParameter2 != null) {
            strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("https://m.facebook.com/stories/view_tray/%s/?thread_id=%s", queryParameter2, queryParameter);
        }
        MontageViewerFragment montageViewerFragment2 = (MontageViewerFragment) c27501CwE.A00.get();
        if (montageViewerFragment2 != null) {
            MontageViewerFragment.A0d(montageViewerFragment2, strLocaleSafe);
        }
    }
}
