package p000X;

import android.graphics.Bitmap;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mci.LoggingOption;
import com.facebook.sdk.mca.MailboxSDK$MentionsParams;
import com.facebook.sdk.mca.MailboxSDK$XMASendOptions;
import com.facebook.sdk.mca.MailboxSDK$XMASenderCopyOptions;
import com.facebook.xapp.messaging.composer.broadcast.transportagnostic.sender.xma.data.SendTamXMAMessageParams;
import java.io.ByteArrayOutputStream;
import java.util.List;

/* renamed from: X.H5w */
/* loaded from: classes7.dex */
public final class C35884H5w implements InterfaceC44470KxC {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ InterfaceC114275Yq A01;
    public final /* synthetic */ ThreadKey A02;
    public final /* synthetic */ InterfaceC90164Io A03;
    public final /* synthetic */ MailboxCallback A04;
    public final /* synthetic */ LoggingOption A05;
    public final /* synthetic */ MailboxSDK$MentionsParams A06;
    public final /* synthetic */ H62 A07;
    public final /* synthetic */ SendTamXMAMessageParams A08;
    public final /* synthetic */ String A09;
    public final /* synthetic */ String A0A;
    public final /* synthetic */ String A0B;
    public final /* synthetic */ String A0C;

    public C35884H5w(FbUserSession fbUserSession, InterfaceC114275Yq interfaceC114275Yq, ThreadKey threadKey, InterfaceC90164Io interfaceC90164Io, MailboxCallback mailboxCallback, LoggingOption loggingOption, MailboxSDK$MentionsParams mailboxSDK$MentionsParams, H62 h62, SendTamXMAMessageParams sendTamXMAMessageParams, String str, String str2, String str3, String str4) {
        this.A08 = sendTamXMAMessageParams;
        this.A0C = str;
        this.A0B = str2;
        this.A03 = interfaceC90164Io;
        this.A01 = interfaceC114275Yq;
        this.A07 = h62;
        this.A00 = fbUserSession;
        this.A02 = threadKey;
        this.A0A = str3;
        this.A05 = loggingOption;
        this.A06 = mailboxSDK$MentionsParams;
        this.A09 = str4;
        this.A04 = mailboxCallback;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A00(Bitmap bitmap, Bitmap bitmap2, String str, String str2) {
        int i;
        C139056fG c139056fGAgD;
        C139066fH c139066fHA0E;
        C7AH c7ahA0D;
        MailboxSDK$XMASendOptions mailboxSDK$XMASendOptions = new MailboxSDK$XMASendOptions();
        SendTamXMAMessageParams sendTamXMAMessageParams = this.A08;
        boolean z = sendTamXMAMessageParams.A0N;
        String str3 = this.A0C;
        mailboxSDK$XMASendOptions.gatingType = Integer.valueOf(C34412GQc.A00(str3, z));
        mailboxSDK$XMASendOptions.gatingTitle = C34412GQc.A01(str3, this.A0B, z);
        MailboxSDK$XMASenderCopyOptions mailboxSDK$XMASenderCopyOptions = new MailboxSDK$XMASenderCopyOptions();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i2 = sendTamXMAMessageParams.A00;
        int i3 = i2 == 3003 ? 40 : 80;
        if (bitmap2 != null) {
            bitmap2.compress(Bitmap.CompressFormat.JPEG, i3, byteArrayOutputStream);
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        C24750yX.A0F(byteArray);
        if (byteArray.length == 0) {
            byteArray = C18N.A1V(C1DO.A0A, this.A03, 36315739500128476L) ? null : AbstractC93744aC.A1Z("no preview but will deliver", AnonymousClass062.A05);
        }
        mailboxSDK$XMASenderCopyOptions.previewData = byteArray;
        mailboxSDK$XMASenderCopyOptions.targetExpiryTimestampMs = sendTamXMAMessageParams.A05;
        mailboxSDK$XMASenderCopyOptions.defaultCta = sendTamXMAMessageParams.A0F;
        mailboxSDK$XMASenderCopyOptions.previewHeight = bitmap2 != null ? Integer.valueOf(bitmap2.getHeight()) : null;
        mailboxSDK$XMASenderCopyOptions.previewWidth = bitmap2 != null ? Integer.valueOf(bitmap2.getWidth()) : null;
        mailboxSDK$XMASenderCopyOptions.previewMimeType = str2;
        mailboxSDK$XMASenderCopyOptions.titleText = sendTamXMAMessageParams.A0I;
        mailboxSDK$XMASenderCopyOptions.subtitleText = sendTamXMAMessageParams.A0L;
        mailboxSDK$XMASenderCopyOptions.collapsibleId = sendTamXMAMessageParams.A06;
        InterfaceC114275Yq interfaceC114275Yq = this.A01;
        mailboxSDK$XMASenderCopyOptions.xmaDataClass = interfaceC114275Yq != 0 ? ((AbstractC187648sH) interfaceC114275Yq).A01.toString() : null;
        mailboxSDK$XMASenderCopyOptions.cta1Type = sendTamXMAMessageParams.A0E;
        mailboxSDK$XMASenderCopyOptions.cta1Title = sendTamXMAMessageParams.A0D;
        mailboxSDK$XMASenderCopyOptions.cta1ActionUrl = sendTamXMAMessageParams.A0B;
        mailboxSDK$XMASenderCopyOptions.cta1NativeUrl = sendTamXMAMessageParams.A0C;
        if (((interfaceC114275Yq == 0 || (c139056fGAgD = interfaceC114275Yq.AgD()) == null || (c139066fHA0E = c139056fGAgD.A0E()) == null || (c7ahA0D = c139066fHA0E.A0D()) == null) ? null : c7ahA0D.A09("subtitle_decoration_type", EnumC112775Qf.UNSET_OR_UNRECOGNIZED_ENUM_VALUE)) == EnumC112775Qf.META_AI_ICON) {
            mailboxSDK$XMASenderCopyOptions.headerAttributionMimeType = str;
            mailboxSDK$XMASenderCopyOptions.headerAttributionHeight = bitmap != null ? Integer.valueOf(bitmap.getHeight()) : null;
            mailboxSDK$XMASenderCopyOptions.headerAttributionWidth = bitmap != null ? Integer.valueOf(bitmap.getWidth()) : null;
            mailboxSDK$XMASenderCopyOptions.headerAttributionContentToken = GM2.A00(Bitmap.CompressFormat.JPEG, bitmap, (C37781kC) C273418w.A0D(this.A07.A05), 100);
            mailboxSDK$XMASenderCopyOptions.headerTitleText = sendTamXMAMessageParams.A0H;
        }
        if (i2 == 3003) {
            i = 2;
        } else {
            i = 0;
            if (i2 == 3046) {
                i = 17;
            }
        }
        FbUserSession fbUserSession = this.A00;
        H62 h62 = this.A07;
        ((C877146l) AbstractC29061Hl.A04(h62.A00, fbUserSession, 65701)).A0Q(this.A05, this.A06, mailboxSDK$XMASendOptions, mailboxSDK$XMASenderCopyOptions, C18O.A0c(AbstractC93724aA.A00(55)), ((C112785Qg) C273418w.A0D(h62.A08)).A01(this.A02), this.A0A, "", this.A09, i).A00(this.A04);
    }

    @Override // p000X.InterfaceC44470KxC
    public void BQH(Throwable th) {
        C18960nH.A0E("XmaMessageSendBinder", AnonymousClass001.A0Z(th, " Fail to fetch preview. ", AnonymousClass001.A0k()));
        C2D2 c2d2A03 = ((C4KU) C273418w.A0D(this.A07.A0A)).A03(1, 1);
        try {
            BR1(C24750yX.A07(c2d2A03.A09()), C24750yX.A07("image/jpeg"));
            c2d2A03.close();
        } catch (Throwable th2) {
            C2D2.A04(c2d2A03);
            throw th2;
        }
    }

    @Override // p000X.InterfaceC44470KxC
    public void BR1(List list, List list2) {
        String strA0w;
        C24750yX.A0G(list2, 1);
        if (list2.isEmpty() || (strA0w = C18N.A0w(list2, 0)) == null) {
            strA0w = "image/jpeg";
        }
        A00(list.size() > 1 ? (Bitmap) list.get(1) : null, !list.isEmpty() ? (Bitmap) list.get(0) : null, list2.size() > 1 ? (String) list2.get(1) : null, strA0w);
    }
}
