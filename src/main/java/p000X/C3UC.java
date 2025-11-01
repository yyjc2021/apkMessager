package p000X;

import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.ThreadViewAiBotParamsMetadata;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.3UC, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3UC implements InterfaceC90574Ko {
    public EnumC28021Bz A00;
    public HeterogeneousMap A01;

    @Override // p000X.InterfaceC90574Ko
    public boolean isEnabled() {
        EnumC28021Bz enumC28021Bz;
        ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata = (ThreadViewAiBotParamsMetadata) this.A01.A00(ThreadViewAiBotParamsMetadata.A10);
        return ((threadViewAiBotParamsMetadata != null && threadViewAiBotParamsMetadata.A0O) || (enumC28021Bz = this.A00) == EnumC28021Bz.A1b || enumC28021Bz == EnumC28021Bz.A0B || enumC28021Bz == EnumC28021Bz.A25 || enumC28021Bz == EnumC28021Bz.A2C || enumC28021Bz == EnumC28021Bz.A27 || enumC28021Bz == EnumC28021Bz.A28 || enumC28021Bz == EnumC28021Bz.A1K || enumC28021Bz == EnumC28021Bz.A2A || enumC28021Bz == EnumC28021Bz.A29 || enumC28021Bz == EnumC28021Bz.A2D || enumC28021Bz == EnumC28021Bz.A26 || enumC28021Bz == EnumC28021Bz.A2B || enumC28021Bz == EnumC28021Bz.A1Y || enumC28021Bz == EnumC28021Bz.A2H || enumC28021Bz == EnumC28021Bz.A2I || enumC28021Bz == EnumC28021Bz.A1f || enumC28021Bz == EnumC28021Bz.A2d || enumC28021Bz == EnumC28021Bz.A1x) ? false : true;
    }
}
