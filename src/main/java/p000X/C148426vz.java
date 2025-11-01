package p000X;

import android.content.Context;
import android.net.Uri;
import android.webkit.URLUtil;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mci.LoggingOption;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.sdk.mca.MailboxSDK$MediaSendOptions;
import com.facebook.sdk.mca.MailboxSDK$Reply;
import com.facebook.xapp.messaging.threadview.model.attribution.AttributionApp;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.google.common.collect.ImmutableList;
import java.util.List;
import org.json.JSONException;

/* renamed from: X.6vz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C148426vz implements InterfaceC164347m0 {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final InterfaceC36410HRk A05;
    public final Context A06;
    public final FbUserSession A07;
    public final C113775Vj A08;
    public final C148436w0 A09;
    public final List A0A;

    public C148426vz(Context context, FbUserSession fbUserSession, C113775Vj c113775Vj, InterfaceC36410HRk interfaceC36410HRk, List list) {
        C24750yX.A0G(c113775Vj, 3);
        this.A06 = context;
        this.A07 = fbUserSession;
        this.A08 = c113775Vj;
        this.A05 = interfaceC36410HRk;
        this.A0A = list;
        this.A01 = AbstractC29061Hl.A00(context, fbUserSession, 65701);
        this.A04 = C273518x.A00(32774);
        this.A02 = C273518x.A00(68564);
        this.A00 = C273318u.A01(context, 68563);
        this.A03 = C273518x.A00(83085);
        this.A09 = new C148436w0(list);
    }

    @Override // p000X.InterfaceC164347m0
    public String Azg() {
        return "OpenSdkExternalGifMessageSendBinder";
    }

    @Override // p000X.InterfaceC164347m0
    public boolean BVN(InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(interfaceC164647mX, 0);
        if (interfaceC164647mX instanceof C5WZ) {
            ImmutableList immutableList = ((C5WZ) interfaceC164647mX).A01;
            if (immutableList.size() == 1) {
                Photo photo = (Photo) AbstractC12100Xa.A0Y(immutableList);
                if (photo.A0K && !URLUtil.isFileUrl(photo.A0G)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC164347m0
    public void CvH(FbUserSession fbUserSession, ThreadKey threadKey, C51R c51r, InterfaceC164647mX interfaceC164647mX, String str, String str2, boolean z) throws JSONException {
        long jA00;
        Object obj;
        EnumC113145Sj enumC113145Sj;
        Long lA0g;
        String str3;
        Long lA0g2;
        boolean zA0Q = C24750yX.A0Q(0, threadKey, interfaceC164647mX);
        C24750yX.A0G(fbUserSession, 3);
        String str4 = ((AbstractC187088rA) interfaceC164647mX).A0A;
        if (str4 != null) {
            int iHashCode = str4.hashCode();
            InterfaceC36410HRk interfaceC36410HRk = this.A05;
            if (interfaceC36410HRk != null) {
                AbstractC113835Vp.A00(interfaceC36410HRk, "SEND_MESSAGE_API_START", iHashCode);
            }
        }
        C5WZ c5wz = (C5WZ) interfaceC164647mX;
        String str5 = c5wz.A09;
        if (str5 != null) {
            this.A08.A02(this.A06, threadKey, null, str5, false);
        }
        Object objA0U = AbstractC12100Xa.A0U(c5wz.A01);
        C24750yX.A0C(objA0U);
        Photo photo = (Photo) objA0U;
        MediaResource mediaResource = photo.A06;
        if (mediaResource != null) {
            AttributionApp attributionApp = photo.A07;
            long jLongValue = (attributionApp == null || (str3 = attributionApp.A00) == null || (lA0g2 = AbstractC18180ln.A0g(str3)) == null) ? 0L : lA0g2.longValue();
            MailboxSDK$Reply mailboxSDK$ReplyA00 = C81I.A00.A00(interfaceC164647mX);
            String str6 = c5wz.A0A;
            if (str6 == null || (lA0g = AbstractC18180ln.A0g(str6)) == null) {
                C273418w.A0G(this.A04);
                jA00 = AbstractC09130Jc.A00();
            } else {
                jA00 = lA0g.longValue();
            }
            C273418w.A0G(this.A00);
            String string = null;
            LoggingOption loggingOptionA01 = C112735Qb.A01(c51r != null ? Integer.valueOf(c51r.f380id) : null, Integer.valueOf(this.A08.A00(threadKey, false)), Long.valueOf(jA00), str5, str2, str);
            boolean zA1W = C18O.A1W(mediaResource.A0Q, EnumC113715Vc.A04);
            String str7 = photo.A0E;
            C5WK c5wk = C5WK.A00;
            C131036Em c131036Em = (C131036Em) c5wz.B09(c5wk);
            Integer numValueOf = (c131036Em == null || (enumC113145Sj = c131036Em.A01) == null) ? null : Integer.valueOf(enumC113145Sj.serverConstant);
            Integer num = c5wz.B09(c5wk) != null ? 3 : null;
            String str8 = mediaResource.A0i;
            MailboxSDK$MediaSendOptions mailboxSDK$MediaSendOptions = new MailboxSDK$MediaSendOptions();
            Boolean boolValueOf = Boolean.valueOf(zA0Q);
            mailboxSDK$MediaSendOptions.shouldTranscode = boolValueOf;
            mailboxSDK$MediaSendOptions.sendByServer = boolValueOf;
            mailboxSDK$MediaSendOptions.shouldDedupe = boolValueOf;
            mailboxSDK$MediaSendOptions.useFilePathUpload = false;
            mailboxSDK$MediaSendOptions.attachmentType = num;
            mailboxSDK$MediaSendOptions.isHD = Boolean.valueOf(zA1W);
            mailboxSDK$MediaSendOptions.localPlaintextHash = str7;
            mailboxSDK$MediaSendOptions.powerUpStyle = numValueOf;
            mailboxSDK$MediaSendOptions.gifAltText = str8;
            String strA00 = this.A09.A00(interfaceC164647mX);
            String strA01 = ((C5WG) C273418w.A0D(this.A03)).A01(interfaceC164647mX);
            C877146l c877146l = (C877146l) C273418w.A0D(this.A01);
            String strA002 = C112785Qg.A00(this.A02, threadKey);
            C186288pk c186288pk = (C186288pk) c5wz.B09(C1298569k.A00);
            if (c186288pk != null && (obj = c186288pk.A00) != null) {
                string = obj.toString();
            }
            Uri uri = mediaResource.A0G;
            c877146l.A0L(uri, loggingOptionA01, mailboxSDK$MediaSendOptions, mailboxSDK$ReplyA00, Long.valueOf(jLongValue), Integer.valueOf(mediaResource.A00), Integer.valueOf(mediaResource.A04), strA002, string, uri.toString(), mediaResource.A0y, strA00, strA01).A00(new C187738sR(interfaceC164647mX, this, 21));
        }
    }
}
