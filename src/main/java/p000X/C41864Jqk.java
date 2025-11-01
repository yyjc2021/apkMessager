package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* renamed from: X.Jqk, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41864Jqk {
    public static final ImmutableMap A0C;
    public C4AW A00;
    public C4AW A01;
    public C475727j A02;
    public C71P A03;
    public ListenableFuture A04;
    public InterfaceC880948m A05 = null;
    public final C0M4 A06;
    public final C0M4 A07;
    public final C0M4 A08;
    public final C40734JQd A09;
    public final Executor A0A;
    public final C41186Jda A0B;

    static {
        ImmutableMap.Builder builderA0O = C18O.A0O();
        EnumC39902Iwl enumC39902Iwl = EnumC39902Iwl.ANIMATION;
        EnumC39892Iwb enumC39892Iwb = EnumC39892Iwb.A02;
        AbstractC36436HSr.A1S(builderA0O, enumC39892Iwb, enumC39902Iwl);
        AbstractC36436HSr.A1S(builderA0O, EnumC39892Iwb.A05, EnumC39902Iwl.STICKER);
        AbstractC36436HSr.A1S(builderA0O, enumC39892Iwb, EnumC39902Iwl.GIF_STICKER_FROM_GIPHY);
        AbstractC36436HSr.A1S(builderA0O, enumC39892Iwb, EnumC39902Iwl.GIF_FOR_AR_PLATFORM);
        AbstractC36436HSr.A1S(builderA0O, enumC39892Iwb, EnumC39902Iwl.GIF_SUPPORTED_IN_E2EE);
        AbstractC36436HSr.A1S(builderA0O, EnumC39892Iwb.A03, EnumC39902Iwl.AVATAR_STICKER);
        A0C = builderA0O.build();
    }

    public C41864Jqk() {
        Context contextA00 = FbInjector.A00();
        C41186Jda c41186Jda = (C41186Jda) AbstractC272018e.A05(115603);
        Executor executorA17 = ECH.A17();
        this.A0B = c41186Jda;
        this.A0A = executorA17;
        this.A09 = (C40734JQd) AbstractC272018e.A05(115589);
        this.A06 = C271918d.A00(83238);
        this.A08 = AbstractC22352AkD.A0J(contextA00, 99397);
        this.A07 = AbstractC22352AkD.A0J(contextA00, 49548);
    }

    public static void A00(C41864Jqk c41864Jqk) {
        ((C4K3) C273418w.A0D(((C71T) c41864Jqk.A06.get()).A03)).AEE();
        C4AW c4aw = c41864Jqk.A01;
        if (c4aw != null) {
            c4aw.dispose();
            c41864Jqk.A01 = null;
        }
        ListenableFuture listenableFuture = c41864Jqk.A04;
        if (listenableFuture == null || listenableFuture.isCancelled() || c41864Jqk.A04.isDone()) {
            return;
        }
        c41864Jqk.A04.cancel(true);
    }
}
