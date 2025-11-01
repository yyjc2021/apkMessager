package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.plugins.suggestasyoutype.topsheetcontainer.SAYTTopSheetContainerImplementation;
import com.facebook.messaging.business.plugins.suggestedreply.model.ReplyEntry;
import com.facebook.messaging.nativepagereply.keyboard.topsheet.model.BusinessInboxComposerTopSheetOpenParams;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.p116ui.media.attachments.model.MediaUploadResult;
import com.google.common.base.Preconditions;

/* loaded from: classes8.dex */
public final class KBF implements InterfaceC44436Kwe {
    public final /* synthetic */ long A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ IYB A03;
    public final /* synthetic */ C41664JlN A04;
    public final /* synthetic */ EBB A05;
    public final /* synthetic */ MigColorScheme A06;

    public KBF(Context context, FbUserSession fbUserSession, IYB iyb, C41664JlN c41664JlN, EBB ebb, MigColorScheme migColorScheme, long j) {
        this.A05 = ebb;
        this.A04 = c41664JlN;
        this.A02 = fbUserSession;
        this.A03 = iyb;
        this.A00 = j;
        this.A01 = context;
        this.A06 = migColorScheme;
    }

    @Override // p000X.InterfaceC44436Kwe
    public void ByN(boolean z, Integer num) {
        if (z) {
            FbUserSession fbUserSession = this.A02;
            EBB ebb = this.A05;
            SAYTTopSheetContainerImplementation.A00(this.A01, fbUserSession, this.A04, ebb, this.A06);
        }
    }

    @Override // p000X.InterfaceC44436Kwe
    public void CYU(ReplyEntry replyEntry) {
        String str;
        String str2;
        EBB ebb = this.A05;
        ebb.CxZ(replyEntry.A06);
        ebb.Cy2();
        ebb.BSc("biim_suggest_as_you_type");
        C41664JlN c41664JlN = this.A04;
        FbUserSession fbUserSession = this.A02;
        c41664JlN.A00();
        this.A03.A03(fbUserSession, replyEntry.A09, this.A00);
        String str3 = replyEntry.A07;
        if (str3 != null && (str = replyEntry.A04) != null && (str2 = replyEntry.A03) != null) {
            ebb.BSd();
            Context context = this.A01;
            ebb.CgE(new BusinessInboxComposerTopSheetOpenParams(str3, context.getString(2132025708), context.getString(2132025709)), AbstractC93724aA.A00(66));
            ((C136726b0) ebb).A00.A1a();
            C5VS c5vs = new C5VS();
            Uri uriA04 = null;
            try {
                uriA04 = C0C4.A04(str);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            Preconditions.checkNotNull(uriA04);
            c5vs.A03(uriA04);
            c5vs.A0U = new MediaUploadResult(str2);
            c5vs.A02();
            ebb.A5a(AbstractC93734aB.A0p(c5vs));
        }
        c41664JlN.A00();
    }
}
