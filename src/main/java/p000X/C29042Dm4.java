package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.model.ARRequestAsset;
import com.facebook.cameracore.ardelivery.model.ARRequestEffect;
import com.facebook.messaging.avatar.avatardetail.usecases.CreateAvatarDetailsImageHelper;
import com.facebook.messaging.avatar.avatardetail.usecases.SendAvatarDetailMessage;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.share.SentShareAttachment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.xapp.messaging.composer.broadcast.transportagnostic.sender.profiledirectory.sender.ProfileDirectoryMessageSender;
import com.facebook.xapp.messaging.composer.broadcast.transportagnostic.sender.xma.data.SendTamXMAMessageParams;
import com.facebook.xapp.messaging.profiledirectory.model.ProfileDirectorySummary;
import com.google.common.util.concurrent.ListenableFuture;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Dm4 */
/* loaded from: classes6.dex */
public final class C29042Dm4 extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f1462$t;
    public int A00;
    public Object A01;
    public Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final String A06;
    public final String A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29042Dm4(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, String str, String str2, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f1462$t = i;
        this.A04 = obj;
        this.A05 = obj2;
        this.A03 = obj3;
        this.A02 = obj4;
        this.A01 = obj5;
        this.A06 = str;
        this.A07 = str2;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        String str;
        String str2;
        Object obj6;
        int i;
        switch (this.f1462$t) {
            case 0:
                String str3 = this.A06;
                C29042Dm4 c29042Dm4 = new C29042Dm4((FbUserSession) this.A04, (E9D) this.A03, (D51) this.A05, str3, this.A07, interfaceC09350Kg);
                c29042Dm4.A01 = obj;
                return c29042Dm4;
            case 1:
                return new C29042Dm4((FbUserSession) this.A03, (BTS) this.A01, (SendAvatarDetailMessage) this.A05, (Message) this.A04, this.A07, this.A06, interfaceC09350Kg);
            case 2:
                obj2 = this.A02;
                obj3 = this.A05;
                obj4 = this.A01;
                obj5 = this.A04;
                str = this.A07;
                str2 = this.A06;
                obj6 = this.A03;
                i = 2;
                break;
            case 3:
                obj3 = null;
                obj6 = this.A03;
                obj4 = this.A01;
                obj5 = this.A04;
                obj2 = this.A02;
                str = this.A07;
                str2 = this.A06;
                i = 3;
                break;
            default:
                obj5 = this.A04;
                obj3 = this.A05;
                obj6 = this.A03;
                obj2 = this.A02;
                obj4 = this.A01;
                str2 = this.A06;
                str = this.A07;
                i = 4;
                break;
        }
        return new C29042Dm4(obj5, obj3, obj6, obj2, obj4, str2, str, interfaceC09350Kg, i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C29042Dm4) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:198:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x030b  */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        D51 d51;
        ARRequestEffect aRRequestEffect;
        Object obj2;
        Object objA0u;
        C64802wd c64802wd;
        C5QQ c5qq;
        Message messageA0g;
        Object objA00 = obj;
        switch (this.f1462$t) {
            case 0:
                C0AY c0ay = C0AY.A02;
                int i = this.A00;
                if (i == 0) {
                    C0AX.A01(objA00);
                    D51 d512 = D51.$redex_init_class;
                    d51 = (D51) this.A05;
                    C17340kF c17340kF = d51.A01;
                    String str = this.A07;
                    aRRequestEffect = (ARRequestEffect) c17340kF.A03(str);
                    if (aRRequestEffect == null) {
                        FbUserSession fbUserSession = (FbUserSession) this.A04;
                        C27532Cwo c27532Cwo = (C27532Cwo) C273418w.A0D(d51.A02);
                        C21266AEv c21266AEv = (C21266AEv) C273418w.A0D(d51.A03);
                        this.A01 = d51;
                        this.A02 = str;
                        this.A00 = 1;
                        objA00 = c27532Cwo.A00(fbUserSession, c21266AEv, str, this);
                        obj2 = str;
                        if (objA00 == c0ay) {
                            return c0ay;
                        }
                    }
                    D51 d513 = (D51) this.A05;
                    FbUserSession fbUserSession2 = (FbUserSession) this.A04;
                    E9D e9d = (E9D) this.A03;
                    String str2 = this.A06;
                    DHR dhr = new DHR(fbUserSession2);
                    C26103CRw c26103CRw = new C26103CRw();
                    c26103CRw.A01 = dhr;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    ARRequestAsset aRRequestAsset = aRRequestEffect.A00;
                    c26103CRw.A00 = aRRequestAsset;
                    DHS dhs = new DHS(e9d, d513);
                    AnonymousClass066.A00(aRRequestAsset);
                    c26103CRw.A01.AdX(new Ni2(c26103CRw, dhs, str2));
                    return C0Es.A00;
                }
                if (i != 1) {
                    throw AnonymousClass001.A0N();
                }
                Object obj3 = this.A02;
                d51 = (D51) this.A01;
                C0AX.A01(objA00);
                obj2 = obj3;
                aRRequestEffect = (ARRequestEffect) objA00;
                D51 d514 = D51.$redex_init_class;
                d51.A01.A05(obj2, aRRequestEffect);
                D51 d5132 = (D51) this.A05;
                FbUserSession fbUserSession22 = (FbUserSession) this.A04;
                E9D e9d2 = (E9D) this.A03;
                String str22 = this.A06;
                DHR dhr2 = new DHR(fbUserSession22);
                C26103CRw c26103CRw2 = new C26103CRw();
                c26103CRw2.A01 = dhr2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ARRequestAsset aRRequestAsset2 = aRRequestEffect.A00;
                c26103CRw2.A00 = aRRequestAsset2;
                DHS dhs2 = new DHS(e9d2, d5132);
                AnonymousClass066.A00(aRRequestAsset2);
                c26103CRw2.A01.AdX(new Ni2(c26103CRw2, dhs2, str22));
                return C0Es.A00;
            case 1:
                C0AY c0ay2 = C0AY.A02;
                int i2 = this.A00;
                boolean z = false;
                try {
                } catch (Throwable th) {
                    objA0u = AbstractC22352AkD.A0u(th);
                }
                if (i2 == 0) {
                    C0AX.A01(objA00);
                    FbUserSession fbUserSession3 = (FbUserSession) this.A03;
                    c5qq = (C5QQ) AbstractC29061Hl.A06(fbUserSession3, 49653);
                    CreateAvatarDetailsImageHelper createAvatarDetailsImageHelper = (CreateAvatarDetailsImageHelper) C273418w.A0D(((SendAvatarDetailMessage) this.A05).A00);
                    BTS bts = (BTS) this.A01;
                    Uri uri = (Uri) ((C22455Alv) bts.A01).A01;
                    Uri uri2 = (Uri) ((C22455Alv) bts.A00).A01;
                    this.A02 = c5qq;
                    this.A00 = 1;
                    objA00 = createAvatarDetailsImageHelper.A01(uri, uri2, fbUserSession3, this);
                    if (objA00 == c0ay2) {
                        return c0ay2;
                    }
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            C0AX.A01(objA00);
                            objA0u = (C64802wd) objA00;
                            c64802wd = (C64802wd) (objA0u instanceof C0AK ? null : objA0u);
                            if (c64802wd != null && c64802wd.A01) {
                                z = true;
                            }
                            return Boolean.valueOf(z);
                        }
                        c5qq = (C5QQ) this.A02;
                        C0AX.A01(objA00);
                        messageA0g = (Message) objA00;
                        if (messageA0g != null) {
                            ListenableFuture listenableFutureA0O = c5qq.A0O(AbstractC27681Czq.A00(this.A06), messageA0g, NavigationTrigger.A03("avatar_sticker_keyboard_ls"), "avatar_sticker_keyboard_ls");
                            this.A02 = null;
                            this.A00 = 3;
                            objA00 = C5L7.A00(listenableFutureA0O, this);
                            if (objA00 == c0ay2) {
                                return c0ay2;
                            }
                            objA0u = (C64802wd) objA00;
                            c64802wd = (C64802wd) (objA0u instanceof C0AK ? null : objA0u);
                            if (c64802wd != null) {
                                z = true;
                            }
                        }
                        return Boolean.valueOf(z);
                    }
                    c5qq = (C5QQ) this.A02;
                    C0AX.A01(objA00);
                }
                Uri uri3 = (Uri) ((AbstractC26201CYi) objA00).A00();
                if (uri3 == null) {
                    C18960nH.A0E("SendAvatarDetailMessage", "SendMessage: No avatar image available");
                    return Boolean.valueOf(z);
                }
                Message message = (Message) this.A04;
                ThreadKey threadKey = message.A0V;
                if (threadKey == null || !threadKey.A15()) {
                    SendAvatarDetailMessage sendAvatarDetailMessage = (SendAvatarDetailMessage) this.A05;
                    FbUserSession fbUserSession4 = (FbUserSession) this.A03;
                    this.A02 = c5qq;
                    this.A00 = 2;
                    objA00 = SendAvatarDetailMessage.A00(uri3, fbUserSession4, sendAvatarDetailMessage, message, this);
                    if (objA00 == c0ay2) {
                        return c0ay2;
                    }
                    messageA0g = (Message) objA00;
                    if (messageA0g != null) {
                    }
                    return Boolean.valueOf(z);
                }
                String str3 = this.A07;
                Long lA0g = AbstractC18180ln.A0g(str3);
                messageA0g = null;
                if (lA0g != null) {
                    long jLongValue = lA0g.longValue();
                    SendTamXMAMessageParams sendTamXMAMessageParams = new SendTamXMAMessageParams(null, null, null, null, "none", null, null, null, str3, uri3.toString(), null, null, null, null, null, null, null, null, null, null, null, 4, 3013, false);
                    Bundle bundleA0G = C18N.A0G();
                    bundleA0G.putLong("tam_xma_avatar_detail_user_fb_id", jLongValue);
                    SentShareAttachment sentShareAttachmentA00 = GF5.A00(bundleA0G, null, sendTamXMAMessageParams);
                    C5QF c5qf = new C5QF(message);
                    c5qf.A0S = sentShareAttachmentA00;
                    messageA0g = AbstractC93734aB.A0g(c5qf);
                }
                if (messageA0g != null) {
                }
                return Boolean.valueOf(z);
            case 2:
                C0AY c0ay3 = C0AY.A02;
                int i3 = this.A00;
                if (i3 == 0) {
                    C0AX.A01(objA00);
                    boolean zA15 = ((ThreadKey) this.A02).A15();
                    ProfileDirectoryMessageSender profileDirectoryMessageSender = (ProfileDirectoryMessageSender) ((DX0) this.A05).A02.getValue();
                    if (zA15) {
                        ThreadKey threadKey2 = (ThreadKey) this.A02;
                        C5W2 c5w2 = (C5W2) this.A01;
                        ProfileDirectorySummary profileDirectorySummary = (ProfileDirectorySummary) this.A04;
                        String str4 = this.A07;
                        String str5 = this.A06;
                        this.A00 = 1;
                        if (profileDirectoryMessageSender.A00(threadKey2, profileDirectorySummary, c5w2, str4, str5, this) == c0ay3) {
                            return c0ay3;
                        }
                        AbstractC272018e.A05(69160);
                        Object obj4 = this.A03;
                        ProfileDirectorySummary profileDirectorySummary2 = (ProfileDirectorySummary) this.A04;
                        ThreadKey threadKey3 = (ThreadKey) this.A02;
                        AbstractC93754aD.A1N(obj4, profileDirectorySummary2, 1);
                        C24750yX.A0G(threadKey3, 2);
                        C272118f.A01(69011);
                        if (C18N.A1X(C1CO.A03(), 72342711147570222L)) {
                        }
                    } else {
                        C5W2 c5w22 = (C5W2) this.A01;
                        ProfileDirectorySummary profileDirectorySummary3 = (ProfileDirectorySummary) this.A04;
                        this.A00 = 2;
                        CB7 cb7 = (CB7) C273418w.A0D(profileDirectoryMessageSender.A03);
                        String str6 = c5w22.A03;
                        Long lA0g2 = AbstractC18180ln.A0g(profileDirectorySummary3.A05);
                        if (lA0g2 != null) {
                            long jLongValue2 = lA0g2.longValue();
                            String str7 = profileDirectorySummary3.A07;
                            String str8 = profileDirectorySummary3.A06;
                            String str9 = profileDirectorySummary3.A04;
                            String str10 = profileDirectorySummary3.A00;
                            String str11 = c5w22.A0A;
                            InterfaceExecutorC879147r interfaceExecutorC879147rARm = cb7.mMailboxApiHandleMetaProvider.ARm(0);
                            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new C59080Tht(mailboxFutureImplA04, cb7, str6, str7, str8, str9, str10, str11, jLongValue2), false);
                        }
                    }
                } else if (i3 == 1) {
                    C0AX.A01(objA00);
                    AbstractC272018e.A05(69160);
                    Object obj42 = this.A03;
                    ProfileDirectorySummary profileDirectorySummary22 = (ProfileDirectorySummary) this.A04;
                    ThreadKey threadKey32 = (ThreadKey) this.A02;
                    AbstractC93754aD.A1N(obj42, profileDirectorySummary22, 1);
                    C24750yX.A0G(threadKey32, 2);
                    C272118f.A01(69011);
                    if (C18N.A1X(C1CO.A03(), 72342711147570222L)) {
                        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), AbstractC165597oP.A00(216));
                        if (c62112rgA0A.isSampled()) {
                            c62112rgA0A.A5q(EnumC26002CNc.SINGLE_CLICK, "event_type");
                            c62112rgA0A.A5q(CND.THREAD_VIEW, "major_surface");
                            c62112rgA0A.A5q(CNU.BUTTON, AbstractC93724aA.A00(51));
                            c62112rgA0A.A5q(CNT.COMPOSER, "minor_surface");
                            c62112rgA0A.A5q(C4SG.SEND_BUTTON, "button_type");
                            AbstractC93734aB.A1M(c62112rgA0A, C210169zR.A00(profileDirectorySummary22.A00));
                            c62112rgA0A.A6X("target_user_id", AbstractC18180ln.A0g(profileDirectorySummary22.A05));
                            c62112rgA0A.A5N("is_e2ee_thread", Boolean.valueOf(threadKey32.A15()));
                            c62112rgA0A.Beo();
                        }
                    }
                } else {
                    if (i3 != 2) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA00);
                }
                return C0Es.A00;
            case 3:
                int i4 = this.A00;
                if (i4 == 0) {
                    C0AX.A01(objA00);
                    throw AnonymousClass001.A0R("stickerAssetFetcher$delegate");
                }
                if (i4 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
                C46119Lqo c46119Lqo = (C46119Lqo) objA00;
                if (c46119Lqo == null) {
                    throw AnonymousClass001.A0R("errorToaster$delegate");
                }
                Bitmap bitmap = (Bitmap) c46119Lqo.A00;
                bitmap.copyPixelsToBuffer(ByteBuffer.allocate(bitmap.getRowBytes() * bitmap.getHeight()));
                AbstractC187088rA abstractC187088rA = (AbstractC187088rA) ((InterfaceC164647mX) this.A04);
                if (abstractC187088rA.A0A != null) {
                    C24750yX.A0C(c46119Lqo.A02.toString());
                    throw AnonymousClass001.A0R("optimisticThumbnailUriProvider");
                }
                if (abstractC187088rA.A09 != null) {
                    throw AnonymousClass001.A0R("sendTraceLogger");
                }
                throw AnonymousClass001.A0R("isMetadataEnabled");
            default:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
                try {
                    Context context = (Context) this.A04;
                    context.getPackageName();
                    C1082356f c1082356fA01 = AbstractC33121bL.A01();
                    C1082556j c1082556j = new C1082556j();
                    ((L9J) c1082356fA01).A00 = "4.0";
                    c1082556j.A03 = c1082356fA01;
                    synchronized (C1083356s.A00) {
                    }
                    C56t c56t = new C56t(c1082556j);
                    Map map = ((C1082256e) this.A02).A01;
                    String strA0c = map != null ? AnonymousClass001.A0c(C18M.A00(2076), map) : null;
                    if (strA0c != null) {
                        int iHashCode = strA0c.hashCode();
                        if (iHashCode != -786997656) {
                            if (iHashCode != -782042377) {
                                if (iHashCode == -385236069 && strA0c.equals("account_manager")) {
                                    return Boolean.valueOf(((List) this.A01).addAll(AbstractC1083456u.A00(context, this.A06, this.A07, (C1082256e) this.A02, c1082356fA01)));
                                }
                            } else if (strA0c.equals("content_provider")) {
                                return Boolean.valueOf(((List) this.A01).addAll(AbstractC1083456u.A01(context, this.A06, this.A07, (C1082256e) this.A02, c56t)));
                            }
                        } else if (strA0c.equals("lite_content_provider")) {
                            return Boolean.valueOf(((List) this.A01).addAll(AbstractC1083456u.A02(context, this.A06, this.A07, (C1082256e) this.A02, c56t)));
                        }
                    }
                    Log.e(AbstractC93724aA.A00(638), AbstractC93724aA.A00(734));
                    return C0Es.A00;
                } catch (Exception unused) {
                    return C0Es.A00;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29042Dm4(FbUserSession fbUserSession, BTS bts, SendAvatarDetailMessage sendAvatarDetailMessage, Message message, String str, String str2, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.f1462$t = 1;
        this.A03 = fbUserSession;
        this.A05 = sendAvatarDetailMessage;
        this.A01 = bts;
        this.A04 = message;
        this.A07 = str;
        this.A06 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29042Dm4(FbUserSession fbUserSession, E9D e9d, D51 d51, String str, String str2, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.f1462$t = 0;
        this.A06 = str;
        this.A05 = d51;
        this.A07 = str2;
        this.A04 = fbUserSession;
        this.A03 = e9d;
    }
}
