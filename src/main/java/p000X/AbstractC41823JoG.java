package p000X;

import androidx.fragment.app.Fragment;
import com.meta.metaai.imagine.creation.model.ImagineCanvasParams;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.JoG, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41823JoG {
    public static C41789Jna A00(Fragment fragment) {
        return (C41789Jna) A01(fragment).A09.getValue();
    }

    public static final C39570IrK A01(Fragment fragment) {
        C39570IrK c39570IrK;
        Fragment fragmentA0c = AbstractC36437HSs.A0c(fragment);
        if (!(fragmentA0c instanceof C39570IrK) || (c39570IrK = (C39570IrK) fragmentA0c) == null) {
            throw AnonymousClass001.A0P("Parent fragment must be CanvasLauncherFragment");
        }
        return c39570IrK;
    }

    public static final C39570IrK A02(ImagineCanvasParams imagineCanvasParams, InterfaceC44183KsR interfaceC44183KsR, Function0 function0, Function0 function02, Function1 function1, Function1 function12) {
        C24750yX.A0G(imagineCanvasParams, 0);
        C18Q.A0W(function1, function12, function0);
        C39570IrK c39570IrK = new C39570IrK();
        AbstractC22362AkN.A19(c39570IrK, "fragment_props", imagineCanvasParams);
        c39570IrK.A04 = function1;
        c39570IrK.A03 = function12;
        c39570IrK.A02 = function0;
        c39570IrK.A01 = function02;
        ((AbstractC39634IsO) c39570IrK).A00 = interfaceC44183KsR;
        return c39570IrK;
    }
}
