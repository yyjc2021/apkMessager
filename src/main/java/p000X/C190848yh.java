package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.graph.plugins.sharecontact.xmactahandler.viewprofilectahandler.ShareContactViewProfileCtaHandler;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.stickers.model.Sticker;
import com.facebook.stickers.p111ui.StickerDraweeView;
import com.facebook.user.model.User;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8yh */
/* loaded from: classes5.dex */
public final class C190848yh implements C4LW {

    /* renamed from: $t */
    public final int f590$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C190848yh(int i, Object obj, Object obj2, Object obj3) {
        this.f590$t = i;
        this.A02 = obj3;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        switch (this.f590$t) {
            case 0:
                C24750yX.A0G(th, 0);
                ((AbstractC191418ze) this.A02).A01 = false;
                break;
            case 1:
                ShareContactViewProfileCtaHandler.A00((FbUserSession) this.A00, (ShareContactViewProfileCtaHandler) this.A02, (User) this.A01);
                return;
            case 2:
                C24750yX.A0G(th, 0);
                C18960nH.A0H(ECE.A00(335), AbstractC10760Rg.A0Z("Error fetching marketplace thread data for threadId: ", C18O.A0g((ThreadKey) this.A02)), th);
                break;
            case 3:
                C24750yX.A0G(th, 0);
                CallerContext callerContext = C197949Vq.A0A;
                C18960nH.A08(C197949Vq.class, "Failed to get updated uri from ImageUriRequestManager", th, new Object[0]);
                return;
            default:
                C18960nH.A0K("StickerDrawable", "Error loading sticker %s", th, ((C82W) this.A02).A06);
                return;
        }
        ((Function1) this.A00).invoke(th);
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        EnumC183358jy enumC183358jy;
        C194719Gl c194719Gl;
        C194709Gk c194709GkA0w;
        switch (this.f590$t) {
            case 0:
                ((AbstractC191418ze) this.A02).A01 = false;
                ((Function1) this.A01).invoke(obj);
                break;
            case 1:
                C183368jz c183368jz = (C183368jz) obj;
                if (c183368jz != null && (enumC183358jy = c183368jz.A00) != EnumC183358jy.CONTROL_GROUP && enumC183358jy != EnumC183358jy.EXCLUDED_FROM_EXPERIMENT) {
                    ShareContactViewProfileCtaHandler shareContactViewProfileCtaHandler = (ShareContactViewProfileCtaHandler) this.A02;
                    C273418w.A0G(shareContactViewProfileCtaHandler.A06);
                    FbUserSession fbUserSession = (FbUserSession) this.A00;
                    User user = (User) this.A01;
                    C24750yX.A0G(fbUserSession, 0);
                    Intent intentPutExtra = AbstractC93744aC.A04(new Intent().setAction("com.facebook.orca.notify.SECURE_VIEW"), "fb-messenger-sametask://threadsettings").putExtra("thread_key_for_settings", ThreadKey.A0N(AbstractC93734aB.A09(user.A17), AbstractC93734aB.A09(C1CL.A01(fbUserSession).mUserId)));
                    C24750yX.A0C(intentPutExtra);
                    AbstractC10200Or.A09(shareContactViewProfileCtaHandler.A00, intentPutExtra);
                    break;
                } else {
                    ShareContactViewProfileCtaHandler.A00((FbUserSession) this.A00, (ShareContactViewProfileCtaHandler) this.A02, (User) this.A01);
                    break;
                }
                break;
            case 2:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                ((Function1) this.A01).invoke((abstractC1519679d == null || (c194719Gl = (C194719Gl) abstractC1519679d.A03) == null || (c194709GkA0w = c194719Gl.A0w()) == null) ? null : c194709GkA0w.A0w());
                break;
            case 3:
                Uri uri = (Uri) obj;
                if (uri != null) {
                    C197949Vq c197949Vq = (C197949Vq) this.A02;
                    FbUserSession fbUserSession2 = (FbUserSession) this.A00;
                    ImageAttachmentData imageAttachmentData = (ImageAttachmentData) this.A01;
                    C197949Vq.A00(uri, fbUserSession2, c197949Vq, imageAttachmentData.A09, imageAttachmentData.A0C);
                    C197949Vq.A01(c197949Vq, c197949Vq.A09);
                    break;
                }
                break;
            default:
                Sticker sticker = (Sticker) obj;
                if (sticker != null) {
                    StickerDraweeView stickerDraweeView = (StickerDraweeView) this.A00;
                    C143076mW c143076mW = stickerDraweeView.A06;
                    FbUserSession fbUserSession3 = (FbUserSession) this.A01;
                    C82W c82w = (C82W) this.A02;
                    stickerDraweeView.A05(fbUserSession3, c82w, c143076mW.A07(fbUserSession3, sticker, c82w));
                    if (c82w.A05 == null) {
                        String str = sticker.A0E;
                        boolean zA0A = AbstractC29281Ij.A0A(str);
                        Context context = stickerDraweeView.getContext();
                        stickerDraweeView.setContentDescription(!zA0A ? C18O.A0f(context, str, 2132033521) : context.getString(2132023216));
                        break;
                    }
                }
                break;
        }
    }
}
