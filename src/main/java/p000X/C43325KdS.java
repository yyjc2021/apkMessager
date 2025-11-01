package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import com.facebook.messaging.cuckoo.apimanager.CuckooApiManager;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.user.model.User;
import com.meta.common.monad.railway.Result;
import com.meta.metaai.imagine.creation.impl.data.ImagineEditRepository;
import com.meta.metaai.imagine.creation.impl.data.ImagineGenerationImageRepository;
import com.meta.metaai.imagine.edit.data.ImagineEditCanvasRepository;
import com.meta.metaai.imagine.service.model.ImagineError;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.wearable.acdc.common.binderclient.BinderClient;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* renamed from: X.KdS, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43325KdS extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f2515$t;
    public int A00;
    public Object A01;
    public final int A02;
    public final Object A03;
    public final String A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43325KdS(ImagineGenerationImageRepository imagineGenerationImageRepository, String str, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f2515$t = 1;
        this.A03 = imagineGenerationImageRepository;
        this.A04 = str;
        this.A02 = i;
    }

    public static Object A00(Object obj, C43325KdS c43325KdS) {
        C0AX.A01(obj);
        BinderClient binderClient = ((J67) c43325KdS.A03).A02;
        c43325KdS.A00 = 1;
        return binderClient.A00(c43325KdS);
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Object obj2;
        int i;
        Object obj3;
        String str;
        int i2;
        switch (this.f2515$t) {
            case 0:
                obj2 = this.A01;
                i = this.A02;
                obj3 = this.A03;
                str = this.A04;
                i2 = 0;
                break;
            case 1:
                C43325KdS c43325KdS = new C43325KdS((ImagineGenerationImageRepository) this.A03, this.A04, interfaceC09350Kg, this.A02);
                c43325KdS.A01 = obj;
                return c43325KdS;
            case 2:
                obj3 = this.A03;
                obj2 = this.A01;
                i = this.A02;
                str = this.A04;
                i2 = 2;
                break;
            case 3:
                obj2 = this.A01;
                str = this.A04;
                obj3 = this.A03;
                i = this.A02;
                i2 = 3;
                break;
            case 4:
                obj3 = this.A03;
                obj2 = this.A01;
                i = this.A02;
                str = this.A04;
                i2 = 4;
                break;
            case 5:
                obj3 = this.A03;
                i = this.A02;
                str = this.A04;
                obj2 = this.A01;
                i2 = 5;
                break;
            case 6:
                obj3 = this.A03;
                i = this.A02;
                str = this.A04;
                obj2 = this.A01;
                i2 = 6;
                break;
            case 7:
                obj3 = this.A03;
                i = this.A02;
                str = this.A04;
                obj2 = this.A01;
                i2 = 7;
                break;
            default:
                obj3 = this.A03;
                i = this.A02;
                str = this.A04;
                obj2 = this.A01;
                i2 = 8;
                break;
        }
        return new C43325KdS(obj2, obj3, str, interfaceC09350Kg, i, i2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C43325KdS) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Code restructure failed: missing block: B:118:0x0272, code lost:
    
        if (r7 == r0) goto L119;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x026d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0274 A[PHI: r0
      0x0274: PHI (r0v50 X.0AY) = (r0v5 X.0AY), (r0v53 X.0AY) binds: [B:115:0x026b, B:118:0x0272] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0150  */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay;
        Object objA00;
        int i;
        ImagineEditRepository imagineEditRepository;
        Bitmap bitmap;
        int i2;
        String str;
        JT5 jt5;
        String str2;
        Result result;
        Object obj2;
        Object obj3;
        int i3;
        ?? A1R;
        C0WC c0wc;
        Object value;
        JZE jze;
        JZE jzeA00;
        Object objA03 = obj;
        switch (this.f2515$t) {
            case 0:
                c0ay = C0AY.A02;
                int i4 = this.A00;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return obj;
                }
                C0AX.A01(obj);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                for (User user : (List) this.A01) {
                    if (user.A1R != null) {
                        String str3 = user.A0a.displayName;
                        if (str3 == null) {
                            str3 = "";
                        }
                        arrayListA0t.add(C18O.A0x(str3, AbstractC22352AkD.A0k(this.A02)));
                    } else {
                        String str4 = user.A17;
                        C24750yX.A0C(str4);
                        arrayListA0t2.add(new Long(Long.parseLong(str4)));
                    }
                }
                CBS cbsA00 = CuckooApiManager.A00((CuckooApiManager) this.A03);
                String str5 = this.A04;
                InterfaceExecutorC879147r interfaceExecutorC879147rARm = cbsA00.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
                C18P.A1A(mailboxFutureImpl, interfaceExecutorC879147rARm, new C56323S0r(cbsA00, mailboxFutureImpl, arrayListA0t2, arrayListA0t, str5, 1), false);
                this.A00 = 1;
                objA00 = C2C2.A00(mailboxFutureImpl, this);
                return objA00 != c0ay ? objA00 : c0ay;
            case 1:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                JGU jgu = (JGU) this.A01;
                if (jgu instanceof C39433Iox) {
                    A1R = C24750yX.A07(new C39564IrE((ImagineError) ((C39433Iox) jgu).A00));
                } else {
                    if (!(jgu instanceof C25860CHg)) {
                        throw C18N.A16();
                    }
                    Iterable iterable = (Iterable) ((C25860CHg) jgu).A00;
                    A1R = AnonymousClass177.A1R(iterable);
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        A1R.add(new C39565IrF((ImagineGeneratedMedia) it.next()));
                    }
                }
                if (jgu instanceof C25860CHg) {
                    ImagineGeneratedMedia imagineGeneratedMedia = (ImagineGeneratedMedia) AbstractC12100Xa.A0V((List) ((C25860CHg) jgu).A00);
                    String str6 = imagineGeneratedMedia != null ? imagineGeneratedMedia.A09 : null;
                    c0wc = ((ImagineGenerationImageRepository) this.A03).A0A;
                    String str7 = this.A04;
                    int i5 = this.A02;
                    do {
                        value = c0wc.getValue();
                        jze = (JZE) value;
                        if (jze != null) {
                            jzeA00 = null;
                        } else {
                            String str8 = str6;
                            if (str6 == null) {
                                str8 = str7;
                            }
                            jzeA00 = ImagineGenerationImageRepository.A00(jze, null, str8, A1R, i5);
                        }
                    } while (!c0wc.AH4(value, jzeA00));
                    return C0Es.A00;
                }
                if (!(jgu instanceof C39433Iox)) {
                    throw C18N.A16();
                }
                c0wc = ((ImagineGenerationImageRepository) this.A03).A0A;
                String str72 = this.A04;
                int i52 = this.A02;
                do {
                    value = c0wc.getValue();
                    jze = (JZE) value;
                    if (jze != null) {
                    }
                } while (!c0wc.AH4(value, jzeA00));
                return C0Es.A00;
            case 2:
                c0ay = C0AY.A02;
                int i6 = this.A00;
                i = 1;
                if (i6 != 0) {
                    if (i6 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return obj;
                }
                C0AX.A01(obj);
                C37454Hqy c37454Hqy = (C37454Hqy) this.A03;
                imagineEditRepository = c37454Hqy.A03;
                bitmap = (Bitmap) this.A01;
                i2 = this.A02;
                str = this.A04;
                jt5 = c37454Hqy.A01;
                this.A00 = i;
                objA00 = imagineEditRepository.A06(bitmap, jt5, str, this, i2);
                if (objA00 != c0ay) {
                }
                break;
            case 3:
                C0AY c0ay2 = C0AY.A02;
                int i7 = this.A00;
                if (i7 == 0) {
                    C0AX.A01(obj);
                    Context context = (Context) this.A01;
                    String str9 = this.A04;
                    long jA08 = AbstractC08010Dg.A01.A08();
                    this.A00 = 1;
                    objA03 = AbstractC41987JtI.A03(context, str9, this, jA08);
                    if (objA03 == c0ay2) {
                        return c0ay2;
                    }
                } else {
                    if (i7 != 1) {
                        C0AX.A01(obj);
                        str2 = (String) objA03;
                        if (str2 != null) {
                            C37453Hqx.A03((C37453Hqx) this.A03, null, str2, "CANVAS_IMAGE");
                        }
                        return C0Es.A00;
                    }
                    C0AX.A01(obj);
                }
                Bitmap bitmap2 = (Bitmap) objA03;
                if (bitmap2 != null && bitmap2.getHeight() != 0) {
                    C03R c03rA0y = C18O.A0y(Integer.valueOf(bitmap2.getWidth()), bitmap2.getHeight());
                    ImagineEditCanvasRepository imagineEditCanvasRepository = ((C37453Hqx) this.A03).A03;
                    int i8 = this.A02;
                    String str10 = this.A04;
                    this.A00 = 2;
                    objA03 = imagineEditCanvasRepository.A03(bitmap2, str10, c03rA0y, this, i8);
                    if (objA03 == c0ay2) {
                        return c0ay2;
                    }
                    str2 = (String) objA03;
                    if (str2 != null) {
                    }
                }
                return C0Es.A00;
            case 4:
                c0ay = C0AY.A02;
                int i9 = this.A00;
                i = 1;
                if (i9 != 0) {
                    if (i9 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return obj;
                }
                C0AX.A01(obj);
                C37451Hqs c37451Hqs = (C37451Hqs) this.A03;
                imagineEditRepository = c37451Hqs.A04;
                bitmap = (Bitmap) this.A01;
                i2 = this.A02;
                str = this.A04;
                jt5 = c37451Hqs.A02;
                this.A00 = i;
                objA00 = imagineEditRepository.A06(bitmap, jt5, str, this, i2);
                if (objA00 != c0ay) {
                }
                break;
            case 5:
                C0AY c0ay3 = C0AY.A02;
                int i10 = this.A00;
                if (i10 == 0) {
                    objA03 = A00(obj, this);
                    if (objA03 == c0ay3) {
                        return c0ay3;
                    }
                } else {
                    if (i10 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                result = (Result) objA03;
                obj2 = this.A03;
                result.A06(new C43778Kl0(obj2, this.A01, this.A04, this.A02, 3));
                obj3 = this.A01;
                i3 = 31;
                C43994Kop.A01(result, obj3, obj2, i3);
                return C0Es.A00;
            case 6:
                C0AY c0ay4 = C0AY.A02;
                int i11 = this.A00;
                if (i11 == 0) {
                    objA03 = A00(obj, this);
                    if (objA03 == c0ay4) {
                        return c0ay4;
                    }
                } else {
                    if (i11 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                result = (Result) objA03;
                obj2 = this.A03;
                result.A06(new C43778Kl0(obj2, this.A01, this.A04, this.A02, 4));
                obj3 = this.A01;
                i3 = 32;
                C43994Kop.A01(result, obj3, obj2, i3);
                return C0Es.A00;
            case 7:
                C0AY c0ay5 = C0AY.A02;
                int i12 = this.A00;
                if (i12 == 0) {
                    objA03 = A00(obj, this);
                    if (objA03 == c0ay5) {
                        return c0ay5;
                    }
                } else {
                    if (i12 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                result = (Result) objA03;
                obj2 = this.A03;
                result.A06(new C43778Kl0(obj2, this.A01, this.A04, this.A02, 5));
                obj3 = this.A01;
                i3 = 33;
                C43994Kop.A01(result, obj3, obj2, i3);
                return C0Es.A00;
            default:
                c0ay = C0AY.A02;
                int i13 = this.A00;
                if (i13 == 0) {
                    objA03 = A00(obj, this);
                    break;
                } else {
                    if (i13 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                result = (Result) objA03;
                obj2 = this.A03;
                result.A06(new C43778Kl0(obj2, this.A01, this.A04, this.A02, 6));
                obj3 = this.A01;
                i3 = 34;
                C43994Kop.A01(result, obj3, obj2, i3);
                return C0Es.A00;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43325KdS(Object obj, Object obj2, String str, InterfaceC09350Kg interfaceC09350Kg, int i, int i2) {
        super(2, interfaceC09350Kg);
        this.f2515$t = i2;
        this.A01 = obj;
        this.A04 = str;
        this.A03 = obj2;
        this.A02 = i;
    }
}
