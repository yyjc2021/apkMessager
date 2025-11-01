package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.threadview.model.audio.WaveformData;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* renamed from: X.6yU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C149906yU implements InterfaceC30102E8o {
    public static final List A01;
    public final ImmutableList A00;

    static {
        ImmutableList immutableListM410of = ImmutableList.m410of();
        C24750yX.A0C(immutableListM410of);
        A01 = immutableListM410of;
    }

    public C149906yU(ImmutableList immutableList) {
        this.A00 = immutableList;
    }

    @Override // p000X.InterfaceC30102E8o
    public Message A4r(ThreadKey threadKey, InterfaceC164647mX interfaceC164647mX) {
        ParticipantInfo participantInfo;
        ImmutableList immutableList;
        Boolean boolValueOf;
        C24750yX.A0I(interfaceC164647mX, threadKey);
        Iterator<E> it = this.A00.iterator();
        while (it.hasNext()) {
            Message messageA4r = ((InterfaceC30102E8o) it.next()).A4r(threadKey, interfaceC164647mX);
            if (messageA4r != null) {
                LinkedHashMap linkedHashMapA10 = C18N.A10();
                C186248pg c186248pg = (C186248pg) interfaceC164647mX.B09(C139846ga.A00);
                if (c186248pg != null && (boolValueOf = Boolean.valueOf(c186248pg.A00)) != null) {
                    AbstractC93734aB.A1S(boolValueOf, "XmaIsFBContentForLoggingMetadataKey", linkedHashMapA10);
                }
                C5QF c5qf = new C5QF(messageA4r);
                AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
                c5qf.A0D(abstractC187088rA.A08);
                c5qf.A05 = abstractC187088rA.A02;
                c5qf.A05(C2A9.A0N);
                c5qf.A1v = null;
                C5W0 c5w0 = abstractC187088rA.A05;
                UserKey userKey = c5w0.A03;
                if (userKey == null) {
                    participantInfo = null;
                } else {
                    AbstractC40221pF abstractC40221pF = ParticipantInfo.A0R;
                    C1CP c1cp = new C1CP();
                    c1cp.A01(userKey.type, c5w0.A06);
                    c1cp.A0S = new Name(c5w0.A07);
                    participantInfo = new ParticipantInfo(new User(c1cp));
                }
                c5qf.A0L = participantInfo;
                c5qf.A0J(C05A.A0A(linkedHashMapA10));
                boolean z = interfaceC164647mX instanceof C6BT;
                ImmutableList immutableListBuild = messageA4r.A18;
                if (z) {
                    C24750yX.A0C(immutableListBuild);
                    ImmutableList.Builder builder = ImmutableList.builder();
                    Iterator<E> it2 = immutableListBuild.iterator();
                    while (it2.hasNext()) {
                        MediaResource mediaResourceA0q = AbstractC93734aB.A0q(it2);
                        WaveformData waveformData = mediaResourceA0q.A0a;
                        if (waveformData == null || (immutableList = waveformData.A01) == null || immutableList.isEmpty()) {
                            C5VS c5vsA01 = C5VS.A01(mediaResourceA0q);
                            ImmutableList.m410of();
                            c5vsA01.A0a = new WaveformData(AbstractC1520579m.A02(A01, false), (int) (AbstractC1520879p.A00 / 500));
                            mediaResourceA0q = AbstractC93734aB.A0p(c5vsA01);
                        }
                        builder.add((Object) mediaResourceA0q);
                    }
                    immutableListBuild = builder.build();
                }
                C24750yX.A0C(immutableListBuild);
                c5qf.A0H(immutableListBuild);
                return AbstractC93734aB.A0g(c5qf);
            }
        }
        C18960nH.A0G("ForwardMessageAdapter", "No message adapter found to handle message");
        return null;
    }
}
