package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import com.meta.metaai.imagine.edit.data.ImagineEditCanvasRepository;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Kd0 */
/* loaded from: classes8.dex */
public final class C43313Kd0 extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f2504$t;
    public int A00;
    public final Object A01;
    public final Object A02;
    public final String A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43313Kd0(Object obj, Object obj2, String str, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f2504$t = i;
        this.A01 = obj;
        this.A03 = str;
        this.A02 = obj2;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Object obj2;
        String str;
        Object obj3;
        int i;
        switch (this.f2504$t) {
            case 0:
                obj2 = this.A01;
                str = this.A03;
                obj3 = this.A02;
                i = 0;
                break;
            case 1:
                obj2 = this.A01;
                str = this.A03;
                obj3 = this.A02;
                i = 1;
                break;
            default:
                obj3 = this.A02;
                str = this.A03;
                obj2 = this.A01;
                i = 2;
                break;
        }
        return new C43313Kd0(obj2, obj3, str, interfaceC09350Kg, i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C43313Kd0) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        switch (this.f2504$t) {
            case 0:
                C0AY c0ay = C0AY.A02;
                int i = this.A00;
                if (i == 0) {
                    C0AX.A01(obj);
                    Context context = (Context) this.A01;
                    String str = this.A03;
                    long jA08 = AbstractC08010Dg.A01.A08();
                    this.A00 = 1;
                    obj = AbstractC41987JtI.A03(context, str, this, jA08);
                    if (obj == c0ay) {
                        return c0ay;
                    }
                } else if (i != 1) {
                    C0AX.A01(obj);
                    C37453Hqx.A03((C37453Hqx) this.A02, null, (String) obj, "CANVAS_IMAGE");
                    break;
                } else {
                    C0AX.A01(obj);
                }
                Bitmap bitmap = (Bitmap) obj;
                if (bitmap != null) {
                    C37453Hqx c37453Hqx = (C37453Hqx) this.A02;
                    C37453Hqx.A01(bitmap, c37453Hqx);
                    ImagineEditCanvasRepository imagineEditCanvasRepository = c37453Hqx.A03;
                    this.A00 = 2;
                    obj = imagineEditCanvasRepository.A04(bitmap, this);
                    if (obj == c0ay) {
                        return c0ay;
                    }
                    C37453Hqx.A03((C37453Hqx) this.A02, null, (String) obj, "CANVAS_IMAGE");
                }
                break;
            case 1:
                C0AY c0ay2 = C0AY.A02;
                int i2 = this.A00;
                if (i2 == 0) {
                    C0AX.A01(obj);
                    Context context2 = (Context) this.A01;
                    String str2 = this.A03;
                    long jA082 = AbstractC08010Dg.A01.A08();
                    this.A00 = 1;
                    obj = AbstractC41987JtI.A03(context2, str2, this, jA082);
                    if (obj == c0ay2) {
                        return c0ay2;
                    }
                } else {
                    if (i2 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                Bitmap bitmap2 = (Bitmap) obj;
                if (bitmap2 != null) {
                    C37453Hqx.A01(bitmap2, (C37453Hqx) this.A02);
                    break;
                }
                break;
            default:
                int i3 = this.A00;
                if (i3 == 0) {
                    C0AX.A01(obj);
                    JBC jbc = (JBC) this.A02;
                    String str3 = this.A03;
                    NGR ngr = (NGR) this.A01;
                    this.A00 = 1;
                    jbc.A08(ngr, str3);
                    break;
                } else {
                    if (i3 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    break;
                }
        }
        return C0Es.A00;
    }
}
