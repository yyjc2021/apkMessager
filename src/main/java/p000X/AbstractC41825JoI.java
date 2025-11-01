package p000X;

import androidx.fragment.app.Fragment;
import com.meta.metaai.imagine.edit.model.ImagineEditCanvasParams;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.JoI */
/* loaded from: classes8.dex */
public abstract class AbstractC41825JoI {
    public static final C39571IrL A00(Fragment fragment) {
        C39571IrL c39571IrL;
        Fragment fragmentA0c = AbstractC36437HSs.A0c(fragment);
        if (!(fragmentA0c instanceof C39571IrL) || (c39571IrL = (C39571IrL) fragmentA0c) == null) {
            throw AnonymousClass001.A0P("Parent fragment must be EditLauncherFragment");
        }
        return c39571IrL;
    }

    @NeverInline
    public static final C39571IrL A01(ImagineEditCanvasParams imagineEditCanvasParams, InterfaceC44183KsR interfaceC44183KsR, Function0 function0, Function1 function1, Function1 function12) {
        C24750yX.A0G(imagineEditCanvasParams, 0);
        C18Q.A0W(function1, function12, function0);
        C39571IrL c39571IrL = new C39571IrL();
        AbstractC22362AkN.A19(c39571IrL, "fragment_props", imagineEditCanvasParams);
        c39571IrL.A06 = function1;
        c39571IrL.A05 = function12;
        c39571IrL.A04 = function0;
        ((AbstractC39634IsO) c39571IrL).A00 = interfaceC44183KsR;
        return c39571IrL;
    }

    public static ImagineEditCanvasParams A02(Fragment fragment) {
        return (ImagineEditCanvasParams) A00(fragment).A0E.getValue();
    }
}
