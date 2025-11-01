package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxSDKAttachmentPreview;
import com.facebook.msys.mca.MailboxSDKVideoAttachment;
import com.facebook.msys.mca.MailboxSDKVideoAttachmentMessageOptionalParams;
import com.facebook.msys.mca.MailboxSDKVideoSource;
import com.facebook.msys.mci.LoggingOption;
import com.facebook.msys.mci.VideoEdits;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.sdk.mca.MailboxSDK$MediaSendOptions;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.model.video.VideoAttachment;
import java.util.Collections;
import redex.C$StoreFenceHelper;

/* renamed from: X.6w2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C148456w2 implements InterfaceC164347m0 {
    public final Context A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C113775Vj A08;
    public final InterfaceC36410HRk A09;
    public final FbUserSession A0A;
    public final C148406vx A0B;
    public final HeterogeneousMap A0C;

    public C148456w2(Context context, FbUserSession fbUserSession, C113775Vj c113775Vj, C148386vv c148386vv, InterfaceC36410HRk interfaceC36410HRk, HeterogeneousMap heterogeneousMap) {
        C24750yX.A0G(c148386vv, 2);
        C24750yX.A0G(heterogeneousMap, 4);
        C24750yX.A0G(c113775Vj, 5);
        this.A0A = fbUserSession;
        this.A00 = context;
        this.A0C = heterogeneousMap;
        this.A08 = c113775Vj;
        this.A09 = interfaceC36410HRk;
        this.A02 = AbstractC29061Hl.A00(context, fbUserSession, 65701);
        this.A07 = C273518x.A00(32774);
        this.A04 = C273518x.A00(68564);
        this.A01 = C273318u.A01(context, 68563);
        this.A06 = C273518x.A00(83085);
        this.A03 = C273318u.A01(context, 98413);
        this.A05 = C273318u.A00(66038);
        this.A0B = new C148406vx(context);
    }

    @Override // p000X.InterfaceC164347m0
    public String Azg() {
        return "SdkVideoMessageSendBinder";
    }

    @Override // p000X.InterfaceC164347m0
    public boolean BVN(InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(interfaceC164647mX, 0);
        return interfaceC164647mX instanceof C113945We;
    }

    @Override // p000X.InterfaceC164347m0
    public void CvH(FbUserSession fbUserSession, ThreadKey threadKey, C51R c51r, InterfaceC164647mX interfaceC164647mX, String str, String str2, boolean z) throws Throwable {
        long jA00;
        int i;
        int i2;
        Long lA0g;
        boolean zA0Q = C24750yX.A0Q(0, threadKey, interfaceC164647mX);
        C24750yX.A0G(fbUserSession, 3);
        C113945We c113945We = (C113945We) interfaceC164647mX;
        C24750yX.A0G(c113945We, 0);
        String str3 = c113945We.A09;
        String str4 = c113945We.A0A;
        if (str4 == null || (lA0g = AbstractC18180ln.A0g(str4)) == null) {
            C273418w.A0G(this.A07);
            jA00 = AbstractC09130Jc.A00();
        } else {
            jA00 = lA0g.longValue();
        }
        Long lValueOf = Long.valueOf(jA00);
        if (str3 != null) {
            this.A08.A02(this.A00, threadKey, lValueOf, str3, false);
        }
        String strA00 = C112785Qg.A00(this.A04, threadKey);
        C143026mR c143026mR = (C143026mR) c113945We.B09(C1296468p.A00);
        Integer num = c143026mR != null ? c143026mR.A00 : null;
        Integer numValueOf = null;
        if (num != null) {
            int iIntValue = num.intValue();
            int i3 = 1;
            if (iIntValue == zA0Q) {
                i3 = 0;
            } else if (iIntValue != 2) {
                if (iIntValue == 3) {
                    numValueOf = 2;
                }
            }
            numValueOf = Integer.valueOf(i3);
        }
        Context context = this.A00;
        VideoAttachment videoAttachment = c113945We.A00;
        C148406vx c148406vx = this.A0B;
        boolean zA1S = AnonymousClass001.A1S(((AbstractC187088rA) interfaceC164647mX).B09(C1520279j.A00));
        C24750yX.A0G(c148406vx, 5);
        if (videoAttachment == null) {
            throw AnonymousClass001.A0L("Video attachment is null.");
        }
        MediaResource mediaResourceA02 = videoAttachment.A0E;
        if (mediaResourceA02 == null) {
            throw AnonymousClass001.A0P("Uploaded Media Resource was null");
        }
        if (videoAttachment.A0L) {
            mediaResourceA02 = c148406vx.A02(mediaResourceA02, zA0Q);
        }
        String strA02 = GRE.A02(context, mediaResourceA02);
        if (!AnonymousClass001.A1V(strA02)) {
            strA02 = "";
        }
        String str5 = mediaResourceA02.A0y;
        String str6 = str5;
        if (str5 == null) {
            str6 = "";
        }
        int iA00 = C0RE.A00(mediaResourceA02.A0H);
        if (iA00 == 90 || iA00 == 270) {
            i = videoAttachment.A06;
            i2 = videoAttachment.A03;
        } else {
            i = videoAttachment.A03;
            i2 = videoAttachment.A06;
        }
        Uri uri = mediaResourceA02.A0F;
        String strValueOf = uri != null ? String.valueOf(uri) : GRE.A02(context, mediaResourceA02);
        if (strValueOf == null) {
            strValueOf = "";
        }
        String strA03 = GRE.A03(uri);
        VideoEdits videoEditsA00 = GRE.A00(mediaResourceA02);
        MailboxSDK$MediaSendOptions mailboxSDK$MediaSendOptionsA01 = GRE.A01(threadKey, numValueOf, zA1S, videoAttachment.A0J);
        Integer numValueOf2 = Integer.valueOf(i);
        Integer numValueOf3 = Integer.valueOf(i2);
        Long lValueOf2 = Long.valueOf(videoAttachment.A07);
        String str7 = mediaResourceA02.A0s;
        C24750yX.A0C(Collections.singletonList(str7 != null ? str7 : ""));
        C24750yX.A0C(Collections.singletonList(0));
        C17700kr c17700kr = C17700kr.A00;
        AbstractC16250gj.A1F(Boolean.valueOf(mediaResourceA02.A18));
        AbstractC16250gj.A1F(Integer.valueOf(mediaResourceA02.A02));
        AbstractC16250gj.A1F(Integer.valueOf(mediaResourceA02.A01));
        C24750yX.A0G(c17700kr, 14);
        int iHashCode = String.valueOf(jA00).hashCode();
        InterfaceC36410HRk interfaceC36410HRk = this.A09;
        if (interfaceC36410HRk != null) {
            AbstractC113835Vp.A00(interfaceC36410HRk, "SEND_MESSAGE_API_START", iHashCode);
        }
        if (str3 != null && videoEditsA00 != null) {
            ((C105094wT) C273418w.A0D(this.A05)).A06(str3, null, 4, 1166);
        }
        C273418w.A0G(this.A01);
        LoggingOption loggingOptionA01 = C112735Qb.A01(c51r != null ? Integer.valueOf(c51r.f380id) : null, Integer.valueOf(this.A08.A00(threadKey, false)), lValueOf, str3, str2, str);
        C113765Vi c113765ViA00 = ((C5WG) C273418w.A0D(this.A06)).A00(interfaceC164647mX);
        String strA002 = ((C5W4) C273418w.A0D(this.A03)).A00(fbUserSession, threadKey, this.A0C, interfaceC164647mX, null, null);
        C95S c95s = new C95S(iHashCode, 2, this);
        C877146l c877146l = (C877146l) C273418w.A0D(this.A02);
        MailboxSDKVideoAttachment mailboxSDKVideoAttachment = MailboxSDKVideoAttachment.$redex_init_class;
        MailboxSDKVideoSource mailboxSDKVideoSource = new MailboxSDKVideoSource(strA02, null);
        MailboxSDKAttachmentPreview mailboxSDKAttachmentPreview = new MailboxSDKAttachmentPreview();
        mailboxSDKAttachmentPreview.mNativeHolder = MailboxSDKAttachmentPreview.initNativeHolder(strValueOf, strA03, numValueOf2, numValueOf3);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        MailboxSDKVideoAttachment mailboxSDKVideoAttachment2 = new MailboxSDKVideoAttachment(str6, numValueOf2, numValueOf3, lValueOf2, null, mailboxSDKVideoSource, mailboxSDKAttachmentPreview);
        MailboxSDKVideoAttachmentMessageOptionalParams mailboxSDKVideoAttachmentMessageOptionalParams = MailboxSDKVideoAttachmentMessageOptionalParams.$redex_init_class;
        c877146l.A0M(c113765ViA00, mailboxSDKVideoAttachment2, new MailboxSDKVideoAttachmentMessageOptionalParams(null, videoEditsA00, C18O.A0c(((FbUserSessionImpl) fbUserSession).A02)), loggingOptionA01, mailboxSDK$MediaSendOptionsA01, C81I.A00.A00(interfaceC164647mX), strA00, strA002).A00(c95s);
    }
}
