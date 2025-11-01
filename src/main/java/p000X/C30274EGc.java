package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessageRepliedTo;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.share.SentShareAttachment;
import com.facebook.messaging.model.share.Share;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.advancedcrypto.extensions.mutation.C0154xf7b177c8;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.stickers.model.Sticker;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.composer.broadcast.transportagnostic.sender.xma.data.SendTamXMAMessageParams;
import com.facebook.xapp.messaging.threadview.model.note.NoteMetadata;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.EGc, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30274EGc implements MailboxCallback {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C273418w A01;
    public final /* synthetic */ C273418w A02;
    public final /* synthetic */ InterfaceC114275Yq A03;
    public final /* synthetic */ Message A04;
    public final /* synthetic */ C5QX A05;
    public final /* synthetic */ FT8 A06;
    public final /* synthetic */ InterfaceC90164Io A07;
    public final /* synthetic */ C35791gc A08;
    public final /* synthetic */ User A09;
    public final /* synthetic */ C51R A0A;
    public final /* synthetic */ String A0B;
    public final /* synthetic */ C0K4 A0C;
    public final /* synthetic */ C0K4 A0D;

    public C30274EGc(Context context, C273418w c273418w, C273418w c273418w2, InterfaceC114275Yq interfaceC114275Yq, Message message, C5QX c5qx, FT8 ft8, InterfaceC90164Io interfaceC90164Io, C35791gc c35791gc, User user, C51R c51r, String str, C0K4 c0k4, C0K4 c0k42) {
        this.A04 = message;
        this.A05 = c5qx;
        this.A09 = user;
        this.A0A = c51r;
        this.A0B = str;
        this.A07 = interfaceC90164Io;
        this.A03 = interfaceC114275Yq;
        this.A08 = c35791gc;
        this.A00 = context;
        this.A06 = ft8;
        this.A02 = c273418w;
        this.A0D = c0k4;
        this.A0C = c0k42;
        this.A01 = c273418w2;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(Message message, C30274EGc c30274EGc, String str, List list) {
        boolean z;
        C5QX c5qx = c30274EGc.A05;
        C30276EGe c30276EGeA02 = C5QX.A02(c5qx);
        C273418w.A0G(c30274EGc.A01);
        int iA00 = C5QX.A00(C114085Wt.A00(message.A1B));
        String str2 = ((FbUserSessionImpl) c5qx.A00).A00;
        C113755Vh c113755Vh = (C113755Vh) C273418w.A0D(c5qx.A04);
        C24750yX.A0G(c113755Vh, 2);
        ParticipantInfo participantInfo = message.A0L;
        if (participantInfo == null || C24750yX.areEqual(participantInfo.A0G.f3830id, str2)) {
            z = c113755Vh.A01(message);
        }
        c30276EGeA02.A02(C5QX.A01(message), message, str, list, iA00, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        ExecutorService executorService;
        Runnable runnableC36117HFh;
        C5QX c5qx;
        Context context;
        Object hlr;
        ThreadKey threadKey;
        String strA13;
        int iIntValue;
        C190878yk c190878yk;
        String str;
        String strA132;
        String strA133;
        ThreadKey threadKey2;
        String str2;
        MailboxNullable mailboxNullable = (MailboxNullable) obj;
        C24750yX.A0G(mailboxNullable, 0);
        Object obj2 = mailboxNullable.value;
        if (obj2 == null) {
            C24750yX.A0K(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Long>");
            throw C0RU.createAndThrow();
        }
        List list = (List) obj2;
        Message message = this.A04;
        ThreadKey threadKey3 = message.A0T;
        Long lA0c = null;
        if (ThreadKey.A0Y(threadKey3)) {
            C56577SIr c56577SIr = (C56577SIr) C273418w.A0D(this.A05.A07);
            if (threadKey3 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            long j = threadKey3.A01;
            String str3 = message.A1f;
            if (str3 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            ThreadKey threadKey4 = message.A0V;
            if (threadKey4 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            long j2 = threadKey4.A01;
            String str4 = this.A09.A17;
            long jA0A = AbstractC93754aD.A0A(message.A1S);
            int i = this.A0A.f380id;
            String str5 = this.A0B;
            if (C18N.A1X(this.A07, 36324909244307448L)) {
                String str6 = message.A1q;
                if (str6 != null) {
                    lA0c = AbstractC18180ln.A0g(str6);
                }
            } else {
                String str7 = message.A1g;
                if (str7 != null) {
                    lA0c = C18O.A0c(str7);
                }
            }
            String str8 = message.A1r;
            String string = C5QX.A01(message).A01.toString();
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c56577SIr, 0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
            if (interfaceExecutorC879147rA0P.CtE(new C59094Ti7(c56577SIr, mailboxFutureImplA04, lA0c, str3, str4, str5, str8, string, i, j, j2, jA0A))) {
                return;
            }
            mailboxFutureImplA04.cancel(false);
            return;
        }
        ImmutableList immutableList = C2A7.A06;
        SentShareAttachment sentShareAttachment = message.A0S;
        if (sentShareAttachment != null && sentShareAttachment.A01 == FLS.A03) {
            boolean zA0r = C2A7.A0r(message);
            C5QX c5qx2 = this.A05;
            if (C2A7.A0r(message) && (((strA133 = AbstractC93734aB.A13(message)) == null || strA133.length() == 0) && (threadKey2 = message.A0V) != null)) {
                long j3 = threadKey2.A01;
                if (Long.valueOf(j3) != null && sentShareAttachment.A04 != null && (str2 = message.A1w) != null) {
                    C34672GdQ c34672GdQ = (C34672GdQ) C273418w.A0D(this.A02);
                    SendTamXMAMessageParams sendTamXMAMessageParams = sentShareAttachment.A04;
                    if (sendTamXMAMessageParams == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    Share share = sentShareAttachment.A02;
                    String str9 = this.A0B;
                    FbUserSession fbUserSession = c5qx2.A00;
                    String str10 = message.A1q;
                    C24750yX.A0G(list, 3);
                    C273418w c273418wA0L = AbstractC165647oU.A0L(c34672GdQ.A00, 100919);
                    Sticker stickerA00 = ((Ff7) AbstractC165617oR.A0m(c34672GdQ.A00, fbUserSession, 100900)).A00(str2);
                    if (list.size() < 2 || stickerA00 == null) {
                        return;
                    }
                    AbstractC42681u7.A02(null, null, new C36186HIh(list, sendTamXMAMessageParams, stickerA00, share, fbUserSession, c273418wA0L, str9, str10, null, 0, j3), AbstractC93754aD.A10(), 3);
                    return;
                }
            }
            if (!C2A7.A0r(message) || (!((strA132 = AbstractC93734aB.A13(message)) == null || strA132.length() == 0) || AbstractC165607oQ.A1a(message.A18))) {
                SendTamXMAMessageParams sendTamXMAMessageParams2 = sentShareAttachment.A04;
                if (sendTamXMAMessageParams2 == null || sendTamXMAMessageParams2.A00 != 0) {
                    C5QX.A02(c5qx2).A03(this.A03, message, this.A0B, list, zA0r);
                    return;
                }
                String strA134 = AbstractC93734aB.A13(message);
                if (strA134 == null || strA134.length() == 0) {
                    strA134 = "";
                }
                String str11 = sendTamXMAMessageParams2.A0F;
                String strA0b = AbstractC10760Rg.A0b(strA134, str11 != null ? str11 : "", '\n');
                C24750yX.A0C(strA0b);
                int iA01 = ECH.A01(strA0b);
                int i2 = 0;
                boolean z = false;
                while (i2 <= iA01) {
                    int i3 = iA01;
                    if (!z) {
                        i3 = i2;
                    }
                    boolean zA1K = AbstractC93764aE.A1K(strA0b, i3);
                    if (z) {
                        if (!zA1K) {
                            break;
                        } else {
                            iA01--;
                        }
                    } else if (zA1K) {
                        i2++;
                    } else {
                        z = true;
                    }
                }
                String strA0o = AbstractC93754aD.A0o(iA01, i2, strA0b);
                C5QF c5qf = new C5QF();
                C5QF.A00(c5qf, strA0o);
                c5qf.A05(message.A04());
                String strA0Z = message.A1f;
                if (strA0Z == null) {
                    strA0Z = AbstractC10760Rg.A0Z("sent.", message.A1q);
                }
                c5qf.A0D(strA0Z);
                c5qf.A0V = message.A0V;
                c5qf.A1q = message.A1q;
                c5qf.A1g = message.A1g;
                c5qf.A05 = message.A05;
                c5qf.A04 = message.A04;
                c5qf.A0L = message.A0L;
                c5qf.A2C = message.A2C;
                c5qf.A03(message.A02());
                c5qf.A1v = message.A1v;
                c5qf.A06(message.A06());
                c5qf.A1V = message.A1V;
                c5qf.A1r = message.A1r;
                A00(AbstractC93734aB.A0g(c5qf), this, this.A0B, list);
                return;
            }
            return;
        }
        if (message.A1w != null) {
            Integer num = message.A1Q;
            if (num != null && num.intValue() == 7) {
                c5qx = this.A05;
                if (C35791gc.A04(c5qx.A00)) {
                    context = this.A00;
                    hlr = new HLQ(c5qx, this.A02, list, message, this.A0B, 1);
                }
            }
            C34672GdQ.A00(this.A05.A00, C5QX.A01(message), message, (C34672GdQ) C273418w.A0D(this.A02), null, this.A0B, null, list);
            return;
        }
        ImmutableList immutableList2 = message.A18;
        if (!immutableList2.isEmpty() || !message.A10.isEmpty()) {
            if (!immutableList2.isEmpty() && AbstractC93734aB.A0r(immutableList2, 0).A0R.equals(C5VO.A0D)) {
                C27339Csy c27339Csy = (C27339Csy) this.A0D.getValue();
                String str12 = this.A0B;
                if (list == null || list.isEmpty()) {
                    throw AnonymousClass001.A0T("Unable to retrieve contact pk for logged in user.");
                }
                MediaResource mediaResource = (MediaResource) immutableList2.get(0);
                if (mediaResource != null) {
                    Uri uri = mediaResource.A0G;
                    String strA03 = C24750yX.A03(uri);
                    SettableFuture settableFutureA00 = ((CX4) c27339Csy.A06.getValue()).A00((C37781kC) C273418w.A0D(c27339Csy.A03), C50612Kw.A00(uri.toString()));
                    String strA135 = AbstractC93734aB.A13(message);
                    if (strA135 == null) {
                        strA135 = "";
                    }
                    int length = strA135.length();
                    settableFutureA00.addListener(new HFW(message, c27339Csy, mediaResource, settableFutureA00, strA03, strA135, str12, list, length > 0 ? length : 0), c27339Csy.A05);
                    return;
                }
                return;
            }
            if (!immutableList2.isEmpty() && AbstractC93734aB.A0r(immutableList2, 0).A0R.equals(C5VO.A0A) && C18N.A1X(this.A07, 36315739496917184L)) {
                GJH gjh = (GJH) this.A0C.getValue();
                String str13 = this.A0B;
                Gn3 gn3 = new Gn3(message, this, str13, list);
                executorService = gjh.A0D;
                runnableC36117HFh = new RunnableC36087HEd(message, gn3, gjh, str13);
            } else {
                Integer num2 = message.A1Q;
                if (num2 != null && num2.intValue() == 7) {
                    c5qx = this.A05;
                    if (C35791gc.A04(c5qx.A00)) {
                        context = this.A00;
                        hlr = new HLR(message, this, c5qx, mailboxNullable, this.A0B, list, this.A0C);
                    }
                }
                GJH gjh2 = (GJH) this.A0C.getValue();
                String str14 = this.A0B;
                Gn5 gn5 = new Gn5(message, this, str14, list);
                C113765Vi c113765ViA01 = C5QX.A01(message);
                FT8 ft8 = this.A06;
                executorService = gjh2.A0D;
                runnableC36117HFh = new RunnableC36117HFh(c113765ViA01, message, gn5, gjh2, ft8, mailboxNullable, null, null, str14);
            }
            executorService.execute(runnableC36117HFh);
            return;
        }
        Integer num3 = message.A1Q;
        if (num3 == null || !(((iIntValue = num3.intValue()) == 7 || iIntValue == 28) && C18N.A1X(this.A07, 36320077408124918L))) {
            NoteMetadata noteMetadata = message.A0v;
            if (noteMetadata == null) {
                if (AbstractC29281Ij.A0A(AbstractC93734aB.A13(message))) {
                    return;
                }
                A00(message, this, this.A0B, list);
                return;
            }
            C30276EGe c30276EGeA02 = C5QX.A02(this.A05);
            C273418w.A0G(this.A01);
            int iA00 = C5QX.A00(C114085Wt.A00(message.A1B));
            String str15 = this.A0B;
            long jOptLong = noteMetadata.A00.A00.optLong("expiration_timestamp_ms");
            C113765Vi c113765ViA012 = C5QX.A01(message);
            if (list == null || list.isEmpty() || (threadKey = message.A0V) == null || (strA13 = AbstractC93734aB.A13(message)) == null) {
                return;
            }
            C37781kC c37781kC = (C37781kC) c30276EGeA02.A05.get();
            long j4 = threadKey.A01;
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P2 = C18N.A0P(c37781kC, 0);
            C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rA0P2);
            int iA02 = AbstractC62092re.A02(c1070751eA07, "runTamClientNoteMention");
            C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rA0P2, new C59082Thv(c113765ViA012, c1070751eA07, c37781kC, strA13, str15, iA02, iA00, j4, jOptLong), false), iA02);
            return;
        }
        NoteMetadata noteMetadata2 = message.A0v;
        if (noteMetadata2 != null && (c190878yk = noteMetadata2.A00) != null && c190878yk.A0E() != null) {
            C5QX c5qx3 = this.A05;
            if (C35791gc.A03(c5qx3.A00)) {
                MessageRepliedTo messageRepliedTo = message.A0G;
                if (messageRepliedTo == null || (str = messageRepliedTo.A0E) == null) {
                    return;
                }
                String str16 = this.A0B;
                C273418w c273418w = this.A01;
                C30276EGe c30276EGeA022 = C5QX.A02(c5qx3);
                C273418w.A0G(c273418w);
                c30276EGeA022.A04(message, Long.valueOf(c190878yk.A00.optLong("expiration_timestamp_ms")), str16, str, list, C5QX.A00(C114085Wt.A00(message.A1B)));
                return;
            }
        }
        c5qx = this.A05;
        context = this.A00;
        Object objA0D = C273418w.A0D(this.A01);
        String str17 = this.A0B;
        C18O.A1K(list, 0, objA0D);
        hlr = new HLQ(c5qx, message, list, objA0D, str17, 0);
        ThreadKey threadKey5 = message.A0V;
        if (threadKey5 != null) {
            AbstractC42681u7.A02(null, new C0154xf7b177c8(CoroutineExceptionHandler.Key), new C22684Apk(context, c5qx, threadKey5, hlr, (InterfaceC09350Kg) null, 21, 42), AbstractC93754aD.A10(), 2);
        }
    }
}
