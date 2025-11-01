package p000X;

import android.content.Context;
import com.facebook.wearable.datax.LocalChannel;
import com.meta.wearable.warp.core.api.transport.acdc.Device;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function2;

/* renamed from: X.KdR, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43324KdR extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f2514$t;
    public int A00;
    public Object A01;
    public Object A02;
    public final Object A03;
    public final Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43324KdR(C46119Lqo c46119Lqo, Device device, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.f2514$t = 0;
        this.A04 = device;
        this.A03 = c46119Lqo;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        int i;
        switch (this.f2514$t) {
            case 0:
                return new C43324KdR((C46119Lqo) this.A03, (Device) this.A04, interfaceC09350Kg);
            case 1:
                C43324KdR c43324KdR = new C43324KdR((Set) this.A01, interfaceC09350Kg, (C03G) this.A03, (AbstractC30035E5y) this.A04);
                c43324KdR.A02 = obj;
                return c43324KdR;
            case 2:
                obj2 = this.A04;
                obj3 = this.A01;
                obj4 = this.A03;
                obj5 = this.A02;
                i = 2;
                break;
            default:
                obj2 = this.A04;
                obj3 = this.A01;
                obj4 = this.A03;
                obj5 = this.A02;
                i = 3;
                break;
        }
        return new C43324KdR(obj2, obj3, obj4, obj5, interfaceC09350Kg, i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C43324KdR) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0194 A[Catch: all -> 0x01ab, TryCatch #2 {all -> 0x01ab, blocks: (B:68:0x0190, B:70:0x0194, B:72:0x019a, B:74:0x019e, B:75:0x01a1, B:76:0x01a3), top: B:86:0x0190 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x019a A[Catch: all -> 0x01ab, TryCatch #2 {all -> 0x01ab, blocks: (B:68:0x0190, B:70:0x0194, B:72:0x019a, B:74:0x019e, B:75:0x01a1, B:76:0x01a3), top: B:86:0x0190 }] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        C03G c03g;
        Device device;
        C48M c48m;
        C48M c48m2;
        Device device2;
        C40801JTc c40801JTc;
        InterfaceC44543KyP interfaceC44543KyP;
        Object objA00;
        Object objA002 = obj;
        switch (this.f2514$t) {
            case 0:
                C0AY c0ay = C0AY.A02;
                int i = this.A00;
                try {
                    if (i == 0) {
                        C0AX.A01(objA002);
                        device = (Device) this.A04;
                        Device.A05((C46119Lqo) this.A03, device);
                        AtomicBoolean atomicBoolean = device.A0M;
                        boolean z = atomicBoolean.get();
                        if (C18O.A1Y(Device.A00(device), false)) {
                            this.A00 = 1;
                            if (device.A0I(this) == c0ay) {
                                return c0ay;
                            }
                            return C0Es.A00;
                        }
                        if (!z && atomicBoolean.get()) {
                            c48m = device.A0Q;
                            this.A01 = c48m;
                            this.A02 = device;
                            this.A00 = 2;
                            if (c48m.Bej(this) == c0ay) {
                                return c0ay;
                            }
                            this.A01 = c48m;
                            this.A02 = null;
                            this.A00 = 3;
                            Device.A06(device);
                        }
                    } else {
                        if (i == 1) {
                            C0AX.A01(objA002);
                            return C0Es.A00;
                        }
                        if (i == 2) {
                            device = (Device) this.A02;
                            c48m = (C48M) this.A01;
                            C0AX.A01(objA002);
                            try {
                                this.A01 = c48m;
                                this.A02 = null;
                                this.A00 = 3;
                                Device.A06(device);
                            } catch (Throwable th) {
                                th = th;
                                throw th;
                            }
                        } else {
                            if (i != 3) {
                                device2 = (Device) this.A02;
                                c48m2 = (C48M) this.A01;
                                C0AX.A01(objA002);
                                c40801JTc = device2.A04;
                                if (c40801JTc != null) {
                                    c40801JTc.A03 = null;
                                    c40801JTc.A04 = null;
                                }
                                if (c40801JTc != null) {
                                    LocalChannel localChannel = c40801JTc.A02;
                                    if (localChannel != null) {
                                        localChannel.close();
                                    }
                                    c40801JTc.A02 = null;
                                }
                                device2.A04 = null;
                                return C0Es.A00;
                            }
                            c48m = (C48M) this.A01;
                            try {
                                C0AX.A01(objA002);
                            } catch (Throwable th2) {
                                th = th2;
                                throw th;
                            }
                        }
                    }
                    c40801JTc = device2.A04;
                    if (c40801JTc != null) {
                    }
                    if (c40801JTc != null) {
                    }
                    device2.A04 = null;
                    return C0Es.A00;
                } finally {
                    c48m2.DGa(null);
                }
                device2 = (Device) this.A04;
                c48m2 = device2.A0Q;
                this.A01 = c48m2;
                this.A02 = device2;
                this.A00 = 4;
                if (c48m2.Bej(this) == c0ay) {
                    return c0ay;
                }
                break;
            case 1:
                C0AY c0ay2 = C0AY.A02;
                int i2 = this.A00;
                if (i2 == 0) {
                    C0AX.A01(objA002);
                    C4D0 c4d0 = (C4D0) this.A02;
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    for (C1082256e c1082256e : (Set) this.A01) {
                        AbstractC30035E5y abstractC30035E5y = (AbstractC30035E5y) this.A04;
                        abstractC30035E5y.requireContext().getPackageName();
                        Context contextRequireContext = abstractC30035E5y.requireContext();
                        AnonymousClass473 anonymousClass473 = abstractC30035E5y.A00;
                        String strA00 = AbstractC22351AkC.A00(366);
                        AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
                        arrayListA0t.add(AbstractC33121bL.A0D(contextRequireContext, null, anonymousClass473, "fx_android_access_library_internal_settings", strA00, null, C8RU.A01, c4d0, c1082256e));
                    }
                    c03g = (C03G) this.A03;
                    C4BV[] c4bvArr = (C4BV[]) arrayListA0t.toArray(new C4BV[0]);
                    C4BV[] c4bvArr2 = (C4BV[]) Arrays.copyOf(c4bvArr, c4bvArr.length);
                    this.A02 = c03g;
                    this.A00 = 1;
                    objA002 = c4bvArr2.length == 0 ? C17700kr.A00 : new C126945yW(c4bvArr2).A00(this);
                    if (objA002 == c0ay2) {
                        return c0ay2;
                    }
                } else {
                    if (i2 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    c03g = (C03G) this.A02;
                    C0AX.A01(objA002);
                }
                c03g.element = AnonymousClass177.A1T((Iterable) objA002);
                return C0Es.A00;
            case 2:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA002);
                interfaceC44543KyP = ((MVV) this.A04).A04;
                objA00 = AbstractC38221l5.A00(C18N.A18(((C53928Qj7) this.A01).A03));
                break;
            default:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA002);
                interfaceC44543KyP = ((MVV) this.A04).A02;
                objA00 = ((C52312PkR) this.A01).failureReason;
                break;
        }
        AbstractC36680HbT.A00((C36624HaZ) this.A03, new C44871L9k(C24750yX.A07(objA00)), interfaceC44543KyP);
        if (((File) this.A02).exists()) {
            ((File) this.A02).delete();
        }
        return C0Es.A00;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43324KdR(Set set, InterfaceC09350Kg interfaceC09350Kg, C03G c03g, AbstractC30035E5y abstractC30035E5y) {
        super(2, interfaceC09350Kg);
        this.f2514$t = 1;
        this.A01 = set;
        this.A04 = abstractC30035E5y;
        this.A03 = c03g;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43324KdR(Object obj, Object obj2, Object obj3, Object obj4, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f2514$t = i;
        this.A04 = obj;
        this.A01 = obj2;
        this.A03 = obj3;
        this.A02 = obj4;
    }
}
