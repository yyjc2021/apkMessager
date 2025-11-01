package p000X;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.meta.metaai.imagine.canvas.repository.ImagineCanvasDataRepository;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasCreationViewModel;
import com.meta.metaai.imagine.video.data.ImagineVideoRepository;
import com.meta.metaai.imagine.video.model.ImagineVideoGeneration;
import com.meta.metaai.imagine.video.model.ImagineVideoParams;
import com.meta.metaai.imagine.video.viewmodel.ImagineVideoViewModel;
import java.io.File;
import kotlin.jvm.functions.Function2;

/* renamed from: X.KdP, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43322KdP extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f2512$t;
    public int A00;
    public Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;
    public final String A05;
    public final String A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43322KdP(Context context, FbUserSession fbUserSession, C37951kU c37951kU, String str, String str2, String str3, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.f2512$t = 0;
        this.A03 = c37951kU;
        this.A01 = fbUserSession;
        this.A06 = str;
        this.A05 = str2;
        this.A04 = str3;
        this.A02 = context;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Object obj2;
        String str;
        String str2;
        String str3;
        Object obj3;
        int i;
        switch (this.f2512$t) {
            case 0:
                C37951kU c37951kU = (C37951kU) this.A03;
                return new C43322KdP((Context) this.A02, (FbUserSession) this.A01, c37951kU, this.A06, this.A05, this.A04, interfaceC09350Kg);
            case 1:
                obj2 = this.A03;
                str = this.A04;
                str2 = this.A05;
                str3 = this.A06;
                obj3 = this.A02;
                i = 1;
                break;
            default:
                obj2 = this.A03;
                str2 = this.A05;
                obj3 = this.A02;
                str = this.A04;
                str3 = this.A06;
                i = 2;
                break;
        }
        return new C43322KdP(obj2, obj3, str, str2, str3, interfaceC09350Kg, i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C43322KdP) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0235  */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Exception {
        CanvasCreationViewModel canvasCreationViewModel;
        C0WC c0wc;
        String str;
        JZ2 jz2;
        Object value;
        C40963JZs c40963JZs;
        boolean z;
        boolean zIsEmpty;
        String str2;
        String str3;
        String str4;
        Object value2;
        C42034JuE c42034JuE;
        File file;
        Uri uriFromFile;
        Object objA03 = obj;
        switch (this.f2512$t) {
            case 0:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA03);
                ((C27851D9w) C273418w.A0D(((C37951kU) this.A03).A01)).A05((Context) this.A02, this.A06, this.A05, this.A04);
                break;
            case 1:
                C0AY c0ay = C0AY.A02;
                int i = this.A00;
                if (i == 0) {
                    C0AX.A01(objA03);
                    Application application = ((CanvasCreationViewModel) this.A03).A00;
                    String str5 = this.A04;
                    long jA08 = AbstractC08010Dg.A01.A08();
                    this.A00 = 1;
                    objA03 = AbstractC41987JtI.A03(application, str5, this, jA08);
                    if (objA03 == c0ay) {
                        return c0ay;
                    }
                } else if (i == 1) {
                    C0AX.A01(objA03);
                } else {
                    if (i != 2) {
                        throw AnonymousClass001.A0N();
                    }
                    canvasCreationViewModel = (CanvasCreationViewModel) this.A01;
                    C0AX.A01(objA03);
                    canvasCreationViewModel.A0G = (InterfaceC880948m) objA03;
                    c0wc = ((CanvasCreationViewModel) this.A03).A0J;
                    str = this.A06;
                    jz2 = (JZ2) this.A02;
                    do {
                        value = c0wc.getValue();
                        c40963JZs = (C40963JZs) value;
                        if (c40963JZs.A09) {
                            z = str.length() == 0;
                        }
                    } while (!c0wc.AH4(value, C40963JZs.A00(null, jz2, c40963JZs.A02, str, c40963JZs.A04, c40963JZs.A05, c40963JZs.A06, c40963JZs.A09, z, false, c40963JZs.A0B, z)));
                }
                Bitmap bitmap = (Bitmap) objA03;
                if (bitmap != null) {
                    canvasCreationViewModel = (CanvasCreationViewModel) this.A03;
                    canvasCreationViewModel.A0G.ADv(null);
                    ImagineCanvasDataRepository imagineCanvasDataRepository = canvasCreationViewModel.A04;
                    String str6 = this.A05;
                    C41789Jna c41789Jna = canvasCreationViewModel.A02;
                    this.A01 = canvasCreationViewModel;
                    this.A00 = 2;
                    objA03 = imagineCanvasDataRepository.A03(bitmap, c41789Jna, str6, this);
                    if (objA03 == c0ay) {
                        return c0ay;
                    }
                    canvasCreationViewModel.A0G = (InterfaceC880948m) objA03;
                    c0wc = ((CanvasCreationViewModel) this.A03).A0J;
                    str = this.A06;
                    jz2 = (JZ2) this.A02;
                    do {
                        value = c0wc.getValue();
                        c40963JZs = (C40963JZs) value;
                        if (c40963JZs.A09) {
                        }
                    } while (!c0wc.AH4(value, C40963JZs.A00(null, jz2, c40963JZs.A02, str, c40963JZs.A04, c40963JZs.A05, c40963JZs.A06, c40963JZs.A09, z, false, c40963JZs.A0B, z)));
                }
                break;
            default:
                C0AY c0ay2 = C0AY.A02;
                String str7 = "";
                if (this.A00 != 0) {
                    str2 = (String) this.A01;
                    C0AX.A01(objA03);
                } else {
                    C0AX.A01(objA03);
                    ImagineVideoViewModel imagineVideoViewModel = (ImagineVideoViewModel) this.A03;
                    JWO jwo = imagineVideoViewModel.A0F;
                    synchronized (jwo) {
                        zIsEmpty = jwo.A01.isEmpty();
                    }
                    if (!zIsEmpty) {
                        jwo.A00();
                    }
                    str2 = "generate_video_for_existing_project";
                    if (imagineVideoViewModel.A0S) {
                        String str8 = this.A06;
                        if (str8 != null) {
                            ImagineVideoRepository imagineVideoRepository = imagineVideoViewModel.A0E;
                            ImagineVideoParams imagineVideoParams = imagineVideoViewModel.A0G;
                            String str9 = imagineVideoParams.A08;
                            String str10 = this.A05;
                            C40343JAm c40343JAm = (C40343JAm) this.A02;
                            String str11 = c40343JAm != null ? c40343JAm.A02 : null;
                            String str12 = this.A04;
                            String str13 = imagineVideoParams.A0D;
                            boolean z2 = true;
                            if (c40343JAm != null) {
                                boolean z3 = C24750yX.areEqual(c40343JAm.A02, imagineVideoParams.A0B);
                                if (str10 != null) {
                                    boolean z4 = str10.equals(imagineVideoParams.A0A);
                                    if (!z3 && !z4) {
                                        z2 = false;
                                    }
                                    String str14 = z2 ? str13 : null;
                                    str2 = "generate_video_for_new_project";
                                    this.A01 = "generate_video_for_new_project";
                                    this.A00 = 2;
                                    objA03 = imagineVideoRepository.A03(str9, str8, str10, str11, str12, str14, this, true);
                                }
                            }
                        }
                    } else {
                        ImagineVideoRepository imagineVideoRepository2 = imagineVideoViewModel.A0E;
                        ImagineVideoParams imagineVideoParams2 = imagineVideoViewModel.A0G;
                        String str15 = imagineVideoParams2.A08;
                        String str16 = imagineVideoParams2.A06;
                        if (str16 == null) {
                            str16 = "";
                        }
                        String str17 = imagineVideoParams2.A0C;
                        if (str17 == null) {
                            str17 = "";
                        }
                        String str18 = this.A05;
                        C40343JAm c40343JAm2 = (C40343JAm) this.A02;
                        String str19 = c40343JAm2 != null ? c40343JAm2.A02 : null;
                        String str20 = imagineVideoParams2.A0G;
                        String str21 = this.A04;
                        this.A01 = "generate_video_for_existing_project";
                        this.A00 = 3;
                        objA03 = imagineVideoRepository2.A02(str15, str16, str17, str18, str19, str20, str21, this, true);
                    }
                    if (objA03 == c0ay2) {
                        return c0ay2;
                    }
                }
                JGU jgu = (JGU) objA03;
                if (jgu instanceof C39433Iox) {
                    ImagineVideoViewModel imagineVideoViewModel2 = (ImagineVideoViewModel) this.A03;
                    imagineVideoViewModel2.A0K(imagineVideoViewModel2.A0H.A00(new C29118DnR(imagineVideoViewModel2, this.A02, this.A05, this.A06, this.A04, 1)));
                    C0WC c0wc2 = imagineVideoViewModel2.A0O;
                    do {
                        value2 = c0wc2.getValue();
                        c42034JuE = (C42034JuE) value2;
                        file = imagineVideoViewModel2.A02;
                    } while (!c0wc2.AH4(value2, C42034JuE.A00(null, null, null, c42034JuE, null, null, null, null, null, null, null, null, (file == null || (uriFromFile = Uri.fromFile(file)) == null) ? null : uriFromFile.toString(), null, null, null, null, null, 0.0f, 0.0f, 0, -65539, 2047, 0L, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false)));
                } else {
                    if (!(jgu instanceof C25860CHg)) {
                        throw C18N.A16();
                    }
                    ImagineVideoViewModel imagineVideoViewModel3 = (ImagineVideoViewModel) this.A03;
                    ImagineVideoGeneration imagineVideoGeneration = (ImagineVideoGeneration) ((C25860CHg) jgu).A00;
                    String str22 = imagineVideoGeneration.A03;
                    C41786JnX c41786JnX = imagineVideoViewModel3.A0D;
                    ImagineVideoParams imagineVideoParams3 = imagineVideoViewModel3.A0G;
                    String str23 = imagineVideoParams3.A08;
                    String strA00 = JH9.A00(imagineVideoParams3);
                    String str24 = imagineVideoParams3.A0B;
                    EnumC39911Iwu enumC39911Iwu = EnumC39911Iwu.A0E;
                    String str25 = imagineVideoGeneration.A07;
                    String str26 = str25;
                    if (str25 == null) {
                        str25 = "";
                    }
                    C03R c03rA17 = C18N.A17(enumC39911Iwu, str25);
                    EnumC39911Iwu enumC39911Iwu2 = EnumC39911Iwu.A0B;
                    String str27 = this.A05;
                    String str28 = str27;
                    if (str27 == null) {
                        str27 = "";
                    }
                    C03R c03rA172 = C18N.A17(enumC39911Iwu2, str27);
                    EnumC39911Iwu enumC39911Iwu3 = EnumC39911Iwu.A0C;
                    C40343JAm c40343JAm3 = (C40343JAm) this.A02;
                    if (c40343JAm3 == null || (str3 = c40343JAm3.A02) == null) {
                        str3 = "";
                    }
                    C03R c03rA173 = C18N.A17(enumC39911Iwu3, str3);
                    EnumC39911Iwu enumC39911Iwu4 = EnumC39911Iwu.A03;
                    String str29 = this.A04;
                    C03R c03rA174 = C18N.A17(enumC39911Iwu4, str29);
                    EnumC39911Iwu enumC39911Iwu5 = EnumC39911Iwu.A07;
                    String str30 = imagineVideoGeneration.A05;
                    C03R c03rA175 = C18N.A17(enumC39911Iwu5, str30);
                    EnumC39911Iwu enumC39911Iwu6 = EnumC39911Iwu.A0Q;
                    String str31 = imagineVideoGeneration.A08;
                    c41786JnX.A04(str2, str22, str23, strA00, str24, ImagineVideoViewModel.A02(imagineVideoViewModel3, C05A.A0D(c03rA17, c03rA172, c03rA173, c03rA174, c03rA175, C18N.A17(enumC39911Iwu6, str31))), true);
                    imagineVideoViewModel3.A01 = imagineVideoGeneration;
                    ImagineVideoViewModel.A0E(imagineVideoViewModel3, str30);
                    if (str26 == null) {
                        str26 = "";
                    }
                    C03R c03rA176 = C18N.A17(enumC39911Iwu, str26);
                    if (str28 == null) {
                        str28 = "";
                    }
                    C03R c03rA177 = C18N.A17(enumC39911Iwu2, str28);
                    if (c40343JAm3 != null && (str4 = c40343JAm3.A02) != null) {
                        str7 = str4;
                    }
                    c41786JnX.A05(strA00, str24, str23, ImagineVideoViewModel.A02(imagineVideoViewModel3, C05A.A0D(c03rA176, c03rA177, C18N.A17(enumC39911Iwu3, str7), C18N.A17(enumC39911Iwu4, str29), C18N.A17(enumC39911Iwu5, str30), C18N.A17(enumC39911Iwu6, str31))), false);
                    break;
                }
                break;
        }
        return C0Es.A00;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43322KdP(Object obj, Object obj2, String str, String str2, String str3, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f2512$t = i;
        this.A03 = obj;
        this.A04 = str;
        this.A05 = str2;
        this.A06 = str3;
        this.A02 = obj2;
    }
}
