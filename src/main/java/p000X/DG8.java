package p000X;

import android.os.Bundle;
import com.facebook.stickers.model.Sticker;
import com.facebook.xapp.messaging.generatedsticker.event.GeneratedStickerSendEvent;

/* loaded from: classes6.dex */
public final class DG8 implements InterfaceC11980Wo {

    /* renamed from: $t */
    public final int f1206$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public DG8(int i, Object obj, Object obj2, Object obj3) {
        this.f1206$t = i;
        this.A00 = obj2;
        this.A02 = obj3;
        this.A01 = obj;
    }

    @Override // p000X.InterfaceC11980Wo
    public final void C6n(String str, Bundle bundle) {
        if (this.f1206$t == 0) {
            C24750yX.A0G(bundle, 1);
            Sticker sticker = (Sticker) AbstractC08260Ek.A01(Sticker.CREATOR, bundle.getParcelable("result_arg_sent_sticker"), Sticker.class);
            if (sticker != null) {
                ((AJu) this.A02).add(sticker);
                ((C39588Ire) this.A01).A03.invoke();
                ((C4H5) this.A00).ARf(new GeneratedStickerSendEvent(sticker));
                return;
            }
            return;
        }
        C24750yX.A0G(bundle, 1);
        String string = bundle.getString("action");
        if (!C24750yX.areEqual(string, "continue")) {
            if (C24750yX.areEqual(string, "cancel")) {
                ((C2JG) this.A00).A02();
                return;
            }
            return;
        }
        ((C2JG) this.A00).A02();
        C18N.A1I(C18P.A0W().edit(), AbstractC103204s7.A0S, true);
        C24913BnS c24913BnS = (C24913BnS) this.A02;
        AbstractC165607oQ.A1O(AbstractC22353AkE.A0R(this.A01));
        C80113nm c80113nm = c24913BnS.A01;
        ((InterfaceC22289Aj9) AbstractC29061Hl.A06(c80113nm.A00(), 68165)).DAQ(10);
        c80113nm.A00.invoke(D27.A00);
    }
}
