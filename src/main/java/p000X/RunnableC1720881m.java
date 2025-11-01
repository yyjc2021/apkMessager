package p000X;

import com.facebook.video.common.playerorigin.PlayerOrigin;

/* renamed from: X.81m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC1720881m implements Runnable {
    public static final String __redex_internal_original_name = "ThreadBackgroundVideoHelper$maybePauseVideo$1";
    public final /* synthetic */ String A00;

    public RunnableC1720881m(String str) {
        this.A00 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C167327sI c167327sIA06 = ((C131276Fw) C272118f.A01(66885)).A06(PlayerOrigin.A03, this.A00);
        if (C24750yX.areEqual(c167327sIA06 != null ? c167327sIA06.A18() : null, "Valid")) {
            c167327sIA06.Cgd(EnumC105054wK.A09);
        }
    }
}
