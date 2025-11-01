package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.memories.messagecontext.MemoryMessageContext;
import com.facebook.messaging.memories.model.MemoryViewModel;
import com.facebook.messaging.memories.share.MemoryShareMetadata;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.viewer.progressindicator.MontageProgressIndicatorView;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.sharing.broadcastflow.intent.model.MediaShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.model.BroadcastFlowUIConfigModel;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.SingletonImmutableSet;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class D9D {
    public static final CallerContext A0C = CallerContext.A0B("MemoryViewerListenerImpl");
    public Context A00;
    public View A01;
    public C0X0 A02;
    public InterfaceC875145m A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C36341hb A07;
    public MontageProgressIndicatorView A08;
    public String A09;
    public C0K4 A0A;
    public C0K4 A0B;

    public static final void A00(Context context, Uri uri, FbUserSession fbUserSession, MemoryViewModel memoryViewModel, D9D d9d, ThreadKey threadKey) {
        C5VS c5vs = new C5VS();
        c5vs.A03(uri);
        c5vs.A07(C5VO.A0D);
        c5vs.A0K = threadKey;
        String str = memoryViewModel.A0E;
        Long lA0c = str != null ? C18O.A0c(str) : null;
        c5vs.A0I = new MemoryShareMetadata(Integer.valueOf(memoryViewModel.A03), lA0c, memoryViewModel.A0D, memoryViewModel.A0B, memoryViewModel.A0K, memoryViewModel.A05, AbstractC93734aB.A07(memoryViewModel.A06));
        ImmutableList immutableListA0y = AbstractC93734aB.A0y(AbstractC93734aB.A0p(c5vs));
        C273418w.A0G(d9d.A04);
        MediaShareIntentModel mediaShareIntentModel = new MediaShareIntentModel(null, NavigationTrigger.A00(C120065lK.A00(memoryViewModel.A04), AbstractC93724aA.A00(1320)), EnumC32463FLf.A08, immutableListA0y, null, null);
        Intent intent = new Intent();
        intent.putExtra(ECE.A00(506), mediaShareIntentModel);
        boolean z = !C18N.A1X(C1CO.A08(), 36322525538634797L);
        BroadcastFlowUIConfigModel broadcastFlowUIConfigModel = new BroadcastFlowUIConfigModel();
        broadcastFlowUIConfigModel.A00 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        intent.putExtra(ECE.A00(504), broadcastFlowUIConfigModel);
        intent.putExtra(AbstractC76793hO.A00(67), true);
        C24750yX.A0F(context);
        AbstractC10200Or.A09(context, ((C32911Fee) C273318u.A05(context, 100013)).A00(context, intent, fbUserSession, false));
    }

    public static final void A01(FbUserSession fbUserSession, MemoryViewModel memoryViewModel, D9D d9d, ThreadKey threadKey) {
        View view = d9d.A01;
        if (view == null) {
            C24750yX.A0O("view");
            throw C0RU.createAndThrow();
        }
        Context context = view.getContext();
        AbstractC272018e.A05(82670);
        C24750yX.A0F(context);
        C273418w.A0G(d9d.A04);
        C51R c51rA00 = C120065lK.A00(memoryViewModel.A04);
        C29965E3g c29965E3gA00 = C29965E3g.A00(d9d, 16);
        C24750yX.A0G(context, 0);
        C24750yX.A0G(c51rA00, 4);
        if (threadKey.A15()) {
            C37781kC c37781kC = (C37781kC) C1C7.A05(fbUserSession, 65700);
            Executor executorA1F = AbstractC93734aB.A1F(16437);
            C273418w c273418wA00 = C273518x.A00(32785);
            SettableFuture settableFutureA00 = ((CX4) AnonymousClass016.A00(C0RG.A0C, new C22368AkU(37, executorA1F, C273318u.A00(100885), c273418wA00, fbUserSession)).getValue()).A00(c37781kC, new SingletonImmutableSet(memoryViewModel.A0B));
            settableFutureA00.addListener(new RunnableC36105HEv(memoryViewModel, threadKey, c37781kC, settableFutureA00, c29965E3gA00), executorA1F);
            return;
        }
        C119675ka c119675ka = (C119675ka) C1C7.A02(null, fbUserSession, 82000);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = memoryViewModel.A0K.iterator();
        while (it.hasNext()) {
            arrayListA0t.add(GF4.A01((MemoryMessageContext) it.next()));
        }
        long j = memoryViewModel.A05;
        c119675ka.A00(true, Integer.valueOf(memoryViewModel.A03), C18O.A0g(threadKey), null, null, null, arrayListA0t, c51rA00.f380id, j).addResultCallback(new C22388Ako((Function1) c29965E3gA00, 88));
    }

    public void A02() {
        InterfaceC875145m interfaceC875145m = this.A03;
        String str = "contentViewManager";
        if (interfaceC875145m != null) {
            if (!interfaceC875145m.Baj()) {
                return;
            }
            InterfaceC875145m interfaceC875145m2 = this.A03;
            if (interfaceC875145m2 != null) {
                String str2 = this.A09;
                if (str2 != null) {
                    interfaceC875145m2.Coh(str2);
                    return;
                }
                str = "fragmentTag";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public void A03(FbUserSession fbUserSession, MemoryViewModel memoryViewModel) {
        boolean zA0V = C24750yX.A0V(fbUserSession, memoryViewModel);
        D8K d8k = (D8K) C273418w.A0D(this.A06);
        long j = memoryViewModel.A05;
        C28061Ce c28061Ce = D8K.A06;
        C48c c48cEdit = C273418w.A0B(d8k.A00).edit();
        c48cEdit.CkB(D8K.A02, j);
        c48cEdit.commit();
        try {
            Uri uriA04 = C0C4.A04(memoryViewModel.A0B);
            if (uriA04 != null) {
                View view = this.A01;
                if (view == null) {
                    C24750yX.A0O("view");
                    throw C0RU.createAndThrow();
                }
                Context context = view.getContext();
                ThreadKey threadKey = memoryViewModel.A07;
                boolean z = memoryViewModel.A0M;
                if (z && threadKey != null) {
                    A00(context, uriA04, fbUserSession, memoryViewModel, this, threadKey);
                } else {
                    C1E6.A0E(new C28527DcH(zA0V ? 1 : 0, context, uriA04, fbUserSession, memoryViewModel, this), ((C112695Px) AbstractC165607oQ.A13(context, 82912)).A04(fbUserSession, AbstractC22355AkG.A0i(AbstractC22352AkD.A0g(), memoryViewModel.A0E), z), (Executor) this.A0A.getValue());
                }
            }
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
    }

    public void A04(MemoryViewModel memoryViewModel) {
        boolean z;
        long j;
        int iIntValue;
        C24750yX.A0G(memoryViewModel, 1);
        try {
            Uri uriA04 = C0C4.A04(memoryViewModel.A0B);
            if (uriA04 != null) {
                C51q c51qA00 = AbstractC22359AkK.A0p().A00(this.A00);
                C137366cA c137366cA = (C137366cA) C273418w.A0D(this.A05);
                CallerContext callerContext = A0C;
                View view = this.A01;
                if (view == null) {
                    C24750yX.A0O("view");
                    throw C0RU.createAndThrow();
                }
                c137366cA.A07(AbstractC93734aB.A0B(view), uriA04, callerContext, c51qA00);
                boolean z2 = memoryViewModel.A0L;
                C120065lK c120065lKA0i = AbstractC22358AkJ.A0i(this.A04);
                if (z2) {
                    j = 18;
                    z = false;
                } else {
                    Integer num = memoryViewModel.A08;
                    z = true;
                    if (num != null && (iIntValue = num.intValue()) != -1 && iIntValue != 15 && iIntValue != 16) {
                        z = false;
                    }
                    j = 21;
                }
                C120065lK.A02(c120065lKA0i, memoryViewModel, null, j, z);
            }
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
    }
}
