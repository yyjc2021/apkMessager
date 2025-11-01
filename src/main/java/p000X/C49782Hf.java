package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.View;
import com.facebook.litho.ComponentsSystrace;

/* renamed from: X.2Hf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C49782Hf extends AbstractC63602uL implements C4E5 {
    public boolean A00;
    public boolean A01;
    public boolean A02;
    public final int A03;
    public final C4E5 A04;
    public final AbstractC63052tF A05;
    public final String A06;
    public static final InterfaceC89214Ea A08 = new InterfaceC89214Ea() { // from class: X.2Hg
        @Override // p000X.InterfaceC89214Ea
        public /* bridge */ /* synthetic */ Object ABW(Context context, Object obj, Object obj2, Object obj3) {
            AbstractC63602uL abstractC63602uL = (AbstractC63602uL) obj2;
            C24750yX.A0G(obj, 1);
            C24750yX.A0G(abstractC63602uL, 2);
            C1GB c1gb = abstractC63602uL.A03;
            if (c1gb == null) {
                C24750yX.A0K(c1gb, "null cannot be cast to non-null type com.facebook.litho.SpecGeneratedComponent");
                throw C0RU.createAndThrow();
            }
            AbstractC63432tz abstractC63432tz = (AbstractC63432tz) c1gb;
            C41681s6 c41681s6 = abstractC63602uL.A04;
            InterfaceC49842Hl interfaceC49842HlA01 = C49902Hr.A08.A01(obj3);
            if (c41681s6 != null) {
                c41681s6.A09 = "mount";
            }
            boolean zBc3 = ComponentsSystrace.A00.Bc3();
            if (zBc3) {
                C18P.A15(abstractC63432tz, "onMount: ");
            }
            try {
                try {
                    abstractC63432tz.A0t(c41681s6, interfaceC49842HlA01, obj);
                } catch (Exception e) {
                    if (c41681s6 == null) {
                        throw e;
                    }
                    C82753sd.A03(c41681s6, e);
                }
                if (c41681s6 != null) {
                    c41681s6.A09 = null;
                }
                if (!zBc3) {
                    return null;
                }
                ComponentsSystrace.A00();
                return null;
            } finally {
            }
        }

        @Override // p000X.C4H0
        public /* synthetic */ Object ABe(InterfaceC89194Dx interfaceC89194Dx, Object obj, Object obj2, Object obj3) {
            return AbstractC50392Jv.A00(interfaceC89194Dx, this, obj, obj2, obj3);
        }

        @Override // p000X.C4H0
        public /* synthetic */ String Ajd() {
            return C29Z.A00(getClass());
        }

        @Override // p000X.C4H0
        public /* synthetic */ InterfaceC90814Lr Aux() {
            return C2GW.A00(this);
        }

        /* JADX WARN: Removed duplicated region for block: B:32:0x0063  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x006a  */
        /* JADX WARN: Removed duplicated region for block: B:55:0x00a0  */
        @Override // p000X.C4H0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ boolean D95(Object obj, Object obj2, Object obj3, Object obj4) {
            C49782Hf c49782Hf = (C49782Hf) obj;
            C49782Hf c49782Hf2 = (C49782Hf) obj2;
            boolean zShouldComponentUpdate = false;
            C24750yX.A0G(c49782Hf, 0);
            C24750yX.A0G(c49782Hf2, 1);
            C1GB c1gb = ((AbstractC63602uL) c49782Hf2).A03;
            if (!(c1gb instanceof C49752Hb)) {
                if (c49782Hf.A01 && c49782Hf.A02) {
                    return c49782Hf.A00;
                }
                C49902Hr c49902HrA00 = (obj3 == null || !(obj3 instanceof C49902Hr)) ? C49912Hs.A00(obj3) : (C49902Hr) obj3;
                C49902Hr c49902HrA002 = (obj4 == null || !(obj4 instanceof C49902Hr)) ? C49912Hs.A00(obj4) : (C49902Hr) obj4;
                C41681s6 c41681s6 = ((AbstractC63602uL) c49782Hf2).A04;
                int i = c49902HrA002.A02;
                C41681s6 c41681s62 = ((AbstractC63602uL) c49782Hf).A04;
                boolean z = i == c49902HrA00.A00;
                C49902Hr c49902Hr = (C49902Hr) obj4;
                C49902Hr c49902Hr2 = (C49902Hr) obj3;
                int i2 = c49782Hf2.A03;
                C1GB c1gb2 = ((AbstractC63602uL) c49782Hf).A03;
                zShouldComponentUpdate = true;
                if ((c1gb instanceof AbstractC63432tz) && ((AbstractC63432tz) c1gb).A0f()) {
                    if (c49902Hr == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    if (c49902Hr2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    if (c49902Hr.A03 == c49902Hr2.A03 && c49902Hr.A01 == c49902Hr2.A01) {
                    }
                    if (c49782Hf.A01) {
                    }
                } else if (z) {
                    if (i2 == 1) {
                        zShouldComponentUpdate = false;
                    } else if (i2 != 2) {
                    }
                    if (c49782Hf.A01) {
                        c49782Hf.A00 = zShouldComponentUpdate;
                        c49782Hf.A02 = true;
                        return zShouldComponentUpdate;
                    }
                } else {
                    boolean zBc3 = ComponentsSystrace.A00.Bc3();
                    if (zBc3) {
                        try {
                            try {
                                ComponentsSystrace.A01("MountState.shouldUpdate");
                            } catch (Exception e) {
                                if (c41681s6 != null) {
                                    C82753sd.A03(c41681s6, e);
                                }
                            }
                        } finally {
                            if (zBc3) {
                                ComponentsSystrace.A00();
                            }
                        }
                    }
                    zShouldComponentUpdate = c1gb2.shouldComponentUpdate(c41681s62, c1gb2, c41681s6, c1gb);
                    if (c49782Hf.A01 && !c49782Hf.A02) {
                        c49782Hf.A00 = zShouldComponentUpdate;
                        c49782Hf.A02 = true;
                        return zShouldComponentUpdate;
                    }
                }
            }
            return zShouldComponentUpdate;
        }

        @Override // p000X.C4H0
        public /* synthetic */ void DGK(InterfaceC89194Dx interfaceC89194Dx, Object obj, Object obj2, Object obj3, Object obj4) {
            C24750yX.A0G(interfaceC89194Dx, 1);
            DGL(obj, obj2, obj3, obj4);
        }

        @Override // p000X.InterfaceC89214Ea
        public /* bridge */ /* synthetic */ void DGL(Object obj, Object obj2, Object obj3, Object obj4) {
            AbstractC63602uL abstractC63602uL = (AbstractC63602uL) obj2;
            C24750yX.A0G(obj, 1);
            C24750yX.A0G(abstractC63602uL, 2);
            C1GB c1gb = abstractC63602uL.A03;
            if (c1gb == null) {
                C24750yX.A0K(c1gb, "null cannot be cast to non-null type com.facebook.litho.SpecGeneratedComponent");
                throw C0RU.createAndThrow();
            }
            AbstractC63432tz abstractC63432tz = (AbstractC63432tz) c1gb;
            C41681s6 c41681s6 = abstractC63602uL.A04;
            InterfaceC49842Hl interfaceC49842HlA01 = C49902Hr.A08.A01(obj3);
            if (ComponentsSystrace.A00.Bc3()) {
                C18P.A15(abstractC63432tz, "onUnmount: ");
            }
            try {
                try {
                    abstractC63432tz.A0v(c41681s6, interfaceC49842HlA01, obj);
                } catch (Exception e) {
                    if (c41681s6 != null) {
                        C82753sd.A03(c41681s6, e);
                    }
                }
            } finally {
                ComponentsSystrace.A00();
            }
        }
    };
    public static final InterfaceC89214Ea A07 = new InterfaceC89214Ea() { // from class: X.2Hh
        /* JADX WARN: Removed duplicated region for block: B:12:0x002e  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0034  */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0038  */
        @Override // p000X.InterfaceC89214Ea
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object ABW(Context context, Object obj, Object obj2, Object obj3) {
            C1GB c1gb;
            AbstractC63602uL abstractC63602uL = (AbstractC63602uL) obj2;
            C24750yX.A0G(obj, 1);
            C24750yX.A0G(abstractC63602uL, 2);
            if (obj instanceof Drawable) {
                Drawable drawable = (Drawable) obj;
                if (drawable.getCallback() instanceof View) {
                    View view = (View) drawable.getCallback();
                    if (view == null) {
                        C24750yX.A08();
                    } else {
                        C2K8.A00(drawable, view, abstractC63602uL.A00);
                        c1gb = abstractC63602uL.A03;
                        if (c1gb != null) {
                        }
                    }
                } else {
                    c1gb = abstractC63602uL.A03;
                    if (c1gb != null) {
                        C24750yX.A0K(c1gb, "null cannot be cast to non-null type com.facebook.litho.SpecGeneratedComponent");
                    } else {
                        AbstractC63432tz abstractC63432tz = (AbstractC63432tz) c1gb;
                        C41681s6 c41681s6 = abstractC63602uL.A04;
                        InterfaceC49842Hl interfaceC49842HlA01 = C49902Hr.A08.A01(obj3);
                        if (c41681s6 != null) {
                            c41681s6.A09 = "bind";
                        }
                        boolean zBc3 = ComponentsSystrace.A00.Bc3();
                        if (zBc3) {
                            C18P.A15(abstractC63432tz, "onBind: ");
                        }
                        try {
                            try {
                                abstractC63432tz.A0s(c41681s6, interfaceC49842HlA01, obj);
                            } catch (Exception e) {
                                if (c41681s6 == null) {
                                    throw e;
                                }
                                C82753sd.A03(c41681s6, e);
                            }
                            if (c41681s6 != null) {
                                c41681s6.A09 = null;
                            }
                            if (!zBc3) {
                                return null;
                            }
                            ComponentsSystrace.A00();
                            return null;
                        } finally {
                        }
                    }
                }
            }
            throw C0RU.createAndThrow();
        }

        @Override // p000X.C4H0
        public /* synthetic */ Object ABe(InterfaceC89194Dx interfaceC89194Dx, Object obj, Object obj2, Object obj3) {
            return AbstractC50392Jv.A00(interfaceC89194Dx, this, obj, obj2, obj3);
        }

        @Override // p000X.C4H0
        public /* synthetic */ String Ajd() {
            return C29Z.A00(getClass());
        }

        @Override // p000X.C4H0
        public /* synthetic */ InterfaceC90814Lr Aux() {
            return C2GW.A00(this);
        }

        @Override // p000X.C4H0
        public /* bridge */ /* synthetic */ boolean D95(Object obj, Object obj2, Object obj3, Object obj4) {
            return true;
        }

        @Override // p000X.C4H0
        public /* synthetic */ void DGK(InterfaceC89194Dx interfaceC89194Dx, Object obj, Object obj2, Object obj3, Object obj4) {
            C24750yX.A0G(interfaceC89194Dx, 1);
            DGL(obj, obj2, obj3, obj4);
        }

        @Override // p000X.InterfaceC89214Ea
        public /* bridge */ /* synthetic */ void DGL(Object obj, Object obj2, Object obj3, Object obj4) {
            AbstractC63602uL abstractC63602uL = (AbstractC63602uL) obj2;
            C24750yX.A0G(obj, 1);
            C24750yX.A0G(abstractC63602uL, 2);
            C1GB c1gb = abstractC63602uL.A03;
            if (c1gb == null) {
                C24750yX.A0K(c1gb, "null cannot be cast to non-null type com.facebook.litho.SpecGeneratedComponent");
                throw C0RU.createAndThrow();
            }
            AbstractC63432tz abstractC63432tz = (AbstractC63432tz) c1gb;
            C41681s6 c41681s6 = abstractC63602uL.A04;
            InterfaceC49842Hl interfaceC49842HlA01 = C49902Hr.A08.A01(obj3);
            if (ComponentsSystrace.A00.Bc3()) {
                C18P.A15(abstractC63432tz, "onUnbind: ");
            }
            try {
                try {
                    abstractC63432tz.A0u(c41681s6, interfaceC49842HlA01, obj);
                } catch (Exception e) {
                    if (c41681s6 != null) {
                        C82753sd.A03(c41681s6, e);
                    }
                }
            } finally {
                ComponentsSystrace.A00();
            }
        }
    };

    public C49782Hf(SparseArray sparseArray, C1GB c1gb, C41681s6 c41681s6, C42051so c42051so, int i, int i2, int i3, long j) {
        super(sparseArray, c1gb, c41681s6, c42051so, c1gb.getMountType() == EnumC472725y.DRAWABLE ? C0RG.A00 : C0RG.A01, i, i2, j);
        this.A03 = i3;
        A0I(new C49452Fw[]{new C49452Fw(A08, this)}[0]);
        A0H(new C49452Fw(A07, this));
        this.A05 = c1gb instanceof AbstractC63432tz ? ((AbstractC63432tz) c1gb).B6b() : C1G9.A00;
        String simpleName = c1gb.getSimpleName();
        C24750yX.A0C(simpleName);
        this.A06 = simpleName;
        this.A04 = this;
    }

    @Override // p000X.AbstractC89014Dc
    public String A09() {
        return this.A06;
    }

    @Override // p000X.AbstractC89014Dc
    public void A0A() {
        this.A01 = false;
        this.A02 = false;
    }

    @Override // p000X.AbstractC89014Dc
    public void A0B() {
        this.A01 = true;
    }

    @Override // p000X.AbstractC89014Dc
    public C4E5 A0N() {
        return this.A04;
    }

    @Override // p000X.C4E5
    public /* synthetic */ boolean ADZ() {
        return false;
    }

    @Override // p000X.C4E5
    public Object AJp(Context context) {
        C24750yX.A0G(context, 0);
        Object objCreateMountContent = ((AbstractC63602uL) this).A03.createMountContent(context);
        C24750yX.A0C(objCreateMountContent);
        return objCreateMountContent;
    }

    @Override // p000X.C4E5
    public Object B6a() {
        return ((AbstractC63602uL) this).A03.getClass();
    }

    @Override // p000X.C4E5
    public AbstractC63052tF B6b() {
        return this.A05;
    }

    @Override // p000X.C4E5
    public C2K3 Byd(int i) {
        C2K3 c2k3Byd = null;
        try {
            C1GB c1gb = ((AbstractC63602uL) this).A03;
            if (c1gb instanceof AbstractC63432tz) {
                c2k3Byd = ((AbstractC63432tz) c1gb).Byd(i);
                return c2k3Byd;
            }
        } catch (Exception e) {
            C41681s6 c41681s6 = ((AbstractC63602uL) this).A04;
            if (c41681s6 != null) {
                C82753sd.A03(c41681s6, e);
            }
        }
        return c2k3Byd;
    }

    @Override // p000X.C4E5
    public int Chd() {
        C1GB c1gb = ((AbstractC63602uL) this).A03;
        if (c1gb instanceof AbstractC63432tz) {
            return ((AbstractC63432tz) c1gb).Chd();
        }
        return 3;
    }
}
