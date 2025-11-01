package com.facebook.fbavatar.artifacto;

import android.net.Uri;
import com.facebook.tigon.tigonhuc.HucClient;
import java.io.File;
import java.util.List;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC126935yV;
import p000X.AbstractC16250gj;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22362AkN;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C18N;
import p000X.C18O;
import p000X.C22571Anq;
import p000X.C22645Ap7;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C27482Cvr;
import p000X.C4BV;
import p000X.EnumC118355hZ;
import p000X.EnumC25880CIa;
import p000X.EnumC25881CIb;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.facebook.fbavatar.artifacto.AvatarArtifactRepository$downloadAsset$2", m489f = "AvatarArtifactRepository.kt", i = {}, m490l = {109, 109, 113, 113, 119, HucClient.BODY_UPLOAD_TIMEOUT_SECONDS, 122}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class AvatarArtifactRepository$downloadAsset$2 extends C0NU implements Function2 {
    public final /* synthetic */ EnumC25880CIa $downloadMode;
    public final /* synthetic */ C22645Ap7 $model;
    public final /* synthetic */ File $rootPath;
    public int I$0;
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ AvatarArtifactRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AvatarArtifactRepository$downloadAsset$2(EnumC25880CIa enumC25880CIa, AvatarArtifactRepository avatarArtifactRepository, C22645Ap7 c22645Ap7, File file, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.$downloadMode = enumC25880CIa;
        this.this$0 = avatarArtifactRepository;
        this.$rootPath = file;
        this.$model = c22645Ap7;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        return new AvatarArtifactRepository$downloadAsset$2(this.$downloadMode, this.this$0, this.$model, this.$rootPath, interfaceC09350Kg);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((AvatarArtifactRepository$downloadAsset$2) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Code restructure failed: missing block: B:89:0x01d6, code lost:
    
        if (r14 != r4) goto L92;
     */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0074 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0111 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01b4  */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int i;
        Object[] objArr;
        Object[] objArr2;
        int i2;
        Object[] objArr3;
        Object objAAi = obj;
        C0AY c0ay = C0AY.A02;
        switch (this.label) {
            case 0:
                C0AX.A01(objAAi);
                int iOrdinal = this.$downloadMode.ordinal();
                if (iOrdinal == 0) {
                    C27482Cvr c27482Cvr = (C27482Cvr) C273418w.A0D(this.this$0.A00);
                    File file = this.$rootPath;
                    C22645Ap7 c22645Ap7 = this.$model;
                    EnumC25881CIb enumC25881CIb = EnumC25881CIb.A03;
                    this.label = 1;
                    objAAi = c27482Cvr.A01(c22645Ap7, enumC25881CIb, file, this);
                    if (objAAi == c0ay) {
                        return c0ay;
                    }
                    this.label = 2;
                    objAAi = ((C4BV) objAAi).AAi(this);
                    if (objAAi == c0ay) {
                        return c0ay;
                    }
                    Uri uri = (Uri) objAAi;
                    C22645Ap7 c22645Ap72 = this.$model;
                    String str = c22645Ap72.A0I;
                    String str2 = c22645Ap72.A0H;
                    int i3 = c22645Ap72.A01;
                    int i4 = c22645Ap72.A00;
                    String str3 = c22645Ap72.A0D;
                    List list = c22645Ap72.A0J;
                    Long l = c22645Ap72.A0C;
                    C22571Anq c22571Anq = c22645Ap72.A04;
                    Uri uri2 = c22645Ap72.A02;
                    EnumC118355hZ enumC118355hZ = c22645Ap72.A05;
                    Integer num = c22645Ap72.A08;
                    Integer num2 = c22645Ap72.A07;
                    EnumC118355hZ enumC118355hZ2 = c22645Ap72.A06;
                    Integer num3 = c22645Ap72.A0A;
                    Integer num4 = c22645Ap72.A09;
                    String str4 = c22645Ap72.A0F;
                    List list2 = c22645Ap72.A0K;
                    Long l2 = c22645Ap72.A0B;
                    String str5 = c22645Ap72.A0E;
                    C24750yX.A0G(str, 0);
                    C18O.A1N(str2, 1, list);
                    AbstractC22362AkN.A1U(c22571Anq, uri2, enumC118355hZ);
                    C24750yX.A0G(uri, 12);
                    AbstractC93764aE.A0l(13, enumC118355hZ2, str4, list2);
                    C24750yX.A0G(str5, 19);
                    return new C22645Ap7(uri2, uri, c22571Anq, enumC118355hZ, enumC118355hZ2, num, num2, num3, num4, l, l2, str, str2, str3, str4, str5, list, list2, i3, i4);
                }
                if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        throw C18N.A16();
                    }
                    objArr3 = new C4BV[2];
                    C27482Cvr c27482Cvr2 = (C27482Cvr) C273418w.A0D(this.this$0.A00);
                    File file2 = this.$rootPath;
                    C22645Ap7 c22645Ap73 = this.$model;
                    EnumC25881CIb enumC25881CIb2 = EnumC25881CIb.A02;
                    this.L$0 = objArr3;
                    this.L$1 = objArr3;
                    this.I$0 = 0;
                    this.label = 5;
                    objAAi = c27482Cvr2.A01(c22645Ap73, enumC25881CIb2, file2, this);
                    if (objAAi != c0ay) {
                        objArr = objArr3;
                        i2 = 0;
                        objArr3[i2] = objAAi;
                        C27482Cvr c27482Cvr3 = (C27482Cvr) C273418w.A0D(this.this$0.A00);
                        File file3 = this.$rootPath;
                        C22645Ap7 c22645Ap74 = this.$model;
                        EnumC25881CIb enumC25881CIb3 = EnumC25881CIb.A03;
                        this.L$0 = objArr;
                        this.L$1 = objArr;
                        this.I$0 = 1;
                        this.label = 6;
                        objAAi = c27482Cvr3.A01(c22645Ap74, enumC25881CIb3, file3, this);
                        if (objAAi != c0ay) {
                            objArr2 = objArr;
                            i = 1;
                            objArr[i] = objAAi;
                            List listA1H = AbstractC16250gj.A1H(objArr2);
                            this.L$0 = null;
                            this.L$1 = null;
                            this.label = 7;
                            objAAi = AbstractC126935yV.A00(listA1H, this);
                            break;
                        }
                    }
                    return c0ay;
                }
                C27482Cvr c27482Cvr4 = (C27482Cvr) C273418w.A0D(this.this$0.A00);
                File file4 = this.$rootPath;
                C22645Ap7 c22645Ap75 = this.$model;
                EnumC25881CIb enumC25881CIb4 = EnumC25881CIb.A02;
                this.label = 3;
                objAAi = c27482Cvr4.A01(c22645Ap75, enumC25881CIb4, file4, this);
                if (objAAi == c0ay) {
                    return c0ay;
                }
                this.label = 4;
                objAAi = ((C4BV) objAAi).AAi(this);
                if (objAAi == c0ay) {
                    return c0ay;
                }
                Uri uri3 = (Uri) objAAi;
                C22645Ap7 c22645Ap76 = this.$model;
                String str6 = c22645Ap76.A0I;
                String str7 = c22645Ap76.A0H;
                int i5 = c22645Ap76.A01;
                int i6 = c22645Ap76.A00;
                String str8 = c22645Ap76.A0D;
                List list3 = c22645Ap76.A0J;
                Long l3 = c22645Ap76.A0C;
                C22571Anq c22571Anq2 = c22645Ap76.A04;
                EnumC118355hZ enumC118355hZ3 = c22645Ap76.A05;
                Integer num5 = c22645Ap76.A08;
                Integer num6 = c22645Ap76.A07;
                Uri uri4 = c22645Ap76.A03;
                EnumC118355hZ enumC118355hZ4 = c22645Ap76.A06;
                Integer num7 = c22645Ap76.A0A;
                Integer num8 = c22645Ap76.A09;
                String str9 = c22645Ap76.A0F;
                List list4 = c22645Ap76.A0K;
                Long l4 = c22645Ap76.A0B;
                String str10 = c22645Ap76.A0E;
                C24750yX.A0G(str6, 0);
                C18O.A1N(str7, 1, list3);
                AbstractC22362AkN.A1U(c22571Anq2, uri3, enumC118355hZ3);
                C24750yX.A0G(uri4, 12);
                AbstractC93764aE.A0l(13, enumC118355hZ4, str9, list4);
                C24750yX.A0G(str10, 19);
                return new C22645Ap7(uri3, uri4, c22571Anq2, enumC118355hZ3, enumC118355hZ4, num5, num6, num7, num8, l3, l4, str6, str7, str8, str9, str10, list3, list4, i5, i6);
            case 1:
                C0AX.A01(objAAi);
                this.label = 2;
                objAAi = ((C4BV) objAAi).AAi(this);
                if (objAAi == c0ay) {
                }
                Uri uri5 = (Uri) objAAi;
                C22645Ap7 c22645Ap722 = this.$model;
                String str11 = c22645Ap722.A0I;
                String str22 = c22645Ap722.A0H;
                int i32 = c22645Ap722.A01;
                int i42 = c22645Ap722.A00;
                String str32 = c22645Ap722.A0D;
                List list5 = c22645Ap722.A0J;
                Long l5 = c22645Ap722.A0C;
                C22571Anq c22571Anq3 = c22645Ap722.A04;
                Uri uri22 = c22645Ap722.A02;
                EnumC118355hZ enumC118355hZ5 = c22645Ap722.A05;
                Integer num9 = c22645Ap722.A08;
                Integer num22 = c22645Ap722.A07;
                EnumC118355hZ enumC118355hZ22 = c22645Ap722.A06;
                Integer num32 = c22645Ap722.A0A;
                Integer num42 = c22645Ap722.A09;
                String str42 = c22645Ap722.A0F;
                List list22 = c22645Ap722.A0K;
                Long l22 = c22645Ap722.A0B;
                String str52 = c22645Ap722.A0E;
                C24750yX.A0G(str11, 0);
                C18O.A1N(str22, 1, list5);
                AbstractC22362AkN.A1U(c22571Anq3, uri22, enumC118355hZ5);
                C24750yX.A0G(uri5, 12);
                AbstractC93764aE.A0l(13, enumC118355hZ22, str42, list22);
                C24750yX.A0G(str52, 19);
                return new C22645Ap7(uri22, uri5, c22571Anq3, enumC118355hZ5, enumC118355hZ22, num9, num22, num32, num42, l5, l22, str11, str22, str32, str42, str52, list5, list22, i32, i42);
            case 2:
                C0AX.A01(objAAi);
                Uri uri52 = (Uri) objAAi;
                C22645Ap7 c22645Ap7222 = this.$model;
                String str112 = c22645Ap7222.A0I;
                String str222 = c22645Ap7222.A0H;
                int i322 = c22645Ap7222.A01;
                int i422 = c22645Ap7222.A00;
                String str322 = c22645Ap7222.A0D;
                List list52 = c22645Ap7222.A0J;
                Long l52 = c22645Ap7222.A0C;
                C22571Anq c22571Anq32 = c22645Ap7222.A04;
                Uri uri222 = c22645Ap7222.A02;
                EnumC118355hZ enumC118355hZ52 = c22645Ap7222.A05;
                Integer num92 = c22645Ap7222.A08;
                Integer num222 = c22645Ap7222.A07;
                EnumC118355hZ enumC118355hZ222 = c22645Ap7222.A06;
                Integer num322 = c22645Ap7222.A0A;
                Integer num422 = c22645Ap7222.A09;
                String str422 = c22645Ap7222.A0F;
                List list222 = c22645Ap7222.A0K;
                Long l222 = c22645Ap7222.A0B;
                String str522 = c22645Ap7222.A0E;
                C24750yX.A0G(str112, 0);
                C18O.A1N(str222, 1, list52);
                AbstractC22362AkN.A1U(c22571Anq32, uri222, enumC118355hZ52);
                C24750yX.A0G(uri52, 12);
                AbstractC93764aE.A0l(13, enumC118355hZ222, str422, list222);
                C24750yX.A0G(str522, 19);
                return new C22645Ap7(uri222, uri52, c22571Anq32, enumC118355hZ52, enumC118355hZ222, num92, num222, num322, num422, l52, l222, str112, str222, str322, str422, str522, list52, list222, i322, i422);
            case 3:
                C0AX.A01(objAAi);
                this.label = 4;
                objAAi = ((C4BV) objAAi).AAi(this);
                if (objAAi == c0ay) {
                }
                Uri uri32 = (Uri) objAAi;
                C22645Ap7 c22645Ap762 = this.$model;
                String str62 = c22645Ap762.A0I;
                String str72 = c22645Ap762.A0H;
                int i52 = c22645Ap762.A01;
                int i62 = c22645Ap762.A00;
                String str82 = c22645Ap762.A0D;
                List list32 = c22645Ap762.A0J;
                Long l32 = c22645Ap762.A0C;
                C22571Anq c22571Anq22 = c22645Ap762.A04;
                EnumC118355hZ enumC118355hZ32 = c22645Ap762.A05;
                Integer num52 = c22645Ap762.A08;
                Integer num62 = c22645Ap762.A07;
                Uri uri42 = c22645Ap762.A03;
                EnumC118355hZ enumC118355hZ42 = c22645Ap762.A06;
                Integer num72 = c22645Ap762.A0A;
                Integer num82 = c22645Ap762.A09;
                String str92 = c22645Ap762.A0F;
                List list42 = c22645Ap762.A0K;
                Long l42 = c22645Ap762.A0B;
                String str102 = c22645Ap762.A0E;
                C24750yX.A0G(str62, 0);
                C18O.A1N(str72, 1, list32);
                AbstractC22362AkN.A1U(c22571Anq22, uri32, enumC118355hZ32);
                C24750yX.A0G(uri42, 12);
                AbstractC93764aE.A0l(13, enumC118355hZ42, str92, list42);
                C24750yX.A0G(str102, 19);
                return new C22645Ap7(uri32, uri42, c22571Anq22, enumC118355hZ32, enumC118355hZ42, num52, num62, num72, num82, l32, l42, str62, str72, str82, str92, str102, list32, list42, i52, i62);
            case 4:
                C0AX.A01(objAAi);
                Uri uri322 = (Uri) objAAi;
                C22645Ap7 c22645Ap7622 = this.$model;
                String str622 = c22645Ap7622.A0I;
                String str722 = c22645Ap7622.A0H;
                int i522 = c22645Ap7622.A01;
                int i622 = c22645Ap7622.A00;
                String str822 = c22645Ap7622.A0D;
                List list322 = c22645Ap7622.A0J;
                Long l322 = c22645Ap7622.A0C;
                C22571Anq c22571Anq222 = c22645Ap7622.A04;
                EnumC118355hZ enumC118355hZ322 = c22645Ap7622.A05;
                Integer num522 = c22645Ap7622.A08;
                Integer num622 = c22645Ap7622.A07;
                Uri uri422 = c22645Ap7622.A03;
                EnumC118355hZ enumC118355hZ422 = c22645Ap7622.A06;
                Integer num722 = c22645Ap7622.A0A;
                Integer num822 = c22645Ap7622.A09;
                String str922 = c22645Ap7622.A0F;
                List list422 = c22645Ap7622.A0K;
                Long l422 = c22645Ap7622.A0B;
                String str1022 = c22645Ap7622.A0E;
                C24750yX.A0G(str622, 0);
                C18O.A1N(str722, 1, list322);
                AbstractC22362AkN.A1U(c22571Anq222, uri322, enumC118355hZ322);
                C24750yX.A0G(uri422, 12);
                AbstractC93764aE.A0l(13, enumC118355hZ422, str922, list422);
                C24750yX.A0G(str1022, 19);
                return new C22645Ap7(uri322, uri422, c22571Anq222, enumC118355hZ322, enumC118355hZ422, num522, num622, num722, num822, l322, l422, str622, str722, str822, str922, str1022, list322, list422, i522, i622);
            case 5:
                i2 = this.I$0;
                objArr3 = (Object[]) this.L$1;
                objArr = (Object[]) this.L$0;
                C0AX.A01(objAAi);
                objArr3[i2] = objAAi;
                C27482Cvr c27482Cvr32 = (C27482Cvr) C273418w.A0D(this.this$0.A00);
                File file32 = this.$rootPath;
                C22645Ap7 c22645Ap742 = this.$model;
                EnumC25881CIb enumC25881CIb32 = EnumC25881CIb.A03;
                this.L$0 = objArr;
                this.L$1 = objArr;
                this.I$0 = 1;
                this.label = 6;
                objAAi = c27482Cvr32.A01(c22645Ap742, enumC25881CIb32, file32, this);
                if (objAAi != c0ay) {
                }
                return c0ay;
            case 6:
                i = this.I$0;
                objArr = (Object[]) this.L$1;
                objArr2 = (Object[]) this.L$0;
                C0AX.A01(objAAi);
                objArr[i] = objAAi;
                List listA1H2 = AbstractC16250gj.A1H(objArr2);
                this.L$0 = null;
                this.L$1 = null;
                this.label = 7;
                objAAi = AbstractC126935yV.A00(listA1H2, this);
                break;
            case 7:
                C0AX.A01(objAAi);
                List list6 = (List) objAAi;
                Uri uri6 = (Uri) list6.get(0);
                Uri uri7 = (Uri) list6.get(1);
                C22645Ap7 c22645Ap77 = this.$model;
                String str12 = c22645Ap77.A0I;
                String str13 = c22645Ap77.A0H;
                int i7 = c22645Ap77.A01;
                int i8 = c22645Ap77.A00;
                String str14 = c22645Ap77.A0D;
                List list7 = c22645Ap77.A0J;
                Long l6 = c22645Ap77.A0C;
                C22571Anq c22571Anq4 = c22645Ap77.A04;
                EnumC118355hZ enumC118355hZ6 = c22645Ap77.A05;
                Integer num10 = c22645Ap77.A08;
                Integer num11 = c22645Ap77.A07;
                EnumC118355hZ enumC118355hZ7 = c22645Ap77.A06;
                Integer num12 = c22645Ap77.A0A;
                Integer num13 = c22645Ap77.A09;
                String str15 = c22645Ap77.A0F;
                List list8 = c22645Ap77.A0K;
                Long l7 = c22645Ap77.A0B;
                String str16 = c22645Ap77.A0E;
                C24750yX.A0G(str12, 0);
                C18O.A1N(str13, 1, list7);
                AbstractC22362AkN.A1U(c22571Anq4, uri6, enumC118355hZ6);
                C24750yX.A0G(uri7, 12);
                AbstractC93764aE.A0l(13, enumC118355hZ7, str15, list8);
                C24750yX.A0G(str16, 19);
                return new C22645Ap7(uri6, uri7, c22571Anq4, enumC118355hZ6, enumC118355hZ7, num10, num11, num12, num13, l6, l7, str12, str13, str14, str15, str16, list7, list8, i7, i8);
            default:
                throw AnonymousClass001.A0N();
        }
    }
}
