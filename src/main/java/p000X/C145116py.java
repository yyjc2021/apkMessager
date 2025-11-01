package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R;
import com.facebook.perf.background.BackgroundStartupDetector;
import com.facebook.xapp.messaging.events.common.lifecycle.OnCreateSurface;
import com.facebook.xapp.messaging.events.common.lifecycle.OnCreateView;
import com.facebook.xapp.messaging.powerups.events.OnDoubleTapPowerUpInThread;
import com.facebook.xapp.messaging.powerups.events.OnTapPowerUpInThread;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnInitialMessagesRendered;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnNewMessagesRendered;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* renamed from: X.6py */
/* loaded from: classes4.dex */
public final class C145116py implements InterfaceC30531Og {
    public C145126pz A00;
    public final Context A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final ThreadKey A05;

    public C145116py(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(threadKey, 2);
        C24750yX.A0G(fbUserSession, 3);
        this.A01 = context;
        this.A05 = threadKey;
        this.A02 = fbUserSession;
        this.A04 = C273518x.A00(BackgroundStartupDetector.ACTIVITY_CREATE_QUEUE_DRAINED);
        this.A03 = C273518x.A00(147528);
    }

    private final boolean A00(FbUserSession fbUserSession, InterfaceC164647mX interfaceC164647mX) {
        EnumC113145Sj enumC113145Sj;
        C24750yX.A0G(interfaceC164647mX, 1);
        C131036Em c131036Em = (C131036Em) interfaceC164647mX.B09(C5WK.A00);
        if (c131036Em != null && (enumC113145Sj = c131036Em.A01) != EnumC113145Sj.A0D) {
            C145126pz c145126pz = this.A00;
            if (c145126pz == null) {
                C24750yX.A0O("powerupsEffectsManager");
                throw C0RU.createAndThrow();
            }
            AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
            String str = abstractC187088rA.A0A;
            if (str == null) {
                str = abstractC187088rA.A08;
            }
            BTS bts = c131036Em.A00;
            InterfaceC22206Ahh interfaceC22206AhhA00 = c145126pz.A00(bts != null ? (Uri) bts.A01 : null, fbUserSession, enumC113145Sj, str);
            if (interfaceC22206AhhA00 != null) {
                ((InterfaceC88614Az) C273418w.A0D(this.A03)).DDp(C0RG.A0C, C0RG.A00, new AnonymousClass958(this, interfaceC22206AhhA00, 5));
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        switch (str.hashCode()) {
            case -1227476852:
                if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnCreateSurface")) {
                    OnCreateSurface onCreateSurface = (OnCreateSurface) interfaceC872644c;
                    C24750yX.A0G(onCreateSurface, 0);
                    this.A00 = (C145126pz) onCreateSurface.A00.A00(67286);
                    return;
                }
                break;
            case -846344854:
                if (str.equals("com.facebook.xapp.messaging.powerups.events.OnDoubleTapPowerUpInThread")) {
                    OnDoubleTapPowerUpInThread onDoubleTapPowerUpInThread = (OnDoubleTapPowerUpInThread) interfaceC872644c;
                    C24750yX.A0G(onDoubleTapPowerUpInThread, 0);
                    InterfaceC22136AgM interfaceC22136AgM = onDoubleTapPowerUpInThread.A00;
                    if (interfaceC22136AgM != null) {
                        interfaceC22136AgM.C1R(onDoubleTapPowerUpInThread.A01);
                        return;
                    }
                    return;
                }
                break;
            case 160959865:
                if (str.equals("com.facebook.xapp.messaging.powerups.events.OnTapPowerUpInThread")) {
                    OnTapPowerUpInThread onTapPowerUpInThread = (OnTapPowerUpInThread) interfaceC872644c;
                    C24750yX.A0G(onTapPowerUpInThread, 0);
                    EnumC113145Sj enumC113145Sj = onTapPowerUpInThread.A00;
                    if (enumC113145Sj.isAvatarType) {
                        ((C41913Jrc) AbstractC272018e.A05(69205)).A03(this.A05, enumC113145Sj);
                        return;
                    }
                    return;
                }
                break;
            case 540395578:
                if (str.equals("com.facebook.xapp.messaging.threadview.messagelist.event.OnNewMessagesRendered")) {
                    OnNewMessagesRendered onNewMessagesRendered = (OnNewMessagesRendered) interfaceC872644c;
                    C24750yX.A0G(onNewMessagesRendered, 0);
                    Iterator it = onNewMessagesRendered.A00.iterator();
                    boolean zA00 = false;
                    while (it.hasNext()) {
                        zA00 = A00(this.A02, (InterfaceC164647mX) it.next());
                    }
                    if (zA00) {
                        ((C100884nR) C273418w.A0D(this.A04)).A06("powerups_animation_played", this.A05.A0z());
                        return;
                    }
                    return;
                }
                break;
            case 763992870:
                if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnCreateView")) {
                    OnCreateView onCreateView = (OnCreateView) interfaceC872644c;
                    C24750yX.A0G(onCreateView, 0);
                    View viewFindViewById = onCreateView.A00.findViewById(R.id._name_removed__res_0x7f0b0f01);
                    C145126pz c145126pz = this.A00;
                    if (c145126pz == null) {
                        C24750yX.A0O("powerupsEffectsManager");
                        throw C0RU.createAndThrow();
                    }
                    if (viewFindViewById == null) {
                        C24750yX.A0F(viewFindViewById);
                    }
                    C24750yX.A0G(viewFindViewById, 0);
                    c145126pz.A00 = new WeakReference(viewFindViewById);
                    return;
                }
                break;
            case 2077481310:
                if (str.equals("com.facebook.xapp.messaging.threadview.messagelist.event.OnInitialMessagesRendered")) {
                    OnInitialMessagesRendered onInitialMessagesRendered = (OnInitialMessagesRendered) interfaceC872644c;
                    C24750yX.A0G(onInitialMessagesRendered, 0);
                    C0M4 c0m4 = this.A04.A00;
                    C100884nR c100884nR = (C100884nR) c0m4.get();
                    ThreadKey threadKey = this.A05;
                    long jA04 = c100884nR.A04("powerups_animation_played", threadKey.A0z());
                    for (InterfaceC164647mX interfaceC164647mX : onInitialMessagesRendered.A00) {
                        AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
                        if (jA04 < abstractC187088rA.A02 && !abstractC187088rA.A0F) {
                            A00(this.A02, interfaceC164647mX);
                            ((C100884nR) c0m4.get()).A06("powerups_animation_played", threadKey.A0z());
                            return;
                        }
                    }
                    return;
                }
                break;
        }
        throw C18P.A0c(str);
    }
}
