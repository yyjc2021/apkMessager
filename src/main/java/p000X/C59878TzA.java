package p000X;

import com.mapbox.mapboxsdk.constants.MapboxConstants;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.TzA, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59878TzA implements InterfaceC17470kT {

    /* renamed from: $t */
    public final int f3456$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public C59878TzA(Object obj, Object obj2, int i) {
        this.f3456$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0077  */
    @Override // p000X.InterfaceC17470kT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        int i;
        C56376S3v c56376S3v;
        Object obj2;
        List list;
        InterfaceC60050U5k interfaceC60050U5k;
        Object obj3;
        InterfaceC60050U5k interfaceC60050U5k2 = (InterfaceC60050U5k) obj;
        if (this.f3456$t != 0) {
            boolean z = interfaceC60050U5k2 instanceof UBp;
            C56418S5m c56418S5m = (C56418S5m) this.A01;
            if (!z) {
                C4D0 c4d0 = (C4D0) this.A00;
                C57166ShY c57166ShY = c56418S5m.A07;
                if (c57166ShY == null) {
                    boolean z2 = c56418S5m.A0A;
                    Function0 function0 = c56418S5m.A09;
                    c57166ShY = new C57166ShY();
                    c57166ShY.A04 = z2;
                    c57166ShY.A03 = function0;
                    c57166ShY.A00 = new TLL(AbstractC58511TKg.A02, Float.valueOf(0.0f), Float.valueOf(0.01f));
                    c57166ShY.A02 = AnonymousClass001.A0t();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC57407Sml.A00(c56418S5m);
                    c56418S5m.A07 = c57166ShY;
                }
                if (interfaceC60050U5k2 instanceof C58600TYy) {
                    list = c57166ShY.A02;
                    list.add(interfaceC60050U5k2);
                    interfaceC60050U5k = (InterfaceC60050U5k) AbstractC12100Xa.A0X(list);
                    if (!C24750yX.areEqual(c57166ShY.A01, interfaceC60050U5k)) {
                        if (interfaceC60050U5k != null) {
                            C57315SlE c57315SlE = (C57315SlE) c57166ShY.A03.invoke();
                            boolean z3 = interfaceC60050U5k instanceof C58600TYy;
                            float f = z3 ? c57315SlE.A02 : interfaceC60050U5k instanceof C58599TYx ? c57315SlE.A01 : interfaceC60050U5k instanceof C58598TYw ? c57315SlE.A00 : 0.0f;
                            TYM tym = AbstractC57749SuX.A00;
                            AbstractC42681u7.A02(null, null, new C50310OLh(c57166ShY, (z3 || !((interfaceC60050U5k instanceof C58599TYx) || (interfaceC60050U5k instanceof C58598TYw))) ? AbstractC57749SuX.A00 : new TYM(T9I.A01, 45, 0), null, f, 0), c4d0, 3);
                        } else {
                            InterfaceC60050U5k interfaceC60050U5k3 = c57166ShY.A01;
                            TYM tym2 = AbstractC57749SuX.A00;
                            AbstractC56224RyX.A1J(c57166ShY, ((interfaceC60050U5k3 instanceof C58600TYy) || (interfaceC60050U5k3 instanceof C58599TYx) || !(interfaceC60050U5k3 instanceof C58598TYw)) ? AbstractC57749SuX.A00 : new TYM(T9I.A01, MapboxConstants.ANIMATION_DURATION_SHORT, 0), c4d0, 14);
                        }
                        c57166ShY.A01 = interfaceC60050U5k;
                    }
                } else {
                    if (interfaceC60050U5k2 instanceof C58597TYv) {
                        list = c57166ShY.A02;
                        obj3 = ((C58597TYv) interfaceC60050U5k2).A00;
                    } else {
                        if (!(interfaceC60050U5k2 instanceof C58599TYx)) {
                            if (interfaceC60050U5k2 instanceof C58596TYu) {
                                list = c57166ShY.A02;
                                obj3 = ((C58596TYu) interfaceC60050U5k2).A00;
                            } else if (!(interfaceC60050U5k2 instanceof C58598TYw)) {
                                if (interfaceC60050U5k2 instanceof C58595TYt) {
                                    list = c57166ShY.A02;
                                    obj3 = ((C58595TYt) interfaceC60050U5k2).A00;
                                } else if (interfaceC60050U5k2 instanceof C58594TYs) {
                                    list = c57166ShY.A02;
                                    obj3 = ((C58594TYs) interfaceC60050U5k2).A00;
                                }
                            }
                        }
                        list = c57166ShY.A02;
                        list.add(interfaceC60050U5k2);
                        interfaceC60050U5k = (InterfaceC60050U5k) AbstractC12100Xa.A0X(list);
                        if (!C24750yX.areEqual(c57166ShY.A01, interfaceC60050U5k)) {
                        }
                    }
                    list.remove(obj3);
                    interfaceC60050U5k = (InterfaceC60050U5k) AbstractC12100Xa.A0X(list);
                    if (!C24750yX.areEqual(c57166ShY.A01, interfaceC60050U5k)) {
                    }
                }
            } else if (c56418S5m.A0B) {
                C56418S5m.A00((UBp) interfaceC60050U5k2, c56418S5m);
            } else {
                c56418S5m.A03.A06(interfaceC60050U5k2);
            }
        } else {
            if ((interfaceC60050U5k2 instanceof C58600TYy) || (interfaceC60050U5k2 instanceof C58599TYx) || (interfaceC60050U5k2 instanceof TZ0)) {
                ((C56376S3v) this.A00).A06(interfaceC60050U5k2);
            } else {
                if (interfaceC60050U5k2 instanceof C58597TYv) {
                    c56376S3v = (C56376S3v) this.A00;
                    obj2 = ((C58597TYv) interfaceC60050U5k2).A00;
                } else if (interfaceC60050U5k2 instanceof C58596TYu) {
                    c56376S3v = (C56376S3v) this.A00;
                    obj2 = ((C58596TYu) interfaceC60050U5k2).A00;
                } else if (interfaceC60050U5k2 instanceof TZ2) {
                    c56376S3v = (C56376S3v) this.A00;
                    obj2 = ((TZ2) interfaceC60050U5k2).A00;
                } else if (interfaceC60050U5k2 instanceof TZ1) {
                    c56376S3v = (C56376S3v) this.A00;
                    obj2 = ((TZ1) interfaceC60050U5k2).A00;
                }
                c56376S3v.A07(obj2);
            }
            TH5 th5 = (TH5) this.A00;
            Sep sep = (Sep) this.A01;
            Object[] objArr = th5.A01;
            int i2 = th5.A00;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj4 = objArr[i4];
                if (obj4 instanceof C58600TYy) {
                    i = 2;
                } else if (obj4 instanceof C58599TYx) {
                    i = 1;
                } else if (obj4 instanceof TZ0) {
                    i = 4;
                }
                i3 |= i;
            }
            sep.A01.D0D(i3);
        }
        return C0Es.A00;
    }
}
