package p000X;

import android.content.Context;
import android.os.Parcelable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.dialog.MenuDialogItem;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.7cr */
/* loaded from: classes4.dex */
public final class C158967cr implements InterfaceC22216Aht {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;

    @Override // p000X.InterfaceC22216Aht
    public MenuDialogItem AK6(Context context, Parcelable parcelable, Message message, String str) {
        C24750yX.A0G(message, 1);
        GSX gsx = new GSX();
        gsx.A02 = FN2.A0x.f1747id;
        gsx.A03 = 2132025752;
        gsx.A04 = ((C83343tv) C273418w.A0D(this.A01)).A0C(message);
        gsx.A06 = "view_video";
        return new MenuDialogItem(gsx);
    }

    @Override // p000X.InterfaceC22216Aht
    public String Ach() {
        return "CLick on Menu Item: Video view fullscreen";
    }

    @Override // p000X.InterfaceC22216Aht
    public FN2 Auk() {
        return FN2.A0x;
    }

    @Override // p000X.InterfaceC22216Aht
    public boolean CEj(Context context, View view, C0X0 c0x0, MenuDialogItem menuDialogItem, Message message, ThreadSummary threadSummary, InterfaceC141096ir interfaceC141096ir, InterfaceC165037nE interfaceC165037nE, MigColorScheme migColorScheme, boolean z) {
        C24750yX.A0J(c0x0, interfaceC165037nE);
        C24750yX.A0G(message, 7);
        ((C34360GJv) C273418w.A0D(this.A02)).A01(FN2.A0x.name());
        C142326lE c142326lEBOM = interfaceC165037nE.BOM(message);
        ((C137946dB) AbstractC29061Hl.A06(this.A00, 49369)).A02(c0x0, new L0J() { // from class: X.4WX
            public static final String __redex_internal_original_name = "FullScreenVideoViewMenuItem$onMenuItemClicked$1";

            @Override // p000X.L0J
            public void Bt5() {
            }

            @Override // p000X.L0J
            public void BxF(Object obj) {
                C138126dU c138126dU;
                if (!(obj instanceof C142326lE) || (c138126dU = ((C142326lE) obj).A02) == null) {
                    return;
                }
                c138126dU.A1c.A05(c138126dU, null);
            }
        }, message.A0V, c142326lEBOM, "play_video_interstitial");
        return true;
    }

    @Override // p000X.InterfaceC22216Aht
    public boolean D8k(Context context, Parcelable parcelable, Message message, ThreadSummary threadSummary, Capabilities capabilities, boolean z) {
        C24750yX.A0G(message, 1);
        if (!z || C82883ss.A00((C82883ss) C273418w.A0D(this.A04), message) != C4DA.VIDEO_CLIP) {
            return false;
        }
        C273418w.A0G(this.A03);
        return true;
    }
}
