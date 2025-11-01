package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.attachments.AudioAttachmentData;
import com.facebook.messaging.audio.playback.view.AudioPlayerWaveformBubbleView;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.6UX, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6UX extends C79Z implements InterfaceC21984Adh {
    public int A00;
    public Context A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C6UY A08;
    public C135616Xm A09;
    public InterfaceC165037nE A0A;
    public InterfaceC164967n3 A0B;
    public InterfaceC162577ix A0C;

    public static final void A00(FbUserSession fbUserSession, C6UX c6ux, Iterator it, int i, boolean z) {
        ViewGroup viewGroupAzX;
        C1924195i c1924195i;
        Uri uri;
        int i2 = i + 1;
        InterfaceC164967n3 interfaceC164967n3 = c6ux.A0B;
        int iAoy = interfaceC164967n3.Aoy();
        if (i2 < 1 || iAoy + i2 >= interfaceC164967n3.AXi() || (viewGroupAzX = interfaceC164967n3.AzX()) == null) {
            return;
        }
        int childCount = viewGroupAzX.getChildCount();
        while (it.hasNext()) {
            InterfaceC22329Ajq interfaceC22329Ajq = (InterfaceC22329Ajq) it.next();
            if (interfaceC22329Ajq instanceof C181488gO) {
                C181488gO c181488gO = (C181488gO) interfaceC22329Ajq;
                AudioAttachmentData audioAttachmentData = c181488gO.A01;
                if (audioAttachmentData == null) {
                    return;
                }
                InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                if (c181488gO.A0a != z && !C18N.A1X(interfaceC90164IoA08, 36318544102766524L)) {
                    return;
                }
                if (i2 < childCount) {
                    C207629tF c207629tFBOJ = c6ux.A0C.BOJ(c181488gO.A03);
                    if (c207629tFBOJ != null) {
                        InterfaceC22329Ajq interfaceC22329Ajq2 = c207629tFBOJ.A03;
                        if (interfaceC22329Ajq2 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        if (!interfaceC22329Ajq2.Bat(interfaceC22329Ajq) || (c1924195i = c207629tFBOJ.A01) == null) {
                            return;
                        }
                        if ((c1924195i.A02 == null || c1924195i.A05 != LBS.A02) && c1924195i.A04 != null && C18N.A1X(C18N.A0N(c1924195i.A0F), 36318544102700987L)) {
                            FbUserSession fbUserSession2 = c1924195i.A0E;
                            AudioAttachmentData audioAttachmentData2 = c1924195i.A04;
                            C24750yX.A0F(audioAttachmentData2);
                            Uri uri2 = audioAttachmentData2.A01;
                            C24750yX.A0C(uri2);
                            C1924195i.A00(uri2, fbUserSession2, c1924195i, true);
                            AudioPlayerWaveformBubbleView audioPlayerWaveformBubbleView = c1924195i.A0P;
                            Integer num = C0RG.A0N;
                            audioPlayerWaveformBubbleView.A0H(fbUserSession2, num);
                            c1924195i.A0O.A0H(fbUserSession2, num);
                        }
                        if (C1924195i.A0C(c1924195i)) {
                            return;
                        }
                        C1923995e c1923995e = c1924195i.A07;
                        if ((c1923995e != null && !c1923995e.A03) || (uri = c1924195i.A02) == null || c1924195i.A05 != LBS.A02) {
                            return;
                        }
                        c1924195i.A08 = c1924195i.A0N.A02(uri);
                        C1924195i.A04(C1BN.A08(AbstractC272018e.A07(AbstractC93734aB.A0B(c1924195i), 65552)), c1924195i, c1924195i.A08);
                    }
                } else {
                    Uri uri3 = audioAttachmentData.A01;
                    C24750yX.A0C(uri3);
                    InterfaceC50553OYf interfaceC50553OYf = ((C188628un) AbstractC29061Hl.A06(fbUserSession, 131266)).A00;
                    if (interfaceC50553OYf.AsH(uri3) == null && C18N.A1X(interfaceC90164IoA08, 36318544102700987L)) {
                        c6ux.A08.A01(fbUserSession, new C1521379v(true, uri3));
                    }
                    Uri uri4 = (Uri) interfaceC50553OYf.AsH(uri3);
                    if (uri4 == null) {
                        return;
                    }
                    C54003QlR c54003QlRA02 = ((C82503sC) C273418w.A0D(c6ux.A05)).A02(uri4);
                    C135616Xm c135616Xm = c6ux.A09;
                    if (c135616Xm != null) {
                        c54003QlRA02.A0B(c135616Xm);
                    }
                    C133736Py c133736Py = (C133736Py) C273418w.A0D(c6ux.A03);
                    long j = audioAttachmentData.A00;
                    C24750yX.A0H(fbUserSession, 1, c133736Py);
                    ABM abm = new ABM();
                    abm.A02 = fbUserSession;
                    abm.A03 = c133736Py;
                    abm.A04 = c54003QlRA02;
                    abm.A01 = uri3;
                    abm.A00 = j;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c54003QlRA02.A0B(abm);
                }
                C54003QlR c54003QlRA01 = ((C82503sC) C273418w.A0D(c6ux.A05)).A01();
                if (c54003QlRA01 != null) {
                    c54003QlRA01.A0B(new C8tK(c181488gO, c6ux, 0));
                }
            }
            i2++;
        }
    }

    @Override // p000X.InterfaceC21984Adh
    public void Bq2(C181488gO c181488gO) {
        ThreadSummary threadSummary;
        InterfaceC165037nE interfaceC165037nE = this.A0A;
        if (interfaceC165037nE.Api() != null && (threadSummary = c181488gO.A05) != null && C2TH.A07(threadSummary)) {
            C8YU c8yu = c181488gO.A04;
            if (!c8yu.A02(AbstractC165597oP.A00(27))) {
                ThreadKey threadKey = threadSummary.A0i;
                C24750yX.A0C(threadKey);
                C273418w.A0G(this.A07);
                C118315hS.A08(1, 144, threadKey.A04);
                C273418w.A0G(this.A06);
                C0X0 childFragmentManager = interfaceC165037nE.Api().getChildFragmentManager();
                C24750yX.A0C(childFragmentManager);
                C157627aL.A00(childFragmentManager, threadKey, c8yu.A01("thread_entrypoint", ""));
                return;
            }
        }
        C54003QlR c54003QlRA01 = ((C82503sC) C273418w.A0D(this.A05)).A01();
        if (c54003QlRA01 != null) {
            c54003QlRA01.A0B(new C8tK(c181488gO, this, 0));
        }
        InterfaceC164967n3 interfaceC164967n3 = this.A0B;
        ViewGroup viewGroupAzX = interfaceC164967n3.AzX();
        if (viewGroupAzX != null) {
            int childCount = viewGroupAzX.getChildCount();
            FbUserSession fbUserSession = this.A02;
            C138236df c138236df = (C138236df) AbstractC29061Hl.A06(fbUserSession, 67155);
            Message message = c181488gO.A03;
            C24750yX.A0B(message);
            c138236df.A02(EnumC125845w6.A01, null, message);
            int iAoy = interfaceC164967n3.Aoy();
            ImmutableList immutableListAXj = interfaceC164967n3.AXj();
            if (iAoy < immutableListAXj.size()) {
                C7MU c7muListIterator = immutableListAXj.listIterator(iAoy);
                while (c7muListIterator.hasNext() && c7muListIterator.nextIndex() < iAoy + childCount) {
                    InterfaceC22329Ajq interfaceC22329Ajq = (InterfaceC22329Ajq) c7muListIterator.next();
                    if ((interfaceC22329Ajq instanceof C181488gO) && ((C181488gO) interfaceC22329Ajq).Bat(c181488gO)) {
                        if (c7muListIterator.hasNext()) {
                            A00(fbUserSession, this, c7muListIterator, (c7muListIterator.nextIndex() - 1) - iAoy, c181488gO.A0a);
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }
}
