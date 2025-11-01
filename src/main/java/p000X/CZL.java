package p000X;

import android.content.Context;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R;
import com.facebook.xapp.messaging.composer.aibot.event.UgcImmersiveThreadActiveTextModeEvent;
import com.google.common.util.concurrent.SettableFuture;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class CZL {
    public float A00;
    public Context A01;
    public FrameLayout A02;
    public C0X0 A03;
    public C2ON A04;
    public FbUserSession A05;
    public C273418w A06;
    public C273418w A07;
    public CUR A08;
    public ViewOnClickListenerC23216Az8 A09;
    public BRU A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;

    public final void A00() {
        C27263Crb c27263Crb = this.A08.A01;
        FrameLayout frameLayout = this.A02;
        if (frameLayout != null) {
            c27263Crb.A02 = AbstractC93734aB.A1C(frameLayout);
            frameLayout.setPadding(frameLayout.getPaddingLeft(), frameLayout.getPaddingTop(), frameLayout.getPaddingRight(), c27263Crb.A01 + c27263Crb.A00);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A01(boolean z) {
        boolean z2;
        String strValueOf = String.valueOf(this.A04);
        if (this.A0A.A0E == null) {
            z2 = this.A0C ? false : true;
        }
        C24750yX.A0G(strValueOf, 0);
        int i = z2 ? 283778136 : 283774108;
        DAQ.A00(i);
        DAQ.A02("entry_point", strValueOf, i);
        DAQ.A01 = z2;
        C137236bs c137236bs = this.A08.A04;
        UgcImmersiveThreadActiveTextModeEvent ugcImmersiveThreadActiveTextModeEvent = new UgcImmersiveThreadActiveTextModeEvent();
        ugcImmersiveThreadActiveTextModeEvent.A00 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC167517se.A02(c137236bs, ugcImmersiveThreadActiveTextModeEvent);
        AnimationUtils.loadAnimation(this.A01, R.anim._name_removed__res_0x7f010057).setAnimationListener(new K18(this, 2));
        FrameLayout frameLayout = this.A02;
        if (frameLayout == null || this.A0D) {
            return;
        }
        frameLayout.post(new RunnableC28741Dg2(this, z));
    }

    public final void A02(boolean z) {
        Context context = this.A01;
        FbUserSession fbUserSession = this.A05;
        ThreadKey threadKey = this.A0A.A07;
        Long lValueOf = threadKey != null ? Long.valueOf(threadKey.A02) : null;
        C24750yX.A0G(fbUserSession, 1);
        C877146l c877146l = (C877146l) C1C7.A05(fbUserSession, 65701);
        SettableFuture settableFutureA0f = C18N.A0f();
        if (lValueOf == null) {
            settableFutureA0f.setException(new IllegalArgumentException());
        } else {
            c877146l.A0X(C22388Ako.A00(settableFutureA0f, 32), 1, lValueOf.longValue());
        }
        C1E6.A0E(new H91(3, this, z), settableFutureA0f, context.getMainExecutor());
    }
}
