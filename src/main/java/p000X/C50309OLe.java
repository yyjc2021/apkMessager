package p000X;

import androidx.room.util.DBUtil__DBUtil_androidKt;
import com.instagram.direct.modularsync.persistence.impl.MDCoreAuthoritativeStoreV1Impl;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.OLe, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C50309OLe extends C0NU implements Function1 {

    /* renamed from: $t */
    public final int f3043$t;
    public int A00;
    public final Object A01;
    public final String A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C50309OLe(MDCoreAuthoritativeStoreV1Impl mDCoreAuthoritativeStoreV1Impl, String str, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(1, interfaceC09350Kg);
        this.f3043$t = i;
        this.A01 = mDCoreAuthoritativeStoreV1Impl;
        this.A02 = str;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(InterfaceC09350Kg interfaceC09350Kg) {
        return new C50309OLe((MDCoreAuthoritativeStoreV1Impl) this.A01, this.A02, interfaceC09350Kg, AbstractC22358AkJ.A1Z(this.f3043$t) ? 1 : 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((C50309OLe) create((InterfaceC09350Kg) obj)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        if (this.f3043$t != 0) {
            C0AY c0ay = C0AY.A02;
            if (this.A00 != 0) {
                C0AX.A01(obj);
                return obj;
            }
            C0AX.A01(obj);
            NOC noc = ((MDCoreAuthoritativeStoreV1Impl) this.A01).A02;
            String str = this.A02;
            this.A00 = 1;
            Object objA01 = DBUtil__DBUtil_androidKt.A01(noc.A0B, this, new C44820L7b(str, 16), true, false);
            return objA01 == c0ay ? c0ay : objA01;
        }
        C0AY c0ay2 = C0AY.A02;
        if (this.A00 != 0) {
            C0AX.A01(obj);
        } else {
            C0AX.A01(obj);
            NOC noc2 = ((MDCoreAuthoritativeStoreV1Impl) this.A01).A02;
            String str2 = this.A02;
            this.A00 = 1;
            obj = DBUtil__DBUtil_androidKt.A01(noc2.A0B, this, new C44820L7b(str2, 14), true, false);
            if (obj == c0ay2) {
                return c0ay2;
            }
        }
        C46115Lqi c46115Lqi = (C46115Lqi) AbstractC12100Xa.A0V((List) obj);
        if (c46115Lqi != null) {
            return c46115Lqi.A01;
        }
        return null;
    }
}
