package p000X;

import android.os.Bundle;
import com.facebook.stickers.model.Sticker;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class DG7 implements InterfaceC11980Wo {
    public final /* synthetic */ AJu A00;
    public final /* synthetic */ Function1 A01;

    public DG7(AJu aJu, Function1 function1) {
        this.A00 = aJu;
        this.A01 = function1;
    }

    @Override // p000X.InterfaceC11980Wo
    public final void C6n(String str, Bundle bundle) {
        C24750yX.A0G(bundle, 1);
        Sticker sticker = (Sticker) AbstractC08260Ek.A01(Sticker.CREATOR, bundle.getParcelable("result_arg_sent_sticker"), Sticker.class);
        if (sticker != null) {
            this.A00.add(sticker);
            this.A01.invoke(sticker);
        }
    }
}
