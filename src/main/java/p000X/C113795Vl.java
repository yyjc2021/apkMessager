package p000X;

import com.facebook.quicklog.QuickEventImpl;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.5Vl */
/* loaded from: classes4.dex */
public final class C113795Vl extends AbstractC882549g {
    @Override // p000X.AbstractC882549g
    public /* bridge */ /* synthetic */ Object A02() {
        C113805Vm c113805Vm = new C113805Vm();
        c113805Vm.A00 = AbstractC45231yj.A00.get();
        c113805Vm.A05 = AbstractC45231yj.A05.get();
        c113805Vm.A04 = AbstractC45231yj.A04.get();
        c113805Vm.A01 = AbstractC45231yj.A01.get();
        c113805Vm.A02 = AbstractC45231yj.A02.get();
        c113805Vm.A03 = AbstractC45231yj.A03.get();
        c113805Vm.A06 = AbstractC45231yj.A09.get();
        c113805Vm.A0A = AbstractC45231yj.A0D.get();
        c113805Vm.A09 = AbstractC45231yj.A0C.get();
        c113805Vm.A07 = AbstractC45231yj.A0A.get();
        c113805Vm.A08 = AbstractC45231yj.A0B.get();
        return c113805Vm;
    }

    @Override // p000X.C4J1
    public /* bridge */ /* synthetic */ ListenableFuture ANI(QuickEventImpl quickEventImpl, Object obj, Object obj2) {
        C113805Vm c113805Vm = (C113805Vm) obj;
        C113805Vm c113805Vm2 = (C113805Vm) obj2;
        if (c113805Vm != null && c113805Vm2 != null) {
            quickEventImpl.B04().A03("litho_component_applied_state_update_counter", c113805Vm2.A00 - c113805Vm.A00);
            quickEventImpl.B04().A03("litho_component_triggered_sync_state_update_counter", c113805Vm2.A05 - c113805Vm.A05);
            quickEventImpl.B04().A03("litho_component_triggered_async_state_update_counter", c113805Vm2.A04 - c113805Vm.A04);
            quickEventImpl.B04().A03("litho_calculate_layout_counter", c113805Vm2.A01 - c113805Vm.A01);
            quickEventImpl.B04().A03("litho_calculate_layout_on_ui_counter", c113805Vm2.A02 - c113805Vm.A02);
            quickEventImpl.B04().A03("litho_mount_counter", c113805Vm2.A03 - c113805Vm.A03);
            quickEventImpl.B04().A03("litho_section_applied_state_update_counter", c113805Vm2.A06 - c113805Vm.A06);
            quickEventImpl.B04().A03("litho_section_triggered_sync_state_update_counter", c113805Vm2.A0A - c113805Vm.A0A);
            quickEventImpl.B04().A03("litho_section_triggered_async_state_update_counter", c113805Vm2.A09 - c113805Vm.A09);
            quickEventImpl.B04().A03("litho_section_calculate_new_changeset_counter", c113805Vm2.A07 - c113805Vm.A07);
            quickEventImpl.B04().A03("litho_section_calculate_new_changeset_on_ui_counter", c113805Vm2.A08 - c113805Vm.A08);
        }
        return C1FJ.A01;
    }

    @Override // p000X.C4J1
    public String B84() {
        return "litho_stats";
    }

    @Override // p000X.C4J1
    public int B85() {
        return 15;
    }

    @Override // p000X.C4J1
    public Class BEY() {
        return C113805Vm.class;
    }

    @Override // p000X.C4J1
    public boolean BWv(C31081Rc c31081Rc) {
        return true;
    }
}
