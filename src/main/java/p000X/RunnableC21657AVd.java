package p000X;

import android.content.Context;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;

/* renamed from: X.AVd, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21657AVd implements Runnable {
    public static final String __redex_internal_original_name = "MSGBloksComponentsMessageBubbleRenderUnit$getRenderUnit$1$bind$callback$1$onLoadSucceeded$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ FrameLayout A01;
    public final /* synthetic */ C27297CsC A02;
    public final /* synthetic */ FbUserSession A03;
    public final /* synthetic */ MessagesCollection A04;
    public final /* synthetic */ ThreadSummary A05;
    public final /* synthetic */ C118825ig A06;
    public final /* synthetic */ HTZ A07;
    public final /* synthetic */ String A08;

    public RunnableC21657AVd(FrameLayout frameLayout, C27297CsC c27297CsC, FbUserSession fbUserSession, MessagesCollection messagesCollection, ThreadSummary threadSummary, C118825ig c118825ig, HTZ htz, String str, long j) {
        this.A06 = c118825ig;
        this.A04 = messagesCollection;
        this.A05 = threadSummary;
        this.A03 = fbUserSession;
        this.A00 = j;
        this.A08 = str;
        this.A02 = c27297CsC;
        this.A07 = htz;
        this.A01 = frameLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5OS c5os;
        C118825ig c118825ig = this.A06;
        MessagesCollection messagesCollection = this.A04;
        ThreadSummary threadSummary = this.A05;
        FbUserSession fbUserSession = this.A03;
        long j = this.A00;
        ThreadKey.A05(j);
        String str = this.A08;
        C0X0 c0x0 = ((LD7) c118825ig.A02).A02;
        Fragment fragmentA0a = c0x0.A0a(AbstractC44809L6o.A00(248));
        if (fragmentA0a != null) {
            C186188pa c186188pa = (C186188pa) AbstractC272018e.A05(168);
            Context context = c118825ig.A00;
            C6T9 c6t9A09 = c186188pa.A09(context, fbUserSession, new C34921ew(fragmentA0a, "MSGBloksComponentsMessageBubbleRenderUnit"), new C35553GuG(), ((C186188pa) AbstractC272018e.A05(163)).A07(context, fbUserSession), (C6T4) AbstractC165607oQ.A13(context, 67072), C6T8.A02);
            c6t9A09.A00 = c0x0;
            c6t9A09.A06 = true;
            C6HM c6hm = (C6HM) AbstractC272018e.A07(context, 66811);
            C60Y c60y = new C60Y(messagesCollection, threadSummary, C60Q.A03, null, C33901cz.A01, null, 0, false, false);
            ImmutableList immutableList = messagesCollection.A01;
            C24750yX.A0C(immutableList);
            RegularImmutableSet regularImmutableSet = RegularImmutableSet.A05;
            C24750yX.A0C(regularImmutableSet);
            boolean z = messagesCollection.A03;
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) c6hm.A05(context, fbUserSession, null, threadSummary, null, c60y, null, AbstractC84663wf.A02, C18N.A0c(), C18N.A0c(), immutableList, C18N.A0c(), regularImmutableSet, regularImmutableSet, 0L, false, z, false, false, false, false, true, false, false));
            C24750yX.A0F(immutableListCopyOf);
            LinkedList linkedList = new LinkedList();
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator<E> it = immutableListCopyOf.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next instanceof C181488gO) {
                    arrayListA0t.add(next);
                }
            }
            linkedList.addAll(arrayListA0t);
            C181488gO c181488gO = null;
            int i = 0;
            for (Object obj : linkedList) {
                int i2 = i + 1;
                if (i < 0) {
                    AbstractC16250gj.A1L();
                    throw C0RU.createAndThrow();
                }
                C181488gO c181488gO2 = (C181488gO) obj;
                if (C24750yX.areEqual(c181488gO2.A03.A1f, str)) {
                    c181488gO = c181488gO2;
                }
                i = i2;
            }
            if (c181488gO != null) {
                C8Z6 c8z6 = new C8Z6(c181488gO);
                c8z6.A0F = C0RG.A00;
                c8z6.A0X = false;
                C5QF c5qf = new C5QF(c181488gO.A03);
                c5qf.A0b = EnumC113175So.A03;
                C5QF.A01(c5qf, "messageHiddenState");
                c5qf.A1G = false;
                c8z6.A03 = AbstractC93734aB.A0g(c5qf);
                C181488gO c181488gO3 = new C181488gO(c8z6);
                InterfaceC187048r6 interfaceC187048r6 = (InterfaceC187048r6) AbstractC272018e.A07(context, 65720);
                interfaceC187048r6.CxP((ThreadViewColorScheme) AbstractC272018e.A07(context, 66153));
                C178278Zr c178278ZrA04 = c6t9A09.A04(interfaceC187048r6, null, new C183748kl(), c181488gO3, null, C5TE.A06, false);
                if (c178278ZrA04 != null) {
                    C1GB c1gb = c178278ZrA04.A00;
                    C27297CsC c27297CsC = this.A02;
                    c27297CsC.A02 = threadSummary;
                    c27297CsC.A04 = str;
                    c27297CsC.A03 = Long.valueOf(j);
                    HTZ htz = this.A07;
                    AbstractC26218CZa.A00(this.A01, c27297CsC, c1gb, c118825ig, htz);
                    C200719fh c200719fh = ((C27297CsC) HYL.A07(htz, c118825ig)).A00;
                    if (c200719fh == null || (c5os = c200719fh.A0A) == null) {
                        return;
                    }
                    c5os.DGk();
                    return;
                }
            }
        }
        C18960nH.A0N("MSGBloksComponentsMessageBubbleRenderUnit", "Failed to craete message component: %s", str);
    }
}
