package p000X;

import com.facebook.messaging.encryptedbackups.blockstore.setup.BlockStoreSetupManager;
import com.facebook.messaging.encryptedbackups.passkey.vdapi.EbPasskeyRestoreApi;
import com.facebook.messaging.reels.dal.MsysUnreadReelsLoader;
import com.facebook.messaging.threadview.plugins.floatingpill.aiactionsuggestions.AiActionSuggestionsManager;
import com.facebook.rtc.screenshare.casttofriends.StartCastCallUseCase;
import com.instagram.direct.modularsync.orchestrator.MDCoreResnapshotHandler;

/* renamed from: X.Dkq */
/* loaded from: classes6.dex */
public final class C29000Dkq extends C0M7 {

    /* renamed from: $t */
    public final int f1420$t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public Object A06;
    public final Object A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29000Dkq(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(interfaceC09350Kg);
        this.f1420$t = i;
        this.A07 = obj;
    }

    public static boolean A00(int i, Object obj) {
        return (obj instanceof C29000Dkq) && ((C29000Dkq) obj).f1420$t == i;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        int i = this.f1420$t;
        this.A06 = obj;
        this.A00 |= Integer.MIN_VALUE;
        switch (i) {
            case 0:
                return ((BlockStoreSetupManager) this.A07).A03(null, null, this, null);
            case 1:
                return ((EbPasskeyRestoreApi) this.A07).A06(null, null, null, this);
            case 2:
                return C105304x1.A00(null, (C105304x1) this.A07, this);
            case 3:
                return MsysUnreadReelsLoader.A00(null, (MsysUnreadReelsLoader) this.A07, this, 0);
            case 4:
                Object objA01 = ((AiActionSuggestionsManager) this.A07).A01(null, null, null, this);
                return objA01 == C0AY.A02 ? objA01 : new C0AW(objA01);
            case 5:
                return StartCastCallUseCase.A00(null, null, null, (StartCastCallUseCase) this.A07, null, this);
            case 6:
                return ((C28965Djj) this.A07).emit(null, this);
            case 7:
                return MDCoreResnapshotHandler.A00((MDCoreResnapshotHandler) this.A07, null, this, null);
            default:
                return NOC.A03((NOC) this.A07, this, null, null, null, null, null);
        }
    }
}
