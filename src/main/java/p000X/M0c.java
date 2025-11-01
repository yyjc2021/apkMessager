package p000X;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.messaging.rtc.incall.activity.InCallActivity;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.resources.p103ui.FbLinearLayout;
import java.util.HashMap;

/* loaded from: classes9.dex */
public final class M0c extends FbLinearLayout {
    public int A00;
    public String A01;

    private final C0X0 A00() {
        B6B b6b;
        C4Z1 c4z1 = ((C176878Pi) AbstractC29061Hl.A04(AbstractC93734aB.A0B(this), AbstractC175878It.A01(this, "RoomLobbyBloksView"), 68446)).A00;
        if (c4z1 == null || (b6b = ((InCallActivity) c4z1).A07) == null) {
            return null;
        }
        return b6b.getChildFragmentManager();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(607109988);
        super.onAttachedToWindow();
        Context context = getContext();
        AbstractC165637oT.A12(context);
        C0X0 c0x0A00 = A00();
        if (c0x0A00 != null && c0x0A00.A0a("room_lobby_view_fragment_tag") == null) {
            MigColorScheme migColorScheme = (MigColorScheme) AbstractC272018e.A07(context, 66204);
            C48198Mvn c48198Mvn = new C48198Mvn();
            c48198Mvn.A03 = migColorScheme;
            c48198Mvn.A0B = true;
            C49946O5f c49946O5f = new C49946O5f(c48198Mvn);
            String str = this.A01;
            if (str == null) {
                throw AnonymousClass001.A0O();
            }
            LGO lgo = new LGO(null, null, null, null, null, "com.bloks.www.rp.roomlobby.entrypoint", null, null, new HashMap(C18O.A0x("link_url", AbstractC10760Rg.A0O(str, '\'', '\''))), AnonymousClass001.A0t(), null, null, null, -1, 0, -1L, -1L, false, false);
            Bundle bundleA0G = C18N.A0G();
            LGO.A04(bundleA0G, lgo);
            N4M.A01(bundleA0G, c49946O5f);
            LDW ldwA00 = AbstractC47010Mad.A00(bundleA0G, 100, false);
            try {
                C0A7 c0a7A0F = ECF.A0F(c0x0A00);
                c0a7A0F.A0T(ldwA00, "room_lobby_view_fragment_tag", this.A00);
                c0a7A0F.A09();
            } catch (IllegalArgumentException e) {
                C18960nH.A0J("RoomLobbyBloksView", "failed to attach fragment", e);
            }
        }
        C0DX.A0C(-1117358586, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-717336419);
        AbstractC165637oT.A12(getContext());
        C0X0 c0x0A00 = A00();
        if (c0x0A00 != null) {
            C0A7 c0a7A0F = ECF.A0F(c0x0A00);
            Fragment fragmentA0a = c0x0A00.A0a("room_lobby_view_fragment_tag");
            if (fragmentA0a != null) {
                c0a7A0F.A0L(fragmentA0a);
            }
            try {
                c0a7A0F.A09();
            } catch (IllegalArgumentException | IllegalStateException e) {
                C18960nH.A0J("RoomLobbyBloksView", "failed to detach fragment", e);
            }
        }
        super.onDetachedFromWindow();
        C0DX.A0C(-1761287465, iA06);
    }
}
