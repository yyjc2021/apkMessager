package p000X;

import com.facebook.auth.component.listener.interfaces.AuthenticationResult;
import com.facebook.auth.credentials.FacebookCredentials;
import com.facebook.auth.protocol.AuthenticationResultImpl;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.service.model.SendMessageParams;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.papaya.mldw.Host;
import com.google.common.collect.ImmutableList;
import java.util.HashMap;
import java.util.concurrent.Callable;

/* loaded from: classes7.dex */
public final class HGH implements Callable {

    /* renamed from: $t */
    public final int f2061$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public HGH(int i, Object obj, Object obj2, Object obj3) {
        this.f2061$t = i;
        this.A02 = obj3;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() throws FQP {
        switch (this.f2061$t) {
            case 0:
                C120075lL c120075lL = (C120075lL) this.A02;
                AuthenticationResult authenticationResult = (AuthenticationResult) ((C1UK) C273418w.A0D(c120075lL.A04)).A06((CallerContext) this.A01, (C49507Npg) C273418w.A0D(c120075lL.A00), this.A00);
                AnonymousClass497 anonymousClass497 = (AnonymousClass497) C273418w.A0D(c120075lL.A03);
                FacebookCredentials facebookCredentials = ((AuthenticationResultImpl) authenticationResult).A00;
                C24750yX.A0C(facebookCredentials);
                anonymousClass497.Ctf(facebookCredentials, false);
                return OperationResult.A01(authenticationResult);
            case 1:
                return ((C118305hR) this.A02).A00((FbUserSession) this.A00, (C473126d) this.A01);
            case 2:
                Host host = (Host) this.A01;
                C123835sI c123835sI = (C123835sI) this.A02;
                C0M4 c0m4 = c123835sI.A07.A00;
                host.registerFeatures(ECG.A0Q(c0m4).A0D, ECG.A0Q(c0m4).A02);
                C5XT.A00(C5XU.MLDW_REGISTERED, (C5XT) C273418w.A0D(c123835sI.A06), null, null, null, null);
                return null;
            case 3:
                C34338GIu c34338GIu = (C34338GIu) this.A00;
                InterfaceC55713RnE interfaceC55713RnE = c34338GIu.A03;
                MediaResource mediaResource = (MediaResource) this.A02;
                EFY efyAT6 = interfaceC55713RnE.AT6(mediaResource.A0G);
                AbstractC50878OgF abstractC50878OgFA01 = c34338GIu.A01.A01((FbUserSession) this.A01, mediaResource);
                int i = mediaResource.A02;
                int i2 = mediaResource.A01;
                if (abstractC50878OgFA01 != null) {
                    return AbstractC30251EFa.A00(efyAT6, abstractC50878OgFA01.A02(C34314GHu.A01, efyAT6, Op0.A03, C18N.A0c(), 0.0f, 0, false).A00(), i, i2);
                }
                throw AnonymousClass001.A0P("Required value was null.");
            case 4:
                C5QQ c5qq = (C5QQ) this.A00;
                C82823sl c82823sl = (C82823sl) c5qq.A0R.get();
                Message message = (Message) this.A01;
                c82823sl.A0J(message.A0V, "send_msg_future_called", message.A1q);
                C32753Fau c32753Fau = (C32753Fau) c5qq.A0h.get();
                SendMessageParams sendMessageParams = (SendMessageParams) this.A02;
                Message messageA0g = sendMessageParams.A05;
                ImmutableList immutableList = messageA0g.A18;
                if (!immutableList.isEmpty()) {
                    int length = C5VT.values().length;
                    int[] iArr = new int[length];
                    C4GG it = immutableList.iterator();
                    while (it.hasNext()) {
                        int iOrdinal = AbstractC93734aB.A0q(it).A0P.ordinal();
                        iArr[iOrdinal] = iArr[iOrdinal] + 1;
                    }
                    C5QF c5qfA0k = ECF.A0k(messageA0g);
                    HashMap map = new HashMap(messageA0g.A1B);
                    for (int i3 = 0; i3 < length; i3++) {
                        if (iArr[i3] != 0) {
                            map.put(C5VT.values()[i3].toString(), Integer.toString(iArr[i3]));
                        }
                    }
                    c5qfA0k.A0J(map);
                    messageA0g = AbstractC93734aB.A0g(c5qfA0k);
                }
                c32753Fau.A02.A00();
                C48c c48cEdit = c32753Fau.A04.A07.A00.edit();
                c48cEdit.Co4(GHV.A03);
                c48cEdit.commit();
                try {
                    return ((GQN) c32753Fau.A01.get()).A03(sendMessageParams);
                } catch (Throwable th) {
                    throw c32753Fau.A03.A00(messageA0g, EnumC114265Ym.UNKNOWN, "send_message_async", th);
                }
            default:
                ImmutableList.Builder builder = ImmutableList.builder();
                ImmutableList immutableList2 = (ImmutableList) this.A02;
                int size = immutableList2.size();
                for (int i4 = 0; i4 < size; i4++) {
                    MediaResource mediaResourceA0r = AbstractC93734aB.A0r(immutableList2, i4);
                    if (mediaResourceA0r.A0R == C5VO.A0G) {
                        C5QQ c5qq2 = (C5QQ) this.A00;
                        mediaResourceA0r = ((C5VN) c5qq2.A0H.get()).A0A(c5qq2.A01, mediaResourceA0r);
                    }
                    builder.add((Object) mediaResourceA0r);
                }
                C5QF c5qfA0k2 = ECF.A0k((Message) this.A01);
                c5qfA0k2.A0H(builder.build());
                return AbstractC93734aB.A0g(c5qfA0k2);
        }
    }
}
