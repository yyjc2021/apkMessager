package p000X;

import androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGestures$13;
import androidx.compose.foundation.gestures.DragGestureNode;
import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.facebook.messaging.livelocation.bindings.msys.MsysLiveLocationSharingRepository;
import com.facebook.msys.mca.MailboxNullable;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* renamed from: X.Dm5 */
/* loaded from: classes6.dex */
public final class C29043Dm5 extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f1463$t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public final Object A06;
    public final Object A07;
    public final Object A08;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29043Dm5(DragGestureNode dragGestureNode, InterfaceC60172UCc interfaceC60172UCc, InterfaceC09350Kg interfaceC09350Kg, Function0 function0, Function0 function02, Function1 function1, Function2 function2, Function3 function3) {
        super(2, interfaceC09350Kg);
        this.f1463$t = 0;
        this.A04 = interfaceC60172UCc;
        this.A08 = dragGestureNode;
        this.A02 = function3;
        this.A01 = function1;
        this.A07 = function0;
        this.A03 = function02;
        this.A06 = function2;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        C23368B5o c23368B5o;
        C89744Gn c89744Gn;
        Function1 function1;
        C08Q c08q;
        C89744Gn c89744Gn2;
        Function1 function12;
        Function0 function0;
        EAE eae;
        int i;
        switch (this.f1463$t) {
            case 0:
                InterfaceC60172UCc interfaceC60172UCc = (InterfaceC60172UCc) this.A04;
                DragGestureNode dragGestureNode = (DragGestureNode) this.A08;
                Function3 function3 = (Function3) this.A02;
                C29043Dm5 c29043Dm5 = new C29043Dm5(dragGestureNode, interfaceC60172UCc, interfaceC09350Kg, (Function0) this.A07, (Function0) this.A03, (Function1) this.A01, (Function2) this.A06, function3);
                c29043Dm5.A05 = obj;
                return c29043Dm5;
            case 1:
                MailboxNullable mailboxNullable = (MailboxNullable) this.A07;
                return new C29043Dm5((InterfaceC36417HRx) this.A06, (MsysLiveLocationSharingRepository) this.A08, mailboxNullable, interfaceC09350Kg);
            case 2:
                c23368B5o = (C23368B5o) this.A08;
                c89744Gn = (C89744Gn) this.A02;
                function1 = (Function1) this.A05;
                c08q = (C08Q) this.A01;
                c89744Gn2 = (C89744Gn) this.A04;
                function12 = (Function1) this.A03;
                function0 = (Function0) this.A07;
                eae = (EAE) this.A06;
                i = 2;
                break;
            default:
                c23368B5o = (C23368B5o) this.A08;
                c89744Gn = (C89744Gn) this.A02;
                function1 = (Function1) this.A05;
                c08q = (C08Q) this.A01;
                c89744Gn2 = (C89744Gn) this.A04;
                function12 = (Function1) this.A03;
                function0 = (Function0) this.A07;
                eae = (EAE) this.A06;
                i = 3;
                break;
        }
        return new C29043Dm5(c89744Gn, c89744Gn2, eae, c23368B5o, interfaceC09350Kg, function0, function1, function12, c08q, i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C29043Dm5) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0143: INVOKE (r0 I:boolean) = (r2 I:X.4D0) STATIC call: X.1uN.A05(X.4D0):boolean A[MD:(X.4D0):boolean (m)], block:B:106:0x0143 */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0134 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x010e  */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.4D0] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:82:0x0088 -> B:77:0x0068). Please report as a decompilation issue!!! */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        C0AY c0ay;
        ?? A05;
        Object objA01;
        C142346lG c142346lG;
        MsysLiveLocationSharingRepository msysLiveLocationSharingRepository;
        Collection collectionA1R;
        Iterator it;
        switch (this.f1463$t) {
            case 0:
                c0ay = C0AY.A02;
                int i = this.A00;
                try {
                } catch (CancellationException e) {
                    InterfaceC43091uq interfaceC43091uq = ((DragGestureNode) this.A08).A05;
                    if (interfaceC43091uq != null) {
                        interfaceC43091uq.DGA(C23062AwQ.A00);
                    }
                    if (!AbstractC42831uN.A05(A05)) {
                        throw e;
                    }
                }
                if (i != 0) {
                    if (i != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                C4D0 c4d0 = (C4D0) this.A05;
                InterfaceC60172UCc interfaceC60172UCc = (InterfaceC60172UCc) this.A04;
                EnumC56735STs enumC56735STs = ((DragGestureNode) this.A08).A01;
                Function3 function3 = (Function3) this.A02;
                Function1 function1 = (Function1) this.A01;
                Function0 function0 = (Function0) this.A07;
                Function0 function02 = (Function0) this.A03;
                Function2 function2 = (Function2) this.A06;
                this.A05 = c4d0;
                this.A00 = 1;
                objA01 = ForEachGestureKt.A01(interfaceC60172UCc, this, new DragGestureDetectorKt$detectDragGestures$13(enumC56735STs, null, function02, function0, function1, function2, function3, new C10700Qz()));
                if (objA01 != c0ay) {
                    objA01 = C0Es.A00;
                }
                if (objA01 == c0ay) {
                    return c0ay;
                }
                return C0Es.A00;
            case 1:
                c0ay = C0AY.A02;
                int i2 = this.A00;
                if (i2 != 0) {
                    if (i2 == 1) {
                        collectionA1R = (Collection) this.A05;
                        it = (Iterator) this.A04;
                        Collection collection = (Collection) this.A03;
                        msysLiveLocationSharingRepository = (MsysLiveLocationSharingRepository) this.A02;
                        c142346lG = (C142346lG) this.A01;
                        C0AX.A01(obj);
                        collectionA1R.add(obj);
                        collectionA1R = collection;
                        if (it.hasNext()) {
                            int iA03 = AbstractC22352AkD.A03(it);
                            this.A01 = c142346lG;
                            this.A02 = msysLiveLocationSharingRepository;
                            this.A03 = collectionA1R;
                            this.A04 = it;
                            this.A05 = collectionA1R;
                            this.A00 = 1;
                            obj = msysLiveLocationSharingRepository.A00(c142346lG, this, iA03);
                            if (obj == c0ay) {
                                return c0ay;
                            }
                            collection = collectionA1R;
                            collectionA1R.add(obj);
                            collectionA1R = collection;
                            if (it.hasNext()) {
                                ImmutableList immutableListCopyOf = ImmutableList.copyOf(collectionA1R);
                                AbstractC63382tr abstractC63382tr = ((MsysLiveLocationSharingRepository) this.A08).A04;
                                C22458Aly c22458Aly = new C22458Aly(this.A06, immutableListCopyOf, null, 47);
                                this.A01 = null;
                                this.A02 = null;
                                this.A03 = null;
                                this.A04 = null;
                                this.A05 = null;
                                this.A00 = 2;
                                objA01 = AbstractC42681u7.A00(this, abstractC63382tr, c22458Aly);
                                if (objA01 == c0ay) {
                                }
                                return C0Es.A00;
                            }
                        }
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                c142346lG = (C142346lG) ((MailboxNullable) this.A07).value;
                if (c142346lG == null || C18N.A04(c142346lG) <= 0) {
                    ((InterfaceC36417HRx) this.A06).onSuccess(ImmutableList.m410of());
                    return C0Es.A00;
                }
                C066307b c066307bA14 = AbstractC22359AkK.A14(c142346lG);
                msysLiveLocationSharingRepository = (MsysLiveLocationSharingRepository) this.A08;
                collectionA1R = AnonymousClass177.A1R(c066307bA14);
                it = c066307bA14.iterator();
                if (it.hasNext()) {
                }
                break;
            case 2:
                C0AY c0ay2 = C0AY.A02;
                int i3 = this.A00;
                if (i3 == 0) {
                    C0AX.A01(obj);
                    C23368B5o c23368B5o = (C23368B5o) this.A08;
                    InterfaceC12090Wz interfaceC12090Wz = (InterfaceC12090Wz) ((C23106AxD) c23368B5o.A0D.getValue()).A08.getValue();
                    C89744Gn c89744Gn = (C89744Gn) this.A02;
                    Function1 function12 = (Function1) this.A05;
                    C08Q c08q = (C08Q) this.A01;
                    C89744Gn c89744Gn2 = (C89744Gn) this.A04;
                    Function1 function13 = (Function1) this.A03;
                    C28964Dji c28964Dji = new C28964Dji(c89744Gn, c89744Gn2, (EAE) this.A06, c23368B5o, (Function0) this.A07, function12, function13, c08q);
                    this.A00 = 1;
                    if (interfaceC12090Wz.collect(c28964Dji, this) == c0ay2) {
                        return c0ay2;
                    }
                } else {
                    if (i3 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                throw AbstractC22352AkD.A0t();
            default:
                c0ay = C0AY.A02;
                int i4 = this.A00;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                C23368B5o c23368B5o2 = (C23368B5o) this.A08;
                Lifecycle.State state = Lifecycle.State.STARTED;
                C89744Gn c89744Gn3 = (C89744Gn) this.A02;
                Function1 function14 = (Function1) this.A05;
                C08Q c08q2 = (C08Q) this.A01;
                C89744Gn c89744Gn4 = (C89744Gn) this.A04;
                Function1 function15 = (Function1) this.A03;
                C29043Dm5 c29043Dm5 = new C29043Dm5(c89744Gn3, c89744Gn4, (EAE) this.A06, c23368B5o2, null, (Function0) this.A07, function14, function15, c08q2, 2);
                this.A00 = 1;
                objA01 = RepeatOnLifecycleKt.repeatOnLifecycle(c23368B5o2, state, c29043Dm5, this);
                if (objA01 == c0ay) {
                }
                return C0Es.A00;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29043Dm5(C89744Gn c89744Gn, C89744Gn c89744Gn2, EAE eae, C23368B5o c23368B5o, InterfaceC09350Kg interfaceC09350Kg, Function0 function0, Function1 function1, Function1 function12, C08Q c08q, int i) {
        super(2, interfaceC09350Kg);
        this.f1463$t = i;
        this.A08 = c23368B5o;
        this.A02 = c89744Gn;
        this.A05 = function1;
        this.A01 = c08q;
        this.A04 = c89744Gn2;
        this.A03 = function12;
        this.A07 = function0;
        this.A06 = eae;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C29043Dm5(InterfaceC36417HRx interfaceC36417HRx, MsysLiveLocationSharingRepository msysLiveLocationSharingRepository, MailboxNullable mailboxNullable, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.f1463$t = 1;
        this.A07 = mailboxNullable;
        this.A08 = msysLiveLocationSharingRepository;
        this.A06 = interfaceC36417HRx;
    }
}
