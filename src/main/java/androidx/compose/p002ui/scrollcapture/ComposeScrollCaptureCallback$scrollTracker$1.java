package androidx.compose.p002ui.scrollcapture;

import com.facebook.privacy.e2ee.KeyPairVersion;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC56224RyX;
import p000X.AbstractC58316T9g;
import p000X.AbstractC58467THl;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C18N;
import p000X.C57251Sjg;
import p000X.C58570TUn;
import p000X.InterfaceC09350Kg;
import p000X.T9h;

@DebugMetadata(m488c = "androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$scrollTracker$1", m489f = "ComposeScrollCaptureCallback.android.kt", i = {0}, m490l = {88}, m491m = "invokeSuspend", n = {"reverseScrolling"}, s = {"Z$0"})
/* loaded from: classes11.dex */
public final class ComposeScrollCaptureCallback$scrollTracker$1 extends C0NU implements Function2 {
    public /* synthetic */ float F$0;
    public boolean Z$0;
    public int label;
    public final /* synthetic */ ComposeScrollCaptureCallback this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposeScrollCaptureCallback$scrollTracker$1(ComposeScrollCaptureCallback composeScrollCaptureCallback, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.this$0 = composeScrollCaptureCallback;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        ComposeScrollCaptureCallback$scrollTracker$1 composeScrollCaptureCallback$scrollTracker$1 = new ComposeScrollCaptureCallback$scrollTracker$1(this.this$0, interfaceC09350Kg);
        composeScrollCaptureCallback$scrollTracker$1.F$0 = C18N.A00(obj);
        return composeScrollCaptureCallback$scrollTracker$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((ComposeScrollCaptureCallback$scrollTracker$1) create(Float.valueOf(C18N.A00(obj)), (InterfaceC09350Kg) obj2)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        boolean z;
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            C0AX.A01(obj);
            float f = this.F$0;
            Function2 function2 = (Function2) AbstractC58467THl.A01(this.this$0.A04.A05, AbstractC58316T9g.A0K);
            if (function2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            z = ((C57251Sjg) this.this$0.A04.A05.A01(T9h.A0c)).A02;
            if (z) {
                f = -f;
            }
            C58570TUn c58570TUn = new C58570TUn((AbstractC56224RyX.A0H(0.0f) << 32) | (AbstractC56224RyX.A0H(f) & KeyPairVersion.UINT32MAX));
            this.Z$0 = z;
            this.label = 1;
            obj = function2.invoke(c58570TUn, this);
            if (obj == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            z = this.Z$0;
            C0AX.A01(obj);
        }
        float fA04 = AbstractC56224RyX.A04(((C58570TUn) obj).A00, KeyPairVersion.UINT32MAX);
        if (z) {
            fA04 = -fA04;
        }
        return new Float(fA04);
    }
}
