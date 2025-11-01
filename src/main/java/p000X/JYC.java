package p000X;

import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import com.meta.compose.material3.bottomsheet.AnchoredDraggableState;
import com.meta.compose.material3.bottomsheet.SheetState$animateTo$2;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JYC {
    public U7F A00;
    public L0C A01;
    public L0C A02;
    public AnchoredDraggableState A03;
    public final boolean A04;
    public final boolean A05;

    public JYC(EnumC39778Iul enumC39778Iul, Function0 function0, Function0 function02, Function1 function1, boolean z, boolean z2) {
        AbstractC93764aE.A0k(2, function0, function02, enumC39778Iul);
        C24750yX.A0G(function1, 5);
        this.A04 = z;
        this.A05 = z2;
        if (z && enumC39778Iul == EnumC39778Iul.A04) {
            throw AnonymousClass001.A0L("The initial value must not be set to PartiallyExpanded if skipPartiallyExpanded is set to true.");
        }
        if (z2 && enumC39778Iul == EnumC39778Iul.A03) {
            throw AnonymousClass001.A0L("The initial value must not be set to Hidden if skipHiddenState is set to true.");
        }
        this.A00 = T8J.A00;
        C36872Heh c36872Heh = new C36872Heh(function0, 42);
        C50368OOe c50368OOe = new C50368OOe(this, 42);
        AnchoredDraggableState anchoredDraggableState = new AnchoredDraggableState();
        anchoredDraggableState.A0E = c36872Heh;
        anchoredDraggableState.A0C = function02;
        anchoredDraggableState.A0B = c50368OOe;
        anchoredDraggableState.A0D = function1;
        anchoredDraggableState.A0A = new C40753JQy();
        anchoredDraggableState.A00 = new K2D(anchoredDraggableState);
        anchoredDraggableState.A04 = AbstractC36440HSv.A0I(enumC39778Iul);
        anchoredDraggableState.A08 = new S5R(null, new C50368OOe(anchoredDraggableState, 39));
        anchoredDraggableState.A06 = new S5R(null, new C50368OOe(anchoredDraggableState, 37));
        anchoredDraggableState.A02 = new ParcelableSnapshotMutableFloatState(Float.NaN);
        anchoredDraggableState.A07 = new S5R(AbstractC57375SmF.A00(), new C50368OOe(anchoredDraggableState, 38));
        anchoredDraggableState.A01 = new ParcelableSnapshotMutableFloatState(0.0f);
        anchoredDraggableState.A05 = AbstractC36440HSv.A0I(null);
        C08540Fu c08540FuA0E = C05A.A0E();
        C24750yX.A0G(c08540FuA0E, 1);
        JBB jbb = new JBB();
        jbb.A00 = c08540FuA0E;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        anchoredDraggableState.A03 = AbstractC36440HSv.A0I(jbb);
        anchoredDraggableState.A09 = new JP3(anchoredDraggableState);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = anchoredDraggableState;
        TYL tyl = new TYL();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = tyl;
        TYL tyl2 = new TYL();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = tyl2;
    }

    public final Object A00(InterfaceC09350Kg interfaceC09350Kg) {
        if (this.A05) {
            throw AnonymousClass001.A0P("Attempted to animate to hidden when skipHiddenState was enabled. Set skipHiddenState to false to use this function.");
        }
        EnumC39778Iul enumC39778Iul = EnumC39778Iul.A03;
        L0C l0c = this.A01;
        AnchoredDraggableState anchoredDraggableState = this.A03;
        Object objA06 = anchoredDraggableState.A06(EnumC39729Ity.A02, enumC39778Iul, interfaceC09350Kg, new SheetState$animateTo$2(l0c, this, null, anchoredDraggableState.A01.Ap9()));
        return objA06 != C0AY.A02 ? C0Es.A00 : objA06;
    }

    @NeverInline
    public final boolean A01() {
        JBB jbbA01 = AnchoredDraggableState.A01(this.A03);
        return jbbA01.A00.containsKey(EnumC39778Iul.A04);
    }
}
