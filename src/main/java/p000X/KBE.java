package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.plugins.suggestasyoutype.topsheetcontainer.SAYTTopSheetContainerImplementation;
import com.facebook.messaging.business.plugins.suggestedreply.model.ReplyEntry;
import com.facebook.messaging.nativepagereply.keyboard.topsheet.model.BusinessInboxComposerTopSheetOpenParams;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes8.dex */
public final class KBE implements InterfaceC44436Kwe {
    public final /* synthetic */ long A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ IYB A03;
    public final /* synthetic */ C41664JlN A04;
    public final /* synthetic */ EBB A05;
    public final /* synthetic */ MigColorScheme A06;

    public KBE(Context context, FbUserSession fbUserSession, IYB iyb, C41664JlN c41664JlN, EBB ebb, MigColorScheme migColorScheme, long j) {
        this.A05 = ebb;
        this.A03 = iyb;
        this.A02 = fbUserSession;
        this.A00 = j;
        this.A01 = context;
        this.A04 = c41664JlN;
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
        C0OO.A01(replyEntry.A02, "catalog id must be not null");
        String str = replyEntry.A07;
        C0OO.A01(str, "PreviewImageUrl id must be not null");
        String str2 = replyEntry.A0A;
        C0OO.A01(str2, "catalog title must be not null");
        EBB ebb = this.A05;
        ebb.BSc("biim_suggest_as_you_type");
        this.A03.A03(this.A02, replyEntry.A09, this.A00);
        ebb.CgE(new BusinessInboxComposerTopSheetOpenParams(str, str2, this.A01.getString(2132033644)), AbstractC93724aA.A00(66));
        this.A04.A00();
    }
}
