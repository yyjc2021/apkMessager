package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.PromptToTopParamsMetadata;
import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.ThreadViewAiBotParamsMetadata;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessagesContainerLayoutCreateStart;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* renamed from: X.6p4 */
/* loaded from: classes4.dex */
public final class C144586p4 implements InterfaceC163127jw {
    public Context A00;
    public AbstractC10740Re A01;
    public LifecycleOwner A02;
    public C4CK A03;
    public AbstractC89334Eq A04;
    public AbstractC89334Eq A05;
    public AbstractC89334Eq A06;
    public AbstractC89334Eq A07;
    public AbstractC89334Eq A08;
    public FbUserSession A09;
    public C62082rd A0A;
    public AbstractC90674Kz A0B;
    public C273418w A0C;
    public C273418w A0D;
    public C273418w A0E;
    public C273418w A0F;
    public C273418w A0G;
    public C273418w A0H;
    public C34781ei A0I;
    public C45401z8 A0J;
    public C144996pk A0K;
    public ThreadKey A0L;
    public C144646pA A0M;
    public C144716pH A0N;
    public AbstractC1727184t A0O;
    public C6BA A0P;
    public C140666i4 A0Q;
    public C144816pR A0R;
    public C6Z1 A0S;
    public C144696pF A0T;
    public C4H5 A0U;
    public C47E A0V;
    public InterfaceC875945w A0W;
    public C144986pj A0X;
    public C144976pi A0Y;
    public HeterogeneousMap A0Z;
    public InterfaceC22138AgO A0a;
    public C143536nK A0b;
    public InterfaceC164637mW A0c;
    public C144566p2 A0d;
    public InterfaceC165487o4 A0e;
    public InterfaceC112105Nb A0f;
    public MailboxThreadSourceKey A0g;
    public C143636nW A0h;
    public C144656pB A0i;
    public C169137vQ A0j;
    public InterfaceC90084Ig A0k;
    public InterfaceC22242AiM A0l;
    public C169147vR A0m;
    public C144736pJ A0n;
    public C144636p9 A0o;
    public EA0 A0p;
    public C61Y A0q;
    public Long A0r;
    public boolean A0s;
    public boolean A0t;
    public boolean A0u;
    public boolean A0v;
    public boolean A0w;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:127:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01c8  */
    /* JADX WARN: Type inference failed for: r2v53 */
    /* JADX WARN: Type inference failed for: r2v54 */
    /* JADX WARN: Type inference failed for: r2v55, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v59, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r2v60 */
    /* JADX WARN: Type inference failed for: r2v61, types: [java.util.AbstractCollection] */
    /* JADX WARN: Type inference failed for: r2v62, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C146156s1 A00(C144586p4 c144586p4, InterfaceC22249AiT interfaceC22249AiT, boolean z) {
        boolean z2;
        boolean z3;
        int iAwf = interfaceC22249AiT.Awf();
        if (iAwf != 1) {
            c144586p4.A0e.Crz();
        }
        ThreadKey threadKey = c144586p4.A0L;
        C25W.A01(null, new MessagesContainerLayoutCreateStart(threadKey.A0z().hashCode()));
        ((C112185Nj) c144586p4.A0E.A00.get()).A02(threadKey, "messages_container_layout_create_start", threadKey.A0z().hashCode());
        if (iAwf != 0 && threadKey.A13() && c144586p4.A0I.A0o()) {
            C53672QWe c53672QWe = (C53672QWe) C273418w.A0D(c144586p4.A0C);
            if (!c53672QWe.A01) {
                C53672QWe.A00(c53672QWe).markerPoint(814286340, c53672QWe.A00, "first_message_impression");
            }
            c53672QWe.A01 = true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1HA c1ha = C1HA.A02;
        if (c1ha.compareTo(C1H9.A00()) >= 0) {
            Set set = C1H9.A00;
            if (!set.isEmpty()) {
                ?? A0t = 0;
                for (Object obj : set) {
                    String[] strArr = ((AnonymousClass493) obj).A00;
                    if (AbstractC061004r.A0I("MessagesViewComponentCreator", strArr) || AbstractC061004r.A0I("*", strArr)) {
                        if (A0t == 0) {
                            A0t = AnonymousClass001.A0t();
                        }
                        A0t.add(obj);
                    }
                }
                if (A0t == 0) {
                    A0t = C17700kr.A00;
                }
                if (!A0t.isEmpty()) {
                    LinkedHashMap linkedHashMapA10 = C18N.A10();
                    linkedHashMapA10.put("thread-key", threadKey.A0z());
                    C81993rC c81993rC = new C81993rC(c1ha, "MessagesViewComponentCreator", "-1", linkedHashMapA10, jCurrentTimeMillis);
                    Iterator it = A0t.iterator();
                    while (it.hasNext()) {
                        ((AnonymousClass493) it.next()).A01(c81993rC);
                    }
                }
            }
        }
        boolean zA1T = c144586p4.A0I.A1T(String.valueOf(threadKey.A0w()));
        HeterogeneousMap heterogeneousMap = c144586p4.A0Z;
        PromptToTopParamsMetadata promptToTopParamsMetadata = (PromptToTopParamsMetadata) heterogeneousMap.A00(PromptToTopParamsMetadata.A01);
        boolean z4 = promptToTopParamsMetadata != null ? promptToTopParamsMetadata.A00 : false;
        C143636nW c143636nW = c144586p4.A0h;
        C4H5 c4h5 = c144586p4.A0U;
        C47E c47e = c144586p4.A0V;
        C143536nK c143536nK = c144586p4.A0b;
        C52082Sn c52082Sn = c143536nK.A05;
        if (!c144586p4.A0t) {
            z2 = threadKey.A1S();
        }
        InterfaceC90084Ig interfaceC90084Ig = c144586p4.A0k;
        C144976pi c144976pi = c144586p4.A0Y;
        C144986pj c144986pj = c144586p4.A0X;
        InterfaceC165487o4 interfaceC165487o4 = c144586p4.A0e;
        C144696pF c144696pF = c144586p4.A0T;
        C146086rt c146086rt = (C146086rt) c144586p4.A0F.A00.get();
        C5OA c5oaB9r = interfaceC22249AiT.B9r();
        MailboxThreadSourceKey mailboxThreadSourceKey = c144586p4.A0g;
        FbUserSession fbUserSession = c144586p4.A09;
        C6BA c6ba = c144586p4.A0P;
        C144716pH c144716pH = c144586p4.A0N;
        InterfaceC164637mW interfaceC164637mW = c144586p4.A0c;
        C62082rd c62082rd = c144586p4.A0A;
        EA0 ea0 = c144586p4.A0p;
        C144646pA c144646pA = c144586p4.A0M;
        InterfaceC118555i8 interfaceC118555i8 = c143536nK.A06;
        C144636p9 c144636p9 = c144586p4.A0o;
        C144656pB c144656pB = c144586p4.A0i;
        C169137vQ c169137vQ = c144586p4.A0j;
        AbstractC1727184t abstractC1727184t = c144586p4.A0O;
        List listA0C = AbstractC061004r.A0C(new AbstractC89334Eq[]{c144586p4.A08, c144586p4.A05, c144586p4.A04, c144586p4.A06, c144586p4.A07});
        C169147vR c169147vR = c144586p4.A0m;
        List listA0C2 = AbstractC061004r.A0C(new C4CK[]{c169147vR, c144586p4.A03});
        C144736pJ c144736pJ = c144586p4.A0n;
        C6Z1 c6z1 = c144586p4.A0S;
        C140666i4 c140666i4 = c144586p4.A0Q;
        C144816pR c144816pR = c144586p4.A0R;
        InterfaceC22242AiM interfaceC22242AiM = c144586p4.A0l;
        AbstractC90674Kz abstractC90674Kz = c144586p4.A0B;
        InterfaceC875945w interfaceC875945w = c144586p4.A0W;
        ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata = (ThreadViewAiBotParamsMetadata) c144586p4.A0Z.A00(ThreadViewAiBotParamsMetadata.A10);
        boolean zA0Y = true;
        if (threadViewAiBotParamsMetadata == null || !threadViewAiBotParamsMetadata.A0P) {
            C34781ei c34781ei = c144586p4.A0I;
            Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
            C24750yX.A0C(contextA00);
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
            FbUserSession fbUserSession2 = C19p.A07;
            C1BN.A06(interfaceC90234Iy);
            if (!c34781ei.A0p() || !((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321052364653643L) || !c144586p4.A0L.A13()) {
                zA0Y = false;
            }
        } else {
            zA0Y = C34781ei.A0Y(c144586p4.A09);
        }
        boolean z5 = c144586p4.A0w;
        if (zA1T) {
            z3 = C34781ei.A0e(fbUserSession);
        }
        boolean z6 = threadKey.A13() && (!z4 || z5);
        C24750yX.A0G(fbUserSession, 0);
        return new C146156s1(fbUserSession, c62082rd, abstractC90674Kz, c144696pF, c52082Sn, interfaceC118555i8, c144586p4.A0K, threadKey, c144646pA, c144716pH, c5oaB9r, abstractC1727184t, c146086rt, c6ba, c140666i4, c144816pR, c6z1, c4h5, c47e, interfaceC875945w, c144986pj, c144976pi, heterogeneousMap, c144586p4.A0a, c143536nK, interfaceC164637mW, interfaceC165487o4, mailboxThreadSourceKey, c143636nW, c144656pB, c169137vQ, interfaceC22249AiT, interfaceC90084Ig, interfaceC22242AiM, c169147vR, c144736pJ, c144636p9, ea0, listA0C, listA0C2, (int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36602527342008597L), z2, zA0Y, z5, z3, zA1T, z6, z, z4);
    }

    @Override // p000X.InterfaceC163127jw
    public /* bridge */ /* synthetic */ C2YA Cpn(C41681s6 c41681s6, Object obj) {
        C186738qX c186738qX = new C186738qX(3, c41681s6, this, obj);
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        return new C2YA((C1GB) c186738qX.invoke(), (C03R[]) Arrays.copyOf(AbstractC144326od.A01(context), 2), null);
    }
}
