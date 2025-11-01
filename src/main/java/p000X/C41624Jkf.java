package p000X;

import com.google.common.collect.ImmutableMap;

/* renamed from: X.Jkf */
/* loaded from: classes8.dex */
public final class C41624Jkf {
    public C0M4 A00;
    public C0M4 A01;
    public J8Q A02;
    public C40850JVc A03;
    public C6HY A04;
    public C6HV A05;
    public boolean A06;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ImmutableMap A00(C41624Jkf c41624Jkf) {
        boolean z;
        ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
        builder.put("composer_display_mode", c41624Jkf.A04);
        builder.put(AbstractC50862Ofx.A00(4), c41624Jkf.A05);
        J8Q j8q = c41624Jkf.A02;
        J3M j3mA00 = j8q.A00();
        ImmutableMap.Builder builder2 = new ImmutableMap.Builder(4);
        AbstractC37789HxV abstractC37789HxV = (AbstractC37789HxV) ((InterfaceC44639Kzy) j8q.A00.A14.A03());
        if (abstractC37789HxV != null) {
            z = abstractC37789HxV.A05;
        }
        builder2.put("is_camera_open", Boolean.valueOf(z));
        builder2.put("is_composer_visible", Boolean.valueOf(AnonymousClass001.A1N(j8q.A01.A0F ? 1 : 0)));
        EnumC39741IuA enumC39741IuAA1R = j8q.A01.A1R();
        if (enumC39741IuAA1R == null) {
            enumC39741IuAA1R = EnumC39741IuA.A03;
        }
        builder2.put("composer_reveal_state", enumC39741IuAA1R);
        builder2.put("current_canvas_type", j8q.A00.A1G.A04());
        builder2.put("editor_state", KD2.A00(j8q));
        builder2.put("media_picker_selection_state", j3mA00);
        builder.putAll(ECF.A16(builder2, "is_rendering_composition", Boolean.valueOf(j8q.A02.A0R.A0A)));
        return builder.build();
    }

    public static void A01(C41624Jkf c41624Jkf, String str) {
        if (c41624Jkf.A06) {
            return;
        }
        ((C1SJ) c41624Jkf.A00.get()).A0E("montage_composer", "overlay", str, A00(c41624Jkf));
    }
}
