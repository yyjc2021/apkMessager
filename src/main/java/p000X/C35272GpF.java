package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.GpF, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35272GpF implements HQB {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C41681s6 A01;
    public final /* synthetic */ C31775EtA A02;
    public final /* synthetic */ C34025G0s A03;
    public final /* synthetic */ C8JM A04;
    public final /* synthetic */ C185128nE A05;

    public C35272GpF(FbUserSession fbUserSession, C41681s6 c41681s6, C31775EtA c31775EtA, C34025G0s c34025G0s, C8JM c8jm, C185128nE c185128nE) {
        this.A05 = c185128nE;
        this.A00 = fbUserSession;
        this.A02 = c31775EtA;
        this.A03 = c34025G0s;
        this.A04 = c8jm;
        this.A01 = c41681s6;
    }

    @Override // p000X.HQB
    public void BwA() {
        C41681s6 c41681s6 = this.A01;
        if (c41681s6.A02 != null) {
            c41681s6.A0S(AbstractC165627oS.A0W(false, 0), "updateState:FirstActiveJoinerLobbyLayout.updateInvitedListExpanded");
        }
    }

    @Override // p000X.HQB
    public void C43() {
        C41681s6 c41681s6 = this.A01;
        if (c41681s6.A02 != null) {
            c41681s6.A0S(AbstractC22360AkL.A0S(true), "updateState:FirstActiveJoinerLobbyLayout.updateInvitedListExpanded");
        }
    }

    @Override // p000X.HQB
    public void Cd7(String str) {
        C185128nE c185128nE = this.A05;
        HashSet hashSetA0x = AnonymousClass001.A0x();
        FOS fos = FOS.A08;
        FOQ foq = FOQ.A01;
        String strBBC = this.A02.A02.BBC();
        EnumC32517FNt enumC32517FNt = EnumC32517FNt.EMPTY_LOBBY;
        Set setUnmodifiableSet = Collections.unmodifiableSet(AbstractC93764aE.A0e("creationVersion", hashSetA0x, hashSetA0x));
        C56332fO c56332fOA0I = ECF.A0I(C18O.A0A(AbstractC187008qz.A01(), "room_call_tap"), 202);
        if (C0JZ.A00(c56332fOA0I)) {
            C9BV c9bv = new C9BV();
            String strA00 = C185128nE.A01(c185128nE).A00();
            if (strA00 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c9bv.A07("tray_session_id", C185128nE.A02(c9bv, c185128nE, strA00));
            c56332fOA0I.A08(fos, "button_type");
            c56332fOA0I.A09(c9bv, "session_ids");
            c56332fOA0I.A08(null, Property.SYMBOL_Z_ORDER_SOURCE);
            if (!setUnmodifiableSet.contains("creationVersion")) {
                if (AbstractC32590FQo.A00 == null) {
                    if (AbstractC32590FQo.A00 == null) {
                        AbstractC32590FQo.A00 = EnumC32517FNt.SINGLE_STEP;
                    }
                }
                enumC32517FNt = AbstractC32590FQo.A00;
            }
            c56332fOA0I.A08(enumC32517FNt, "creation_version");
            c56332fOA0I.A08(foq, "sheet_type");
            c56332fOA0I.A0B("target_thread_size", null);
            c56332fOA0I.A08(EnumC32506FNa.MESSENGER, "surface");
            if (strBBC != null) {
                c56332fOA0I.A0C("room_url", strBBC);
            }
            c56332fOA0I.Beo();
        }
        this.A03.A00.Csu(str);
    }
}
