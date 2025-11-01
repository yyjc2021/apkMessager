package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.highlightstab.listener.impl.FriendsTabThreadKeyRepository;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.composer.broadcast.transportagnostic.sender.xma.XmaReplyMessageSender;
import com.facebook.xapp.messaging.composer.broadcast.transportagnostic.sender.xma.data.SendTamXMAMessageParams;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Dlw, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29034Dlw extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f1454$t = 1;
    public int A00;
    public long A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public final Object A06;
    public final Object A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29034Dlw(Context context, FbUserSession fbUserSession, HighlightsFeedContent highlightsFeedContent, InterfaceC09350Kg interfaceC09350Kg, long j) {
        super(2, interfaceC09350Kg);
        this.A02 = highlightsFeedContent;
        this.A06 = context;
        this.A07 = fbUserSession;
        this.A01 = j;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        if (this.f1454$t == 0) {
            return new C29034Dlw((Context) this.A06, (FbUserSession) this.A07, (HighlightsFeedContent) this.A02, interfaceC09350Kg, this.A01);
        }
        C29034Dlw c29034Dlw = new C29034Dlw((Context) this.A06, (C23948BRz) this.A07, (CUF) this.A05, interfaceC09350Kg);
        c29034Dlw.A02 = obj;
        return c29034Dlw;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C29034Dlw) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x011d A[RETURN] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objA0F;
        XmaReplyMessageSender xmaReplyMessageSender;
        C4BV c4bvA01;
        SendTamXMAMessageParams sendTamXMAMessageParams;
        long j;
        long jLongValue;
        String str;
        Object objAAi = obj;
        int i = this.f1454$t;
        C0AY c0ay = C0AY.A02;
        if (i == 0) {
            int i2 = this.A00;
            if (i2 != 0) {
                if (i2 != 1 && i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objAAi);
                return obj;
            }
            C0AX.A01(objAAi);
            HighlightsFeedContent highlightsFeedContent = (HighlightsFeedContent) this.A02;
            if (highlightsFeedContent.A01 == CLU.A08.value) {
                AbstractC272018e.A05(147826);
                Context context = (Context) this.A06;
                FbUserSession fbUserSession = (FbUserSession) this.A07;
                C24750yX.A0G(context, 1);
                C24750yX.A0G(fbUserSession, 2);
                FriendsTabThreadKeyRepository friendsTabThreadKeyRepository = new FriendsTabThreadKeyRepository();
                friendsTabThreadKeyRepository.A00 = context;
                friendsTabThreadKeyRepository.A01 = fbUserSession;
                friendsTabThreadKeyRepository.A05 = C18P.A0Y();
                friendsTabThreadKeyRepository.A04 = C273318u.A01(context, 66697);
                friendsTabThreadKeyRepository.A03 = C273318u.A01(context, 99924);
                friendsTabThreadKeyRepository.A02 = AbstractC29061Hl.A02(fbUserSession, 99856);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                HighlightsFeedContent highlightsFeedContent2 = (HighlightsFeedContent) this.A02;
                Long lA0l = AbstractC22352AkD.A0l(this.A01);
                this.A00 = 1;
                objA0F = friendsTabThreadKeyRepository.A00(highlightsFeedContent2, lA0l, this);
            } else {
                Context context2 = (Context) this.A06;
                FbUserSession fbUserSession2 = (FbUserSession) this.A07;
                long j2 = this.A01;
                this.A03 = context2;
                this.A04 = fbUserSession2;
                this.A05 = highlightsFeedContent;
                this.A00 = 2;
                C42811uK c42811uKA0w = AbstractC22360AkL.A0w(this);
                C27765D3a.A0A.A01(context2, fbUserSession2, highlightsFeedContent.A0B, new C22370AkW(c42811uKA0w, 34), j2);
                objA0F = c42811uKA0w.A0F();
            }
            return objA0F == c0ay ? c0ay : objA0F;
        }
        int i3 = this.A00;
        if (i3 == 0) {
            C0AX.A01(objAAi);
            C4D0 c4d0 = (C4D0) this.A02;
            Context context3 = (Context) this.A06;
            xmaReplyMessageSender = new XmaReplyMessageSender(((CUF) this.A05).A00, context3);
            C22556Anb c22556Anb = new C22556Anb(context3, this.A05, (InterfaceC09350Kg) null, 22);
            C0AR c0ar = C0AR.A00;
            Integer num = C0RG.A00;
            C122715q4 c122715q4A01 = AbstractC42681u7.A01(num, c0ar, c22556Anb, c4d0);
            Object obj2 = this.A05;
            C23948BRz c23948BRz = (C23948BRz) this.A07;
            c4bvA01 = AbstractC42681u7.A01(num, c0ar, new C22471AmB(c23948BRz, context3, obj2, null, 13), c4d0);
            sendTamXMAMessageParams = new SendTamXMAMessageParams(null, null, null, null, "none", AbstractC165597oP.A00(112), null, null, String.valueOf(c23948BRz.A00), String.valueOf(c23948BRz.A01), null, null, null, null, null, null, null, null, null, null, null, 0, 3016, false);
            j = ((ThreadKey) c23948BRz.A03).A01;
            this.A02 = c4bvA01;
            this.A03 = sendTamXMAMessageParams;
            this.A04 = xmaReplyMessageSender;
            this.A01 = j;
            this.A00 = 1;
            if (c122715q4A01.AAi(this) == c0ay) {
                return c0ay;
            }
        } else {
            if (i3 != 1) {
                if (i3 != 2) {
                    C0AX.A01(objAAi);
                    return C0Es.A00;
                }
                j = this.A01;
                xmaReplyMessageSender = (XmaReplyMessageSender) this.A03;
                sendTamXMAMessageParams = (SendTamXMAMessageParams) this.A02;
                C0AX.A01(objAAi);
                Number number = (Number) objAAi;
                jLongValue = number != null ? number.longValue() : 0L;
                str = ((Message) ((C23948BRz) this.A07).A02).A0F().A00;
                if (str == null) {
                    str = "";
                }
                this.A02 = null;
                this.A03 = null;
                this.A00 = 3;
                if (xmaReplyMessageSender.A02(null, sendTamXMAMessageParams, null, str, null, null, "SharedAlbumsRepliesRepo", this, j, jLongValue) == c0ay) {
                    return c0ay;
                }
                return C0Es.A00;
            }
            j = this.A01;
            xmaReplyMessageSender = (XmaReplyMessageSender) this.A04;
            sendTamXMAMessageParams = (SendTamXMAMessageParams) this.A03;
            c4bvA01 = (C4BV) this.A02;
            C0AX.A01(objAAi);
        }
        this.A02 = sendTamXMAMessageParams;
        this.A03 = xmaReplyMessageSender;
        this.A04 = null;
        this.A01 = j;
        this.A00 = 2;
        objAAi = c4bvA01.AAi(this);
        if (objAAi == c0ay) {
            return c0ay;
        }
        Number number2 = (Number) objAAi;
        if (number2 != null) {
        }
        str = ((Message) ((C23948BRz) this.A07).A02).A0F().A00;
        if (str == null) {
        }
        this.A02 = null;
        this.A03 = null;
        this.A00 = 3;
        if (xmaReplyMessageSender.A02(null, sendTamXMAMessageParams, null, str, null, null, "SharedAlbumsRepliesRepo", this, j, jLongValue) == c0ay) {
        }
        return C0Es.A00;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29034Dlw(Context context, C23948BRz c23948BRz, CUF cuf, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.A06 = context;
        this.A05 = cuf;
        this.A07 = c23948BRz;
    }
}
