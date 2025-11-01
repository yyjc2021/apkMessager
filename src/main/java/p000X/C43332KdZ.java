package p000X;

import android.bluetooth.BluetoothGatt;
import android.content.Context;
import android.view.Window;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.peopletab.datasource.PeopleTabContactsDataSource$fetchPeopleTabActiveNowContacts$1;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.wearable.connectivity.bluetooth.gattreader2.GattReader2;
import com.facebook.xapp.messaging.composer.avatar.quickreactions.event.AvatarUpdatedEvent;
import com.meta.metaai.imagine.creation.impl.data.EmuFlashRepository;
import com.meta.metaai.imagine.creation.impl.data.ImagineGenerationImageRepository;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.service.ImagineNetworkService;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function2;

/* renamed from: X.KdZ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43332KdZ extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f2522$t;
    public int A00;
    public int A01;
    public Object A02;
    public Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43332KdZ(JYL jyl, C40319J9o c40319J9o, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.f2522$t = 9;
        this.A03 = jyl;
        this.A02 = c40319J9o;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Object obj2;
        int i;
        int i2;
        Object obj3;
        int i3;
        Object obj4;
        int i4;
        switch (this.f2522$t) {
            case 0:
                C43332KdZ c43332KdZ = new C43332KdZ((UserFlowLogger) this.A02, interfaceC09350Kg, this.A00);
                c43332KdZ.A03 = obj;
                return c43332KdZ;
            case 1:
                obj3 = this.A03;
                obj4 = this.A02;
                i3 = this.A00;
                i4 = 1;
                return new C43332KdZ(obj3, obj4, interfaceC09350Kg, i3, i4);
            case 2:
                obj2 = this.A03;
                i = this.A00;
                i2 = 2;
                break;
            case 3:
                obj3 = this.A03;
                obj4 = this.A02;
                i3 = this.A00;
                i4 = 3;
                return new C43332KdZ(obj3, obj4, interfaceC09350Kg, i3, i4);
            case 4:
                obj3 = this.A03;
                i3 = this.A00;
                obj4 = this.A02;
                i4 = 4;
                return new C43332KdZ(obj3, obj4, interfaceC09350Kg, i3, i4);
            case 5:
                obj3 = this.A03;
                obj4 = this.A02;
                i3 = this.A00;
                i4 = 5;
                return new C43332KdZ(obj3, obj4, interfaceC09350Kg, i3, i4);
            case 6:
                obj2 = this.A03;
                i = this.A00;
                i2 = 6;
                break;
            case 7:
                obj2 = this.A03;
                i = this.A00;
                i2 = 7;
                break;
            case 8:
                obj3 = this.A03;
                obj4 = this.A02;
                i3 = this.A00;
                i4 = 8;
                return new C43332KdZ(obj3, obj4, interfaceC09350Kg, i3, i4);
            case 9:
                return new C43332KdZ((JYL) this.A03, (C40319J9o) this.A02, interfaceC09350Kg);
            default:
                obj3 = this.A03;
                obj4 = this.A02;
                i3 = this.A00;
                i4 = 10;
                return new C43332KdZ(obj3, obj4, interfaceC09350Kg, i3, i4);
        }
        C43332KdZ c43332KdZ2 = new C43332KdZ(obj2, interfaceC09350Kg, i, i2);
        c43332KdZ2.A02 = obj;
        return c43332KdZ2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C43332KdZ) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01a6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02a1  */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Exception {
        String str;
        int iIncrementAndGet;
        C0AY c0ay;
        Object objA01;
        Object value;
        JZE jzeA00;
        switch (this.f2522$t) {
            case 0:
                c0ay = C0AY.A02;
                if (this.A01 == 0) {
                    C0AX.A01(obj);
                    C27564Cxf c27564Cxf = (C27564Cxf) this.A03;
                    C22587Ao6 c22587Ao6 = new C22587Ao6(this.A02, null, this.A00, 6);
                    C29057DmO c29057DmO = new C29057DmO(this.A02, (InterfaceC09350Kg) null, 5);
                    this.A01 = 1;
                    objA01 = c27564Cxf.A01(this, c22587Ao6, c29057DmO);
                    return objA01 != c0ay ? c0ay : objA01;
                }
                C0AX.A01(obj);
                return obj;
            case 1:
                C0AY c0ay2 = C0AY.A02;
                if (this.A01 != 0) {
                    C0AX.A01(obj);
                } else {
                    C0AX.A01(obj);
                    C27559CxY c27559CxY = (C27559CxY) this.A03;
                    Context context = (Context) this.A02;
                    int i = this.A00;
                    this.A01 = 1;
                    C26964CmS c26964CmS = (C26964CmS) C273418w.A0D(c27559CxY.A02);
                    FbUserSession fbUserSession = c27559CxY.A00;
                    String str2 = c27559CxY.A04;
                    AbstractC93754aD.A1N(context, fbUserSession, 1);
                    if (C0G6.A00(new PeopleTabContactsDataSource$fetchPeopleTabActiveNowContacts$1(context, fbUserSession, (C26963CmR) C273418w.A0D(c26964CmS.A00), str2, null, i)).collect(new C22412AlC(c27559CxY, 129), this) == c0ay2) {
                        return c0ay2;
                    }
                }
                return C0Es.A00;
            case 2:
                if (this.A01 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                AbstractC26046CPp abstractC26046CPp = (AbstractC26046CPp) this.A02;
                if (abstractC26046CPp instanceof C5H) {
                    C5L c5l = (C5L) this.A03;
                    c5l.A02 = true;
                    C5H c5h = (C5H) abstractC26046CPp;
                    c5l.A0E.put(AbstractC22352AkD.A0k(this.A00), c5h.A02);
                    C5L c5l2 = (C5L) this.A03;
                    c5l2.A05 = c5h.A04;
                    c5l2.A01 = c5h.A03;
                    c5l2.A00 = c5h.A01;
                    c5l2.A04 = false;
                    c5l2.A05();
                } else {
                    if (!(abstractC26046CPp instanceof C5I)) {
                        throw C18N.A16();
                    }
                    BSb bSb = (BSb) ((BTS) ((D96) this.A03).A04.getValue()).A00;
                    C5L c5l3 = (C5L) this.A03;
                    c5l3.A01 = false;
                    c5l3.A03(BSb.A00(bSb, null, null, 1917, false, true));
                }
                return C0Es.A00;
            case 3:
                c0ay = C0AY.A02;
                if (this.A01 == 0) {
                    C0AX.A01(obj);
                    GattReader2 gattReader2 = (GattReader2) this.A03;
                    BluetoothGatt bluetoothGatt = (BluetoothGatt) this.A02;
                    int i2 = this.A00;
                    this.A01 = 1;
                    objA01 = GattReader2.A01(bluetoothGatt, gattReader2, this, i2);
                    if (objA01 != c0ay) {
                    }
                }
                C0AX.A01(obj);
                return obj;
            case 4:
                C0AY c0ay3 = C0AY.A02;
                if (this.A01 != 0) {
                    C0AX.A01(obj);
                } else {
                    C0AX.A01(obj);
                    this.A01 = 1;
                    if (AbstractC43451vZ.A01(this, 1000L) == c0ay3) {
                        return c0ay3;
                    }
                }
                ((C146906tL) this.A03).A00 = AbstractC22352AkD.A0k(this.A00 - 1);
                AbstractC167517se.A02((C137236bs) this.A02, new AvatarUpdatedEvent());
                return C0Es.A00;
            case 5:
                if (this.A01 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                ImagineGenerationImageRepository imagineGenerationImageRepository = (ImagineGenerationImageRepository) this.A03;
                ImagineNetworkService imagineNetworkService = imagineGenerationImageRepository.A08;
                C40957JZm c40957JZm = (C40957JZm) this.A02;
                String str3 = c40957JZm.A04;
                return imagineNetworkService.A03(c40957JZm.A01, imagineGenerationImageRepository.A07, str3, C18P.A0i(), ((C40957JZm) this.A02).A03, this.A00, false);
            case 6:
            case 7:
            default:
                if (this.A01 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                C03R c03r = (C03R) this.A02;
                C0WC c0wc = ((ImagineGenerationImageRepository) this.A03).A0A;
                int i3 = this.A00;
                do {
                    value = c0wc.getValue();
                    JZE jze = (JZE) value;
                    if (jze == null) {
                        jzeA00 = null;
                    } else {
                        C40957JZm c40957JZm2 = (C40957JZm) c03r.first;
                        jzeA00 = ImagineGenerationImageRepository.A00(jze, c40957JZm2.A02, c40957JZm2.A04, (List) c03r.second, i3);
                    }
                } while (!c0wc.AH4(value, jzeA00));
                return C0Es.A00;
            case 8:
                if (this.A01 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                ImagineGenerationImageRepository imagineGenerationImageRepository2 = (ImagineGenerationImageRepository) this.A03;
                ImagineNetworkService imagineNetworkService2 = imagineGenerationImageRepository2.A08;
                C40957JZm c40957JZm3 = (C40957JZm) this.A02;
                String str4 = c40957JZm3.A04;
                ImageAspectRatio imageAspectRatio = imagineGenerationImageRepository2.A07;
                boolean z = imagineGenerationImageRepository2.A0J;
                EnumC40013Iyc enumC40013Iyc = c40957JZm3.A01;
                int i4 = this.A00;
                String strA0i = C18P.A0i();
                String str5 = ((C40957JZm) this.A02).A03;
                EnumC40037IzD enumC40037IzD = ((ImagineGenerationImageRepository) this.A03).A02;
                EZI eziA00 = AbstractC42037JuK.A00(imageAspectRatio, str4);
                eziA00.A0A("intent", enumC40013Iyc.value);
                eziA00.A09("num_images", Integer.valueOf(i4));
                if (!z) {
                    eziA00.A0B("blocked_intents", C24750yX.A07(EnumC40013Iyc.A04.value));
                }
                C58472je c58472jeA0U = AbstractC36436HSr.A0U();
                if (enumC40037IzD == null) {
                    str = null;
                } else {
                    int iOrdinal = enumC40037IzD.ordinal();
                    if (iOrdinal == 4) {
                        str = "SENDER_STICKER_MIMICRY";
                    } else if (iOrdinal == 5) {
                        str = "RECEIVER_STICKER_MIMICRY";
                    }
                }
                c58472jeA0U.A0A("sub_entrypoint", str);
                String strA0p = AbstractC36439HSu.A0p(c58472jeA0U, imagineNetworkService2);
                C42452K8c c42452K8cA00 = AbstractC40504JGx.A00();
                GraphQlQueryParamSet graphQlQueryParamSet = c42452K8cA00.A01;
                graphQlQueryParamSet.A01(eziA00, "params");
                AbstractC36439HSu.A1P(graphQlQueryParamSet, imagineNetworkService2, strA0p);
                graphQlQueryParamSet.A06("gen_ai_prompt_submission_event_id", strA0i);
                graphQlQueryParamSet.A01(c58472jeA0U, "entrypoint_params");
                C99824lL c99824lLA00 = C42452K8c.A00(c42452K8cA00);
                c99824lLA00.setNetworkTimeoutSeconds(imagineNetworkService2.A00);
                return new C43253Kbf(imageAspectRatio, str4, str5, strA0i, AbstractC41827JoK.A02(imagineNetworkService2.A04.A00(str4), c99824lLA00), 0);
            case 9:
                C0AY c0ay4 = C0AY.A02;
                if (this.A01 != 0) {
                    iIncrementAndGet = this.A00;
                    C0AX.A01(obj);
                } else {
                    C0AX.A01(obj);
                    iIncrementAndGet = ((JYL) this.A03).A02.A01.incrementAndGet();
                    EmuFlashRepository emuFlashRepository = ((JYL) this.A03).A01;
                    C40319J9o c40319J9o = (C40319J9o) this.A02;
                    this.A00 = iIncrementAndGet;
                    this.A01 = 1;
                    obj = emuFlashRepository.A00(c40319J9o, this);
                    if (obj == c0ay4) {
                        return c0ay4;
                    }
                }
                C40318J9n c40318J9n = (C40318J9n) obj;
                AtomicInteger atomicInteger = ((JYL) this.A03).A02.A00;
                if (iIncrementAndGet > atomicInteger.get()) {
                    atomicInteger.set(iIncrementAndGet);
                    if (c40318J9n != null && c40318J9n.A01 != null) {
                        while (!AbstractC22355AkG.A1a(c40318J9n, ((JYL) this.A03).A03)) {
                        }
                    }
                }
                return C0Es.A00;
            case 10:
                C0AY c0ay5 = C0AY.A02;
                if (this.A01 != 0) {
                    C0AX.A01(obj);
                } else {
                    C0AX.A01(obj);
                    this.A01 = 1;
                    if (AbstractC43451vZ.A01(this, 500L) == c0ay5) {
                        return c0ay5;
                    }
                }
                Fragment fragment = (Fragment) this.A03;
                if (fragment.isResumed() && fragment.isVisible() && !((Fragment) this.A03).mRemoving) {
                    int navigationBarColor = ((Window) this.A02).getNavigationBarColor();
                    int i5 = this.A00;
                    if (navigationBarColor != i5) {
                        ((Window) this.A02).setNavigationBarColor(i5);
                    }
                }
                return C0Es.A00;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C43332KdZ(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg, int i, int i2) {
        super(2, interfaceC09350Kg);
        this.f2522$t = i2;
        this.A03 = obj;
        this.A02 = obj2;
        this.A00 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43332KdZ(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i, int i2) {
        super(2, interfaceC09350Kg);
        this.f2522$t = i2;
        this.A03 = obj;
        this.A00 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43332KdZ(UserFlowLogger userFlowLogger, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f2522$t = 0;
        this.A02 = userFlowLogger;
        this.A00 = i;
    }
}
