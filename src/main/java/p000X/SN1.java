package p000X;

import android.content.Context;
import com.facebook.activation.otms.model.OTMSContextualEntrypoint;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import java.util.List;

/* loaded from: classes11.dex */
public final class SN1 extends AnonymousClass794 {
    public static final List A06 = AbstractC16250gj.A1H(EnumC56751SUl.A0O, EnumC56751SUl.A03, EnumC56751SUl.A02, EnumC56751SUl.A0E, EnumC56751SUl.A0J, EnumC56751SUl.A0I, EnumC56751SUl.A0N, EnumC56751SUl.A0L, EnumC56751SUl.A0H, EnumC56751SUl.A0G, EnumC56751SUl.A0M, EnumC56751SUl.A0K, EnumC56751SUl.A0D, EnumC56751SUl.A0C, EnumC56751SUl.A0B, EnumC56751SUl.A04, EnumC56751SUl.A05, EnumC56751SUl.A06, EnumC56751SUl.A07, EnumC56751SUl.A08, EnumC56751SUl.A09, EnumC56751SUl.A0A, EnumC56751SUl.A0F);
    public final Context A00;
    public final OTMSContextualEntrypoint A01;
    public final FbUserSession A02;
    public final HOW A03;
    public final InterfaceC112105Nb A04;
    public final MailboxThreadSourceKey A05;

    public SN1(Context context, OTMSContextualEntrypoint oTMSContextualEntrypoint, FbUserSession fbUserSession, MailboxThreadSourceKey mailboxThreadSourceKey) {
        C18P.A1I(fbUserSession, context);
        this.A02 = fbUserSession;
        this.A00 = context;
        this.A05 = mailboxThreadSourceKey;
        this.A01 = oTMSContextualEntrypoint;
        this.A04 = ((C112095Na) C1C7.A02(context, fbUserSession, 68019)).A00(mailboxThreadSourceKey);
        this.A03 = new AK5(this, 1);
    }

    @Override // p000X.AnonymousClass794
    public void A0A() {
        this.A04.A6p(this.A03);
    }

    @Override // p000X.AnonymousClass794
    public void A0B() {
        this.A04.Cp8(this.A03);
    }
}
