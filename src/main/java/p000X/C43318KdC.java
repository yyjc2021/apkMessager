package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import com.meta.metaai.imagine.model.MediaEditParams;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* renamed from: X.KdC, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43318KdC extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f2508$t;
    public int A00;
    public int A01;
    public Object A02;
    public Object A03;
    public final int A04;
    public final Object A05;
    public final Object A06;
    public final Object A07;
    public final String A08;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43318KdC(Object obj, Object obj2, Object obj3, String str, InterfaceC09350Kg interfaceC09350Kg, int i, int i2) {
        super(2, interfaceC09350Kg);
        this.f2508$t = i2;
        this.A04 = i;
        this.A06 = obj;
        this.A05 = obj2;
        this.A07 = obj3;
        this.A08 = str;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        int i = this.f2508$t;
        C43318KdC c43318KdC = new C43318KdC(this.A06, this.A05, this.A07, this.A08, interfaceC09350Kg, this.A04, AbstractC22358AkJ.A1Z(i) ? 1 : 0);
        c43318KdC.A02 = obj;
        return c43318KdC;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C43318KdC) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0188  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x00c3 -> B:6:0x001c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0185 -> B:24:0x00e0). Please report as a decompilation issue!!! */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C4D0 c4d0;
        int i;
        C4D0 c4d02;
        int i2;
        Object objA03 = obj;
        int i3 = this.f2508$t;
        C0AY c0ay = C0AY.A02;
        int i4 = this.A01;
        if (i3 != 0) {
            if (i4 != 0) {
                i2 = this.A00;
                String strA0w = (String) this.A03;
                c4d02 = (C4D0) this.A02;
                C0AX.A01(objA03);
                Bitmap bitmap = (Bitmap) objA03;
                if (bitmap != null && bitmap.getHeight() != 0) {
                    C03R c03rA0y = C18O.A0y(Integer.valueOf(bitmap.getWidth()), bitmap.getHeight());
                    String str = this.A08;
                    EnumC39826IvX enumC39826IvX = EnumC39826IvX.A04;
                    EnumC40013Iyc enumC40013Iyc = EnumC40013Iyc.A02;
                    C37451Hqs c37451Hqs = (C37451Hqs) this.A07;
                    MediaEditParams mediaEditParams = c37451Hqs.A05.A04;
                    c37451Hqs.A04.A0D(new C41762Jn7(null, new ImagineGeneratedMedia(enumC39826IvX, enumC40013Iyc, null, null, null, null, strA0w, "", str, null, null, null, null, null, null, null, null, mediaEditParams == null ? mediaEditParams.A09 : null, AnonymousClass001.A0t(), c03rA0y, false, false), null, str, AnonymousClass001.A1N(i2), false), AbstractC22352AkD.A0k(i2));
                    c37451Hqs.A07.put(strA0w, AbstractC22356AkH.A11(new C43325KdS(bitmap, c37451Hqs, strA0w, null, i2, 4), c4d02));
                }
                i2++;
                if (i2 < this.A04) {
                    strA0w = C18N.A0w((List) this.A06, i2);
                    Context context = (Context) this.A05;
                    long jA08 = AbstractC08010Dg.A01.A08();
                    this.A02 = c4d02;
                    this.A03 = strA0w;
                    this.A00 = i2;
                    this.A01 = 1;
                    objA03 = AbstractC41987JtI.A03(context, strA0w, this, jA08);
                    if (objA03 == c0ay) {
                        return c0ay;
                    }
                    Bitmap bitmap2 = (Bitmap) objA03;
                    if (bitmap2 != null) {
                        C03R c03rA0y2 = C18O.A0y(Integer.valueOf(bitmap2.getWidth()), bitmap2.getHeight());
                        String str2 = this.A08;
                        EnumC39826IvX enumC39826IvX2 = EnumC39826IvX.A04;
                        EnumC40013Iyc enumC40013Iyc2 = EnumC40013Iyc.A02;
                        C37451Hqs c37451Hqs2 = (C37451Hqs) this.A07;
                        MediaEditParams mediaEditParams2 = c37451Hqs2.A05.A04;
                        c37451Hqs2.A04.A0D(new C41762Jn7(null, new ImagineGeneratedMedia(enumC39826IvX2, enumC40013Iyc2, null, null, null, null, strA0w, "", str2, null, null, null, null, null, null, null, null, mediaEditParams2 == null ? mediaEditParams2.A09 : null, AnonymousClass001.A0t(), c03rA0y2, false, false), null, str2, AnonymousClass001.A1N(i2), false), AbstractC22352AkD.A0k(i2));
                        c37451Hqs2.A07.put(strA0w, AbstractC22356AkH.A11(new C43325KdS(bitmap2, c37451Hqs2, strA0w, null, i2, 4), c4d02));
                    }
                    i2++;
                    if (i2 < this.A04) {
                    }
                }
            } else {
                C0AX.A01(objA03);
                c4d02 = (C4D0) this.A02;
                i2 = 0;
                if (i2 < this.A04) {
                }
            }
        } else if (i4 != 0) {
            i = this.A00;
            String strA0w2 = (String) this.A03;
            c4d0 = (C4D0) this.A02;
            C0AX.A01(objA03);
            Bitmap bitmap3 = (Bitmap) objA03;
            if (bitmap3 != null && bitmap3.getHeight() != 0) {
                C03R c03rA0y3 = C18O.A0y(Integer.valueOf(bitmap3.getWidth()), bitmap3.getHeight());
                String str3 = this.A08;
                EnumC39826IvX enumC39826IvX3 = EnumC39826IvX.A04;
                EnumC40013Iyc enumC40013Iyc3 = EnumC40013Iyc.A02;
                C37454Hqy c37454Hqy = (C37454Hqy) this.A07;
                MediaEditParams mediaEditParams3 = c37454Hqy.A06;
                c37454Hqy.A03.A0D(new C41762Jn7(null, new ImagineGeneratedMedia(enumC39826IvX3, enumC40013Iyc3, null, null, null, null, strA0w2, "", str3, null, null, null, null, null, null, null, null, mediaEditParams3 == null ? mediaEditParams3.A09 : null, AnonymousClass001.A0t(), c03rA0y3, false, false), null, str3, AnonymousClass001.A1N(i), false), AbstractC22352AkD.A0k(i));
                c37454Hqy.A08.put(strA0w2, AbstractC22356AkH.A11(new C43325KdS(bitmap3, c37454Hqy, strA0w2, null, i, 2), c4d0));
            }
            i++;
            if (i < this.A04) {
                strA0w2 = C18N.A0w((List) this.A06, i);
                Context context2 = (Context) this.A05;
                long jA082 = AbstractC08010Dg.A01.A08();
                this.A02 = c4d0;
                this.A03 = strA0w2;
                this.A00 = i;
                this.A01 = 1;
                objA03 = AbstractC41987JtI.A03(context2, strA0w2, this, jA082);
                if (objA03 == c0ay) {
                    return c0ay;
                }
                Bitmap bitmap32 = (Bitmap) objA03;
                if (bitmap32 != null) {
                    C03R c03rA0y32 = C18O.A0y(Integer.valueOf(bitmap32.getWidth()), bitmap32.getHeight());
                    String str32 = this.A08;
                    EnumC39826IvX enumC39826IvX32 = EnumC39826IvX.A04;
                    EnumC40013Iyc enumC40013Iyc32 = EnumC40013Iyc.A02;
                    C37454Hqy c37454Hqy2 = (C37454Hqy) this.A07;
                    MediaEditParams mediaEditParams32 = c37454Hqy2.A06;
                    c37454Hqy2.A03.A0D(new C41762Jn7(null, new ImagineGeneratedMedia(enumC39826IvX32, enumC40013Iyc32, null, null, null, null, strA0w2, "", str32, null, null, null, null, null, null, null, null, mediaEditParams32 == null ? mediaEditParams32.A09 : null, AnonymousClass001.A0t(), c03rA0y32, false, false), null, str32, AnonymousClass001.A1N(i), false), AbstractC22352AkD.A0k(i));
                    c37454Hqy2.A08.put(strA0w2, AbstractC22356AkH.A11(new C43325KdS(bitmap32, c37454Hqy2, strA0w2, null, i, 2), c4d0));
                }
                i++;
                if (i < this.A04) {
                }
            }
        } else {
            C0AX.A01(objA03);
            c4d0 = (C4D0) this.A02;
            i = 0;
            if (i < this.A04) {
            }
        }
        return C0Es.A00;
    }
}
