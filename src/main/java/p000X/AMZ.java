package p000X;

import com.facebook.messaging.integrity.frx.messagepicker.MessagePickerFragment;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public final class AMZ implements InterfaceC22072Af8 {
    public final /* synthetic */ MessagePickerFragment A00;

    public AMZ(MessagePickerFragment messagePickerFragment) {
        this.A00 = messagePickerFragment;
    }

    @Override // p000X.InterfaceC22072Af8
    public void BuD(BTN btn) {
        C205689pL c205689pL = this.A00.A09;
        if (c205689pL != null) {
            String str = ((AbstractC187088rA) ((InterfaceC164647mX) btn.A00)).A08;
            boolean z = btn.A01;
            C24750yX.A0G(str, 0);
            C199899cf c199899cf = c205689pL.A00.A0B;
            ImmutableMap immutableMapM424of = z ? ImmutableMap.m424of((Object) str, (Object) Boolean.valueOf(z)) : RegularImmutableMap.A03;
            C24750yX.A0G(immutableMapM424of, 0);
            c199899cf.A00 = immutableMapM424of;
            Function1 function1 = c199899cf.A01;
            if (function1 != null) {
                function1.invoke(immutableMapM424of);
            }
        }
    }
}
