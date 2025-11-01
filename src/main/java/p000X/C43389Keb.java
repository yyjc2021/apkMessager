package p000X;

import android.os.Build;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Keb */
/* loaded from: classes8.dex */
public final class C43389Keb extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f2553$t;
    public final int A00;
    public final int A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43389Keb(Object obj, Object obj2, Object obj3, int i, int i2, int i3) {
        super(0);
        this.f2553$t = i3;
        this.A04 = obj;
        this.A02 = obj2;
        this.A03 = obj3;
        this.A01 = i;
        this.A00 = i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x001c  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        C2JG c2jg;
        int i;
        int i2;
        if (this.f2553$t != 0) {
            if (Build.VERSION.SDK_INT < 33) {
                InterfaceC44260Kth interfaceC44260Kth = (InterfaceC44260Kth) this.A04;
                if (((KAA) interfaceC44260Kth).A00 != 0) {
                    interfaceC44260Kth.requestPermission();
                } else {
                    Function1 function1 = (Function1) this.A02;
                    ImagineGeneratedMedia imagineGeneratedMedia = (ImagineGeneratedMedia) this.A03;
                    String str = imagineGeneratedMedia.A08;
                    String str2 = imagineGeneratedMedia.A0F;
                    function1.invoke(new KML(imagineGeneratedMedia.A00, imagineGeneratedMedia.A01, str, str2, imagineGeneratedMedia.A0A, imagineGeneratedMedia.A0C, imagineGeneratedMedia.A0D, this.A01, this.A00, false));
                }
            }
            return C0Es.A00;
        }
        Object obj = this.A03;
        if ((obj instanceof D5N) || (obj instanceof D5O)) {
            if (AbstractC165627oS.A1Y((C2JG) this.A02)) {
                return null;
            }
            c2jg = (C2JG) this.A04;
            i = this.A01;
            i2 = 7;
        } else {
            if (!(obj instanceof C144926pc) && !(obj instanceof C144906pa)) {
                throw C18N.A16();
            }
            c2jg = (C2JG) this.A04;
            i = this.A00;
            i2 = 8;
        }
        c2jg.A05(new C22397Akx(i, i2));
        return null;
    }
}
