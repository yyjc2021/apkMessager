package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.HVf */
/* loaded from: classes8.dex */
public abstract class AbstractC36487HVf {
    public static final void A00(C41681s6 c41681s6, C41744Jmp c41744Jmp, String str, String str2, String str3, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function0 function05, Function0 function06, Function0 function07, float f, int i, int i2, int i3, boolean z) {
        C24750yX.A0G(c41681s6, 0);
        AbstractC93764aE.A0j(1, c41744Jmp, function0, function02);
        InterfaceC89364Et interfaceC89364Et = c41744Jmp.A00.A00;
        if (interfaceC89364Et == null || interfaceC89364Et.B19() == null) {
            C18960nH.A0F("FeedbackContextualMenuHelper", "Can't find anchor handle view");
        } else {
            JHT.A00(c41681s6, c41744Jmp, function07, new HKJ(function02, function03, function05, function0, function04, function06, str2, str3, str, 1), f, i, i2, i3, z);
        }
    }

    public static final void A01(C41681s6 c41681s6, C41744Jmp c41744Jmp, Function0 function0, Function0 function02, Function0 function03, Function0 function04, int i, int i2, int i3) {
        A00(c41681s6, c41744Jmp, null, null, null, function0, function02, function03, null, null, null, function04, 0.0f, i, i2, i3, false);
    }
}
